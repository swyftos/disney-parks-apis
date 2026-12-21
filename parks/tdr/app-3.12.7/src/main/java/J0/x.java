package J0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x implements Parcelable {
    public static final Parcelable.Creator<x> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f3768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3769b;

    /* JADX INFO: compiled from: Metadata.java */
    class a implements Parcelable.Creator<x> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public x createFromParcel(Parcel parcel) {
            return new x(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public x[] newArray(int i10) {
            return new x[i10];
        }
    }

    public x(b... bVarArr) {
        this(-9223372036854775807L, bVarArr);
    }

    public x a(b... bVarArr) {
        return bVarArr.length == 0 ? this : new x(this.f3769b, (b[]) M0.G.O0(this.f3768a, bVarArr));
    }

    public x b(x xVar) {
        return xVar == null ? this : a(xVar.f3768a);
    }

    public x c(long j10) {
        return this.f3769b == j10 ? this : new x(j10, this.f3768a);
    }

    public b d(int i10) {
        return this.f3768a[i10];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f3768a.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (Arrays.equals(this.f3768a, xVar.f3768a) && this.f3769b == xVar.f3769b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f3768a) * 31) + p306x5.h.b(this.f3769b);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("entries=");
        sb2.append(Arrays.toString(this.f3768a));
        if (this.f3769b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f3769b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f3768a.length);
        for (b bVar : this.f3768a) {
            parcel.writeParcelable(bVar, 0);
        }
        parcel.writeLong(this.f3769b);
    }

    public x(long j10, b... bVarArr) {
        this.f3769b = j10;
        this.f3768a = bVarArr;
    }

    public x(List<? extends b> list) {
        this((b[]) list.toArray(new b[0]));
    }

    public x(long j10, List<? extends b> list) {
        this(j10, (b[]) list.toArray(new b[0]));
    }

    x(Parcel parcel) {
        this.f3768a = new b[parcel.readInt()];
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f3768a;
            if (i10 < bVarArr.length) {
                bVarArr[i10] = (b) parcel.readParcelable(b.class.getClassLoader());
                i10++;
            } else {
                this.f3769b = parcel.readLong();
                return;
            }
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    public interface b extends Parcelable {
        default byte[] V() {
            return null;
        }

        default r n() {
            return null;
        }

        default void H(w.b bVar) {
        }
    }
}
