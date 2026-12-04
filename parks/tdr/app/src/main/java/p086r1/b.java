package p086r1;

import K0.w;
import K0.x;
import N0.C0574a;
import N0.G;
import N0.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyHeaders.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19685f;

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
        public b[] newArray(int i5) {
            return new b[i5];
        }
    }

    public b(int i5, String str, String str2, String str3, boolean z4, int i6) {
        C0574a.a(i6 == -1 || i6 > 0);
        this.f19680a = i5;
        this.f19681b = str;
        this.f19682c = str2;
        this.f19683d = str3;
        this.f19684e = z4;
        this.f19685f = i6;
    }

    public static b a(Map<String, List<String>> map) {
        boolean z4;
        int i5;
        String str;
        String str2;
        boolean zEquals;
        int i6;
        List<String> list = map.get("icy-br");
        boolean z5 = true;
        int i7 = -1;
        if (list != null) {
            String str3 = list.get(0);
            try {
                i6 = Integer.parseInt(str3) * 1000;
                if (i6 > 0) {
                    z4 = true;
                } else {
                    try {
                        m.h("IcyHeaders", "Invalid bitrate: " + str3);
                        z4 = false;
                        i6 = -1;
                    } catch (NumberFormatException unused) {
                        m.h("IcyHeaders", "Invalid bitrate header: " + str3);
                        z4 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i6 = -1;
            }
            i5 = i6;
        } else {
            z4 = false;
            i5 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = list2.get(0);
            z4 = true;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str = list3.get(0);
            z4 = true;
        } else {
            str = str4;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str2 = list4.get(0);
            z4 = true;
        } else {
            str2 = str4;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z4 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i8 = Integer.parseInt(str5);
                if (i8 > 0) {
                    i7 = i8;
                } else {
                    try {
                        m.h("IcyHeaders", "Invalid metadata interval: " + str5);
                        z5 = z4;
                    } catch (NumberFormatException unused3) {
                        i7 = i8;
                        m.h("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z4 = z5;
            } catch (NumberFormatException unused4) {
            }
        }
        return z4 ? new b(i5, str4, str, str2, zEquals, i7) : null;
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
            if (this.f19680a == bVar.f19680a && G.c(this.f19681b, bVar.f19681b) && G.c(this.f19682c, bVar.f19682c) && G.c(this.f19683d, bVar.f19683d) && this.f19684e == bVar.f19684e && this.f19685f == bVar.f19685f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = (527 + this.f19680a) * 31;
        String str = this.f19681b;
        int iHashCode = (i5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19682c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19683d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f19684e ? 1 : 0)) * 31) + this.f19685f;
    }

    @Override // K0.x.b
    public void s(w.b bVar) {
        String str = this.f19682c;
        if (str != null) {
            bVar.l0(str);
        }
        String str2 = this.f19681b;
        if (str2 != null) {
            bVar.b0(str2);
        }
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f19682c + "\", genre=\"" + this.f19681b + "\", bitrate=" + this.f19680a + ", metadataInterval=" + this.f19685f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f19680a);
        parcel.writeString(this.f19681b);
        parcel.writeString(this.f19682c);
        parcel.writeString(this.f19683d);
        G.i1(parcel, this.f19684e);
        parcel.writeInt(this.f19685f);
    }

    b(Parcel parcel) {
        this.f19680a = parcel.readInt();
        this.f19681b = parcel.readString();
        this.f19682c = parcel.readString();
        this.f19683d = parcel.readString();
        this.f19684e = G.S0(parcel);
        this.f19685f = parcel.readInt();
    }
}
