package hk0;

import android.media.MediaFormat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ti {
    public long a;
    public long b;
    public long c;
    public long d;
    public boolean e;
    public long f;
    public long g;
    public int h;
    public Map i;
    public cj j;
    public MediaFormat k;
    public MediaFormat l;

    public /* synthetic */ ti() {
        this(-1L, -1L, -1L, -1L, false, -1L, -1L, -1, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ti)) {
            return false;
        }
        ti tiVar = (ti) obj;
        return this.a == tiVar.a && this.b == tiVar.b && this.c == tiVar.c && this.d == tiVar.d && this.e == tiVar.e && this.f == tiVar.f && this.g == tiVar.g && this.h == tiVar.h && Intrinsics.areEqual(this.i, tiVar.i) && Intrinsics.areEqual(this.j, tiVar.j) && Intrinsics.areEqual(this.k, tiVar.k) && Intrinsics.areEqual(this.l, tiVar.l) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.d) + ((Long.hashCode(this.c) + ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31)) * 31)) * 31;
        boolean z = this.e;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode2 = (Integer.hashCode(this.h) + ((Long.hashCode(this.g) + ((Long.hashCode(this.f) + ((iHashCode + r0) * 31)) * 31)) * 31)) * 31;
        Map map = this.i;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        cj cjVar = this.j;
        int iHashCode4 = (iHashCode3 + (cjVar == null ? 0 : cjVar.hashCode())) * 31;
        MediaFormat mediaFormat = this.k;
        int iHashCode5 = (iHashCode4 + (mediaFormat == null ? 0 : mediaFormat.hashCode())) * 31;
        MediaFormat mediaFormat2 = this.l;
        return (iHashCode5 + (mediaFormat2 != null ? mediaFormat2.hashCode() : 0)) * 961;
    }

    public final String toString() {
        return "RecordingMetrics(mixerInitDelayMs=" + this.a + ", videoEncoderInitDelayMs=" + this.b + ", audioEncoderInitDelayMs=" + this.c + ", audioRecorderInitDelayMs=" + this.d + ", noiseSuppressorEnabled=" + this.e + ", audioRecordStartDelayMs=" + this.f + ", audioRecordDurationMs=" + this.g + ", outOfOrderVideoFrameCount=" + this.h + ", videoEncoderFrameMetrics=" + this.i + ", avSyncMetrics=" + this.j + ", videoFormat=" + this.k + ", audioFormat=" + this.l + ", muxerStatistics=null, mediaAnalysisInfo=null)";
    }

    public ti(long j, long j2, long j3, long j4, boolean z, long j5, long j6, int i, Map map, cj cjVar, MediaFormat mediaFormat, MediaFormat mediaFormat2) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = j5;
        this.g = j6;
        this.h = i;
        this.i = map;
        this.j = cjVar;
        this.k = mediaFormat;
        this.l = mediaFormat2;
    }
}
