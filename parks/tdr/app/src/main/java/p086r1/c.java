package p086r1;

import K0.w;
import K0.x;
import N0.C0574a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: IcyInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c implements x.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19688c;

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
        public c[] newArray(int i5) {
            return new c[i5];
        }
    }

    public c(byte[] bArr, String str, String str2) {
        this.f19686a = bArr;
        this.f19687b = str;
        this.f19688c = str2;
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
        return Arrays.equals(this.f19686a, ((c) obj).f19686a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f19686a);
    }

    @Override // K0.x.b
    public void s(w.b bVar) {
        String str = this.f19687b;
        if (str != null) {
            bVar.n0(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f19687b, this.f19688c, Integer.valueOf(this.f19686a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeByteArray(this.f19686a);
        parcel.writeString(this.f19687b);
        parcel.writeString(this.f19688c);
    }

    c(Parcel parcel) {
        this.f19686a = (byte[]) C0574a.e(parcel.createByteArray());
        this.f19687b = parcel.readString();
        this.f19688c = parcel.readString();
    }
}
