package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class m extends p305x4.a {
    public static final Parcelable.Creator<m> CREATOR = new E();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29433b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f29434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f29435b;

        public a a(float f10) {
            this.f29434a = f10;
            return this;
        }

        public m b() {
            return new m(this.f29435b, this.f29434a);
        }

        public a c(float f10) {
            this.f29435b = f10;
            return this;
        }
    }

    public m(float f10, float f11) {
        boolean z10 = false;
        if (f10 >= -90.0f && f10 <= 90.0f) {
            z10 = true;
        }
        C2608m.b(z10, "Tilt needs to be between -90 and 90 inclusive: " + f10);
        this.f29432a = f10 + 0.0f;
        this.f29433b = (((double) f11) <= 0.0d ? (f11 % 360.0f) + 360.0f : f11) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.floatToIntBits(this.f29432a) == Float.floatToIntBits(mVar.f29432a) && Float.floatToIntBits(this.f29433b) == Float.floatToIntBits(mVar.f29433b);
    }

    public int hashCode() {
        return C2607l.b(Float.valueOf(this.f29432a), Float.valueOf(this.f29433b));
    }

    public String toString() {
        return C2607l.c(this).a("tilt", Float.valueOf(this.f29432a)).a("bearing", Float.valueOf(this.f29433b)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.j(parcel, 2, this.f29432a);
        p305x4.b.j(parcel, 3, this.f29433b);
        p305x4.b.b(parcel, iA);
    }
}
