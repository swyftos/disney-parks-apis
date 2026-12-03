package H3;

import R3.l;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p116x3.h;
import p116x3.j;

/* JADX INFO: compiled from: AnimatedImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f1250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.b f1251b;

    /* JADX INFO: renamed from: H3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class C0022a implements p126z3.c<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f1252a;

        C0022a(AnimatedImageDrawable animatedImageDrawable) {
            this.f1252a = animatedImageDrawable;
        }

        @Override // p126z3.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f1252a;
        }

        @Override // p126z3.c
        public void b() {
            this.f1252a.stop();
            this.f1252a.clearAnimationCallbacks();
        }

        @Override // p126z3.c
        public Class<Drawable> c() {
            return Drawable.class;
        }

        @Override // p126z3.c
        public int d() {
            return this.f1252a.getIntrinsicWidth() * this.f1252a.getIntrinsicHeight() * l.j(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class b implements j<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f1253a;

        b(a aVar) {
            this.f1253a = aVar;
        }

        @Override // p116x3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p126z3.c<Drawable> a(ByteBuffer byteBuffer, int i5, int i6, h hVar) throws IOException {
            return this.f1253a.b(ImageDecoder.createSource(byteBuffer), i5, i6, hVar);
        }

        @Override // p116x3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(ByteBuffer byteBuffer, h hVar) throws IOException {
            return this.f1253a.d(byteBuffer);
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class c implements j<InputStream, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f1254a;

        c(a aVar) {
            this.f1254a = aVar;
        }

        @Override // p116x3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p126z3.c<Drawable> a(InputStream inputStream, int i5, int i6, h hVar) throws IOException {
            return this.f1254a.b(ImageDecoder.createSource(R3.a.b(inputStream)), i5, i6, hVar);
        }

        @Override // p116x3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(InputStream inputStream, h hVar) throws IOException {
            return this.f1254a.c(inputStream);
        }
    }

    private a(List<ImageHeaderParser> list, A3.b bVar) {
        this.f1250a = list;
        this.f1251b = bVar;
    }

    public static j<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, A3.b bVar) {
        return new b(new a(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static j<InputStream, Drawable> f(List<ImageHeaderParser> list, A3.b bVar) {
        return new c(new a(list, bVar));
    }

    p126z3.c<Drawable> b(ImageDecoder.Source source, int i5, int i6, h hVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new F3.a(i5, i6, hVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new C0022a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.f(this.f1250a, inputStream, this.f1251b));
    }

    boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.g(this.f1250a, byteBuffer));
    }
}
