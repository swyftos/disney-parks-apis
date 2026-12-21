package p250t1;

import M0.B;
import M0.v;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: TimeSignalCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51797b;

    /* JADX INFO: compiled from: TimeSignalCommand.java */
    class a implements Parcelable.Creator<g> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* synthetic */ g(long j10, long j11, a aVar) {
        this(j10, j11);
    }

    static g a(v vVar, long j10, B b10) {
        long jB = b(vVar, j10);
        return new g(jB, b10.b(jB));
    }

    static long b(v vVar, long j10) {
        long jH = vVar.H();
        if ((128 & jH) != 0) {
            return 8589934591L & ((((jH & 1) << 32) | vVar.J()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // p250t1.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f51796a + ", playbackPositionUs= " + this.f51797b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f51796a);
        parcel.writeLong(this.f51797b);
    }

    private g(long j10, long j11) {
        this.f51796a = j10;
        this.f51797b = j11;
    }
}
