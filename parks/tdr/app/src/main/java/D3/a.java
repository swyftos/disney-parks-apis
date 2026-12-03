package D3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a<Data> implements o<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f672c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0011a<Data> f674b;

    /* JADX INFO: renamed from: D3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0011a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC0011a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f675a;

        public b(AssetManager assetManager) {
            this.f675a = assetManager;
        }

        @Override // D3.a.InterfaceC0011a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // D3.p
        public o<Uri, AssetFileDescriptor> d(s sVar) {
            return new a(this.f675a, this);
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements p<Uri, InputStream>, InterfaceC0011a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f676a;

        public c(AssetManager assetManager) {
            this.f676a = assetManager;
        }

        @Override // D3.a.InterfaceC0011a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // D3.p
        public o<Uri, InputStream> d(s sVar) {
            return new a(this.f676a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0011a<Data> interfaceC0011a) {
        this.f673a = assetManager;
        this.f674b = interfaceC0011a;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(Uri uri, int i5, int i6, p116x3.h hVar) {
        return new o.a<>(new Q3.d(uri), this.f674b.a(this.f673a, uri.toString().substring(f672c)));
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
