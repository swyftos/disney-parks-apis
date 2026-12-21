package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.VoyageDaySummary;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VoyageDaySummaryDelegate implements Delegate<ViewHolder, VoyageDaySummary> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, VoyageDaySummary item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView scheduleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_schedule_date_header, parent, false));
            this.scheduleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.date_header);
        }

        public void bind(VoyageDaySummary item) {
            String strBuildDisplayDateFull = OnBoardDateUtils.buildDisplayDateFull(item.getDate(), item.getVoyageDay());
            this.scheduleTextView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_accessibility_voyage_day_summary, strBuildDisplayDateFull, Integer.valueOf(item.getElementsCount())));
            this.scheduleTextView.setText(strBuildDisplayDateFull);
        }
    }
}
