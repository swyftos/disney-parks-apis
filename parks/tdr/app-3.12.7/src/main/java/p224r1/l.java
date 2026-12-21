package p224r1;

import M0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: MlltFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f50980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f50981f;

    /* JADX INFO: compiled from: MlltFrame.java */
    class a implements Parcelable.Creator<l> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f50977b = i10;
        this.f50978c = i11;
        this.f50979d = i12;
        this.f50980e = iArr;
        this.f50981f = iArr2;
    }

    @Override // p224r1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f50977b == lVar.f50977b && this.f50978c == lVar.f50978c && this.f50979d == lVar.f50979d && Arrays.equals(this.f50980e, lVar.f50980e) && Arrays.equals(this.f50981f, lVar.f50981f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f50977b) * 31) + this.f50978c) * 31) + this.f50979d) * 31) + Arrays.hashCode(this.f50980e)) * 31) + Arrays.hashCode(this.f50981f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f50977b);
        parcel.writeInt(this.f50978c);
        parcel.writeInt(this.f50979d);
        parcel.writeIntArray(this.f50980e);
        parcel.writeIntArray(this.f50981f);
    }

    l(Parcel parcel) {
        super("MLLT");
        this.f50977b = parcel.readInt();
        this.f50978c = parcel.readInt();
        this.f50979d = parcel.readInt();
        this.f50980e = (int[]) G.h(parcel.createIntArray());
        this.f50981f = (int[]) G.h(parcel.createIntArray());
    }
}
