package Q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.internal.identity.P;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: Q4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0750a extends p074y4.a {
    public static final Parcelable.Creator<C0750a> CREATOR = new A();
    private final float[] a;
    private final float b;
    private final float c;
    private final long d;
    private final byte e;
    private final float f;
    private final float g;

    C0750a(float[] fArr, float f, float f2, long j, byte b, float f3, float f4) {
        d0(fArr);
        P.a(f >= 0.0f && f < 360.0f);
        P.a(f2 >= 0.0f && f2 <= 180.0f);
        P.a(f4 >= 0.0f && f4 <= 180.0f);
        P.a(j >= 0);
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.f = f3;
        this.g = f4;
        this.d = j;
        this.e = (byte) (((byte) (((byte) (b | 16)) | 4)) | 8);
    }

    private static void d0(float[] fArr) {
        P.b(fArr != null && fArr.length == 4, "Input attitude array should be of length 4.");
        P.b((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true, "Input attitude cannot contain NaNs.");
    }

    @Pure
    public float X() {
        return this.g;
    }

    @Pure
    public long Y() {
        return this.d;
    }

    @Pure
    public float Z() {
        return this.b;
    }

    @Pure
    public float a0() {
        return this.c;
    }

    @Pure
    public boolean b0() {
        return (this.e & 64) != 0;
    }

    @Pure
    public final boolean c0() {
        return (this.e & 32) != 0;
    }

    @Pure
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0750a)) {
            return false;
        }
        C0750a c0750a = (C0750a) obj;
        return Float.compare(this.b, c0750a.b) == 0 && Float.compare(this.c, c0750a.c) == 0 && (c0() == c0750a.c0() && (!c0() || Float.compare(this.f, c0750a.f) == 0)) && (b0() == c0750a.b0() && (!b0() || Float.compare(X(), c0750a.X()) == 0)) && this.d == c0750a.d && Arrays.equals(this.a, c0750a.a);
    }

    @Pure
    public float[] h() {
        return (float[]) this.a.clone();
    }

    @Pure
    public int hashCode() {
        return C0818l.b(Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.g), Long.valueOf(this.d), this.a, Byte.valueOf(this.e));
    }

    @Pure
    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceOrientation[");
        sb.append("attitude=");
        sb.append(Arrays.toString(this.a));
        sb.append(", headingDegrees=");
        sb.append(this.b);
        sb.append(", headingErrorDegrees=");
        sb.append(this.c);
        if (b0()) {
            sb.append(", conservativeHeadingErrorDegrees=");
            sb.append(this.g);
        }
        sb.append(", elapsedRealtimeNs=");
        sb.append(this.d);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.k(parcel, 1, h(), false);
        p074y4.b.j(parcel, 4, Z());
        p074y4.b.j(parcel, 5, a0());
        p074y4.b.q(parcel, 6, Y());
        p074y4.b.f(parcel, 7, this.e);
        p074y4.b.j(parcel, 8, this.f);
        p074y4.b.j(parcel, 9, X());
        p074y4.b.b(parcel, iA);
    }
}
