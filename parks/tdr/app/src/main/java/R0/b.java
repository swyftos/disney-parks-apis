package R0;

import N0.G;

/* JADX INFO: compiled from: DecoderCounters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f3794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3795l;

    private void b(long j5, int i5) {
        this.f3794k += j5;
        this.f3795l += i5;
    }

    public void a(long j5) {
        b(j5, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return G.F("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f3784a), Integer.valueOf(this.f3785b), Integer.valueOf(this.f3786c), Integer.valueOf(this.f3787d), Integer.valueOf(this.f3788e), Integer.valueOf(this.f3789f), Integer.valueOf(this.f3790g), Integer.valueOf(this.f3791h), Integer.valueOf(this.f3792i), Integer.valueOf(this.f3793j), Long.valueOf(this.f3794k), Integer.valueOf(this.f3795l));
    }
}
