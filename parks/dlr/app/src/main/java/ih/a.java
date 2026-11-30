package ih;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import sh.l;
import xg.h;
import xg.j;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private final List<ImageHeaderParser> a;
    private final ah.b b;

    /* JADX INFO: renamed from: ih.a$a, reason: collision with other inner class name */
    private static final class C0234a implements v<Drawable> {
        private final AnimatedImageDrawable a;

        C0234a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }

        @Override // zg.v
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // zg.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.a;
        }

        @Override // zg.v
        public void c() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }

        @Override // zg.v
        public int getSize() {
            return this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * l.i(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    private static final class b implements j<ByteBuffer, Drawable> {
        private final a a;

        b(a aVar) {
            this.a = aVar;
        }

        @Override // xg.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v<Drawable> a(ByteBuffer byteBuffer, int i, int i2, h hVar) throws IOException {
            return this.a.b(ImageDecoder.createSource(byteBuffer), i, i2, hVar);
        }

        @Override // xg.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(ByteBuffer byteBuffer, h hVar) throws IOException {
            return this.a.d(byteBuffer);
        }
    }

    private static final class c implements j<InputStream, Drawable> {
        private final a a;

        c(a aVar) {
            this.a = aVar;
        }

        @Override // xg.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v<Drawable> a(InputStream inputStream, int i, int i2, h hVar) throws IOException {
            return this.a.b(ImageDecoder.createSource(sh.a.b(inputStream)), i, i2, hVar);
        }

        @Override // xg.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(InputStream inputStream, h hVar) throws IOException {
            return this.a.c(inputStream);
        }
    }

    private a(List<ImageHeaderParser> list, ah.b bVar) {
        this.a = list;
        this.b = bVar;
    }

    public static j<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, ah.b bVar) {
        return new b(new a(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public static j<InputStream, Drawable> f(List<ImageHeaderParser> list, ah.b bVar) {
        return new c(new a(list, bVar));
    }

    v<Drawable> b(ImageDecoder.Source source, int i, int i2, h hVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new fh.a(i, i2, hVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new C0234a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.f(this.a, inputStream, this.b));
    }

    boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.g(this.a, byteBuffer));
    }
}
