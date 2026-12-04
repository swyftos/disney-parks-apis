package p081q1;

import K0.w;
import K0.x;
import K0.y;
import N0.G;
import N0.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import u5.d;

/* JADX INFO: compiled from: PictureFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0201a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f19402h;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PictureFrame.java */
    class C0201a implements Parcelable.Creator<a> {
        C0201a() {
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

    public a(int i5, String str, String str2, int i6, int i7, int i8, int i9, byte[] bArr) {
        this.f19395a = i5;
        this.f19396b = str;
        this.f19397c = str2;
        this.f19398d = i6;
        this.f19399e = i7;
        this.f19400f = i8;
        this.f19401g = i9;
        this.f19402h = bArr;
    }

    public static a a(v vVar) {
        int iQ = vVar.q();
        String strP = y.p(vVar.F(vVar.q(), d.a));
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
            if (this.f19395a == aVar.f19395a && this.f19396b.equals(aVar.f19396b) && this.f19397c.equals(aVar.f19397c) && this.f19398d == aVar.f19398d && this.f19399e == aVar.f19399e && this.f19400f == aVar.f19400f && this.f19401g == aVar.f19401g && Arrays.equals(this.f19402h, aVar.f19402h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f19395a) * 31) + this.f19396b.hashCode()) * 31) + this.f19397c.hashCode()) * 31) + this.f19398d) * 31) + this.f19399e) * 31) + this.f19400f) * 31) + this.f19401g) * 31) + Arrays.hashCode(this.f19402h);
    }

    @Override // K0.x.b
    public void s(w.b bVar) {
        bVar.J(this.f19402h, this.f19395a);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f19396b + ", description=" + this.f19397c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f19395a);
        parcel.writeString(this.f19396b);
        parcel.writeString(this.f19397c);
        parcel.writeInt(this.f19398d);
        parcel.writeInt(this.f19399e);
        parcel.writeInt(this.f19400f);
        parcel.writeInt(this.f19401g);
        parcel.writeByteArray(this.f19402h);
    }

    a(Parcel parcel) {
        this.f19395a = parcel.readInt();
        this.f19396b = (String) G.h(parcel.readString());
        this.f19397c = (String) G.h(parcel.readString());
        this.f19398d = parcel.readInt();
        this.f19399e = parcel.readInt();
        this.f19400f = parcel.readInt();
        this.f19401g = parcel.readInt();
        this.f19402h = (byte[]) G.h(parcel.createByteArray());
    }
}
