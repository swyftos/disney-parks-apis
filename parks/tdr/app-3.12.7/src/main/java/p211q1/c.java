package p211q1;

import J0.w;
import J0.x;
import M0.C1466a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: IcyInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements x.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f50283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50285c;

    /* JADX INFO: compiled from: IcyInfo.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(byte[] bArr, String str, String str2) {
        this.f50283a = bArr;
        this.f50284b = str;
        this.f50285c = str2;
    }

    @Override // J0.x.b
    public void H(w.b bVar) {
        String str = this.f50284b;
        if (str != null) {
            bVar.n0(str);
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
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f50283a, ((c) obj).f50283a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f50283a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f50284b, this.f50285c, Integer.valueOf(this.f50283a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.f50283a);
        parcel.writeString(this.f50284b);
        parcel.writeString(this.f50285c);
    }

    c(Parcel parcel) {
        this.f50283a = (byte[]) C1466a.e(parcel.createByteArray());
        this.f50284b = parcel.readString();
        this.f50285c = parcel.readString();
    }
}
