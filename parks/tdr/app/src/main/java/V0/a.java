package V0;

import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import Q0.f;
import android.graphics.Bitmap;
import androidx.media3.common.ParserException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.q0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends f<DecoderInputBuffer, d, ImageDecoderException> implements V0.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f4531o;

    /* JADX INFO: renamed from: V0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    class C0054a extends d {
        C0054a() {
        }

        @Override // Q0.e
        public void s() {
            a.this.u(this);
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public interface b {
        Bitmap a(byte[] bArr, int i5) throws ImageDecoderException;
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public static final class c implements V0.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f4533b = new b() { // from class: V0.b
            @Override // V0.a.b
            public final Bitmap a(byte[] bArr, int i5) {
                return a.C(bArr, i5);
            }
        };

        @Override // V0.c.a
        public int b(r rVar) {
            String str = rVar.f1908n;
            if (str == null || !y.m(str)) {
                return q0.w(0);
            }
            return G.A0(rVar.f1908n) ? q0.w(4) : q0.w(1);
        }

        @Override // V0.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this.f4533b, null);
        }
    }

    /* synthetic */ a(b bVar, C0054a c0054a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap C(byte[] bArr, int i5) throws ImageDecoderException {
        try {
            return P0.b.a(bArr, i5, null);
        } catch (ParserException e5) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i5 + ")", e5);
        } catch (IOException e6) {
            throw new ImageDecoderException(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d k() {
        return new C0054a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException l(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q0.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException m(DecoderInputBuffer decoderInputBuffer, d dVar, boolean z4) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(decoderInputBuffer.f9966d);
            C0574a.g(byteBuffer.hasArray());
            C0574a.a(byteBuffer.arrayOffset() == 0);
            dVar.f4535e = this.f4531o.a(byteBuffer.array(), byteBuffer.remaining());
            dVar.f3742b = decoderInputBuffer.f9968f;
            return null;
        } catch (ImageDecoderException e5) {
            return e5;
        }
    }

    @Override // Q0.f, Q0.d
    public /* bridge */ /* synthetic */ d b() throws ImageDecoderException {
        return (d) super.b();
    }

    @Override // Q0.f
    protected DecoderInputBuffer j() {
        return new DecoderInputBuffer(1);
    }

    private a(b bVar) {
        super(new DecoderInputBuffer[1], new d[1]);
        this.f4531o = bVar;
    }
}
