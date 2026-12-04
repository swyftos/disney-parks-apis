package p100u1;

import N0.B;
import N0.v;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: TimeSignalCommand.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20245b;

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
        public g[] newArray(int i5) {
            return new g[i5];
        }
    }

    /* synthetic */ g(long j5, long j6, a aVar) {
        this(j5, j6);
    }

    static g a(v vVar, long j5, B b5) {
        long jB = b(vVar, j5);
        return new g(jB, b5.b(jB));
    }

    static long b(v vVar, long j5) {
        long jH = vVar.H();
        if ((128 & jH) != 0) {
            return 8589934591L & ((((jH & 1) << 32) | vVar.J()) + j5);
        }
        return -9223372036854775807L;
    }

    @Override // p100u1.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f20244a + ", playbackPositionUs= " + this.f20245b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f20244a);
        parcel.writeLong(this.f20245b);
    }

    private g(long j5, long j6) {
        this.f20244a = j5;
        this.f20245b = j6;
    }
}
