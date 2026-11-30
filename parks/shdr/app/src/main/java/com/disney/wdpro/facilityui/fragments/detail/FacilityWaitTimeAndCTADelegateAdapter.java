package com.disney.wdpro.facilityui.fragments.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.views.FacilityRecyclerViewSection;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityWaitTimeAndCTADelegateAdapter implements DelegateAdapter<WaitTimeAndCTAViewHolder, FinderDetailViewModel> {
    private CTAProvider ctaProvider;

    public class WaitTimeAndCTAViewHolder extends RecyclerView.ViewHolder {
        private FacilityRecyclerViewSection recyclerViewSection;

        public WaitTimeAndCTAViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_recyclerview_section, viewGroup, false));
            this.recyclerViewSection = (FacilityRecyclerViewSection) this.itemView;
        }
    }

    @Inject
    public FacilityWaitTimeAndCTADelegateAdapter(CTAProvider cTAProvider) {
        this.ctaProvider = cTAProvider;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(final WaitTimeAndCTAViewHolder waitTimeAndCTAViewHolder, FinderDetailViewModel finderDetailViewModel) {
        List<CallToAction> cTAs = this.ctaProvider.getCTAs(finderDetailViewModel);
        if (PropertyUtil.isHiddenCTA(finderDetailViewModel.getFinderItem(), waitTimeAndCTAViewHolder.itemView.getContext())) {
            cTAs.remove(cTAs.size() - 1);
        }
        waitTimeAndCTAViewHolder.recyclerViewSection.setUpCTAs(cTAs);
        waitTimeAndCTAViewHolder.recyclerViewSection.setCtaListener(new CTASection.CTAListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimeAndCTADelegateAdapter.1
            @Override // com.disney.wdpro.support.views.CTASection.CTAListener
            public void onCallToActionClicked(CallToAction callToAction) {
                Object context = waitTimeAndCTAViewHolder.itemView.getContext();
                if (context instanceof CTASection.CTAListener) {
                    ((CTASection.CTAListener) context).onCallToActionClicked(callToAction);
                }
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public WaitTimeAndCTAViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new WaitTimeAndCTAViewHolder(viewGroup);
    }
}
