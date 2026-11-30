package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityHeaderDelegateAdapter implements DelegateAdapter<FacilityHeaderViewHolder, FinderDetailViewModel> {
    private static final int FOCUS_DELAY = 300;
    private final Context context;

    public class FacilityHeaderViewHolder extends RecyclerView.ViewHolder {
        public final SnowballHeader detailResortHeaderTextView;

        public FacilityHeaderViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_header, viewGroup, false));
            this.detailResortHeaderTextView = (SnowballHeader) this.itemView.findViewById(R.id.finder_detail_resort_header);
        }
    }

    @Inject
    public FacilityHeaderDelegateAdapter(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(final FacilityHeaderViewHolder facilityHeaderViewHolder, FinderDetailViewModel finderDetailViewModel) {
        String str = String.format(finderDetailViewModel.getHeaderTitle(), finderDetailViewModel.getFinderItem().getFacilityType().name());
        facilityHeaderViewHolder.itemView.setContentDescription(new ContentDescriptionBuilder(this.context).append(str).append(R.string.common_header_for_accessibility).toString());
        facilityHeaderViewHolder.itemView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityHeaderDelegateAdapter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                facilityHeaderViewHolder.itemView.sendAccessibilityEvent(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 300L);
        facilityHeaderViewHolder.detailResortHeaderTextView.setHeaderTitle(str);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityHeaderViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FacilityHeaderViewHolder(viewGroup);
    }
}
