package g6;

import android.os.Bundle;
import com.google.common.base.s;
import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j {
    private static final String b = q0.F0(0);
    public final String a;

    public j(String str) {
        this.a = str;
    }

    public static j a(Bundle bundle) {
        return new j((String) s.s(bundle.getString(b)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(b, this.a);
        return bundle;
    }
}
