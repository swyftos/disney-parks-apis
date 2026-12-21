package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.widget.InfoBoxView;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfoPortTimesDelegate implements Delegate<ViewHolder, VoyageCalendarDay> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, VoyageCalendarDay model) {
        holder.bind(model);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final InfoBoxView aboard;
        private final InfoBoxView ashore;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_destination_info_port_times, parent, false));
            this.ashore = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.ashore_time);
            this.aboard = (InfoBoxView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.aboard_time);
        }

        public void bind(VoyageCalendarDay voyageDay) {
            StringBuilder sb = new StringBuilder();
            Date localTime = DateUtils.parseLocalTime(voyageDay.getAllAshoreTimeStr());
            if (localTime == null) {
                this.ashore.setVisibility(8);
            } else {
                this.ashore.setVisibility(0);
                String str = DateUtils.format12HourTime(localTime);
                this.ashore.setDescription(str);
                sb.append(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.destinationInfo_portTimes_ashore_label));
                sb.append(" ");
                sb.append(str);
                sb.append(" ");
            }
            Date localTime2 = DateUtils.parseLocalTime(voyageDay.getAllAboardTimeStr());
            if (localTime2 == null) {
                this.aboard.setVisibility(8);
            } else {
                this.aboard.setVisibility(0);
                String str2 = DateUtils.format12HourTime(localTime2);
                this.aboard.setDescription(str2);
                sb.append(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.destinationInfo_portTimes_aboard_label));
                sb.append(" ");
                sb.append(str2);
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(sb.toString());
        }
    }
}
