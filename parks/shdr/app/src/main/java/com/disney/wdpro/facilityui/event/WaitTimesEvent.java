package com.disney.wdpro.facilityui.event;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.ArrayMap;
import com.baidu.mapapi.http.HttpClient;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.net.ConnectException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WaitTimesEvent implements Serializable {
    private ArrayMap<String, String> lastwaitTimeMap;
    private boolean networkError;
    private boolean success;
    private Map<String, WaitTimeInfo> waitTimeInfoMap;

    public WaitTimesEvent(Exception exc) {
        this((Map<String, WaitTimeInfo>) null);
        this.networkError = exc != null && (exc instanceof ConnectException);
    }

    public WaitTimesEvent(Map<String, WaitTimeInfo> map) {
        this.success = map != null;
        this.waitTimeInfoMap = map == null ? Maps.newHashMap() : map;
    }

    private Date fastPassTimeToDate(Time time, String str) {
        if (str == null) {
            return null;
        }
        try {
            return time.getServiceTimeFormatter().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public List<String> getFacilitiesWithWaitTimes() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        if (isWaitTimesSuccess()) {
            for (String str : this.waitTimeInfoMap.keySet()) {
                WaitTimeInfo waitTimeInfo = this.waitTimeInfoMap.get(str);
                if (waitTimeInfo.isDisplayable() || waitTimeInfo.isDown()) {
                    arrayListNewArrayList.add(str);
                }
            }
        }
        return arrayListNewArrayList;
    }

    public CharSequence getFastPassStylizedTimes(Context context, Time time, String str) {
        WaitTimeInfo waitTimeForFacility = getWaitTimeForFacility(str);
        Date dateFastPassTimeToDate = fastPassTimeToDate(time, waitTimeForFacility.getFastPassStart());
        Date dateFastPassTimeToDate2 = fastPassTimeToDate(time, waitTimeForFacility.getFastPassEnd());
        if (dateFastPassTimeToDate == null || dateFastPassTimeToDate2 == null) {
            return null;
        }
        String date12or24Hour = DateTimeUtil.formatDate12or24Hour(context, time, dateFastPassTimeToDate);
        String date12or24Hour2 = DateTimeUtil.formatDate12or24Hour(context, time, dateFastPassTimeToDate2);
        String timeSeparator = DateTimeUtil.getTimeSeparator(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(date12or24Hour);
        spannableString.setSpan(new StyleSpan(1), 0, date12or24Hour.length(), 0);
        SpannableString spannableString2 = new SpannableString(date12or24Hour2);
        spannableString2.setSpan(new StyleSpan(1), 0, date12or24Hour2.length(), 0);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append((CharSequence) timeSeparator);
        spannableStringBuilder.append((CharSequence) spannableString2);
        return spannableStringBuilder;
    }

    public WaitTimeInfo getWaitTimeForFacility(String str) {
        Map<String, WaitTimeInfo> map;
        if (!isWaitTimesSuccess() || (map = this.waitTimeInfoMap) == null || map.get(str) == null) {
            return null;
        }
        return this.waitTimeInfoMap.get(str);
    }

    public String getWaitTimeStringForFacility(String str) {
        if (isWaitTimesSuccess()) {
            WaitTimeInfo waitTimeForFacility = getWaitTimeForFacility(str);
            return (waitTimeForFacility == null || !waitTimeForFacility.isOperating()) ? "" : waitTimeForFacility.getDisplayableWaitTime();
        }
        ArrayMap<String, String> arrayMap = this.lastwaitTimeMap;
        return (arrayMap == null || !TextUtils.isEmpty(arrayMap.get(str))) ? HttpClient.ENDFLAG : "";
    }

    public boolean hasNetworkError() {
        return this.networkError;
    }

    public boolean isFastPassDisplayable(FinderItem finderItem) {
        WaitTimeInfo waitTimeForFacility = getWaitTimeForFacility(finderItem.getId());
        return waitTimeForFacility != null && finderItem.hasFastPass() && waitTimeForFacility.isFastPassAvailable() && !TextUtils.isEmpty(waitTimeForFacility.getFastPassStart());
    }

    public boolean isWaitTimesSuccess() {
        return this.success;
    }

    public void setLastwaitTimeMap(ArrayMap<String, String> arrayMap) {
        this.lastwaitTimeMap = arrayMap;
    }
}
