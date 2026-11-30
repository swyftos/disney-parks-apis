package dh;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
interface s {

    @Instrumented
    public static final class a implements s {
        private final ByteBuffer a;
        private final List<ImageHeaderParser> b;
        private final xg.b c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, xg.b bVar) {
            this.a = byteBuffer;
            this.b = list;
            this.c = bVar;
        }

        private InputStream e() {
            return ph.a.g(ph.a.d(this.a));
        }

        @Override // dh.s
        public void a() {
        }

        @Override // dh.s
        public int b() throws IOException {
            return com.bumptech.glide.load.a.c(this.b, ph.a.d(this.a), this.c);
        }

        @Override // dh.s
        public Bitmap c(BitmapFactory.Options options) {
            return BitmapFactoryInstrumentation.decodeStream(e(), (Rect) null, options);
        }

        @Override // dh.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.g(this.b, ph.a.d(this.a));
        }
    }

    @Instrumented
    public static final class b implements s {
        private final com.bumptech.glide.load.data.k a;
        private final xg.b b;
        private final List<ImageHeaderParser> c;

        b(InputStream inputStream, List<ImageHeaderParser> list, xg.b bVar) {
            this.b = (xg.b) ph.k.e(bVar);
            this.c = (List) ph.k.e(list);
            this.a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // dh.s
        public void a() {
            this.a.c();
        }

        @Override // dh.s
        public int b() throws IOException {
            return com.bumptech.glide.load.a.b(this.c, this.a.a(), this.b);
        }

        @Override // dh.s
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactoryInstrumentation.decodeStream(this.a.a(), (Rect) null, options);
        }

        @Override // dh.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.f(this.c, this.a.a(), this.b);
        }
    }

    @Instrumented
    public static final class c implements s {
        private final xg.b a;
        private final List<ImageHeaderParser> b;
        private final ParcelFileDescriptorRewinder c;

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, xg.b bVar) {
            this.a = (xg.b) ph.k.e(bVar);
            this.b = (List) ph.k.e(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // dh.s
        public void a() {
        }

        @Override // dh.s
        public int b() throws IOException {
            return com.bumptech.glide.load.a.a(this.b, this.c, this.a);
        }

        @Override // dh.s
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactoryInstrumentation.decodeFileDescriptor(this.c.a().getFileDescriptor(), (Rect) null, options);
        }

        @Override // dh.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.e(this.b, this.c, this.a);
        }
    }

    void a();

    int b() throws IOException;

    Bitmap c(BitmapFactory.Options options) throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;
}
