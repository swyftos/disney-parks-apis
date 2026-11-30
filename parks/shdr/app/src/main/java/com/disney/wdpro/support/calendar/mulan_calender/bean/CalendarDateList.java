package com.disney.wdpro.support.calendar.mulan_calender.bean;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateList;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateInfo;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarDateList extends ArrayList<CalendarDateInfo> {
    public /* bridge */ boolean contains(CalendarDateInfo calendarDateInfo) {
        return super.contains((Object) calendarDateInfo);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof CalendarDateInfo) {
            return contains((CalendarDateInfo) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(CalendarDateInfo calendarDateInfo) {
        return super.indexOf((Object) calendarDateInfo);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof CalendarDateInfo) {
            return indexOf((CalendarDateInfo) obj);
        }
        return -1;
    }

    public /* bridge */ int lastIndexOf(CalendarDateInfo calendarDateInfo) {
        return super.lastIndexOf((Object) calendarDateInfo);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof CalendarDateInfo) {
            return lastIndexOf((CalendarDateInfo) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ CalendarDateInfo remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ boolean remove(CalendarDateInfo calendarDateInfo) {
        return super.remove((Object) calendarDateInfo);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof CalendarDateInfo) {
            return remove((CalendarDateInfo) obj);
        }
        return false;
    }

    public /* bridge */ CalendarDateInfo removeAt(int i) {
        return (CalendarDateInfo) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }
}
