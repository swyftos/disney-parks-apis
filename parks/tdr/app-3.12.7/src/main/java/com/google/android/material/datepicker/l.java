package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class l implements Comparable<l>, Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f30988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f30989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f30990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f30991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f30992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f30993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f30994g;

    /* JADX INFO: compiled from: Month.java */
    class a implements Parcelable.Creator<l> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return l.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    private l(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = s.d(calendar);
        this.f30988a = calendarD;
        this.f30989b = calendarD.get(2);
        this.f30990c = calendarD.get(1);
        this.f30991d = calendarD.getMaximum(7);
        this.f30992e = calendarD.getActualMaximum(5);
        this.f30993f = calendarD.getTimeInMillis();
    }

    static l b(int i10, int i11) {
        Calendar calendarI = s.i();
        calendarI.set(1, i10);
        calendarI.set(2, i11);
        return new l(calendarI);
    }

    static l l(long j10) {
        Calendar calendarI = s.i();
        calendarI.setTimeInMillis(j10);
        return new l(calendarI);
    }

    static l m() {
        return new l(s.g());
    }

    String F() {
        if (this.f30994g == null) {
            this.f30994g = e.c(this.f30988a.getTimeInMillis());
        }
        return this.f30994g;
    }

    long G() {
        return this.f30988a.getTimeInMillis();
    }

    l X(int i10) {
        Calendar calendarD = s.d(this.f30988a);
        calendarD.add(2, i10);
        return new l(calendarD);
    }

    int Y(l lVar) {
        if (this.f30988a instanceof GregorianCalendar) {
            return ((lVar.f30990c - this.f30990c) * 12) + (lVar.f30989b - this.f30989b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return this.f30988a.compareTo(lVar.f30988a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f30989b == lVar.f30989b && this.f30990c == lVar.f30990c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f30989b), Integer.valueOf(this.f30990c)});
    }

    int o() {
        int firstDayOfWeek = this.f30988a.get(7) - this.f30988a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f30991d : firstDayOfWeek;
    }

    long p(int i10) {
        Calendar calendarD = s.d(this.f30988a);
        calendarD.set(5, i10);
        return calendarD.getTimeInMillis();
    }

    int q(long j10) {
        Calendar calendarD = s.d(this.f30988a);
        calendarD.setTimeInMillis(j10);
        return calendarD.get(5);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f30990c);
        parcel.writeInt(this.f30989b);
    }
}
