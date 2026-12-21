package p224r1;

import J0.w;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ApicFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new C0479a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f50947e;

    /* JADX INFO: renamed from: r1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApicFrame.java */
    class C0479a implements Parcelable.Creator<a> {
        C0479a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f50944b = str;
        this.f50945c = str2;
        this.f50946d = i10;
        this.f50947e = bArr;
    }

    @Override // J0.x.b
    public void H(w.b bVar) {
        bVar.J(this.f50947e, this.f50946d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f50946d == aVar.f50946d && G.c(this.f50944b, aVar.f50944b) && G.c(this.f50945c, aVar.f50945c) && Arrays.equals(this.f50947e, aVar.f50947e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f50946d) * 31;
        String str = this.f50944b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50945c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f50947e);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": mimeType=" + this.f50944b + ", description=" + this.f50945c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50944b);
        parcel.writeString(this.f50945c);
        parcel.writeInt(this.f50946d);
        parcel.writeByteArray(this.f50947e);
    }

    a(Parcel parcel) {
        super("APIC");
        this.f50944b = (String) G.h(parcel.readString());
        this.f50945c = parcel.readString();
        this.f50946d = parcel.readInt();
        this.f50947e = (byte[]) G.h(parcel.createByteArray());
    }
}
