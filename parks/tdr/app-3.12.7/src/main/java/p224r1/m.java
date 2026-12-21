package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: PrivFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f50983c;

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
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f50982b = str;
        this.f50983c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (G.c(this.f50982b, mVar.f50982b) && Arrays.equals(this.f50983c, mVar.f50983c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f50982b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f50983c);
    }

    @Override // p224r1.i
    public String toString() {
        return this.f50972a + ": owner=" + this.f50982b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50982b);
        parcel.writeByteArray(this.f50983c);
    }

    m(Parcel parcel) {
        super("PRIV");
        this.f50982b = (String) G.h(parcel.readString());
        this.f50983c = (byte[]) G.h(parcel.createByteArray());
    }
}
