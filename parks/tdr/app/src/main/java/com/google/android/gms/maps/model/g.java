package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class g extends p074y4.a {
    public static final Parcelable.Creator<g> CREATOR = new z();
    private LatLng a;
    private String b;
    private String c;
    private C1307a d;
    private float e;
    private float f;
    private boolean g;
    private boolean h;
    private boolean i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;

    public g() {
        this.e = 0.5f;
        this.f = 1.0f;
        this.h = true;
        this.i = false;
        this.j = 0.0f;
        this.k = 0.5f;
        this.l = 0.0f;
        this.m = 1.0f;
    }

    public float X() {
        return this.e;
    }

    public float Y() {
        return this.f;
    }

    public float Z() {
        return this.k;
    }

    public float a0() {
        return this.l;
    }

    public LatLng b0() {
        return this.a;
    }

    public float c0() {
        return this.j;
    }

    public String d0() {
        return this.c;
    }

    public String e0() {
        return this.b;
    }

    public float f0() {
        return this.n;
    }

    public g g0(C1307a c1307a) {
        this.d = c1307a;
        return this;
    }

    public float h() {
        return this.m;
    }

    public boolean h0() {
        return this.g;
    }

    public boolean i0() {
        return this.i;
    }

    public boolean j0() {
        return this.h;
    }

    public g k0(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.a = latLng;
        return this;
    }

    public g l0(String str) {
        this.c = str;
        return this;
    }

    public g m0(String str) {
        this.b = str;
        return this;
    }

    public g n0(float f) {
        this.n = f;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.s(parcel, 2, b0(), i, false);
        p074y4.b.u(parcel, 3, e0(), false);
        p074y4.b.u(parcel, 4, d0(), false);
        C1307a c1307a = this.d;
        p074y4.b.m(parcel, 5, c1307a == null ? null : c1307a.a().asBinder(), false);
        p074y4.b.j(parcel, 6, X());
        p074y4.b.j(parcel, 7, Y());
        p074y4.b.c(parcel, 8, h0());
        p074y4.b.c(parcel, 9, j0());
        p074y4.b.c(parcel, 10, i0());
        p074y4.b.j(parcel, 11, c0());
        p074y4.b.j(parcel, 12, Z());
        p074y4.b.j(parcel, 13, a0());
        p074y4.b.j(parcel, 14, h());
        p074y4.b.j(parcel, 15, f0());
        p074y4.b.b(parcel, iA);
    }

    g(LatLng latLng, String str, String str2, IBinder iBinder, float f, float f2, boolean z, boolean z2, boolean z3, float f3, float f4, float f9, float f10, float f11) {
        this.e = 0.5f;
        this.f = 1.0f;
        this.h = true;
        this.i = false;
        this.j = 0.0f;
        this.k = 0.5f;
        this.l = 0.0f;
        this.m = 1.0f;
        this.a = latLng;
        this.b = str;
        this.c = str2;
        if (iBinder == null) {
            this.d = null;
        } else {
            this.d = new C1307a(IObjectWrapper.Stub.S(iBinder));
        }
        this.e = f;
        this.f = f2;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = f3;
        this.k = f4;
        this.l = f9;
        this.m = f10;
        this.n = f11;
    }
}
