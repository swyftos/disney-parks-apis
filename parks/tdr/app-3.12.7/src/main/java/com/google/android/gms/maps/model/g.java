package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g extends p305x4.a {
    public static final Parcelable.Creator<g> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f29408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C3096a f29411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f29412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f29413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f29417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f29418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f29419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f29420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f29421n;

    public g() {
        this.f29412e = 0.5f;
        this.f29413f = 1.0f;
        this.f29415h = true;
        this.f29416i = false;
        this.f29417j = 0.0f;
        this.f29418k = 0.5f;
        this.f29419l = 0.0f;
        this.f29420m = 1.0f;
    }

    public float X() {
        return this.f29412e;
    }

    public float Y() {
        return this.f29413f;
    }

    public float Z() {
        return this.f29418k;
    }

    public float a0() {
        return this.f29419l;
    }

    public LatLng b0() {
        return this.f29408a;
    }

    public float c0() {
        return this.f29417j;
    }

    public String d0() {
        return this.f29410c;
    }

    public String e0() {
        return this.f29409b;
    }

    public float f0() {
        return this.f29421n;
    }

    public g g0(C3096a c3096a) {
        this.f29411d = c3096a;
        return this;
    }

    public float h() {
        return this.f29420m;
    }

    public boolean h0() {
        return this.f29414g;
    }

    public boolean i0() {
        return this.f29416i;
    }

    public boolean j0() {
        return this.f29415h;
    }

    public g k0(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f29408a = latLng;
        return this;
    }

    public g l0(String str) {
        this.f29410c = str;
        return this;
    }

    public g m0(String str) {
        this.f29409b = str;
        return this;
    }

    public g n0(float f10) {
        this.f29421n = f10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, b0(), i10, false);
        p305x4.b.u(parcel, 3, e0(), false);
        p305x4.b.u(parcel, 4, d0(), false);
        C3096a c3096a = this.f29411d;
        p305x4.b.m(parcel, 5, c3096a == null ? null : c3096a.a().asBinder(), false);
        p305x4.b.j(parcel, 6, X());
        p305x4.b.j(parcel, 7, Y());
        p305x4.b.c(parcel, 8, h0());
        p305x4.b.c(parcel, 9, j0());
        p305x4.b.c(parcel, 10, i0());
        p305x4.b.j(parcel, 11, c0());
        p305x4.b.j(parcel, 12, Z());
        p305x4.b.j(parcel, 13, a0());
        p305x4.b.j(parcel, 14, h());
        p305x4.b.j(parcel, 15, f0());
        p305x4.b.b(parcel, iA);
    }

    g(LatLng latLng, String str, String str2, IBinder iBinder, float f10, float f11, boolean z10, boolean z11, boolean z12, float f12, float f13, float f14, float f15, float f16) {
        this.f29412e = 0.5f;
        this.f29413f = 1.0f;
        this.f29415h = true;
        this.f29416i = false;
        this.f29417j = 0.0f;
        this.f29418k = 0.5f;
        this.f29419l = 0.0f;
        this.f29420m = 1.0f;
        this.f29408a = latLng;
        this.f29409b = str;
        this.f29410c = str2;
        if (iBinder == null) {
            this.f29411d = null;
        } else {
            this.f29411d = new C3096a(IObjectWrapper.Stub.S(iBinder));
        }
        this.f29412e = f10;
        this.f29413f = f11;
        this.f29414g = z10;
        this.f29415h = z11;
        this.f29416i = z12;
        this.f29417j = f12;
        this.f29418k = f13;
        this.f29419l = f14;
        this.f29420m = f15;
        this.f29421n = f16;
    }
}
