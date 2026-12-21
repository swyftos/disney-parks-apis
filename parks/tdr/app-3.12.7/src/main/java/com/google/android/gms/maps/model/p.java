package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.maps.zzal;
import com.google.android.gms.internal.maps.zzam;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class p extends p305x4.a {
    public static final Parcelable.Creator<p> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zzam f29440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f29441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f29443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f29445f;

    public p() {
        this.f29442c = true;
        this.f29444e = true;
        this.f29445f = 0.0f;
    }

    public float X() {
        return this.f29445f;
    }

    public float Y() {
        return this.f29443d;
    }

    public boolean Z() {
        return this.f29442c;
    }

    public p a0(q qVar) {
        this.f29441b = (q) C2608m.m(qVar, "tileProvider must not be null.");
        this.f29440a = new zzab(this, qVar);
        return this;
    }

    public boolean h() {
        return this.f29444e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        zzam zzamVar = this.f29440a;
        p305x4.b.m(parcel, 2, zzamVar == null ? null : zzamVar.asBinder(), false);
        p305x4.b.c(parcel, 3, Z());
        p305x4.b.j(parcel, 4, Y());
        p305x4.b.c(parcel, 5, h());
        p305x4.b.j(parcel, 6, X());
        p305x4.b.b(parcel, iA);
    }

    p(IBinder iBinder, boolean z10, float f10, boolean z11, float f11) {
        this.f29442c = true;
        this.f29444e = true;
        this.f29445f = 0.0f;
        zzam zzamVarS = zzal.S(iBinder);
        this.f29440a = zzamVarS;
        this.f29441b = zzamVarS == null ? null : new t(this);
        this.f29442c = z10;
        this.f29443d = f10;
        this.f29444e = z11;
        this.f29445f = f11;
    }
}
