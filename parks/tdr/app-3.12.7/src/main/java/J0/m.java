package J0;

import M0.C1466a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: DrmInitData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f3392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3395d;

    /* JADX INFO: compiled from: DrmInitData.java */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    /* JADX INFO: compiled from: DrmInitData.java */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f3397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3400e;

        /* JADX INFO: compiled from: DrmInitData.java */
        class a implements Parcelable.Creator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public b a(byte[] bArr) {
            return new b(this.f3397b, this.f3398c, this.f3399d, bArr);
        }

        public boolean b(UUID uuid) {
            return C0888g.f3352a.equals(this.f3397b) || uuid.equals(this.f3397b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return M0.G.c(this.f3398c, bVar.f3398c) && M0.G.c(this.f3399d, bVar.f3399d) && M0.G.c(this.f3397b, bVar.f3397b) && Arrays.equals(this.f3400e, bVar.f3400e);
        }

        public int hashCode() {
            if (this.f3396a == 0) {
                int iHashCode = this.f3397b.hashCode() * 31;
                String str = this.f3398c;
                this.f3396a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f3399d.hashCode()) * 31) + Arrays.hashCode(this.f3400e);
            }
            return this.f3396a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f3397b.getMostSignificantBits());
            parcel.writeLong(this.f3397b.getLeastSignificantBits());
            parcel.writeString(this.f3398c);
            parcel.writeString(this.f3399d);
            parcel.writeByteArray(this.f3400e);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f3397b = (UUID) C1466a.e(uuid);
            this.f3398c = str;
            this.f3399d = y.p((String) C1466a.e(str2));
            this.f3400e = bArr;
        }

        b(Parcel parcel) {
            this.f3397b = new UUID(parcel.readLong(), parcel.readLong());
            this.f3398c = parcel.readString();
            this.f3399d = (String) M0.G.h(parcel.readString());
            this.f3400e = parcel.createByteArray();
        }
    }

    public m(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = C0888g.f3352a;
        if (uuid.equals(bVar.f3397b)) {
            return uuid.equals(bVar2.f3397b) ? 0 : 1;
        }
        return bVar.f3397b.compareTo(bVar2.f3397b);
    }

    public m b(String str) {
        return M0.G.c(this.f3394c, str) ? this : new m(str, false, this.f3392a);
    }

    public b c(int i10) {
        return this.f3392a[i10];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (M0.G.c(this.f3394c, mVar.f3394c) && Arrays.equals(this.f3392a, mVar.f3392a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f3393b == 0) {
            String str = this.f3394c;
            this.f3393b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f3392a);
        }
        return this.f3393b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3394c);
        parcel.writeTypedArray(this.f3392a, 0);
    }

    public m(b... bVarArr) {
        this(null, bVarArr);
    }

    public m(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private m(String str, boolean z10, b... bVarArr) {
        this.f3394c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f3392a = bVarArr;
        this.f3395d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    m(Parcel parcel) {
        this.f3394c = parcel.readString();
        b[] bVarArr = (b[]) M0.G.h((b[]) parcel.createTypedArray(b.CREATOR));
        this.f3392a = bVarArr;
        this.f3395d = bVarArr.length;
    }
}
