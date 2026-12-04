package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: GeobFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f19777e;

    /* JADX INFO: compiled from: GeobFrame.java */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i5) {
            return new f[i5];
        }
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f19774b = str;
        this.f19775c = str2;
        this.f19776d = str3;
        this.f19777e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (G.c(this.f19774b, fVar.f19774b) && G.c(this.f19775c, fVar.f19775c) && G.c(this.f19776d, fVar.f19776d) && Arrays.equals(this.f19777e, fVar.f19777e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f19774b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19775c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19776d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f19777e);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": mimeType=" + this.f19774b + ", filename=" + this.f19775c + ", description=" + this.f19776d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19774b);
        parcel.writeString(this.f19775c);
        parcel.writeString(this.f19776d);
        parcel.writeByteArray(this.f19777e);
    }

    f(Parcel parcel) {
        super("GEOB");
        this.f19774b = (String) G.h(parcel.readString());
        this.f19775c = (String) G.h(parcel.readString());
        this.f19776d = (String) G.h(parcel.readString());
        this.f19777e = (byte[]) G.h(parcel.createByteArray());
    }
}
