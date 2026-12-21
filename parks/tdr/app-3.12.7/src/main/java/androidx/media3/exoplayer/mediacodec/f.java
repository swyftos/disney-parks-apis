package androidx.media3.exoplayer.mediacodec;

import M0.C1466a;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BatchBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f extends DecoderInputBuffer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20283l;

    public f() {
        super(2);
        this.f20283l = 32;
    }

    private boolean B(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!G()) {
            return true;
        }
        if (this.f20282k >= this.f20283l) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f19318d;
        return byteBuffer2 == null || (byteBuffer = this.f19318d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long C() {
        return this.f19320f;
    }

    public long D() {
        return this.f20281j;
    }

    public int F() {
        return this.f20282k;
    }

    public boolean G() {
        return this.f20282k > 0;
    }

    public void H(int i10) {
        C1466a.a(i10 > 0);
        this.f20283l = i10;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, P0.a
    public void k() {
        super.k();
        this.f20282k = 0;
    }

    public boolean y(DecoderInputBuffer decoderInputBuffer) {
        C1466a.a(!decoderInputBuffer.v());
        C1466a.a(!decoderInputBuffer.m());
        C1466a.a(!decoderInputBuffer.n());
        if (!B(decoderInputBuffer)) {
            return false;
        }
        int i10 = this.f20282k;
        this.f20282k = i10 + 1;
        if (i10 == 0) {
            this.f19320f = decoderInputBuffer.f19320f;
            if (decoderInputBuffer.p()) {
                r(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f19318d;
        if (byteBuffer != null) {
            t(byteBuffer.remaining());
            this.f19318d.put(byteBuffer);
        }
        this.f20281j = decoderInputBuffer.f19320f;
        return true;
    }
}
