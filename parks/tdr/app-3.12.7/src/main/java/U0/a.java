package U0;

import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import P0.f;
import android.graphics.Bitmap;
import androidx.media3.common.ParserException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.q0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends f<DecoderInputBuffer, d, ImageDecoderException> implements U0.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f11552o;

    /* JADX INFO: renamed from: U0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    class C0131a extends d {
        C0131a() {
        }

        @Override // P0.e
        public void s() {
            a.this.u(this);
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public interface b {
        Bitmap a(byte[] bArr, int i10) throws ImageDecoderException;
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public static final class c implements U0.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f11554b = new b() { // from class: U0.b
            @Override // U0.a.b
            public final Bitmap a(byte[] bArr, int i10) {
                return a.C(bArr, i10);
            }
        };

        @Override // U0.c.a
        public int c(r rVar) {
            String str = rVar.f3463n;
            if (str == null || !y.m(str)) {
                return q0.y(0);
            }
            return G.A0(rVar.f3463n) ? q0.y(4) : q0.y(1);
        }

        @Override // U0.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this.f11554b, null);
        }
    }

    /* synthetic */ a(b bVar, C0131a c0131a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap C(byte[] bArr, int i10) throws ImageDecoderException {
        try {
            return O0.b.a(bArr, i10, null);
        } catch (ParserException e10) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i10 + ")", e10);
        } catch (IOException e11) {
            throw new ImageDecoderException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d k() {
        return new C0131a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException l(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P0.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException m(DecoderInputBuffer decoderInputBuffer, d dVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C1466a.e(decoderInputBuffer.f19318d);
            C1466a.g(byteBuffer.hasArray());
            C1466a.a(byteBuffer.arrayOffset() == 0);
            dVar.f11556e = this.f11552o.a(byteBuffer.array(), byteBuffer.remaining());
            dVar.f9681b = decoderInputBuffer.f19320f;
            return null;
        } catch (ImageDecoderException e10) {
            return e10;
        }
    }

    @Override // P0.f, P0.d
    public /* bridge */ /* synthetic */ d b() throws ImageDecoderException {
        return (d) super.b();
    }

    @Override // P0.f
    protected DecoderInputBuffer j() {
        return new DecoderInputBuffer(1);
    }

    private a(b bVar) {
        super(new DecoderInputBuffer[1], new d[1]);
        this.f11552o = bVar;
    }
}
