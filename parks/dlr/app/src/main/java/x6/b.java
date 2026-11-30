package x6;

import android.net.Uri;
import h6.q0;
import j6.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    public static j a(int i) {
        return new j(Uri.parse(q0.G("%s:%d", "rtp://0.0.0.0", Integer.valueOf(i))));
    }
}
