package L0;

import M0.G;
import android.os.Bundle;

/* JADX INFO: compiled from: TextEmphasisSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5160d = G.y0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5161e = G.y0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f5162f = G.y0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5165c;

    public h(int i10, int i11, int i12) {
        this.f5163a = i10;
        this.f5164b = i11;
        this.f5165c = i12;
    }

    public static h a(Bundle bundle) {
        return new h(bundle.getInt(f5160d), bundle.getInt(f5161e), bundle.getInt(f5162f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f5160d, this.f5163a);
        bundle.putInt(f5161e, this.f5164b);
        bundle.putInt(f5162f, this.f5165c);
        return bundle;
    }
}
