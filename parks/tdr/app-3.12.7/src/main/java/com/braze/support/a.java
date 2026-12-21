package com.braze.support;

import android.graphics.Bitmap;
import java.util.Map;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f24836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f24837b;

    public a() {
        this.f24836a = null;
        this.f24837b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return C4448t.a(this.f24836a, aVar.f24836a) && C4448t.a(this.f24837b, aVar.f24837b);
    }

    public final int hashCode() {
        Bitmap bitmap = this.f24836a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Map map = this.f24837b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BitmapAndHeaders(bitmap=" + this.f24836a + ", headers=" + this.f24837b + ")";
    }

    public a(Bitmap bitmap, Map map) {
        this.f24836a = bitmap;
        this.f24837b = map;
    }
}
