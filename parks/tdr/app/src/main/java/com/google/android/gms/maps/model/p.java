package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.maps.zzal;
import com.google.android.gms.internal.maps.zzam;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class p extends p074y4.a {
    public static final Parcelable.Creator<p> CREATOR = new u();
    private zzam a;
    private q b;
    private boolean c;
    private float d;
    private boolean e;
    private float f;

    public p() {
        this.c = true;
        this.e = true;
        this.f = 0.0f;
    }

    public float X() {
        return this.f;
    }

    public float Y() {
        return this.d;
    }

    public boolean Z() {
        return this.c;
    }

    public p a0(q qVar) {
        this.b = (q) C0819m.m(qVar, "tileProvider must not be null.");
        this.a = new zzab(this, qVar);
        return this;
    }

    public boolean h() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        zzam zzamVar = this.a;
        p074y4.b.m(parcel, 2, zzamVar == null ? null : zzamVar.asBinder(), false);
        p074y4.b.c(parcel, 3, Z());
        p074y4.b.j(parcel, 4, Y());
        p074y4.b.c(parcel, 5, h());
        p074y4.b.j(parcel, 6, X());
        p074y4.b.b(parcel, iA);
    }

    p(IBinder iBinder, boolean z, float f, boolean z2, float f2) {
        this.c = true;
        this.e = true;
        this.f = 0.0f;
        zzam zzamVarS = zzal.S(iBinder);
        this.a = zzamVarS;
        this.b = zzamVarS == null ? null : new t(this);
        this.c = z;
        this.d = f;
        this.e = z2;
        this.f = f2;
    }
}
