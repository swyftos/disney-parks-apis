package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class CameraPosition extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f29381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29384d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f29385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f29386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f29387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f29388d;

        public a() {
        }

        public a a(float f10) {
            this.f29388d = f10;
            return this;
        }

        public CameraPosition b() {
            return new CameraPosition(this.f29385a, this.f29386b, this.f29387c, this.f29388d);
        }

        public a c(LatLng latLng) {
            this.f29385a = (LatLng) C2608m.m(latLng, "location must not be null.");
            return this;
        }

        public a d(float f10) {
            this.f29387c = f10;
            return this;
        }

        public a e(float f10) {
            this.f29386b = f10;
            return this;
        }

        public a(CameraPosition cameraPosition) {
            CameraPosition cameraPosition2 = (CameraPosition) C2608m.m(cameraPosition, "previous must not be null.");
            this.f29385a = cameraPosition2.f29381a;
            this.f29386b = cameraPosition2.f29382b;
            this.f29387c = cameraPosition2.f29383c;
            this.f29388d = cameraPosition2.f29384d;
        }
    }

    public CameraPosition(LatLng latLng, float f10, float f11, float f12) {
        C2608m.m(latLng, "camera target must not be null.");
        boolean z10 = false;
        if (f11 >= 0.0f && f11 <= 90.0f) {
            z10 = true;
        }
        C2608m.c(z10, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f11));
        this.f29381a = latLng;
        this.f29382b = f10;
        this.f29383c = f11 + 0.0f;
        this.f29384d = (((double) f12) <= 0.0d ? (f12 % 360.0f) + 360.0f : f12) % 360.0f;
    }

    public static a h() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f29381a.equals(cameraPosition.f29381a) && Float.floatToIntBits(this.f29382b) == Float.floatToIntBits(cameraPosition.f29382b) && Float.floatToIntBits(this.f29383c) == Float.floatToIntBits(cameraPosition.f29383c) && Float.floatToIntBits(this.f29384d) == Float.floatToIntBits(cameraPosition.f29384d);
    }

    public int hashCode() {
        return C2607l.b(this.f29381a, Float.valueOf(this.f29382b), Float.valueOf(this.f29383c), Float.valueOf(this.f29384d));
    }

    public String toString() {
        return C2607l.c(this).a("target", this.f29381a).a("zoom", Float.valueOf(this.f29382b)).a("tilt", Float.valueOf(this.f29383c)).a("bearing", Float.valueOf(this.f29384d)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.s(parcel, 2, this.f29381a, i10, false);
        p305x4.b.j(parcel, 3, this.f29382b);
        p305x4.b.j(parcel, 4, this.f29383c);
        p305x4.b.j(parcel, 5, this.f29384d);
        p305x4.b.b(parcel, iA);
    }
}
