package y5;

import android.os.Bundle;
import com.google.common.base.p;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24039b = t0.F0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24040a;

    public j(String str) {
        this.f24040a = str;
    }

    public static j a(Bundle bundle) {
        return new j((String) p.s(bundle.getString(f24039b)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f24039b, this.f24040a);
        return bundle;
    }
}
