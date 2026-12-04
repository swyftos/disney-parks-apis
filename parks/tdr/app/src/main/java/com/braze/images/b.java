package com.braze.images;

import android.graphics.Bitmap;
import android.util.LruCache;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends LruCache {
    public b(int i5) {
        super(i5);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        t.f((String) obj, "key");
        t.f(bitmap, "image");
        return bitmap.getByteCount();
    }
}
