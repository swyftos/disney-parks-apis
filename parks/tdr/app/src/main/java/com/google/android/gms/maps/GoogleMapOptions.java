package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class GoogleMapOptions extends p074y4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new k();
    private static final Integer t = Integer.valueOf(Color.argb(255, 236, 233, 225));
    private Boolean a;
    private Boolean b;
    private int c;
    private CameraPosition d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Boolean j;
    private Boolean k;
    private Boolean l;
    private Boolean m;
    private Float n;
    private Float o;
    private LatLngBounds p;
    private Boolean q;
    private Integer r;
    private String s;

    public GoogleMapOptions() {
        this.c = -1;
        this.n = null;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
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
            googleMapOptions.X(Integer.valueOf(typedArrayObtainAttributes.getColor(R$styleable.MapAttrs_backgroundColor, t.intValue())));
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
        this.r = num;
        return this;
    }

    public GoogleMapOptions Y(CameraPosition cameraPosition) {
        this.d = cameraPosition;
        return this;
    }

    public GoogleMapOptions Z(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    public Integer b0() {
        return this.r;
    }

    public CameraPosition c0() {
        return this.d;
    }

    public LatLngBounds d0() {
        return this.p;
    }

    public String e0() {
        return this.s;
    }

    public int f0() {
        return this.c;
    }

    public Float g0() {
        return this.o;
    }

    public GoogleMapOptions h(boolean z) {
        this.m = Boolean.valueOf(z);
        return this;
    }

    public Float h0() {
        return this.n;
    }

    public GoogleMapOptions i0(LatLngBounds latLngBounds) {
        this.p = latLngBounds;
        return this;
    }

    public GoogleMapOptions j0(boolean z) {
        this.k = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions k0(String str) {
        this.s = str;
        return this;
    }

    public GoogleMapOptions l0(boolean z) {
        this.l = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions m0(int i) {
        this.c = i;
        return this;
    }

    public GoogleMapOptions n0(float f) {
        this.o = Float.valueOf(f);
        return this;
    }

    public GoogleMapOptions o0(float f) {
        this.n = Float.valueOf(f);
        return this;
    }

    public GoogleMapOptions p0(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions q0(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions r0(boolean z) {
        this.q = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions s0(boolean z) {
        this.i = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions t0(boolean z) {
        this.b = Boolean.valueOf(z);
        return this;
    }

    public String toString() {
        return C0818l.c(this).a("MapType", Integer.valueOf(this.c)).a("LiteMode", this.k).a("Camera", this.d).a("CompassEnabled", this.f).a("ZoomControlsEnabled", this.e).a("ScrollGesturesEnabled", this.g).a("ZoomGesturesEnabled", this.h).a("TiltGesturesEnabled", this.i).a("RotateGesturesEnabled", this.j).a("ScrollGesturesEnabledDuringRotateOrZoom", this.q).a("MapToolbarEnabled", this.l).a("AmbientEnabled", this.m).a("MinZoomPreference", this.n).a("MaxZoomPreference", this.o).a("BackgroundColor", this.r).a("LatLngBoundsForCameraTarget", this.p).a("ZOrderOnTop", this.a).a("UseViewLifecycleInFragment", this.b).toString();
    }

    public GoogleMapOptions u0(boolean z) {
        this.a = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions v0(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions w0(boolean z) {
        this.h = Boolean.valueOf(z);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.f(parcel, 2, R4.a.a(this.a));
        p074y4.b.f(parcel, 3, R4.a.a(this.b));
        p074y4.b.n(parcel, 4, f0());
        p074y4.b.s(parcel, 5, c0(), i, false);
        p074y4.b.f(parcel, 6, R4.a.a(this.e));
        p074y4.b.f(parcel, 7, R4.a.a(this.f));
        p074y4.b.f(parcel, 8, R4.a.a(this.g));
        p074y4.b.f(parcel, 9, R4.a.a(this.h));
        p074y4.b.f(parcel, 10, R4.a.a(this.i));
        p074y4.b.f(parcel, 11, R4.a.a(this.j));
        p074y4.b.f(parcel, 12, R4.a.a(this.k));
        p074y4.b.f(parcel, 14, R4.a.a(this.l));
        p074y4.b.f(parcel, 15, R4.a.a(this.m));
        p074y4.b.l(parcel, 16, h0(), false);
        p074y4.b.l(parcel, 17, g0(), false);
        p074y4.b.s(parcel, 18, d0(), i, false);
        p074y4.b.f(parcel, 19, R4.a.a(this.q));
        p074y4.b.p(parcel, 20, b0(), false);
        p074y4.b.u(parcel, 21, e0(), false);
        p074y4.b.b(parcel, iA);
    }

    GoogleMapOptions(byte b, byte b2, int i, CameraPosition cameraPosition, byte b3, byte b4, byte b9, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, Float f, Float f2, LatLngBounds latLngBounds, byte b16, Integer num, String str) {
        this.c = -1;
        this.n = null;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.a = R4.a.b(b);
        this.b = R4.a.b(b2);
        this.c = i;
        this.d = cameraPosition;
        this.e = R4.a.b(b3);
        this.f = R4.a.b(b4);
        this.g = R4.a.b(b9);
        this.h = R4.a.b(b10);
        this.i = R4.a.b(b11);
        this.j = R4.a.b(b12);
        this.k = R4.a.b(b13);
        this.l = R4.a.b(b14);
        this.m = R4.a.b(b15);
        this.n = f;
        this.o = f2;
        this.p = latLngBounds;
        this.q = R4.a.b(b16);
        this.r = num;
        this.s = str;
    }
}
