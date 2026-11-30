package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cj {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final long g;
    public final long h;
    public long i;
    public long j;
    public int k;

    public /* synthetic */ cj() {
        this(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1);
    }

    public final void a(int i) {
        this.k = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj)) {
            return false;
        }
        cj cjVar = (cj) obj;
        return this.a == cjVar.a && this.b == cjVar.b && this.c == cjVar.c && this.d == cjVar.d && this.e == cjVar.e && this.f == cjVar.f && this.g == cjVar.g && this.h == cjVar.h && this.i == cjVar.i && this.j == cjVar.j && this.k == cjVar.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + ((Long.hashCode(this.j) + ((Long.hashCode(this.i) + ((Long.hashCode(this.h) + ((Long.hashCode(this.g) + ((Long.hashCode(this.f) + ((Long.hashCode(this.e) + ((Long.hashCode(this.d) + ((Long.hashCode(this.c) + ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AvSyncMetrics(startMediaRecorderTimestampMs=" + this.a + ", startAudioRecordingTimestampMs=" + this.b + ", silentAudioFramesDurationMs=" + this.c + ", firstAudioFrameTimestampMsByFirstTimestamp=" + this.d + ", firstAudioFrameTimestampMsByLastTimestamp=" + this.e + ", lastAudioFrameTimestampMs=" + this.f + ", firstVideoFrameCameraTimestampMs=" + this.g + ", firstVideoFrameReceivedTimestampMs=" + this.h + ", audioTrackDurationMs=" + this.i + ", videoTrackDurationMs=" + this.j + ", audioRecordBufferSize=" + this.k + ')';
    }

    public cj(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, int i) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = i;
    }
}
