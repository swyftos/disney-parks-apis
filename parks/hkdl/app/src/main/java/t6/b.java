package t6;

import android.net.Uri;
import c6.k;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static k a(int i) {
        return new k(Uri.parse(t0.G("%s:%d", new Object[]{"rtp://0.0.0.0", Integer.valueOf(i)})));
    }
}
