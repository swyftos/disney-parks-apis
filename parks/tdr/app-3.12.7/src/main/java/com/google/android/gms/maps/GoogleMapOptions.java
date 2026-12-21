package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class GoogleMapOptions extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new k();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Integer f29335t = Integer.valueOf(Color.argb(255, 236, 233, 225));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f29336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f29337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraPosition f29339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f29340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f29341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f29342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f29343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f29344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f29345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f29346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f29347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f29348m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Float f29349n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f29350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LatLngBounds f29351p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f29352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f29353r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f29354s;

    public GoogleMapOptions() {
        this.f29338c = -1;
        this.f29349n = null;
        this.f29350o = null;
        this.f29351p = null;
        this.f29353r = null;
        this.f29354s = null;
    }

    public static GoogleMapOptions a0(Context context, AttributeSet attributeSet) {
        String string;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_mapType)) {
            googleMapOptions.m0(typedArrayObtainAttributes.getInt(R$styleable.MapAttrs_mapType, -1));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_zOrderOnTop)) {
            googleMapOptions.u0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_zOrderOnTop, false));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_useViewLifecycle)) {
            googleMapOptions.t0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_useViewLifecycle, false));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiCompass)) {
            googleMapOptions.Z(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiCompass, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiRotateGestures)) {
            googleMapOptions.p0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiRotateGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiScrollGesturesDuringRotateOrZoom)) {
            googleMapOptions.r0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiScrollGesturesDuringRotateOrZoom, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiScrollGestures)) {
            googleMapOptions.q0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiScrollGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiTiltGestures)) {
            googleMapOptions.s0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiTiltGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiZoomGestures)) {
            googleMapOptions.w0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiZoomGestures, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiZoomControls)) {
            googleMapOptions.v0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiZoomControls, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_liteMode)) {
            googleMapOptions.j0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_liteMode, false));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_uiMapToolbar)) {
            googleMapOptions.l0(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_uiMapToolbar, true));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_ambientEnabled)) {
            googleMapOptions.h(typedArrayObtainAttributes.getBoolean(R$styleable.MapAttrs_ambientEnabled, false));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.o0(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraMinZoomPreference, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraMinZoomPreference)) {
            googleMapOptions.n0(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_backgroundColor)) {
            googleMapOptions.X(Integer.valueOf(typedArrayObtainAttributes.getColor(R$styleable.MapAttrs_backgroundColor, f29335t.intValue())));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_mapId) && (string = typedArrayObtainAttributes.getString(R$styleable.MapAttrs_mapId)) != null && !string.isEmpty()) {
            googleMapOptions.k0(string);
        }
        googleMapOptions.i0(y0(context, attributeSet));
        googleMapOptions.Y(x0(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static CameraPosition x0(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraTargetLat) ? typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraTargetLat, 0.0f) : 0.0f, typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraTargetLng) ? typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraTargetLng, 0.0f) : 0.0f);
        CameraPosition.a aVarH = CameraPosition.h();
        aVarH.c(latLng);
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraZoom)) {
            aVarH.e(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraZoom, 0.0f));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraBearing)) {
            aVarH.a(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraBearing, 0.0f));
        }
        if (typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraTilt)) {
            aVarH.d(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraTilt, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarH.b();
    }

    public static LatLngBounds y0(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        Float fValueOf = typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_latLngBoundsSouthWestLatitude) ? Float.valueOf(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_latLngBoundsSouthWestLatitude, 0.0f)) : null;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_latLngBoundsSouthWestLongitude) ? Float.valueOf(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_latLngBoundsSouthWestLongitude, 0.0f)) : null;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_latLngBoundsNorthEastLatitude) ? Float.valueOf(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_latLngBoundsNorthEastLatitude, 0.0f)) : null;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_latLngBoundsNorthEastLongitude) ? Float.valueOf(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_latLngBoundsNorthEastLongitude, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public GoogleMapOptions X(Integer num) {
        this.f29353r = num;
        return this;
    }

    public GoogleMapOptions Y(CameraPosition cameraPosition) {
        this.f29339d = cameraPosition;
        return this;
    }

    public GoogleMapOptions Z(boolean z10) {
        this.f29341f = Boolean.valueOf(z10);
        return this;
    }

    public Integer b0() {
        return this.f29353r;
    }

    public CameraPosition c0() {
        return this.f29339d;
    }

    public LatLngBounds d0() {
        return this.f29351p;
    }

    public String e0() {
        return this.f29354s;
    }

    public int f0() {
        return this.f29338c;
    }

    public Float g0() {
        return this.f29350o;
    }

    public GoogleMapOptions h(boolean z10) {
        this.f29348m = Boolean.valueOf(z10);
        return this;
    }

    public Float h0() {
        return this.f29349n;
    }

    public GoogleMapOptions i0(LatLngBounds latLngBounds) {
        this.f29351p = latLngBounds;
        return this;
    }

    public GoogleMapOptions j0(boolean z10) {
        this.f29346k = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions k0(String str) {
        this.f29354s = str;
        return this;
    }

    public GoogleMapOptions l0(boolean z10) {
        this.f29347l = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions m0(int i10) {
        this.f29338c = i10;
        return this;
    }

    public GoogleMapOptions n0(float f10) {
        this.f29350o = Float.valueOf(f10);
        return this;
    }

    public GoogleMapOptions o0(float f10) {
        this.f29349n = Float.valueOf(f10);
        return this;
    }

    public GoogleMapOptions p0(boolean z10) {
        this.f29345j = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions q0(boolean z10) {
        this.f29342g = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions r0(boolean z10) {
        this.f29352q = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions s0(boolean z10) {
        this.f29344i = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions t0(boolean z10) {
        this.f29337b = Boolean.valueOf(z10);
        return this;
    }

    public String toString() {
        return C2607l.c(this).a("MapType", Integer.valueOf(this.f29338c)).a("LiteMode", this.f29346k).a("Camera", this.f29339d).a("CompassEnabled", this.f29341f).a("ZoomControlsEnabled", this.f29340e).a("ScrollGesturesEnabled", this.f29342g).a("ZoomGesturesEnabled", this.f29343h).a("TiltGesturesEnabled", this.f29344i).a("RotateGesturesEnabled", this.f29345j).a("ScrollGesturesEnabledDuringRotateOrZoom", this.f29352q).a("MapToolbarEnabled", this.f29347l).a("AmbientEnabled", this.f29348m).a("MinZoomPreference", this.f29349n).a("MaxZoomPreference", this.f29350o).a("BackgroundColor", this.f29353r).a("LatLngBoundsForCameraTarget", this.f29351p).a("ZOrderOnTop", this.f29336a).a("UseViewLifecycleInFragment", this.f29337b).toString();
    }

    public GoogleMapOptions u0(boolean z10) {
        this.f29336a = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions v0(boolean z10) {
        this.f29340e = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions w0(boolean z10) {
        this.f29343h = Boolean.valueOf(z10);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.f(parcel, 2, Q4.a.a(this.f29336a));
        p305x4.b.f(parcel, 3, Q4.a.a(this.f29337b));
        p305x4.b.n(parcel, 4, f0());
        p305x4.b.s(parcel, 5, c0(), i10, false);
        p305x4.b.f(parcel, 6, Q4.a.a(this.f29340e));
        p305x4.b.f(parcel, 7, Q4.a.a(this.f29341f));
        p305x4.b.f(parcel, 8, Q4.a.a(this.f29342g));
        p305x4.b.f(parcel, 9, Q4.a.a(this.f29343h));
        p305x4.b.f(parcel, 10, Q4.a.a(this.f29344i));
        p305x4.b.f(parcel, 11, Q4.a.a(this.f29345j));
        p305x4.b.f(parcel, 12, Q4.a.a(this.f29346k));
        p305x4.b.f(parcel, 14, Q4.a.a(this.f29347l));
        p305x4.b.f(parcel, 15, Q4.a.a(this.f29348m));
        p305x4.b.l(parcel, 16, h0(), false);
        p305x4.b.l(parcel, 17, g0(), false);
        p305x4.b.s(parcel, 18, d0(), i10, false);
        p305x4.b.f(parcel, 19, Q4.a.a(this.f29352q));
        p305x4.b.p(parcel, 20, b0(), false);
        p305x4.b.u(parcel, 21, e0(), false);
        p305x4.b.b(parcel, iA);
    }

    GoogleMapOptions(byte b10, byte b11, int i10, CameraPosition cameraPosition, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18, byte b19, byte b20, Float f10, Float f11, LatLngBounds latLngBounds, byte b21, Integer num, String str) {
        this.f29338c = -1;
        this.f29349n = null;
        this.f29350o = null;
        this.f29351p = null;
        this.f29353r = null;
        this.f29354s = null;
        this.f29336a = Q4.a.b(b10);
        this.f29337b = Q4.a.b(b11);
        this.f29338c = i10;
        this.f29339d = cameraPosition;
        this.f29340e = Q4.a.b(b12);
        this.f29341f = Q4.a.b(b13);
        this.f29342g = Q4.a.b(b14);
        this.f29343h = Q4.a.b(b15);
        this.f29344i = Q4.a.b(b16);
        this.f29345j = Q4.a.b(b17);
        this.f29346k = Q4.a.b(b18);
        this.f29347l = Q4.a.b(b19);
        this.f29348m = Q4.a.b(b20);
        this.f29349n = f10;
        this.f29350o = f11;
        this.f29351p = latLngBounds;
        this.f29352q = Q4.a.b(b21);
        this.f29353r = num;
        this.f29354s = str;
    }
}
