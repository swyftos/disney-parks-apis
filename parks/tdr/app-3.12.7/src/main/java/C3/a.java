package C3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a<Data> implements o<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f891c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0016a<Data> f893b;

    /* JADX INFO: renamed from: C3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0016a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC0016a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f894a;

        public b(AssetManager assetManager) {
            this.f894a = assetManager;
        }

        @Override // C3.a.InterfaceC0016a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // C3.p
        public o<Uri, AssetFileDescriptor> d(s sVar) {
            return new a(this.f894a, this);
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements p<Uri, InputStream>, InterfaceC0016a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f895a;

        public c(AssetManager assetManager) {
            this.f895a = assetManager;
        }

        @Override // C3.a.InterfaceC0016a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // C3.p
        public o<Uri, InputStream> d(s sVar) {
            return new a(this.f895a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0016a<Data> interfaceC0016a) {
        this.f892a = assetManager;
        this.f893b = interfaceC0016a;
    }

    @Override // C3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(Uri uri, int i10, int i11, p291w3.h hVar) {
        return new o.a<>(new P3.d(uri), this.f893b.a(this.f892a, uri.toString().substring(f891c)));
    }

    @Override // C3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
