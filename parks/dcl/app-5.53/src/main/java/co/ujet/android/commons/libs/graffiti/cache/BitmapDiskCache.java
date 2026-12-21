package co.ujet.android.commons.libs.graffiti.cache;

import android.content.Context;
import android.graphics.Bitmap;
import co.ujet.android.commons.libs.graffiti.GraffitiUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapDiskCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/cache/BitmapDiskCache;", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapCache;", "context", "Landroid/content/Context;", "source", "", "cacheKey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "cache", "", "bitmap", "Landroid/graphics/Bitmap;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BitmapDiskCache implements BitmapCache {
    private final String cacheKey;
    private final Context context;
    private final String source;

    public BitmapDiskCache(Context context, String str, String str2) {
        this.context = context;
        this.source = str;
        this.cacheKey = str2;
    }

    @Override // co.ujet.android.commons.libs.graffiti.cache.BitmapCache
    public boolean cache(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        GraffitiUtil graffitiUtil = GraffitiUtil.INSTANCE;
        String str = this.source;
        if (str == null) {
            return false;
        }
        Bitmap.CompressFormat compressFormat = graffitiUtil.getCompressFormat(str);
        Context context = this.context;
        File fileResolveFile = graffitiUtil.resolveFile(context != null ? context.getCacheDir() : null, this.cacheKey, compressFormat);
        return !fileResolveFile.exists() && graffitiUtil.writeFile(bitmap, fileResolveFile, compressFormat, 100);
    }
}
