package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import com.disney.wdpro.facilityui.analytics.FinderItemTrackable;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityHowToGetFPDelegateAdapter implements DelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private final FacilityUIAnalyticsTracker analyticsTracker;
    private final Context context;

    public class ViewHolder extends RecyclerView.ViewHolder {
        ExpandableView expandableView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_how_to_get_fp, viewGroup, false));
            this.expandableView = (ExpandableView) this.itemView.findViewById(R.id.finder_detail_fastpass_info_section);
        }
    }

    @Inject
    public FacilityHowToGetFPDelegateAdapter(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker) {
        this.context = context;
        this.analyticsTracker = facilityUIAnalyticsTracker;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, final FinderDetailViewModel finderDetailViewModel) {
        viewHolder.expandableView.setValues(this.context.getString(R.string.detail_get_fp_header), com.disney.wdpro.support.R.drawable.ic_det_arrow_down_blue, com.disney.wdpro.support.R.drawable.ic_det_arrow_up_blue, this.context.getResources().getColor(com.disney.wdpro.support.R.color.disney_blue), LayoutInflater.from(this.context).inflate(R.layout.expand_fp_sec, (ViewGroup) viewHolder.expandableView, false));
        viewHolder.expandableView.setOnExpandableViewToggleListener(new ExpandableView.OnExpandableViewToggleListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityHowToGetFPDelegateAdapter.1
            @Override // com.disney.wdpro.support.widget.ExpandableView.OnExpandableViewToggleListener
            public void onExpandableViewToggled(ExpandableView expandableView, boolean z) {
                FacilityHowToGetFPDelegateAdapter.this.analyticsTracker.trackAction(z ? "HowDoIGetAFastPass_Expand" : "HowDoIGetAFastPass_Collapse", new FinderItemTrackable(finderDetailViewModel.getFinderItem()));
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }
}
