package g6;

import android.os.Bundle;
import com.google.common.base.s;
import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g implements f {
    private static final String c = q0.F0(0);
    private static final String d = q0.F0(1);
    public final String a;
    public final int b;

    public g(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static g a(Bundle bundle) {
        return new g((String) s.s(bundle.getString(c)), bundle.getInt(d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(c, this.a);
        bundle.putInt(d, this.b);
        return bundle;
    }
}
