package B1;

import N0.C0574a;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class j extends Q0.f<o, p, SubtitleDecoderException> implements l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f167o;

    /* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
    class a extends p {
        a() {
        }

        @Override // Q0.e
        public void s() {
            j.this.u(this);
        }
    }

    protected j(String str) {
        super(new o[2], new p[2]);
        this.f167o = str;
        x(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final p k() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException l(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    protected abstract k C(byte[] bArr, int i5, boolean z4) throws SubtitleDecoderException;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException m(o oVar, p pVar, boolean z4) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(oVar.f9966d);
            pVar.t(oVar.f9968f, C(byteBuffer.array(), byteBuffer.limit(), z4), oVar.f183j);
            pVar.f3744d = false;
            return null;
        } catch (SubtitleDecoderException e5) {
            return e5;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final o j() {
        return new o();
    }

    @Override // B1.l
    public void c(long j5) {
    }
}
