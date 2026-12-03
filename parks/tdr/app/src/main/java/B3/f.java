package B3;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f250b;

        a(Context context, String str) {
            this.f249a = context;
            this.f250b = str;
        }

        @Override // B3.d.a
        public File a() {
            File cacheDir = this.f249a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f250b != null ? new File(cacheDir, this.f250b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j5) {
        super(new a(context, str), j5);
    }
}
