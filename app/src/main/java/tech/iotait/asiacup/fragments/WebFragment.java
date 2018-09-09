package tech.iotait.asiacup.fragments;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.UriMatcher;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings.PluginState;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

import tech.iotait.asiacup.BaseApp;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.activities.LiveTvActivity;
import tech.iotait.asiacup.utilities.Constants;
import tech.iotait.asiacup.webview.AdvancedWebView;
import tech.iotait.asiacup.webview.WebToAppChromeClient;
import tech.iotait.asiacup.webview.WebToAppWebClient;

public class WebFragment extends Fragment implements AdvancedWebView.Listener, SwipeRefreshLayout.OnRefreshListener{

    //Layouts
    public FrameLayout rl;
    public AdvancedWebView browser;
    public SwipeRefreshLayout swipeLayout;
    public ProgressBar progressBar;

    //WebView Clients
    public WebToAppChromeClient chromeClient;
    public WebToAppWebClient webClient;

    //WebView Session
    public String mainUrl = null;
    static String URL;
    public int firstLoad = 0;

    //Keep track of the interstitials we show
    private int interstitialCount = -1;

    public WebFragment() {
        // Required empty public constructor
    }

    public static WebFragment newInstance(String url) {
        WebFragment fragment = new WebFragment();
        Bundle args = new Bundle();
//        args.putString(URL, url);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null && mainUrl == null) {
            mainUrl = getArguments().getString(URL);
            firstLoad = 0;

//            setBaseUrl(getArguments().getString("url"));

            URL = Constants.URLS;
            setBaseUrl(URL);
        }
    }

    public void setBaseUrl(String url){
        this.mainUrl = url;
        browser.loadUrl(mainUrl);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rl = (FrameLayout) inflater.inflate(R.layout.fragment_observable_web_view, container, false);

        progressBar = (ProgressBar) rl.findViewById(R.id.progressbar);
        browser = (AdvancedWebView) rl.findViewById(R.id.scrollable);
        swipeLayout = (SwipeRefreshLayout) rl.findViewById(R.id.swipe_container);

        return rl;
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        if (Constants.PULL_TO_REFRESH)
            swipeLayout.setOnRefreshListener(this);
        else
            swipeLayout.setEnabled(false);

        // Setting the webview listeners
        browser.setListener(this, this);


        // set javascript and zoom and some other settings
        browser.requestFocus();
        browser.getSettings().setJavaScriptEnabled(true);
        browser.getSettings().setBuiltInZoomControls(false);
        browser.getSettings().setAppCacheEnabled(true);
        browser.getSettings().setDatabaseEnabled(true);
        browser.getSettings().setDomStorageEnabled(true);
        // Below required for geolocation
        browser.setGeolocationEnabled(true);
        // 3RD party plugins (on older devices)
        browser.getSettings().setPluginState(PluginState.ON);

        if (Constants.MULTI_WINDOWS) {
            browser.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            browser.getSettings().setSupportMultipleWindows(true);
        }

        webClient = new WebToAppWebClient(getActivity(), browser);
        browser.setWebViewClient(webClient);

        chromeClient = new WebToAppChromeClient(getActivity(), rl, browser, swipeLayout, progressBar);
        browser.setWebChromeClient(chromeClient);

        // load url (if connection available
        if (webClient.hasConnectivity(mainUrl, true)) {
            String pushurl = ((BaseApp) getActivity().getApplication()).getPushUrl();
            if (pushurl != null){
                browser.loadUrl(pushurl);
            } else {
                browser.loadUrl(mainUrl);
            }

        }

    }

    @Override
    public void onRefresh() {
        browser.reload();
    }

    @SuppressLint("NewApi")
    @Override
    public void onPause() {
        super.onPause();
        browser.onPause();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        browser.onDestroy();
    }

    @SuppressLint("NewApi")
    @Override
    public void onResume() {
        super.onResume();
        browser.onResume();
    }

    @Override
    public void onPageStarted(String url, Bitmap favicon) {
//        if (firstLoad == 0 && LiveTvActivity.getCollapsingActionBar()){
//            ((LiveTvActivity) getActivity()).showToolbar(this);
//            firstLoad = 1;
//        } else if (firstLoad == 0){
//            firstLoad = 1;
//        }
    }

    /**
     * Show an interstitial ad
     */
//    private void showInterstitial(){
////        //if (fromPager) return;
////        if (getResources().getString(R.string.ad_interstitial_id).length() == 0) return;
////
////        if (interstitialCount == (Config.INTERSTITIAL_PAGE_INTERVAL - 1)) {
////            final InterstitialAd mInterstitialAd = new InterstitialAd(getActivity());
////            mInterstitialAd.setAdUnitId(getResources().getString(R.string.ad_interstitial_id));
////            AdRequest adRequestInter = new AdRequest.Builder().addTestDevice(AdRequest.DEVICE_ID_EMULATOR).build();
////            mInterstitialAd.setAdListener(new AdListener() {
////                @Override
////                public void onAdLoaded() {
////                    mInterstitialAd.show();
////                }
////            });
////            mInterstitialAd.loadAd(adRequestInter);
////
////            interstitialCount = 0;
////        } else {
////            interstitialCount++;
////        }
////
////    }

    @Override
    public void onPageFinished(String url) {
//        showInterstitial();
    }

    @Override
    public void onPageError(int errorCode, String description, String failingUrl) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDownloadRequested(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {

    }

    @Override
    public void onExternalPageRequest(String url) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        browser.onActivityResult(requestCode, resultCode, data);
    }

    // sharing
//    public void shareURL() {
//        Intent shareIntent = new Intent(Intent.ACTION_SEND);
//        shareIntent.setType("text/plain");
//        String appname = getString(R.string.app_name);
//        // This will put the share text:
//        // "I came across "BrowserTitle" using "appname"
//        shareIntent
//                .putExtra(
//                        Intent.EXTRA_TEXT,
//                        (getText(R.string.share1)
//                                + " "
//                                + browser.getTitle()
//                                + " "
//                                + getText(R.string.share2)
//                                + " "
//                                + appname
//                                + " https://play.google.com/store/apps/details?id=" + getActivity()
//                                .getPackageName()));
//        startActivity(Intent.createChooser(shareIntent,
//                getText(R.string.sharetitle)));
//    }
}
