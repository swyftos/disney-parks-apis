package M0;

import N0.G;
import android.os.Bundle;

/* JADX INFO: compiled from: TextEmphasisSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2837d = G.y0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2838e = G.y0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2839f = G.y0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2842c;

    public h(int i5, int i6, int i7) {
        this.f2840a = i5;
        this.f2841b = i6;
        this.f2842c = i7;
    }

    public static h a(Bundle bundle) {
        return new h(bundle.getInt(f2837d), bundle.getInt(f2838e), bundle.getInt(f2839f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f2837d, this.f2840a);
        bundle.putInt(f2838e, this.f2841b);
        bundle.putInt(f2839f, this.f2842c);
        return bundle;
    }
}
