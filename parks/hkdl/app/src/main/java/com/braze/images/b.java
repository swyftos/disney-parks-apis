package com.braze.images;

import android.graphics.Bitmap;
import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends LruCache {
    public b(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "key");
        Intrinsics.checkNotNullParameter(bitmap, "image");
        return bitmap.getByteCount();
    }
}
