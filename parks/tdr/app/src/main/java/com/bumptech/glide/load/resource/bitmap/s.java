package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: ImageReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface s {

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f15973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A3.b f15974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f15975c;

        b(InputStream inputStream, List<ImageHeaderParser> list, A3.b bVar) {
            this.f15974b = (A3.b) R3.k.d(bVar);
            this.f15975c = (List) R3.k.d(list);
            this.f15973a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f15973a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
            this.f15973a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.b(this.f15975c, this.f15973a.a(), this.f15974b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.f(this.f15975c, this.f15973a.a(), this.f15974b);
        }
    }

    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f15970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f15971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final A3.b f15972c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, A3.b bVar) {
            this.f15970a = byteBuffer;
            this.f15971b = list;
            this.f15972c = bVar;
        }

        private InputStream e() {
            return R3.a.g(R3.a.d(this.f15970a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.c(this.f15971b, R3.a.d(this.f15970a), this.f15972c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.g(this.f15971b, R3.a.d(this.f15970a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class c implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A3.b f15976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f15977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f15978c;

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, A3.b bVar) {
            this.f15976a = (A3.b) R3.k.d(bVar);
            this.f15977b = (List) R3.k.d(list);
            this.f15978c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f15978c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.a(this.f15977b, this.f15978c, this.f15976a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.e(this.f15977b, this.f15978c, this.f15976a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
        }
    }
}
