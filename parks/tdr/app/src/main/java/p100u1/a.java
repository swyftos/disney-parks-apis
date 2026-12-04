package p100u1;

import N0.G;
import N0.v;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: PrivateCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0214a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20210c;

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrivateCommand.java */
    class C0214a implements Parcelable.Creator<a> {
        C0214a() {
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

    /* synthetic */ a(Parcel parcel, C0214a c0214a) {
        this(parcel);
    }

    static a a(v vVar, int i5, long j5) {
        long J4 = vVar.J();
        int i6 = i5 - 4;
        byte[] bArr = new byte[i6];
        vVar.l(bArr, 0, i6);
        return new a(J4, bArr, j5);
    }

    @Override // p100u1.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f20208a + ", identifier= " + this.f20209b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f20208a);
        parcel.writeLong(this.f20209b);
        parcel.writeByteArray(this.f20210c);
    }

    private a(long j5, byte[] bArr, long j6) {
        this.f20208a = j6;
        this.f20209b = j5;
        this.f20210c = bArr;
    }

    private a(Parcel parcel) {
        this.f20208a = parcel.readLong();
        this.f20209b = parcel.readLong();
        this.f20210c = (byte[]) G.h(parcel.createByteArray());
    }
}
