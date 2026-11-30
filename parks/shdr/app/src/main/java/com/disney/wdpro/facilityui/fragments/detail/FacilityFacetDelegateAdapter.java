package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFacetDelegateAdapter implements DelegateAdapter<FacetViewHolder, FinderDetailViewModel> {
    protected final FacetCategory.FacetCategoryTypes categoryType;
    protected final Context context;

    public class FacetViewHolder extends RecyclerView.ViewHolder {
        TextView header;
        TextView value;

        public FacetViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_info, viewGroup, false));
            this.header = (TextView) this.itemView.findViewById(R.id.detail_info_title);
            this.value = (TextView) this.itemView.findViewById(R.id.detail_info_content);
        }
    }

    @Inject
    public FacilityFacetDelegateAdapter(Context context, FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        this.categoryType = facetCategoryTypes;
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        facetViewHolder.header.setText(facetViewHolder.itemView.getContext().getString(R.string.finder_detail_info_title_colon, finderDetailViewModel.getFacetDisplayStringByType(this.categoryType)));
        facetViewHolder.value.setText(FinderAdapterUtils.joinListWithCommas(Iterables.transform(finderDetailViewModel.getFacetByCategory(this.categoryType), new Function<FacilityFacet, String>() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter.1
            @Override // com.google.common.base.Function
            public String apply(FacilityFacet facilityFacet) {
                return facilityFacet.getValue();
            }
        })));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacetViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FacetViewHolder(viewGroup);
    }
}
