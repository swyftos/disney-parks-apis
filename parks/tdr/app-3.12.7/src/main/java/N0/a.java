package N0;

import J0.x;
import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p306x5.f;

/* JADX INFO: compiled from: MdtaMetadataEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0088a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f8916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8918d;

    /* JADX INFO: renamed from: N0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MdtaMetadataEntry.java */
    class C0088a implements Parcelable.Creator<a> {
        C0088a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, C0088a c0088a) {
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
            if (this.f8915a.equals(aVar.f8915a) && Arrays.equals(this.f8916b, aVar.f8916b) && this.f8917c == aVar.f8917c && this.f8918d == aVar.f8918d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f8915a.hashCode()) * 31) + Arrays.hashCode(this.f8916b)) * 31) + this.f8917c) * 31) + this.f8918d;
    }

    public String toString() {
        String strG;
        int i10 = this.f8918d;
        if (i10 == 1) {
            strG = G.G(this.f8916b);
        } else if (i10 != 23) {
            strG = i10 != 67 ? G.e1(this.f8916b) : String.valueOf(f.g(this.f8916b));
        } else {
            strG = String.valueOf(Float.intBitsToFloat(f.g(this.f8916b)));
        }
        return "mdta: key=" + this.f8915a + ", value=" + strG;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f8915a);
        parcel.writeByteArray(this.f8916b);
        parcel.writeInt(this.f8917c);
        parcel.writeInt(this.f8918d);
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f8915a = str;
        this.f8916b = bArr;
        this.f8917c = i10;
        this.f8918d = i11;
    }

    private a(Parcel parcel) {
        this.f8915a = (String) G.h(parcel.readString());
        this.f8916b = (byte[]) G.h(parcel.createByteArray());
        this.f8917c = parcel.readInt();
        this.f8918d = parcel.readInt();
    }
}
