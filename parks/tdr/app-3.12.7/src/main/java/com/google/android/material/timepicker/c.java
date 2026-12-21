package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: TimeModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.timepicker.a f31684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.timepicker.a f31685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f31686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f31687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f31688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f31689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f31690g;

    /* JADX INFO: compiled from: TimeModel.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    private static int c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f31687d == cVar.f31687d && this.f31688e == cVar.f31688e && this.f31686c == cVar.f31686c && this.f31689f == cVar.f31689f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f31686c), Integer.valueOf(this.f31687d), Integer.valueOf(this.f31688e), Integer.valueOf(this.f31689f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31687d);
        parcel.writeInt(this.f31688e);
        parcel.writeInt(this.f31689f);
        parcel.writeInt(this.f31686c);
    }

    public c(int i10) {
        this(0, 0, 10, i10);
    }

    public c(int i10, int i11, int i12, int i13) {
        this.f31687d = i10;
        this.f31688e = i11;
        this.f31689f = i12;
        this.f31686c = i13;
        this.f31690g = c(i10);
        this.f31684a = new com.google.android.material.timepicker.a(59);
        this.f31685b = new com.google.android.material.timepicker.a(i13 == 1 ? 24 : 12);
    }

    protected c(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
