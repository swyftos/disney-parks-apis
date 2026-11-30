package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFacetGroupDelegateAdapter extends FacilityFacetDelegateAdapter {
    @Inject
    public FacilityFacetGroupDelegateAdapter(Context context, FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        super(context, facetCategoryTypes);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter, com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityFacetDelegateAdapter.FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        facetViewHolder.header.setText(this.context.getString(R.string.finder_detail_info_title_colon, finderDetailViewModel.getFacetDisplayStringByType(this.categoryType)));
        facetViewHolder.value.setText(FinderAdapterUtils.joinListWithCommas(Iterables.transform(finderDetailViewModel.getFacetsListForGroup(this.categoryType), new Function<FacilityFacet, String>() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityFacetGroupDelegateAdapter.1
            @Override // com.google.common.base.Function
            public String apply(FacilityFacet facilityFacet) {
                return facilityFacet.getValue();
            }
        })));
    }
}
