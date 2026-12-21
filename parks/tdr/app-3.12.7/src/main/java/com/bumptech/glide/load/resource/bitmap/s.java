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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface s {

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f25451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p330z3.b f25452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f25453c;

        b(InputStream inputStream, List<ImageHeaderParser> list, p330z3.b bVar) {
            this.f25452b = (p330z3.b) Q3.k.d(bVar);
            this.f25453c = (List) Q3.k.d(list);
            this.f25451a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f25451a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
            this.f25451a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.b(this.f25453c, this.f25451a.a(), this.f25452b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.f(this.f25453c, this.f25451a.a(), this.f25452b);
        }
    }

    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f25448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f25449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p330z3.b f25450c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, p330z3.b bVar) {
            this.f25448a = byteBuffer;
            this.f25449b = list;
            this.f25450c = bVar;
        }

        private InputStream e() {
            return Q3.a.g(Q3.a.d(this.f25448a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.c(this.f25449b, Q3.a.d(this.f25448a), this.f25450c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.g(this.f25449b, Q3.a.d(this.f25448a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
        }
    }

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class c implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p330z3.b f25454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f25455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f25456c;

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, p330z3.b bVar) {
            this.f25454a = (p330z3.b) Q3.k.d(bVar);
            this.f25455b = (List) Q3.k.d(list);
            this.f25456c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f25456c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public int c() throws IOException {
            return com.bumptech.glide.load.a.a(this.f25455b, this.f25456c, this.f25454a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.e(this.f25455b, this.f25456c, this.f25454a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.s
        public void b() {
        }
    }
}
