package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class StreetViewPanoramaCamera extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f29400d;

    public StreetViewPanoramaCamera(float f10, float f11, float f12) {
        boolean z10 = false;
        if (f11 >= -90.0f && f11 <= 90.0f) {
            z10 = true;
        }
        C2608m.b(z10, "Tilt needs to be between -90 and 90 inclusive: " + f11);
        this.f29397a = ((double) f10) <= 0.0d ? 0.0f : f10;
        this.f29398b = 0.0f + f11;
        this.f29399c = (((double) f12) <= 0.0d ? (f12 % 360.0f) + 360.0f : f12) % 360.0f;
        m.a aVar = new m.a();
        aVar.c(f11);
        aVar.a(f12);
        this.f29400d = aVar.b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.f29397a) == Float.floatToIntBits(streetViewPanoramaCamera.f29397a) && Float.floatToIntBits(this.f29398b) == Float.floatToIntBits(streetViewPanoramaCamera.f29398b) && Float.floatToIntBits(this.f29399c) == Float.floatToIntBits(streetViewPanoramaCamera.f29399c);
    }

    public int hashCode() {
        return C2607l.b(Float.valueOf(this.f29397a), Float.valueOf(this.f29398b), Float.valueOf(this.f29399c));
    }

    public String toString() {
        return C2607l.c(this).a("zoom", Float.valueOf(this.f29397a)).a("tilt", Float.valueOf(this.f29398b)).a("bearing", Float.valueOf(this.f29399c)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.j(parcel, 2, this.f29397a);
        p305x4.b.j(parcel, 3, this.f29398b);
        p305x4.b.j(parcel, 4, this.f29399c);
        p305x4.b.b(parcel, iA);
    }
}
