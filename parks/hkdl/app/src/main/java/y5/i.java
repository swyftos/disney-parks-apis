package y5;

import android.os.Bundle;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24033d = t0.F0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24034e = t0.F0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24035f = t0.F0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24038c;

    public i(int i6, int i7, int i8) {
        this.f24036a = i6;
        this.f24037b = i7;
        this.f24038c = i8;
    }

    public static i a(Bundle bundle) {
        return new i(bundle.getInt(f24033d), bundle.getInt(f24034e), bundle.getInt(f24035f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f24033d, this.f24036a);
        bundle.putInt(f24034e, this.f24037b);
        bundle.putInt(f24035f, this.f24038c);
        return bundle;
    }
}
