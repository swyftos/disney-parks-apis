package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: UrlLinkFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o extends i {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19799c;

    /* JADX INFO: compiled from: UrlLinkFrame.java */
    class a implements Parcelable.Creator<o> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o[] newArray(int i5) {
            return new o[i5];
        }
    }

    public o(String str, String str2, String str3) {
        super(str);
        this.f19798b = str2;
        this.f19799c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f19783a.equals(oVar.f19783a) && G.c(this.f19798b, oVar.f19798b) && G.c(this.f19799c, oVar.f19799c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f19783a.hashCode()) * 31;
        String str = this.f19798b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19799c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": url=" + this.f19799c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19783a);
        parcel.writeString(this.f19798b);
        parcel.writeString(this.f19799c);
    }

    o(Parcel parcel) {
        super((String) G.h(parcel.readString()));
        this.f19798b = parcel.readString();
        this.f19799c = (String) G.h(parcel.readString());
    }
}
