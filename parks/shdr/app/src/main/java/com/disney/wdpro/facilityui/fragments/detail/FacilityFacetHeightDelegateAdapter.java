package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFacetHeightDelegateAdapter implements DelegateAdapter<FacetViewHolder, FinderDetailViewModel> {
    private final Context context;

    public class FacetViewHolder extends RecyclerView.ViewHolder {
        TextView contentTextView;
        TextView titleTextView;

        public FacetViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_info, viewGroup, false));
            this.titleTextView = (TextView) this.itemView.findViewById(R.id.detail_info_title);
            this.contentTextView = (TextView) this.itemView.findViewById(R.id.detail_info_content);
        }
    }

    @Inject
    public FacilityFacetHeightDelegateAdapter(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.HEIGHT);
        if (facetByCategory == null || facetByCategory.size() <= 0) {
            return;
        }
        String value = facetByCategory.get(0).getValue();
        if (finderDetailViewModel.getFacetValueByType(FacetCategory.FacetCategoryTypes.ANY_HEIGHT).equals(facetByCategory.get(0).getFacetId())) {
            facetViewHolder.contentTextView.setText(value);
            TextView textView = facetViewHolder.titleTextView;
            Context context = this.context;
            textView.setText(context.getString(R.string.finder_detail_info_title_colon, context.getString(R.string.finder_detail_guests_can_be)));
            return;
        }
        String[] strArrSplit = value.split("\"");
        TextView textView2 = facetViewHolder.titleTextView;
        Context context2 = this.context;
        textView2.setText(context2.getString(R.string.finder_detail_info_title_colon, context2.getString(R.string.finder_detail_guests_must_be)));
        ContentDescriptionBuilder contentDescriptionBuilderAppend = new ContentDescriptionBuilder(this.context).append(R.string.finder_detail_guests_must_be).append(strArrSplit[0]).append(R.string.inches);
        if (strArrSplit.length > 1) {
            facetViewHolder.contentTextView.setText(strArrSplit[0] + "\"" + strArrSplit[1]);
            contentDescriptionBuilderAppend.append(strArrSplit[1]);
        } else {
            facetViewHolder.contentTextView.setText(value);
        }
        facetViewHolder.itemView.setContentDescription(contentDescriptionBuilderAppend.toString());
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacetViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FacetViewHolder(viewGroup);
    }
}
