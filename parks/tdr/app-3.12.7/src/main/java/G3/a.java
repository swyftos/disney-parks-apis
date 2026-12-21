package G3;

import Q3.l;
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
import p291w3.h;
import p291w3.j;

/* JADX INFO: compiled from: AnimatedImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f2314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.b f2315b;

    /* JADX INFO: renamed from: G3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class C0037a implements p317y3.c<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f2316a;

        C0037a(AnimatedImageDrawable animatedImageDrawable) {
            this.f2316a = animatedImageDrawable;
        }

        @Override // p317y3.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f2316a;
        }

        @Override // p317y3.c
        public void b() {
            this.f2316a.stop();
            this.f2316a.clearAnimationCallbacks();
        }

        @Override // p317y3.c
        public Class<Drawable> c() {
            return Drawable.class;
        }

        @Override // p317y3.c
        public int d() {
            return this.f2316a.getIntrinsicWidth() * this.f2316a.getIntrinsicHeight() * l.j(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class b implements j<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f2317a;

        b(a aVar) {
            this.f2317a = aVar;
        }

        @Override // p291w3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p317y3.c<Drawable> a(ByteBuffer byteBuffer, int i10, int i11, h hVar) throws IOException {
            return this.f2317a.b(ImageDecoder.createSource(byteBuffer), i10, i11, hVar);
        }

        @Override // p291w3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(ByteBuffer byteBuffer, h hVar) throws IOException {
            return this.f2317a.d(byteBuffer);
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class c implements j<InputStream, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f2318a;

        c(a aVar) {
            this.f2318a = aVar;
        }

        @Override // p291w3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p317y3.c<Drawable> a(InputStream inputStream, int i10, int i11, h hVar) throws IOException {
            return this.f2318a.b(ImageDecoder.createSource(Q3.a.b(inputStream)), i10, i11, hVar);
        }

        @Override // p291w3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(InputStream inputStream, h hVar) throws IOException {
            return this.f2318a.c(inputStream);
        }
    }

    private a(List<ImageHeaderParser> list, p330z3.b bVar) {
        this.f2314a = list;
        this.f2315b = bVar;
    }

    public static j<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, p330z3.b bVar) {
        return new b(new a(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static j<InputStream, Drawable> f(List<ImageHeaderParser> list, p330z3.b bVar) {
        return new c(new a(list, bVar));
    }

    p317y3.c<Drawable> b(ImageDecoder.Source source, int i10, int i11, h hVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new E3.a(i10, i11, hVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new C0037a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.f(this.f2314a, inputStream, this.f2315b));
    }

    boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.g(this.f2314a, byteBuffer));
    }
}
