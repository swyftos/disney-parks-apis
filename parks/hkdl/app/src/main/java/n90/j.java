package n90;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements o90.b<i> {
    private final Provider<Context> a;
    private final Provider<w90.a> b;
    private final Provider<w90.a> c;

    public j(Provider<Context> provider, Provider<w90.a> provider2, Provider<w90.a> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    public static j a(Provider<Context> provider, Provider<w90.a> provider2, Provider<w90.a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, w90.a aVar, w90.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.a.get(), (w90.a) this.b.get(), (w90.a) this.c.get());
    }
}
