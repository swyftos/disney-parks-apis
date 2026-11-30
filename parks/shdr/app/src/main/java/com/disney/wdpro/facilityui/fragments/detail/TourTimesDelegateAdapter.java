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
public class TourTimesDelegateAdapter extends FacilityFacetDelegateAdapter {
    private final Time time;

    @Inject
    public TourTimesDelegateAdapter(Context context, Time time) {
        super(context, null);
        this.time = time;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter, com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityFacetDelegateAdapter.FacetViewHolder facetViewHolder, FinderDetailViewModel finderDetailViewModel) {
        String strJoinListWithLinebreaks;
        String str;
        List<Schedule> scheduleTypeForToday = finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING);
        String string = this.context.getString(R.string.finder_detail_tour_times);
        facetViewHolder.header.setText(this.context.getString(R.string.finder_detail_info_title_colon, string));
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
        contentDescriptionBuilder.appendWithSeparator(string);
        if (scheduleTypeForToday.isEmpty()) {
            String string2 = this.context.getString(R.string.finder_detail_no_hours);
            facetViewHolder.value.setText(string2);
            contentDescriptionBuilder.appendWithSeparator(string2);
            return;
        }
        if (DateTimeUtil.schedulesSpan24Hours(scheduleTypeForToday)) {
            String string3 = this.context.getString(R.string.finder_detail_open_24_hours);
            facetViewHolder.value.setText(string3);
            contentDescriptionBuilder.appendWithSeparator(string3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Schedule schedule : scheduleTypeForToday) {
            String date12or24Hour = DateTimeUtil.formatDate12or24Hour(this.context, this.time, schedule.getStartDate());
            String date12or24Hour2 = DateTimeUtil.formatDate12or24Hour(this.context, this.time, schedule.getEndDate());
            if (date12or24Hour.equals(date12or24Hour2)) {
                str = date12or24Hour;
            } else {
                String str2 = date12or24Hour + DateTimeUtil.getTimeSeparator(this.context) + date12or24Hour2;
                str = String.format(this.context.getString(R.string.hours_opens_closes), date12or24Hour, date12or24Hour2);
                date12or24Hour = str2;
            }
            arrayList.add(date12or24Hour);
            arrayList2.add(str);
        }
        if (arrayList.size() > 0) {
            strJoinListWithLinebreaks = FinderAdapterUtils.joinListWithLinebreaks(arrayList);
            contentDescriptionBuilder.appendWithSeparator(FinderAdapterUtils.joinListWithCommas(arrayList2));
        } else {
            strJoinListWithLinebreaks = "";
        }
        facetViewHolder.value.setText(strJoinListWithLinebreaks);
        facetViewHolder.itemView.setContentDescription(contentDescriptionBuilder.toString());
    }
}
