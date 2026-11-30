package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m extends x5.x {
    public final int j;
    public final String k;
    public final int l;
    public final androidx.media3.common.a m;
    public final int n;
    public final z6.d0.b o;
    final boolean p;

    private m(int i, Throwable th2, int i2) {
        this(i, th2, null, i2, null, -1, null, 4, null, false);
    }

    public static m d(Throwable th2, String str, int i, androidx.media3.common.a aVar, int i2, z6.d0.b bVar, boolean z, int i3) {
        if (aVar == null) {
            i2 = 4;
        }
        return new m(1, th2, null, i3, str, i, aVar, i2, bVar, z);
    }

    public static m e(IOException iOException, int i) {
        return new m(0, iOException, i);
    }

    public static m f(RuntimeException runtimeException, int i) {
        return new m(2, runtimeException, i);
    }

    private static String g(int i, String str, String str2, int i2, androidx.media3.common.a aVar, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i2 + ", format=" + aVar + ", format_supported=" + z5.t0.e0(i3);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    m c(z6.d0.b bVar) {
        return new m((String) z5.t0.i(getMessage()), getCause(), ((x5.x) this).a, this.j, this.k, this.l, this.m, this.n, bVar, ((x5.x) this).b, this.p);
    }

    private m(int i, Throwable th2, String str, int i2, String str2, int i3, androidx.media3.common.a aVar, int i4, z6.d0.b bVar, boolean z) {
        this(g(i, str, str2, i3, aVar, i4), th2, i2, i, str2, i3, aVar, i4, bVar, SystemClock.elapsedRealtime(), z);
    }

    private m(String str, Throwable th2, int i, int i2, String str2, int i3, androidx.media3.common.a aVar, int i4, z6.d0.b bVar, long j, boolean z) {
        super(str, th2, i, Bundle.EMPTY, j);
        com.google.common.base.p.d(!z || i2 == 1);
        com.google.common.base.p.d(th2 != null || i2 == 3);
        this.j = i2;
        this.k = str2;
        this.l = i3;
        this.m = aVar;
        this.n = i4;
        this.o = bVar;
        this.p = z;
    }
}
