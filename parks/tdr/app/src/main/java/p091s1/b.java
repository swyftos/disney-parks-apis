package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: BinaryFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends i {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19759b;

    /* JADX INFO: compiled from: BinaryFrame.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i5) {
            return new b[i5];
        }
    }

    public b(String str, byte[] bArr) {
        super(str);
        this.f19759b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f19783a.equals(bVar.f19783a) && Arrays.equals(this.f19759b, bVar.f19759b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f19783a.hashCode()) * 31) + Arrays.hashCode(this.f19759b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19783a);
        parcel.writeByteArray(this.f19759b);
    }

    b(Parcel parcel) {
        super((String) G.h(parcel.readString()));
        this.f19759b = (byte[]) G.h(parcel.createByteArray());
    }
}
