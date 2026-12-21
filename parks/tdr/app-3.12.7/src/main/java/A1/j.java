package A1;

import M0.C1466a;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class j extends P0.f<o, p, SubtitleDecoderException> implements l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f61o;

    /* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
    class a extends p {
        a() {
        }

        @Override // P0.e
        public void s() {
            j.this.u(this);
        }
    }

    protected j(String str) {
        super(new o[2], new p[2]);
        this.f61o = str;
        x(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final p k() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException l(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    protected abstract k C(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException m(o oVar, p pVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(oVar.f19318d);
            pVar.t(oVar.f19320f, C(byteBuffer.array(), byteBuffer.limit(), z10), oVar.f77j);
            pVar.f9683d = false;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final o j() {
        return new o();
    }

    @Override // A1.l
    public void c(long j10) {
    }
}
