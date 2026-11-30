package dh;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes13.dex */
public class a<Data> implements n<Uri, Data> {
    private static final int c = 22;
    private final AssetManager a;
    private final InterfaceC0180a<Data> b;

    /* JADX INFO: renamed from: dh.a$a, reason: collision with other inner class name */
    public interface InterfaceC0180a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, AssetFileDescriptor>, InterfaceC0180a<AssetFileDescriptor> {
        private final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // dh.a.InterfaceC0180a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<Uri, AssetFileDescriptor> c(r rVar) {
            return new a(this.a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, InterfaceC0180a<InputStream> {
        private final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // dh.a.InterfaceC0180a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<Uri, InputStream> c(r rVar) {
            return new a(this.a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0180a<Data> interfaceC0180a) {
        this.a = assetManager;
        this.b = interfaceC0180a;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(Uri uri, int i, int i2, xg.h hVar) {
        return new n.a<>(new rh.d(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
