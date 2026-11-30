package ah;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a<Data> implements o<Uri, Data> {
    private static final int c = 22;
    private final AssetManager a;
    private final InterfaceC0008a<Data> b;

    /* JADX INFO: renamed from: ah.a$a, reason: collision with other inner class name */
    public interface InterfaceC0008a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC0008a<AssetFileDescriptor> {
        private final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // ah.a.InterfaceC0008a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Uri, AssetFileDescriptor> e(s sVar) {
            return new a(this.a, this);
        }
    }

    public static class c implements p<Uri, InputStream>, InterfaceC0008a<InputStream> {
        private final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // ah.a.InterfaceC0008a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Uri, InputStream> e(s sVar) {
            return new a(this.a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0008a<Data> interfaceC0008a) {
        this.a = assetManager;
        this.b = interfaceC0008a;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(Uri uri, int i, int i2, ug.i iVar) {
        return new o.a<>(new oh.d(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
