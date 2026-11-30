package com.snap.camerakit.internal;

import android.net.Uri;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fi4 {
    public final Uri a;
    public final int b;
    public final byte[] c;
    public final Map d;
    public final long e;
    public final long f;
    public final int g;

    static {
        n26.a("goog.exo.datasource");
    }

    public fi4(Uri uri, int i, byte[] bArr, Map map, long j, long j2, int i2) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j2 <= 0 && j2 != -1) {
            throw new IllegalArgumentException();
        }
        this.a = uri;
        this.b = i;
        this.c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.d = Collections.unmodifiableMap(new HashMap(map));
        this.e = j;
        this.f = j2;
        this.g = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i = this.b;
        if (i == 1) {
            str = HybridContentServer.WebRequestMethodType.GET;
        } else if (i == 2) {
            str = HybridContentServer.WebRequestMethodType.POST;
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = HybridContentServer.WebRequestMethodType.HEAD;
        }
        sb.append(str);
        sb.append(Constants.SINGLE_SPACE);
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", null, ");
        sb.append(this.g);
        sb.append("]");
        return sb.toString();
    }
}
