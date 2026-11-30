package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FinderItem;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DiningFacetStrategy {
    private static final String parkFacilityId = "desShanghaiDisneyland;entityType=theme-park;destination=shdr";
    private final FacetCategoryConfig facetCategoryConfig;
    private final FacilityLocationRule facilityLocationRule;
    private ScheduleDAO scheduleDAO;
    private Time time;

    @Inject
    public DiningFacetStrategy(FacilityLocationRule facilityLocationRule, FacetCategoryConfig facetCategoryConfig, ScheduleDAO scheduleDAO, Time time) {
        this.facilityLocationRule = facilityLocationRule;
        this.facetCategoryConfig = facetCategoryConfig;
        this.scheduleDAO = scheduleDAO;
        this.time = time;
    }

    public CharSequence getFacetString(List<FacilityFacet> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (FacilityFacet facilityFacet : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.PRICE_RANGE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) " - ");
            }
            int length = spannableStringBuilder.length();
            String urlFriendlyId = facilityFacet.getUrlFriendlyId();
            spannableStringBuilder.append((CharSequence) urlFriendlyId);
            spannableStringBuilder.setSpan(new StyleSpan(1), length, urlFriendlyId.length() + length, 0);
        }
        for (FacilityFacet facilityFacet2 : FacilityFacet.filterByCategory(list, this.facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.CUISINE))) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append((CharSequence) facilityFacet2.getValue());
        }
        return spannableStringBuilder;
    }

    public String getRestaurantStatus(FinderItem finderItem, Context context, SchedulesEvent schedulesEvent) {
        long endDate;
        if (!context.getString(R.string.disneytown).equals(this.facilityLocationRule.getLocationString(finderItem))) {
            return "";
        }
        boolean z = false;
        long endDate2 = 0;
        for (Schedule schedule : schedulesEvent.getSchedulesForFacility(finderItem.getId())) {
            z = schedule.getType() == Schedule.ScheduleType.CLOSED;
            endDate2 = schedule.getEndDate();
        }
        Iterator<Schedule> it = this.scheduleDAO.findByFacilityId(parkFacilityId).iterator();
        while (true) {
            if (!it.hasNext()) {
                endDate = 0;
                break;
            }
            Schedule next = it.next();
            if (this.time.isSameDay(System.currentTimeMillis(), next.getStartDate())) {
                endDate = next.getEndDate();
                break;
            }
        }
        return (z || endDate2 == 0 || System.currentTimeMillis() <= endDate || System.currentTimeMillis() >= endDate2) ? "" : context.getString(R.string.restaurant_status);
    }
}
