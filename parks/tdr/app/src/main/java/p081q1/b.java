package p081q1;

import K0.w;
import K0.x;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: VorbisComment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
public class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19404b;

    /* JADX INFO: compiled from: VorbisComment.java */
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

    public b(String str, String str2) {
        this.f19403a = u5.b.f(str);
        this.f19404b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f19403a.equals(bVar.f19403a) && this.f19404b.equals(bVar.f19404b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f19403a.hashCode()) * 31) + this.f19404b.hashCode();
    }

    @Override // K0.x.b
    public void s(w.b bVar) {
        String str = this.f19403a;
        str.getClass();
        switch (str) {
            case "ALBUM":
                bVar.O(this.f19404b);
                break;
            case "TITLE":
                bVar.n0(this.f19404b);
                break;
            case "DESCRIPTION":
                bVar.V(this.f19404b);
                break;
            case "ALBUMARTIST":
                bVar.N(this.f19404b);
                break;
            case "ARTIST":
                bVar.P(this.f19404b);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f19403a + "=" + this.f19404b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19403a);
        parcel.writeString(this.f19404b);
    }

    protected b(Parcel parcel) {
        this.f19403a = (String) G.h(parcel.readString());
        this.f19404b = (String) G.h(parcel.readString());
    }
}
