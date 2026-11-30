package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityScheduleDelegateAdapter extends FacilityFacetDelegateAdapter {
    private final Time time;

    @Inject
    public FacilityScheduleDelegateAdapter(Context context, Time time) {
        super(context, null);
        this.time = time;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter, com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityFacetDelegateAdapter.FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        List<Schedule> scheduleTypeForToday = finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        String string = this.context.getString(R.string.finder_detail_hours);
        facetViewHolder.header.setText(facetViewHolder.itemView.getContext().getString(R.string.finder_detail_info_title_colon, string));
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
        contentDescriptionBuilder.appendWithSeparator(string);
        if (scheduleTypeForToday.isEmpty()) {
            facetViewHolder.value.setText(R.string.finder_detail_no_hours);
            contentDescriptionBuilder.appendWithSeparator(this.context.getString(R.string.finder_detail_no_hours));
        } else if (DateTimeUtil.schedulesSpan24Hours(scheduleTypeForToday)) {
            String string2 = this.context.getString(R.string.finder_detail_open_24_hours);
            facetViewHolder.value.setText(string2);
            contentDescriptionBuilder.appendWithSeparator(string2);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (Schedule schedule : scheduleTypeForToday) {
                long startDate = schedule.getStartDate();
                long endDate = schedule.getEndDate();
                String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, startDate);
                if (startDate == endDate) {
                    arrayList.add(date24Hour);
                } else {
                    arrayList.add(this.context.getString(R.string.finder_detail_wait_time_format, date24Hour, DateTimeUtil.formatDate24Hour(this.context, this.time, endDate)));
                    z = true;
                }
            }
            String strJoinListWithLinebreaks = z ? FinderAdapterUtils.joinListWithLinebreaks(arrayList) : FinderAdapterUtils.joinListWithCommas(arrayList);
            facetViewHolder.value.setText(strJoinListWithLinebreaks);
            contentDescriptionBuilder.appendWithSeparator(strJoinListWithLinebreaks);
        }
        facetViewHolder.itemView.setContentDescription(contentDescriptionBuilder.toString());
    }
}
