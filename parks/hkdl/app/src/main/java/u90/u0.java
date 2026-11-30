package u90;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class u0 implements o90.b<t0> {
    private final Provider<Context> a;
    private final Provider<String> b;
    private final Provider<Integer> c;

    public u0(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    public static u0 a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new u0(provider, provider2, provider3);
    }

    public static t0 c(Context context, String str, int i) {
        return new t0(context, str, i);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 get() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }
}
