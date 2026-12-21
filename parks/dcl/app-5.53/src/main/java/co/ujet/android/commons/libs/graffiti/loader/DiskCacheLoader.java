package co.ujet.android.commons.libs.graffiti.loader;

import android.content.Context;
import android.graphics.Bitmap;
import co.ujet.android.commons.libs.graffiti.GraffitiUtil;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: DiskCacheLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/loader/DiskCacheLoader;", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "context", "Landroid/content/Context;", "source", "", "cacheKey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "load", "Ljava/io/File;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiskCacheLoader implements ImageLoader {
    private final String cacheKey;
    private final Context context;
    private final String source;

    public DiskCacheLoader(Context context, String str, String str2) {
        this.context = context;
        this.source = str;
        this.cacheKey = str2;
    }

    @Override // co.ujet.android.commons.libs.graffiti.loader.ImageLoader
    public File load() {
        GraffitiUtil graffitiUtil = GraffitiUtil.INSTANCE;
        String str = this.source;
        if (str == null) {
            return null;
        }
        Bitmap.CompressFormat compressFormat = graffitiUtil.getCompressFormat(str);
        Context context = this.context;
        File fileResolveFile = graffitiUtil.resolveFile(context != null ? context.getCacheDir() : null, this.cacheKey, compressFormat);
        if (fileResolveFile.exists()) {
            return fileResolveFile;
        }
        return null;
    }
}
