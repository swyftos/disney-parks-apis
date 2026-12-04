package com.braze.support;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f15358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f15359b;

    public a() {
        this.f15358a = null;
        this.f15359b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f15358a, aVar.f15358a) && t.a(this.f15359b, aVar.f15359b);
    }

    public final int hashCode() {
        Bitmap bitmap = this.f15358a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Map map = this.f15359b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BitmapAndHeaders(bitmap=" + this.f15358a + ", headers=" + this.f15359b + ")";
    }

    public a(Bitmap bitmap, Map map) {
        this.f15358a = bitmap;
        this.f15359b = map;
    }
}
