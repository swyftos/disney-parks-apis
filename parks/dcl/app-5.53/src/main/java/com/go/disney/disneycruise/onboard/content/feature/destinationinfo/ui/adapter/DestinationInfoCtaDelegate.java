package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import com.go.disney.disneycruise.widget.IconButton;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfoCtaDelegate implements Delegate<ViewHolder, DestinationInfo> {
    private OnCruiseItineraryInteractionListener listener;

    public void setOnInteractionListener(OnCruiseItineraryInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DestinationInfo model) {
        holder.bind(model);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final LinearLayout buttonContainer;
        private final Context context;
        private final View ctaParentContainer;
        private final IconButton disneyPortCta;
        private final View goingAshoreCta;
        private final IconButton portMapCta;
        private final View separator;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_destination_info_cta, parent, false));
            this.ctaParentContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_cta_container);
            this.buttonContainer = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_cta_button_container);
            this.disneyPortCta = (IconButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_disney_port_cta);
            this.portMapCta = (IconButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_port_map_cta);
            this.goingAshoreCta = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_going_ashore_cta);
            this.separator = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.destination_info_cta_separator);
            this.context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        }

        public void bind(final DestinationInfo model) {
            final MapType mapTypeMapToMapType = MapType.INSTANCE.mapToMapType(model.getPort().getMapType());
            String shortName = model.getPort().getShortName();
            boolean z = (mapTypeMapToMapType == null || model.getPort().getMapImageUrl().isEmpty()) ? false : true;
            if (model.getVoyageDay().isPortDay() && z) {
                this.disneyPortCta.setText(String.format(this.context.getString(R.string.portMap_label), shortName));
                this.disneyPortCta.setVisibility(mapTypeMapToMapType == MapType.PortMap ? 0 : 8);
                this.portMapCta.setVisibility(mapTypeMapToMapType == MapType.PortShoppingMap ? 0 : 8);
            }
            if (model.getSelectedPortTips() == null || model.getSelectedPortTips().isEmpty()) {
                this.goingAshoreCta.setVisibility(8);
            }
            if (isMapCtaVisible() && this.goingAshoreCta.getVisibility() == 0) {
                this.separator.setVisibility(0);
            }
            if (!isMapCtaVisible() && this.goingAshoreCta.getVisibility() == 8) {
                this.ctaParentContainer.setVisibility(8);
                this.buttonContainer.setVisibility(8);
            }
            this.disneyPortCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter.DestinationInfoCtaDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(mapTypeMapToMapType, model, view);
                }
            });
            this.portMapCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter.DestinationInfoCtaDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(mapTypeMapToMapType, model, view);
                }
            });
            this.goingAshoreCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter.DestinationInfoCtaDelegate$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$2(model, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(MapType mapType, DestinationInfo destinationInfo, View view) {
            if (DestinationInfoCtaDelegate.this.listener == null || mapType == null) {
                return;
            }
            DestinationInfoCtaDelegate.this.listener.onDisneyPortMapCtaClicked(destinationInfo.getPort().getId(), destinationInfo.getPort().getShortName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(MapType mapType, DestinationInfo destinationInfo, View view) {
            if (DestinationInfoCtaDelegate.this.listener == null || mapType == null) {
                return;
            }
            DestinationInfoCtaDelegate.this.listener.onPortShoppingCtaClicked(destinationInfo.getPort().getId(), destinationInfo.getPort().getName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$2(DestinationInfo destinationInfo, View view) {
            if (DestinationInfoCtaDelegate.this.listener != null) {
                DestinationInfoCtaDelegate.this.listener.onGoingAshoreCtaClicked(destinationInfo.getVoyageDay().getId());
            }
        }

        private boolean isMapCtaVisible() {
            return this.disneyPortCta.getVisibility() == 0 || this.portMapCta.getVisibility() == 0;
        }
    }
}
