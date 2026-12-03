package K0;

import N0.C0574a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: DrmInitData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f1837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1840d;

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
        public m[] newArray(int i5) {
            return new m[i5];
        }
    }

    /* JADX INFO: compiled from: DrmInitData.java */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f1842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f1844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f1845e;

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
            public b[] newArray(int i5) {
                return new b[i5];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public b a(byte[] bArr) {
            return new b(this.f1842b, this.f1843c, this.f1844d, bArr);
        }

        public boolean b(UUID uuid) {
            return C0400g.f1797a.equals(this.f1842b) || uuid.equals(this.f1842b);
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
            return N0.G.c(this.f1843c, bVar.f1843c) && N0.G.c(this.f1844d, bVar.f1844d) && N0.G.c(this.f1842b, bVar.f1842b) && Arrays.equals(this.f1845e, bVar.f1845e);
        }

        public int hashCode() {
            if (this.f1841a == 0) {
                int iHashCode = this.f1842b.hashCode() * 31;
                String str = this.f1843c;
                this.f1841a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f1844d.hashCode()) * 31) + Arrays.hashCode(this.f1845e);
            }
            return this.f1841a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeLong(this.f1842b.getMostSignificantBits());
            parcel.writeLong(this.f1842b.getLeastSignificantBits());
            parcel.writeString(this.f1843c);
            parcel.writeString(this.f1844d);
            parcel.writeByteArray(this.f1845e);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f1842b = (UUID) C0574a.e(uuid);
            this.f1843c = str;
            this.f1844d = y.p((String) C0574a.e(str2));
            this.f1845e = bArr;
        }

        b(Parcel parcel) {
            this.f1842b = new UUID(parcel.readLong(), parcel.readLong());
            this.f1843c = parcel.readString();
            this.f1844d = (String) N0.G.h(parcel.readString());
            this.f1845e = parcel.createByteArray();
        }
    }

    public m(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = C0400g.f1797a;
        if (uuid.equals(bVar.f1842b)) {
            return uuid.equals(bVar2.f1842b) ? 0 : 1;
        }
        return bVar.f1842b.compareTo(bVar2.f1842b);
    }

    public m b(String str) {
        return N0.G.c(this.f1839c, str) ? this : new m(str, false, this.f1837a);
    }

    public b c(int i5) {
        return this.f1837a[i5];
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
            if (N0.G.c(this.f1839c, mVar.f1839c) && Arrays.equals(this.f1837a, mVar.f1837a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f1838b == 0) {
            String str = this.f1839c;
            this.f1838b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f1837a);
        }
        return this.f1838b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f1839c);
        parcel.writeTypedArray(this.f1837a, 0);
    }

    public m(b... bVarArr) {
        this(null, bVarArr);
    }

    public m(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private m(String str, boolean z4, b... bVarArr) {
        this.f1839c = str;
        bVarArr = z4 ? (b[]) bVarArr.clone() : bVarArr;
        this.f1837a = bVarArr;
        this.f1840d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    m(Parcel parcel) {
        this.f1839c = parcel.readString();
        b[] bVarArr = (b[]) N0.G.h((b[]) parcel.createTypedArray(b.CREATOR));
        this.f1837a = bVarArr;
        this.f1840d = bVarArr.length;
    }
}
