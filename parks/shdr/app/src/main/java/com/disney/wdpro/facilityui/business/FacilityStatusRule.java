package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.base.Strings;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityStatusRule {
    private final ACPUtils acpUtils;
    private final List<FacilityStatusStrategy> strategies;

    @Inject
    public FacilityStatusRule(List<FacilityStatusStrategy> list, ACPUtils aCPUtils) {
        this.strategies = list;
        this.acpUtils = aCPUtils;
    }

    public CharSequence getDetailStatus(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        if (schedulesEvent == null) {
            return "";
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if (facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent)) {
                return facilityStatusStrategy.getDetailStatus(finderItem, waitTimesEvent, schedulesEvent);
            }
        }
        return "";
    }

    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        if (schedulesEvent == null) {
            return "";
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if (facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent)) {
                return facilityStatusStrategy.getListShowTime(finderItem, list, waitTimesEvent, schedulesEvent, z);
            }
        }
        return "";
    }

    public CharSequence getListShowTime(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, boolean z, long j) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        if (schedulesEvent == null) {
            return "";
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if (facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent)) {
                return facilityStatusStrategy.getListShowTime(finderItem, list, waitTimesEvent, schedulesEvent, z, j);
            }
        }
        return "";
    }

    public CharSequence getListStatus(FinderItem finderItem, List<FacilityFacet> list, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        if (schedulesEvent == null) {
            return "";
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if (facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent)) {
                return facilityStatusStrategy.getListStatus(finderItem, list, waitTimesEvent, schedulesEvent);
            }
        }
        return "";
    }

    public String getWaitTimeInfo(FinderItem finderItem, Context context, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if ((facilityStatusStrategy instanceof OperatingStatusStrategy) && facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent) && waitTimesEvent != null) {
                String waitTimeStringForFacility = waitTimesEvent.getWaitTimeStringForFacility(finderItem.getId());
                if (PropertyUtil.getDSPStatus(finderItem, context)) {
                    return TextUtils.isEmpty(waitTimeStringForFacility) ? context.getString(R.string.dsp_notice_normal) : context.getString(R.string.dsp_notice, waitTimeStringForFacility);
                }
                return waitTimeStringForFacility;
            }
        }
        return "";
    }

    public boolean waitTimeDisplayable(FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        if (finderItem == null) {
            throw new NullPointerException("Tried to get status on a null finder item");
        }
        if (waitTimesEvent == null) {
            return false;
        }
        for (FacilityStatusStrategy facilityStatusStrategy : this.strategies) {
            if ((facilityStatusStrategy instanceof OperatingStatusStrategy) && facilityStatusStrategy.isApplicable(finderItem, waitTimesEvent, schedulesEvent)) {
                String waitTimeStringForFacility = waitTimesEvent.getWaitTimeStringForFacility(finderItem.getId());
                if (FinderUtils.INSTANCE.hintEntryFacilityWaitTime(this.acpUtils, finderItem.getId(), waitTimeStringForFacility)) {
                    return false;
                }
                return !Strings.isNullOrEmpty(waitTimeStringForFacility);
            }
        }
        return false;
    }
}
