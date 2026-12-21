package L0;

import M0.C1466a;
import M0.G;
import android.os.Bundle;

/* JADX INFO: compiled from: RubySpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5156c = G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5157d = G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5159b;

    public f(String str, int i10) {
        this.f5158a = str;
        this.f5159b = i10;
    }

    public static f a(Bundle bundle) {
        return new f((String) C1466a.e(bundle.getString(f5156c)), bundle.getInt(f5157d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f5156c, this.f5158a);
        bundle.putInt(f5157d, this.f5159b);
        return bundle;
    }
}
