package K0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x implements Parcelable {
    public static final Parcelable.Creator<x> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f2213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2214b;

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
        public x[] newArray(int i5) {
            return new x[i5];
        }
    }

    public x(b... bVarArr) {
        this(-9223372036854775807L, bVarArr);
    }

    public x a(b... bVarArr) {
        return bVarArr.length == 0 ? this : new x(this.f2214b, (b[]) N0.G.O0(this.f2213a, bVarArr));
    }

    public x b(x xVar) {
        return xVar == null ? this : a(xVar.f2213a);
    }

    public x c(long j5) {
        return this.f2214b == j5 ? this : new x(j5, this.f2213a);
    }

    public b d(int i5) {
        return this.f2213a[i5];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f2213a.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (Arrays.equals(this.f2213a, xVar.f2213a) && this.f2214b == xVar.f2214b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f2213a) * 31) + y5.h.b(this.f2214b);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f2213a));
        if (this.f2214b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f2214b;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f2213a.length);
        for (b bVar : this.f2213a) {
            parcel.writeParcelable(bVar, 0);
        }
        parcel.writeLong(this.f2214b);
    }

    public x(long j5, b... bVarArr) {
        this.f2214b = j5;
        this.f2213a = bVarArr;
    }

    public x(List<? extends b> list) {
        this((b[]) list.toArray(new b[0]));
    }

    public x(long j5, List<? extends b> list) {
        this(j5, (b[]) list.toArray(new b[0]));
    }

    x(Parcel parcel) {
        this.f2213a = new b[parcel.readInt()];
        int i5 = 0;
        while (true) {
            b[] bVarArr = this.f2213a;
            if (i5 < bVarArr.length) {
                bVarArr[i5] = (b) parcel.readParcelable(b.class.getClassLoader());
                i5++;
            } else {
                this.f2214b = parcel.readLong();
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

        default void s(w.b bVar) {
        }
    }
}
