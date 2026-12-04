package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class m extends p074y4.a {
    public static final Parcelable.Creator<m> CREATOR = new E();
    public final float a;
    public final float b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public static final class a {
        public float a;
        public float b;

        public a a(float f) {
            this.a = f;
            return this;
        }

        public m b() {
            return new m(this.b, this.a);
        }

        public a c(float f) {
            this.b = f;
            return this;
        }
    }

    public m(float f, float f2) {
        boolean z = false;
        if (f >= -90.0f && f <= 90.0f) {
            z = true;
        }
        C0819m.b(z, "Tilt needs to be between -90 and 90 inclusive: " + f);
        this.a = f + 0.0f;
        this.b = (((double) f2) <= 0.0d ? (f2 % 360.0f) + 360.0f : f2) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(mVar.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(mVar.b);
    }

    public int hashCode() {
        return C0818l.b(Float.valueOf(this.a), Float.valueOf(this.b));
    }

    public String toString() {
        return C0818l.c(this).a("tilt", Float.valueOf(this.a)).a("bearing", Float.valueOf(this.b)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.j(parcel, 2, this.a);
        p074y4.b.j(parcel, 3, this.b);
        p074y4.b.b(parcel, iA);
    }
}
