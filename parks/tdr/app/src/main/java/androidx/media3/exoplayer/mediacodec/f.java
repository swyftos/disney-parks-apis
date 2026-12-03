package androidx.media3.exoplayer.mediacodec;

import N0.C0574a;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BatchBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f extends DecoderInputBuffer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f10929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10931l;

    public f() {
        super(2);
        this.f10931l = 32;
    }

    private boolean z(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!G()) {
            return true;
        }
        if (this.f10930k >= this.f10931l) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f9966d;
        return byteBuffer2 == null || (byteBuffer = this.f9966d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long C() {
        return this.f9968f;
    }

    public long D() {
        return this.f10929j;
    }

    public int E() {
        return this.f10930k;
    }

    public boolean G() {
        return this.f10930k > 0;
    }

    public void H(int i5) {
        C0574a.a(i5 > 0);
        this.f10931l = i5;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, Q0.a
    public void k() {
        super.k();
        this.f10930k = 0;
    }

    public boolean y(DecoderInputBuffer decoderInputBuffer) {
        C0574a.a(!decoderInputBuffer.v());
        C0574a.a(!decoderInputBuffer.m());
        C0574a.a(!decoderInputBuffer.n());
        if (!z(decoderInputBuffer)) {
            return false;
        }
        int i5 = this.f10930k;
        this.f10930k = i5 + 1;
        if (i5 == 0) {
            this.f9968f = decoderInputBuffer.f9968f;
            if (decoderInputBuffer.p()) {
                r(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f9966d;
        if (byteBuffer != null) {
            t(byteBuffer.remaining());
            this.f9966d.put(byteBuffer);
        }
        this.f10929j = decoderInputBuffer.f9968f;
        return true;
    }
}
