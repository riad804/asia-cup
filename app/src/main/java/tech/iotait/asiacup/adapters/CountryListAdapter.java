package tech.iotait.asiacup.adapters;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.jakewharton.picasso.OkHttp3Downloader;
import com.squareup.picasso.OkHttpDownloader;
import com.squareup.picasso.Picasso;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import tech.iotait.asiacup.R;
import tech.iotait.asiacup.activities.PlayerListActivity;
import tech.iotait.asiacup.activities.TeamListActivity;
import tech.iotait.asiacup.fragments.PlayerListFragment;
import tech.iotait.asiacup.models.countryList.Countries;
import tech.iotait.asiacup.models.countryList.Country;
import tech.iotait.asiacup.models.countryList.Player;

public class CountryListAdapter extends RecyclerView.Adapter<CountryListAdapter.ViewHolder> {
    private Context context;
    private List<Country> countries;

    public CountryListAdapter(Context context, List<Country> countries) {
        this.context = context;
        this.countries = countries;
    }

    @Override
    public CountryListAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        View view = layoutInflater.inflate(R.layout.country_list_item, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CountryListAdapter.ViewHolder holder, int i) {
        holder.country_name.setText(countries.get(i).getName());

        Picasso.Builder builder = new Picasso.Builder(context);
        builder.downloader(new OkHttp3Downloader(context));
        builder.build().load(countries.get(i).getUrl())
                .placeholder(R.drawable.ic_flag)
                .error(R.drawable.ic_flag)
                .into(holder.country_photo);

        holder.position = countries.get(i).getId();
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private ImageView country_photo;
        private TextView country_name;
        private String position;

        public ViewHolder(View itemView) {
            super(itemView);
            country_photo = itemView.findViewById(R.id.country_photo);
            country_name = itemView.findViewById(R.id.country_name);

            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            Intent intent = new Intent(context, PlayerListActivity.class);
            intent.putExtra("position", countries.get(getAdapterPosition()).getId());
            intent.putExtra("country", countries.get(getAdapterPosition()).getName());
            intent.putExtra("flag", countries.get(getAdapterPosition()).getUrl());
//            intent.putExtra("players", (Serializable) countries.get(getAdapterPosition()).getPlayers());
            context.startActivity(intent);
        }
    }
}
