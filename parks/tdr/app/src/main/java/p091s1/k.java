package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: InternalFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19787d;

    /* JADX INFO: compiled from: InternalFrame.java */
    class a implements Parcelable.Creator<k> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i5) {
            return new k[i5];
        }
    }

    public k(String str, String str2, String str3) {
        super("----");
        this.f19785b = str;
        this.f19786c = str2;
        this.f19787d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (G.c(this.f19786c, kVar.f19786c) && G.c(this.f19785b, kVar.f19785b) && G.c(this.f19787d, kVar.f19787d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f19785b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19786c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19787d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": domain=" + this.f19785b + ", description=" + this.f19786c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19783a);
        parcel.writeString(this.f19785b);
        parcel.writeString(this.f19787d);
    }

    k(Parcel parcel) {
        super("----");
        this.f19785b = (String) G.h(parcel.readString());
        this.f19786c = (String) G.h(parcel.readString());
        this.f19787d = (String) G.h(parcel.readString());
    }
}
