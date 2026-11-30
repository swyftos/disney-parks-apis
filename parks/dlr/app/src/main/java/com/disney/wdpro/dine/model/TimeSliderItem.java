package com.disney.wdpro.dine.model;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.google.common.base.s;
import com.google.common.collect.z;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TimeSliderItem implements Serializable, Comparable<TimeSliderItem> {
    private DineTime mDineTime;
    private boolean mSelected;

    public TimeSliderItem(DineTime dineTime) {
        this.mDineTime = dineTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TimeSliderItem timeSliderItem = (TimeSliderItem) obj;
            if (this.mSelected == timeSliderItem.mSelected && Objects.equals(this.mDineTime, timeSliderItem.mDineTime)) {
                return true;
            }
        }
        return false;
    }

    public DineTime getDineTime() {
        return this.mDineTime;
    }

    public String getHour(Context context, x xVar) {
        return this.mDineTime.getFormattedTime(context, xVar);
    }

    public int hashCode() {
        return Objects.hash(this.mDineTime, Boolean.valueOf(this.mSelected));
    }

    public boolean isSelected() {
        return this.mSelected;
    }

    public void setDineTime(DineTime dineTime) {
        this.mDineTime = dineTime;
    }

    public void setSelected(boolean z) {
        this.mSelected = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeSliderItem timeSliderItem) {
        s.s(this.mDineTime);
        s.s(timeSliderItem);
        s.s(timeSliderItem.mDineTime);
        DineTime dineTime = timeSliderItem.getDineTime();
        return z.k().d(this.mDineTime.getHourOfDay(), dineTime.getHourOfDay()).d(this.mDineTime.getMinutes(), dineTime.getMinutes()).j();
    }

    public TimeSliderItem() {
    }
}
