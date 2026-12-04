package M0;

import N0.C0574a;
import N0.G;
import android.os.Bundle;

/* JADX INFO: compiled from: RubySpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2833c = G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2834d = G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2836b;

    public f(String str, int i5) {
        this.f2835a = str;
        this.f2836b = i5;
    }

    public static f a(Bundle bundle) {
        return new f((String) C0574a.e(bundle.getString(f2833c)), bundle.getInt(f2834d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f2833c, this.f2835a);
        bundle.putInt(f2834d, this.f2836b);
        return bundle;
    }
}
