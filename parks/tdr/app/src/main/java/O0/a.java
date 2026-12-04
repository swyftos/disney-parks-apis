package O0;

import K0.x;
import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y5.f;

/* JADX INFO: compiled from: MdtaMetadataEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0034a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3280d;

    /* JADX INFO: renamed from: O0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MdtaMetadataEntry.java */
    class C0034a implements Parcelable.Creator<a> {
        C0034a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i5) {
            return new a[i5];
        }
    }

    /* synthetic */ a(Parcel parcel, C0034a c0034a) {
        this(parcel);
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
            if (this.f3277a.equals(aVar.f3277a) && Arrays.equals(this.f3278b, aVar.f3278b) && this.f3279c == aVar.f3279c && this.f3280d == aVar.f3280d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f3277a.hashCode()) * 31) + Arrays.hashCode(this.f3278b)) * 31) + this.f3279c) * 31) + this.f3280d;
    }

    public String toString() {
        String strG;
        int i5 = this.f3280d;
        if (i5 == 1) {
            strG = G.G(this.f3278b);
        } else if (i5 != 23) {
            strG = i5 != 67 ? G.e1(this.f3278b) : String.valueOf(f.g(this.f3278b));
        } else {
            strG = String.valueOf(Float.intBitsToFloat(f.g(this.f3278b)));
        }
        return "mdta: key=" + this.f3277a + ", value=" + strG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f3277a);
        parcel.writeByteArray(this.f3278b);
        parcel.writeInt(this.f3279c);
        parcel.writeInt(this.f3280d);
    }

    public a(String str, byte[] bArr, int i5, int i6) {
        this.f3277a = str;
        this.f3278b = bArr;
        this.f3279c = i5;
        this.f3280d = i6;
    }

    private a(Parcel parcel) {
        this.f3277a = (String) G.h(parcel.readString());
        this.f3278b = (byte[]) G.h(parcel.createByteArray());
        this.f3279c = parcel.readInt();
        this.f3280d = parcel.readInt();
    }
}
