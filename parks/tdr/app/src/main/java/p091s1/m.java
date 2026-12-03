package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: PrivFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f19794c;

    /* JADX INFO: compiled from: PrivFrame.java */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i5) {
            return new m[i5];
        }
    }

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f19793b = str;
        this.f19794c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (G.c(this.f19793b, mVar.f19793b) && Arrays.equals(this.f19794c, mVar.f19794c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f19793b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f19794c);
    }

    @Override // p091s1.i
    public String toString() {
        return this.f19783a + ": owner=" + this.f19793b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f19793b);
        parcel.writeByteArray(this.f19794c);
    }

    m(Parcel parcel) {
        super("PRIV");
        this.f19793b = (String) G.h(parcel.readString());
        this.f19794c = (byte[]) G.h(parcel.createByteArray());
    }
}
