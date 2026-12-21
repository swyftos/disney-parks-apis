package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class p4 extends p305x4.a {
    public static final Parcelable.Creator<p4> CREATOR = new q4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f30215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f30218g;

    p4(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d10) {
        this.f30212a = i10;
        this.f30213b = str;
        this.f30214c = j10;
        this.f30215d = l10;
        if (i10 == 1) {
            this.f30218g = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.f30218g = d10;
        }
        this.f30216e = str2;
        this.f30217f = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        q4.a(this, parcel, i10);
    }

    public final Object zza() {
        Long l10 = this.f30215d;
        if (l10 != null) {
            return l10;
        }
        Double d10 = this.f30218g;
        if (d10 != null) {
            return d10;
        }
        String str = this.f30216e;
        if (str != null) {
            return str;
        }
        return null;
    }

    p4(r4 r4Var) {
        this(r4Var.f30281c, r4Var.f30282d, r4Var.f30283e, r4Var.f30280b);
    }

    p4(String str, long j10, Object obj, String str2) {
        C2608m.f(str);
        this.f30212a = 2;
        this.f30213b = str;
        this.f30214c = j10;
        this.f30217f = str2;
        if (obj == null) {
            this.f30215d = null;
            this.f30218g = null;
            this.f30216e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f30215d = (Long) obj;
            this.f30218g = null;
            this.f30216e = null;
        } else if (obj instanceof String) {
            this.f30215d = null;
            this.f30218g = null;
            this.f30216e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f30215d = null;
                this.f30218g = (Double) obj;
                this.f30216e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
