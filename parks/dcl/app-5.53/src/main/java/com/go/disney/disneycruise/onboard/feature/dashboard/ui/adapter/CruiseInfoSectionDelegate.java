package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionItem;
import com.go.disney.disneycruise.widget.IconButton;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CruiseInfoSectionDelegate implements Delegate<ViewHolder, CruiseInfoSectionItem> {
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onDebarkationInfoButtonClicked();

        void onDestinationInfoButtonClicked();

        void onFutureCruiseButtonClicked();
    }

    public void setOnInteractionListener(OnInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, CruiseInfoSectionItem item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private IconButton debarkationInfoView;
        private IconButton destinationInfoView;
        private View futureCruiseView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_cruise_info_section, parent, false));
            this.futureCruiseView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_future_cruise);
            IconButton iconButton = (IconButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_destination_info);
            this.destinationInfoView = iconButton;
            iconButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.CruiseInfoSectionDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CruiseInfoSectionDelegate.this.listener.onDestinationInfoButtonClicked();
                }
            });
            IconButton iconButton2 = (IconButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_debarkation_info);
            this.debarkationInfoView = iconButton2;
            iconButton2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.CruiseInfoSectionDelegate.ViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    CruiseInfoSectionDelegate.this.listener.onDebarkationInfoButtonClicked();
                }
            });
        }

        public void bind(CruiseInfoSectionItem cruiseInfoSectionItem) {
            CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels = cruiseInfoSectionItem.getCruiseInfoSectionCtaLabels();
            this.destinationInfoView.setText(cruiseInfoSectionCtaLabels.getItineraryLabel());
            this.debarkationInfoView.setText(cruiseInfoSectionCtaLabels.getDebarkationLabel());
            if (cruiseInfoSectionItem.isFutureCruiseEnabled()) {
                this.futureCruiseView.setVisibility(0);
                this.futureCruiseView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.CruiseInfoSectionDelegate.ViewHolder.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (CruiseInfoSectionDelegate.this.listener != null) {
                            CruiseInfoSectionDelegate.this.listener.onFutureCruiseButtonClicked();
                        }
                    }
                });
            } else {
                this.futureCruiseView.setVisibility(8);
            }
        }
    }
}
