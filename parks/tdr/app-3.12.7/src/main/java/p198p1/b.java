package p198p1;

import J0.w;
import J0.x;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: VorbisComment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
public class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49841b;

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
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(String str, String str2) {
        this.f49840a = p254t5.b.f(str);
        this.f49841b = str2;
    }

    @Override // J0.x.b
    public void H(w.b bVar) {
        String str = this.f49840a;
        str.getClass();
        switch (str) {
            case "ALBUM":
                bVar.O(this.f49841b);
                break;
            case "TITLE":
                bVar.n0(this.f49841b);
                break;
            case "DESCRIPTION":
                bVar.V(this.f49841b);
                break;
            case "ALBUMARTIST":
                bVar.N(this.f49841b);
                break;
            case "ARTIST":
                bVar.P(this.f49841b);
                break;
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
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f49840a.equals(bVar.f49840a) && this.f49841b.equals(bVar.f49841b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f49840a.hashCode()) * 31) + this.f49841b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f49840a + "=" + this.f49841b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f49840a);
        parcel.writeString(this.f49841b);
    }

    protected b(Parcel parcel) {
        this.f49840a = (String) G.h(parcel.readString());
        this.f49841b = (String) G.h(parcel.readString());
    }
}
