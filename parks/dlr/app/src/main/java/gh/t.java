package gh;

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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
interface t {

    @Instrumented
    public static final class a implements t {
        private final ByteBuffer a;
        private final List<ImageHeaderParser> b;
        private final ah.b c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, ah.b bVar) {
            this.a = byteBuffer;
            this.b = list;
            this.c = bVar;
        }

        private InputStream e() {
            return sh.a.g(sh.a.d(this.a));
        }

        @Override // gh.t
        public void a() {
        }

        @Override // gh.t
        public int b() throws IOException {
            return com.bumptech.glide.load.a.c(this.b, sh.a.d(this.a), this.c);
        }

        @Override // gh.t
        public Bitmap c(BitmapFactory.Options options) {
            return BitmapFactoryInstrumentation.decodeStream(e(), (Rect) null, options);
        }

        @Override // gh.t
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.g(this.b, sh.a.d(this.a));
        }
    }

    @Instrumented
    public static final class b implements t {
        private final com.bumptech.glide.load.data.k a;
        private final ah.b b;
        private final List<ImageHeaderParser> c;

        b(InputStream inputStream, List<ImageHeaderParser> list, ah.b bVar) {
            this.b = (ah.b) sh.k.d(bVar);
            this.c = (List) sh.k.d(list);
            this.a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // gh.t
        public void a() {
            this.a.c();
        }

        @Override // gh.t
        public int b() throws IOException {
            return com.bumptech.glide.load.a.b(this.c, this.a.a(), this.b);
        }

        @Override // gh.t
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactoryInstrumentation.decodeStream(this.a.a(), (Rect) null, options);
        }

        @Override // gh.t
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.f(this.c, this.a.a(), this.b);
        }
    }

    @Instrumented
    public static final class c implements t {
        private final ah.b a;
        private final List<ImageHeaderParser> b;
        private final ParcelFileDescriptorRewinder c;

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ah.b bVar) {
            this.a = (ah.b) sh.k.d(bVar);
            this.b = (List) sh.k.d(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // gh.t
        public void a() {
        }

        @Override // gh.t
        public int b() throws IOException {
            return com.bumptech.glide.load.a.a(this.b, this.c, this.a);
        }

        @Override // gh.t
        public Bitmap c(BitmapFactory.Options options) throws IOException {
            return BitmapFactoryInstrumentation.decodeFileDescriptor(this.c.a().getFileDescriptor(), (Rect) null, options);
        }

        @Override // gh.t
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.e(this.b, this.c, this.a);
        }
    }

    void a();

    int b() throws IOException;

    Bitmap c(BitmapFactory.Options options) throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;
}
