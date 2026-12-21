package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.myplans.Day;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.squareup.picasso.Picasso;
import java.text.ParseException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlansImageHeaderDelegate implements DelegateAdapter<ViewHolder, Day> {
    private AtHomeAnalytics atHomeAnalytics;

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public MyPlansImageHeaderDelegate(AtHomeAnalytics atHomeAnalytics) {
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.my_plans_image_header, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, Day day) {
        try {
            holder.date.setText(AtHomeDateUtils.getItineraryFormattedDate(day.getDate()));
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
        }
        Picasso.get().load(day.getUrl()).placeholder(day.getDefaultImage()).into(holder.myPlansImage);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView date;
        private ImageView myPlansImage;

        public ViewHolder(View view) {
            super(view);
            this.myPlansImage = (ImageView) view.findViewById(R.id.my_plans_image);
            this.date = (TextView) view.findViewById(R.id.date);
        }
    }
}
