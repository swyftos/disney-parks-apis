package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: GeobFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f50966e;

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
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f50963b = str;
        this.f50964c = str2;
        this.f50965d = str3;
        this.f50966e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (G.c(this.f50963b, fVar.f50963b) && G.c(this.f50964c, fVar.f50964c) && G.c(this.f50965d, fVar.f50965d) && Arrays.equals(this.f50966e, fVar.f50966e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f50963b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50964c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f50965d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f50966e);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": mimeType=" + this.f50963b + ", filename=" + this.f50964c + ", description=" + this.f50965d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50963b);
        parcel.writeString(this.f50964c);
        parcel.writeString(this.f50965d);
        parcel.writeByteArray(this.f50966e);
    }

    f(Parcel parcel) {
        super("GEOB");
        this.f50963b = (String) G.h(parcel.readString());
        this.f50964c = (String) G.h(parcel.readString());
        this.f50965d = (String) G.h(parcel.readString());
        this.f50966e = (byte[]) G.h(parcel.createByteArray());
    }
}
