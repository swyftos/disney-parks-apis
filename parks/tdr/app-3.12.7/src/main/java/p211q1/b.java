package p211q1;

import J0.w;
import J0.x;
import M0.C1466a;
import M0.G;
import M0.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyHeaders.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50282f;

    /* JADX INFO: compiled from: IcyHeaders.java */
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

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        C1466a.a(i11 == -1 || i11 > 0);
        this.f50277a = i10;
        this.f50278b = str;
        this.f50279c = str2;
        this.f50280d = str3;
        this.f50281e = z10;
        this.f50282f = i11;
    }

    public static b a(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str3 = list.get(0);
            try {
                i11 = Integer.parseInt(str3) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        m.h("IcyHeaders", "Invalid bitrate: " + str3);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        m.h("IcyHeaders", "Invalid bitrate header: " + str3);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = list2.get(0);
            z10 = true;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str = list3.get(0);
            z10 = true;
        } else {
            str = str4;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str2 = list4.get(0);
            z10 = true;
        } else {
            str2 = str4;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        m.h("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        m.h("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        return z10 ? new b(i10, str4, str, str2, zEquals, i12) : null;
    }

    @Override // J0.x.b
    public void H(w.b bVar) {
        String str = this.f50279c;
        if (str != null) {
            bVar.l0(str);
        }
        String str2 = this.f50278b;
        if (str2 != null) {
            bVar.b0(str2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f50277a == bVar.f50277a && G.c(this.f50278b, bVar.f50278b) && G.c(this.f50279c, bVar.f50279c) && G.c(this.f50280d, bVar.f50280d) && this.f50281e == bVar.f50281e && this.f50282f == bVar.f50282f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f50277a) * 31;
        String str = this.f50278b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50279c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f50280d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f50281e ? 1 : 0)) * 31) + this.f50282f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f50279c + "\", genre=\"" + this.f50278b + "\", bitrate=" + this.f50277a + ", metadataInterval=" + this.f50282f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f50277a);
        parcel.writeString(this.f50278b);
        parcel.writeString(this.f50279c);
        parcel.writeString(this.f50280d);
        G.i1(parcel, this.f50281e);
        parcel.writeInt(this.f50282f);
    }

    b(Parcel parcel) {
        this.f50277a = parcel.readInt();
        this.f50278b = parcel.readString();
        this.f50279c = parcel.readString();
        this.f50280d = parcel.readString();
        this.f50281e = G.S0(parcel);
        this.f50282f = parcel.readInt();
    }
}
