package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import java.text.SimpleDateFormat;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class EventDatesDelegateAdapter extends FacilityFacetDelegateAdapter {
    private final Time time;

    @Inject
    public EventDatesDelegateAdapter(Context context, Time time) {
        super(context, null);
        this.time = time;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter, com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityFacetDelegateAdapter.FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        String string;
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderDetailViewModel.getFinderItem();
        TextView textView = facetViewHolder.header;
        Context context = this.context;
        textView.setText(context.getString(R.string.finder_detail_info_title_colon, context.getString(R.string.finder_detail_events_dates_header)));
        SimpleDateFormat serviceDateFormatter = this.time.getServiceDateFormatter();
        if (facilityFinderItem.getStartDate() == null || facilityFinderItem.getEndDate() == null) {
            string = this.context.getString(R.string.finder_detail_events_dates_not_available);
        } else {
            SimpleDateFormat simpleDateFormatCreateFormatter = this.time.createFormatter(this.context.getString(R.string.events_date_format));
            string = this.context.getString(R.string.events_dates_subtext_display_format, Time.formatDate(facilityFinderItem.getStartDate(), serviceDateFormatter, simpleDateFormatCreateFormatter), Time.formatDate(facilityFinderItem.getEndDate(), serviceDateFormatter, simpleDateFormatCreateFormatter));
        }
        facetViewHolder.value.setText(string);
    }
}
