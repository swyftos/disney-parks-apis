package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.model.DashboardCtaSection;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.widget.IconButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CruiseInfoCtaSectionDelegate implements DelegateAdapter<ViewHolder, DashboardCtaSection> {
    private final CTASectionListener listener;

    public interface CTASectionListener {
        void onDebarkationClicked();

        void onDestinationInfoClicked();

        void onFutureCruiseClicked();
    }

    public CruiseInfoCtaSectionDelegate(CTASectionListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, DashboardCtaSection item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private IconButton debarkationView;
        private IconButton destinationInfoView;
        private IconButton futureCruiseView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_cruise_info_section, parent, false));
            this.futureCruiseView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_future_cruise);
            IconButton iconButtonFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_destination_info);
            this.destinationInfoView = iconButtonFindViewById;
            iconButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
            IconButton iconButtonFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dashboard_debarkation_info);
            this.debarkationView = iconButtonFindViewById2;
            iconButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$1(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            CruiseInfoCtaSectionDelegate.this.listener.onDestinationInfoClicked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(View view) {
            CruiseInfoCtaSectionDelegate.this.listener.onDebarkationClicked();
        }

        public void bind(DashboardCtaSection dashboardCtaSection) {
            CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels = dashboardCtaSection.getCruiseInfoSectionCtaLabels();
            this.destinationInfoView.setText(cruiseInfoSectionCtaLabels.getItineraryLabel());
            this.debarkationView.setText(cruiseInfoSectionCtaLabels.getDebarkationLabel());
            if (dashboardCtaSection.isFutureCruiseEnabled()) {
                this.futureCruiseView.setText(cruiseInfoSectionCtaLabels.getFutureCruiseLabel());
                this.futureCruiseView.setVisibility(0);
                this.futureCruiseView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate$ViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.lambda$bind$2(view);
                    }
                });
                return;
            }
            this.futureCruiseView.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$2(View view) {
            CruiseInfoCtaSectionDelegate.this.listener.onFutureCruiseClicked();
        }
    }
}
