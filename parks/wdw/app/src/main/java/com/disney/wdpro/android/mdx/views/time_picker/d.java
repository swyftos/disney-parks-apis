package com.disney.wdpro.android.mdx.views.time_picker;

import com.disney.wdpro.commons.x;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes33.dex */
public class d implements Serializable, Comparable<d> {
    private Calendar mHour;
    private boolean mSelected;
    private x time;

    public d(Calendar calendar, x xVar) {
        this.mHour = calendar;
        this.time = xVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        Calendar calendarD = dVar.d();
        if (equals(dVar)) {
            return 0;
        }
        if (this.mHour.get(11) >= calendarD.get(11)) {
            return (this.mHour.get(11) != calendarD.get(11) || this.mHour.get(12) >= calendarD.get(12)) ? 1 : -1;
        }
        return -1;
    }

    public String c() {
        SimpleDateFormat simpleDateFormatC;
        x xVar = this.time;
        if (xVar == null) {
            x xVar2 = new x(TimeZone.getTimeZone("America/New_York"));
            this.time = xVar2;
            simpleDateFormatC = xVar2.D();
        } else {
            simpleDateFormatC = xVar.C();
        }
        return simpleDateFormatC.format(this.mHour.getTime());
    }

    public Calendar d() {
        return this.mHour;
    }

    public boolean e() {
        return this.mSelected;
    }

    public boolean equals(Object obj) {
        Calendar calendarD;
        return (obj instanceof d) && (calendarD = ((d) obj).d()) != null && this.mHour != null && calendarD.get(11) == this.mHour.get(11) && calendarD.get(12) == this.mHour.get(12);
    }

    public void f(boolean z) {
        this.mSelected = z;
    }

    public int hashCode() {
        Calendar calendar = this.mHour;
        return calendar != null ? calendar.hashCode() : super.hashCode();
    }
}
