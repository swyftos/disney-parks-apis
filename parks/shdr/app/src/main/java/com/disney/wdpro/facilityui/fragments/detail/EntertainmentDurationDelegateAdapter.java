package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.google.common.base.Strings;
import com.google.common.primitives.Ints;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class EntertainmentDurationDelegateAdapter extends FacilityFacetDelegateAdapter {
    @Inject
    public EntertainmentDurationDelegateAdapter(Context context) {
        super(context, null);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter, com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityFacetDelegateAdapter.FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderDetailViewModel.getFinderItem();
        String duration = facilityFinderItem.getDuration();
        String[] strArrSplit = Strings.isNullOrEmpty(duration) ? null : duration.split(":");
        if (strArrSplit == null || strArrSplit.length < 2) {
            return;
        }
        Integer numTryParse = Ints.tryParse(strArrSplit[0]);
        Integer numTryParse2 = Ints.tryParse(strArrSplit[1]);
        if (numTryParse == null || numTryParse2 == null) {
            facilityFinderItem.getDuration();
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (numTryParse.intValue() == 0) {
            sb.append(this.context.getResources().getQuantityString(R.plurals.minutes, numTryParse2.intValue(), numTryParse2));
        } else if (numTryParse2.intValue() != 0) {
            String str = String.format("%.1f", Float.valueOf(numTryParse2.intValue() / 60.0f));
            sb.append(numTryParse);
            sb.append(str.substring(str.indexOf(".")));
            sb.append(" ");
            sb.append(this.context.getResources().getString(R.string.hours));
        } else {
            sb.append(this.context.getResources().getQuantityString(R.plurals.hours, numTryParse.intValue(), numTryParse));
        }
        TextView textView = facetViewHolder.header;
        Context context = this.context;
        textView.setText(context.getString(R.string.finder_detail_info_title_colon, context.getString(R.string.duration)));
        facetViewHolder.value.setText(sb.toString());
    }
}
