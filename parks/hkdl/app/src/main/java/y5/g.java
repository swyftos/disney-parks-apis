package y5;

import android.os.Bundle;
import com.google.common.base.p;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f24029c = t0.F0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24030d = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24032b;

    public g(String str, int i6) {
        this.f24031a = str;
        this.f24032b = i6;
    }

    public static g a(Bundle bundle) {
        return new g((String) p.s(bundle.getString(f24029c)), bundle.getInt(f24030d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f24029c, this.f24031a);
        bundle.putInt(f24030d, this.f24032b);
        return bundle;
    }
}
