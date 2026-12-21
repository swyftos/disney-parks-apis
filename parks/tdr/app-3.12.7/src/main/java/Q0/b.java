package Q0;

import M0.G;

/* JADX INFO: compiled from: DecoderCounters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10008l;

    private void b(long j10, int i10) {
        this.f10007k += j10;
        this.f10008l += i10;
    }

    public void a(long j10) {
        b(j10, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return G.F("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f9997a), Integer.valueOf(this.f9998b), Integer.valueOf(this.f9999c), Integer.valueOf(this.f10000d), Integer.valueOf(this.f10001e), Integer.valueOf(this.f10002f), Integer.valueOf(this.f10003g), Integer.valueOf(this.f10004h), Integer.valueOf(this.f10005i), Integer.valueOf(this.f10006j), Long.valueOf(this.f10007k), Integer.valueOf(this.f10008l));
    }
}
