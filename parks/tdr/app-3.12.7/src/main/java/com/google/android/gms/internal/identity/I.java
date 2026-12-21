package com.google.android.gms.internal.identity;

import P4.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I extends a implements e {
    public static final Parcelable.Creator<I> CREATOR = new J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f26910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f26911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f26912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f26913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f26915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f26916i;

    public I(String str, int i10, short s10, double d10, double d11, float f10, long j10, int i11, int i12) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f10 <= 0.0f) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(f10).length() + 16);
            sb2.append("invalid radius: ");
            sb2.append(f10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d10 > 90.0d || d10 < -90.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d10).length() + 18);
            sb3.append("invalid latitude: ");
            sb3.append(d10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (d11 > 180.0d || d11 < -180.0d) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(d11).length() + 19);
            sb4.append("invalid longitude: ");
            sb4.append(d11);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + 35);
            sb5.append("No supported transition specified: ");
            sb5.append(i10);
            throw new IllegalArgumentException(sb5.toString());
        }
        this.f26910c = s10;
        this.f26908a = str;
        this.f26911d = d10;
        this.f26912e = d11;
        this.f26913f = f10;
        this.f26909b = j10;
        this.f26914g = i13;
        this.f26915h = i11;
        this.f26916i = i12;
    }

    @Override // P4.e
    public final String d() {
        return this.f26908a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            I i10 = (I) obj;
            if (this.f26913f == i10.f26913f && this.f26911d == i10.f26911d && this.f26912e == i10.f26912e && this.f26910c == i10.f26910c && this.f26914g == i10.f26914g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f26911d);
        long j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f26912e);
        return ((((((((((int) j10) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.f26913f)) * 31) + this.f26910c) * 31) + this.f26914g;
    }

    public final String toString() {
        String str;
        short s10 = this.f26910c;
        Locale locale = Locale.US;
        if (s10 != -1) {
            str = s10 != 1 ? "UNKNOWN" : "CIRCLE";
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.f26908a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f26914g), Double.valueOf(this.f26911d), Double.valueOf(this.f26912e), Float.valueOf(this.f26913f), Integer.valueOf(this.f26915h / 1000), Integer.valueOf(this.f26916i), Long.valueOf(this.f26909b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f26908a;
        int iA = b.a(parcel);
        b.u(parcel, 1, str, false);
        b.q(parcel, 2, this.f26909b);
        b.t(parcel, 3, this.f26910c);
        b.h(parcel, 4, this.f26911d);
        b.h(parcel, 5, this.f26912e);
        b.j(parcel, 6, this.f26913f);
        b.n(parcel, 7, this.f26914g);
        b.n(parcel, 8, this.f26915h);
        b.n(parcel, 9, this.f26916i);
        b.b(parcel, iA);
    }
}
