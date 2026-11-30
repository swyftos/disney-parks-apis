package ea0;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class j implements fa0.b<i> {
    private final Provider<Context> a;
    private final Provider<na0.a> b;
    private final Provider<na0.a> c;

    public j(Provider<Context> provider, Provider<na0.a> provider2, Provider<na0.a> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    public static j a(Provider<Context> provider, Provider<na0.a> provider2, Provider<na0.a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, na0.a aVar, na0.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.a.get(), (na0.a) this.b.get(), (na0.a) this.c.get());
    }
}
