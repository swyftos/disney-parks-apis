package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityPriceRangeDelegateAdapter implements DelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private final Context context;

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView header;
        TextView subHeader;
        TextView value;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_heading);
            this.value = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_middle);
            this.subHeader = (TextView) this.itemView.findViewById(R.id.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public FacilityPriceRangeDelegateAdapter(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, FinderDetailViewModel finderDetailViewModel) {
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE_RANGE);
        String string = this.context.getString(R.string.facet_category_price_range_type);
        viewHolder.header.setText(this.context.getString(R.string.finder_detail_info_title_colon, string));
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
        contentDescriptionBuilder.appendWithSeparator(string);
        if (facetByCategory.size() > 1) {
            String strJoin = Joiner.on(" - ").join(Iterables.transform(facetByCategory, new Function<FacilityFacet, String>() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityPriceRangeDelegateAdapter.1
                @Override // com.google.common.base.Function
                public String apply(FacilityFacet facilityFacet) {
                    return facilityFacet.getUrlFriendlyId();
                }
            }));
            if (!TextUtils.isEmpty(strJoin)) {
                viewHolder.value.setText(strJoin);
                viewHolder.subHeader.setVisibility(8);
                contentDescriptionBuilder.appendWithSeparator(FinderAdapterUtils.getAccessibleDinerPrice(this.context, strJoin));
            }
        } else {
            String[] strArrSplit = facetByCategory.get(0).getValue().split("\\(|\\)");
            if (strArrSplit.length > 0) {
                String strTrim = strArrSplit[0].trim();
                viewHolder.value.setText(strTrim);
                viewHolder.subHeader.setVisibility(8);
                contentDescriptionBuilder.appendWithSeparator(FinderAdapterUtils.getAccessibleDinerPrice(this.context, strTrim));
            }
            if (strArrSplit.length > 1) {
                viewHolder.subHeader.setText(strArrSplit[1]);
                viewHolder.subHeader.setVisibility(0);
                contentDescriptionBuilder.appendWithSeparator(strArrSplit[1]);
            }
        }
        viewHolder.itemView.setContentDescription(contentDescriptionBuilder.toString());
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }
}
