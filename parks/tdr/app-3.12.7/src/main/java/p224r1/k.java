package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: InternalFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50976d;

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
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(String str, String str2, String str3) {
        super("----");
        this.f50974b = str;
        this.f50975c = str2;
        this.f50976d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (G.c(this.f50975c, kVar.f50975c) && G.c(this.f50974b, kVar.f50974b) && G.c(this.f50976d, kVar.f50976d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f50974b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50975c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f50976d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": domain=" + this.f50974b + ", description=" + this.f50975c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50972a);
        parcel.writeString(this.f50974b);
        parcel.writeString(this.f50976d);
    }

    k(Parcel parcel) {
        super("----");
        this.f50974b = (String) G.h(parcel.readString());
        this.f50975c = (String) G.h(parcel.readString());
        this.f50976d = (String) G.h(parcel.readString());
    }
}
