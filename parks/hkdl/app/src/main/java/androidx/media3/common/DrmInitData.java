package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import x5.f;
import x5.v;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f8672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8675d;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f8677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f8679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f8680e;

        class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i6) {
                return new SchemeData[i6];
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(SchemeData schemeData) {
            return c() && !schemeData.c() && d(schemeData.f8677b);
        }

        public SchemeData b(byte[] bArr) {
            return new SchemeData(this.f8677b, this.f8678c, this.f8679d, bArr);
        }

        public boolean c() {
            return this.f8680e != null;
        }

        public boolean d(UUID uuid) {
            return f.f23020a.equals(this.f8677b) || uuid.equals(this.f8677b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Objects.equals(this.f8678c, schemeData.f8678c) && Objects.equals(this.f8679d, schemeData.f8679d) && Objects.equals(this.f8677b, schemeData.f8677b) && Arrays.equals(this.f8680e, schemeData.f8680e);
        }

        public int hashCode() {
            if (this.f8676a == 0) {
                int iHashCode = this.f8677b.hashCode() * 31;
                String str = this.f8678c;
                this.f8676a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f8679d.hashCode()) * 31) + Arrays.hashCode(this.f8680e);
            }
            return this.f8676a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeLong(this.f8677b.getMostSignificantBits());
            parcel.writeLong(this.f8677b.getLeastSignificantBits());
            parcel.writeString(this.f8678c);
            parcel.writeString(this.f8679d);
            parcel.writeByteArray(this.f8680e);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f8677b = (UUID) p.s(uuid);
            this.f8678c = str;
            this.f8679d = v.u((String) p.s(str2));
            this.f8680e = bArr;
        }

        SchemeData(Parcel parcel) {
            this.f8677b = new UUID(parcel.readLong(), parcel.readLong());
            this.f8678c = parcel.readString();
            this.f8679d = (String) t0.i(parcel.readString());
            this.f8680e = parcel.createByteArray();
        }
    }

    class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i6) {
            return new DrmInitData[i6];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private static boolean b(ArrayList<SchemeData> arrayList, int i6, UUID uuid) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (arrayList.get(i7).f8677b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static DrmInitData d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f8674c;
            for (SchemeData schemeData : drmInitData.f8672a) {
                if (schemeData.c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f8674c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f8672a) {
                if (schemeData2.c() && !b(arrayList, size, schemeData2.f8677b)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = f.f23020a;
        if (uuid.equals(schemeData.f8677b)) {
            return uuid.equals(schemeData2.f8677b) ? 0 : 1;
        }
        return schemeData.f8677b.compareTo(schemeData2.f8677b);
    }

    public DrmInitData c(String str) {
        return Objects.equals(this.f8674c, str) ? this : new DrmInitData(str, false, this.f8672a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData e(int i6) {
        return this.f8672a[i6];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (Objects.equals(this.f8674c, drmInitData.f8674c) && Arrays.equals(this.f8672a, drmInitData.f8672a)) {
                return true;
            }
        }
        return false;
    }

    public DrmInitData g(DrmInitData drmInitData) {
        String str;
        String str2 = this.f8674c;
        p.y(str2 == null || (str = drmInitData.f8674c) == null || TextUtils.equals(str2, str));
        String str3 = this.f8674c;
        if (str3 == null) {
            str3 = drmInitData.f8674c;
        }
        return new DrmInitData(str3, (SchemeData[]) t0.Z0(this.f8672a, drmInitData.f8672a));
    }

    public int hashCode() {
        if (this.f8673b == 0) {
            String str = this.f8674c;
            this.f8673b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f8672a);
        }
        return this.f8673b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8674c);
        parcel.writeTypedArray(this.f8672a, 0);
    }

    public DrmInitData(String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(String str, boolean z6, SchemeData... schemeDataArr) {
        this.f8674c = str;
        schemeDataArr = z6 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f8672a = schemeDataArr;
        this.f8675d = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    DrmInitData(Parcel parcel) {
        this.f8674c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) t0.i((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f8672a = schemeDataArr;
        this.f8675d = schemeDataArr.length;
    }
}
