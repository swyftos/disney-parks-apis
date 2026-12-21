package p198p1;

import J0.w;
import J0.x;
import J0.y;
import M0.G;
import M0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p254t5.d;

/* JADX INFO: compiled from: PictureFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0465a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f49839h;

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PictureFrame.java */
    class C0465a implements Parcelable.Creator<a> {
        C0465a() {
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

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f49832a = i10;
        this.f49833b = str;
        this.f49834c = str2;
        this.f49835d = i11;
        this.f49836e = i12;
        this.f49837f = i13;
        this.f49838g = i14;
        this.f49839h = bArr;
    }

    public static a a(v vVar) {
        int iQ = vVar.q();
        String strP = y.p(vVar.F(vVar.q(), d.f51845a));
        String strE = vVar.E(vVar.q());
        int iQ2 = vVar.q();
        int iQ3 = vVar.q();
        int iQ4 = vVar.q();
        int iQ5 = vVar.q();
        int iQ6 = vVar.q();
        byte[] bArr = new byte[iQ6];
        vVar.l(bArr, 0, iQ6);
        return new a(iQ, strP, strE, iQ2, iQ3, iQ4, iQ5, bArr);
    }

    @Override // J0.x.b
    public void H(w.b bVar) {
        bVar.J(this.f49839h, this.f49832a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f49832a == aVar.f49832a && this.f49833b.equals(aVar.f49833b) && this.f49834c.equals(aVar.f49834c) && this.f49835d == aVar.f49835d && this.f49836e == aVar.f49836e && this.f49837f == aVar.f49837f && this.f49838g == aVar.f49838g && Arrays.equals(this.f49839h, aVar.f49839h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f49832a) * 31) + this.f49833b.hashCode()) * 31) + this.f49834c.hashCode()) * 31) + this.f49835d) * 31) + this.f49836e) * 31) + this.f49837f) * 31) + this.f49838g) * 31) + Arrays.hashCode(this.f49839h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f49833b + ", description=" + this.f49834c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f49832a);
        parcel.writeString(this.f49833b);
        parcel.writeString(this.f49834c);
        parcel.writeInt(this.f49835d);
        parcel.writeInt(this.f49836e);
        parcel.writeInt(this.f49837f);
        parcel.writeInt(this.f49838g);
        parcel.writeByteArray(this.f49839h);
    }

    a(Parcel parcel) {
        this.f49832a = parcel.readInt();
        this.f49833b = (String) G.h(parcel.readString());
        this.f49834c = (String) G.h(parcel.readString());
        this.f49835d = parcel.readInt();
        this.f49836e = parcel.readInt();
        this.f49837f = parcel.readInt();
        this.f49838g = parcel.readInt();
        this.f49839h = (byte[]) G.h(parcel.createByteArray());
    }
}
