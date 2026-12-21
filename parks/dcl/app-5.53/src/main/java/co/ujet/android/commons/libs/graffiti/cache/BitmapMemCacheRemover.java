package co.ujet.android.commons.libs.graffiti.cache;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapMemCacheRemover.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/cache/BitmapMemCacheRemover;", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapCache;", "cacheKey", "", "(Ljava/lang/String;)V", "cache", "", "bitmap", "Landroid/graphics/Bitmap;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BitmapMemCacheRemover implements BitmapCache {
    private final String cacheKey;

    public BitmapMemCacheRemover(String str) {
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        this.cacheKey = str;
    }

    @Override // co.ujet.android.commons.libs.graffiti.cache.BitmapCache
    public boolean cache(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BitmapMemCache.INSTANCE.remove(this.cacheKey);
        return true;
    }
}
