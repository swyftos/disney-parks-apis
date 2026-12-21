package A3;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f144b;

        a(Context context, String str) {
            this.f143a = context;
            this.f144b = str;
        }

        @Override // A3.d.a
        public File a() {
            File cacheDir = this.f143a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f144b != null ? new File(cacheDir, this.f144b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
