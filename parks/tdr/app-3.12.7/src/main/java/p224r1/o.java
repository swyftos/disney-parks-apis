package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: UrlLinkFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o extends i {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50988c;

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
        public o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o(String str, String str2, String str3) {
        super(str);
        this.f50987b = str2;
        this.f50988c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f50972a.equals(oVar.f50972a) && G.c(this.f50987b, oVar.f50987b) && G.c(this.f50988c, oVar.f50988c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f50972a.hashCode()) * 31;
        String str = this.f50987b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50988c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": url=" + this.f50988c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50972a);
        parcel.writeString(this.f50987b);
        parcel.writeString(this.f50988c);
    }

    o(Parcel parcel) {
        super((String) G.h(parcel.readString()));
        this.f50987b = parcel.readString();
        this.f50988c = (String) G.h(parcel.readString());
    }
}
