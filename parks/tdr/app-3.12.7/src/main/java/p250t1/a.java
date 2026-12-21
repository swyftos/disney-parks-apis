package p250t1;

import M0.G;
import M0.v;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: PrivateCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0494a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f51762c;

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrivateCommand.java */
    class C0494a implements Parcelable.Creator<a> {
        C0494a() {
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

    /* synthetic */ a(Parcel parcel, C0494a c0494a) {
        this(parcel);
    }

    static a a(v vVar, int i10, long j10) {
        long J10 = vVar.J();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        vVar.l(bArr, 0, i11);
        return new a(J10, bArr, j10);
    }

    @Override // p250t1.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f51760a + ", identifier= " + this.f51761b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f51760a);
        parcel.writeLong(this.f51761b);
        parcel.writeByteArray(this.f51762c);
    }

    private a(long j10, byte[] bArr, long j11) {
        this.f51760a = j11;
        this.f51761b = j10;
        this.f51762c = bArr;
    }

    private a(Parcel parcel) {
        this.f51760a = parcel.readLong();
        this.f51761b = parcel.readLong();
        this.f51762c = (byte[]) G.h(parcel.createByteArray());
    }
}
