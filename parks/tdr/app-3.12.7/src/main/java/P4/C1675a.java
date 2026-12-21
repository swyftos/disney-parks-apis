package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.internal.identity.P;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: P4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C1675a extends p305x4.a {
    public static final Parcelable.Creator<C1675a> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f9734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f9736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte f9738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f9740g;

    C1675a(float[] fArr, float f10, float f11, long j10, byte b10, float f12, float f13) {
        d0(fArr);
        P.a(f10 >= 0.0f && f10 < 360.0f);
        P.a(f11 >= 0.0f && f11 <= 180.0f);
        P.a(f13 >= 0.0f && f13 <= 180.0f);
        P.a(j10 >= 0);
        this.f9734a = fArr;
        this.f9735b = f10;
        this.f9736c = f11;
        this.f9739f = f12;
        this.f9740g = f13;
        this.f9737d = j10;
        this.f9738e = (byte) (((byte) (((byte) (b10 | 16)) | 4)) | 8);
    }

    private static void d0(float[] fArr) {
        P.b(fArr != null && fArr.length == 4, "Input attitude array should be of length 4.");
        P.b((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true, "Input attitude cannot contain NaNs.");
    }

    @Pure
    public float X() {
        return this.f9740g;
    }

    @Pure
    public long Y() {
        return this.f9737d;
    }

    @Pure
    public float Z() {
        return this.f9735b;
    }

    @Pure
    public float a0() {
        return this.f9736c;
    }

    @Pure
    public boolean b0() {
        return (this.f9738e & 64) != 0;
    }

    @Pure
    public final boolean c0() {
        return (this.f9738e & 32) != 0;
    }

    @Pure
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675a)) {
            return false;
        }
        C1675a c1675a = (C1675a) obj;
        return Float.compare(this.f9735b, c1675a.f9735b) == 0 && Float.compare(this.f9736c, c1675a.f9736c) == 0 && (c0() == c1675a.c0() && (!c0() || Float.compare(this.f9739f, c1675a.f9739f) == 0)) && (b0() == c1675a.b0() && (!b0() || Float.compare(X(), c1675a.X()) == 0)) && this.f9737d == c1675a.f9737d && Arrays.equals(this.f9734a, c1675a.f9734a);
    }

    @Pure
    public float[] h() {
        return (float[]) this.f9734a.clone();
    }

    @Pure
    public int hashCode() {
        return C2607l.b(Float.valueOf(this.f9735b), Float.valueOf(this.f9736c), Float.valueOf(this.f9740g), Long.valueOf(this.f9737d), this.f9734a, Byte.valueOf(this.f9738e));
    }

    @Pure
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientation[");
        sb2.append("attitude=");
        sb2.append(Arrays.toString(this.f9734a));
        sb2.append(", headingDegrees=");
        sb2.append(this.f9735b);
        sb2.append(", headingErrorDegrees=");
        sb2.append(this.f9736c);
        if (b0()) {
            sb2.append(", conservativeHeadingErrorDegrees=");
            sb2.append(this.f9740g);
        }
        sb2.append(", elapsedRealtimeNs=");
        sb2.append(this.f9737d);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p305x4.b.a(parcel);
        p305x4.b.k(parcel, 1, h(), false);
        p305x4.b.j(parcel, 4, Z());
        p305x4.b.j(parcel, 5, a0());
        p305x4.b.q(parcel, 6, Y());
        p305x4.b.f(parcel, 7, this.f9738e);
        p305x4.b.j(parcel, 8, this.f9739f);
        p305x4.b.j(parcel, 9, X());
        p305x4.b.b(parcel, iA);
    }
}
