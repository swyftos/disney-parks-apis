package p091s1;

import K0.w;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: ApicFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new C0207a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f19758e;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApicFrame.java */
    class C0207a implements Parcelable.Creator<a> {
        C0207a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i5) {
            return new a[i5];
        }
    }

    public a(String str, String str2, int i5, byte[] bArr) {
        super("APIC");
        this.f19755b = str;
        this.f19756c = str2;
        this.f19757d = i5;
        this.f19758e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f19757d == aVar.f19757d && G.c(this.f19755b, aVar.f19755b) && G.c(this.f19756c, aVar.f19756c) && Arrays.equals(this.f19758e, aVar.f19758e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = (527 + this.f19757d) * 31;
        String str = this.f19755b;
        int iHashCode = (i5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19756c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f19758e);
    }

    @Override // K0.x.b
    public void s(w.b bVar) {
        bVar.J(this.f19758e, this.f19757d);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": mimeType=" + this.f19755b + ", description=" + this.f19756c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19755b);
        parcel.writeString(this.f19756c);
        parcel.writeInt(this.f19757d);
        parcel.writeByteArray(this.f19758e);
    }

    a(Parcel parcel) {
        super("APIC");
        this.f19755b = (String) G.h(parcel.readString());
        this.f19756c = parcel.readString();
        this.f19757d = parcel.readInt();
        this.f19758e = (byte[]) G.h(parcel.createByteArray());
    }
}
