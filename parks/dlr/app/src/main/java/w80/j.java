package w80;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class j implements x80.b<i> {
    private final Provider<Context> a;
    private final Provider<f90.a> b;
    private final Provider<f90.a> c;

    public j(Provider<Context> provider, Provider<f90.a> provider2, Provider<f90.a> provider3) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    public static j a(Provider<Context> provider, Provider<f90.a> provider2, Provider<f90.a> provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, f90.a aVar, f90.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.a.get(), (f90.a) this.b.get(), (f90.a) this.c.get());
    }
}
