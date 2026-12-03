package p091s1;

import N0.G;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: MlltFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f19791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f19792f;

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
        public l[] newArray(int i5) {
            return new l[i5];
        }
    }

    public l(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f19788b = i5;
        this.f19789c = i6;
        this.f19790d = i7;
        this.f19791e = iArr;
        this.f19792f = iArr2;
    }

    @Override // p091s1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f19788b == lVar.f19788b && this.f19789c == lVar.f19789c && this.f19790d == lVar.f19790d && Arrays.equals(this.f19791e, lVar.f19791e) && Arrays.equals(this.f19792f, lVar.f19792f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f19788b) * 31) + this.f19789c) * 31) + this.f19790d) * 31) + Arrays.hashCode(this.f19791e)) * 31) + Arrays.hashCode(this.f19792f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f19788b);
        parcel.writeInt(this.f19789c);
        parcel.writeInt(this.f19790d);
        parcel.writeIntArray(this.f19791e);
        parcel.writeIntArray(this.f19792f);
    }

    l(Parcel parcel) {
        super("MLLT");
        this.f19788b = parcel.readInt();
        this.f19789c = parcel.readInt();
        this.f19790d = parcel.readInt();
        this.f19791e = (int[]) G.h(parcel.createIntArray());
        this.f19792f = (int[]) G.h(parcel.createIntArray());
    }
}
