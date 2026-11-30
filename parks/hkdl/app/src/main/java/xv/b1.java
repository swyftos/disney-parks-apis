package xv;

import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b1 implements dl0.e<AuthInterceptorProvider> {
    private final dl0.j<nx.b> guestSwidProvider;
    private final x0 module;

    private b1(x0 x0Var, dl0.j<nx.b> jVar) {
        this.module = x0Var;
        this.guestSwidProvider = jVar;
    }

    public static b1 a(x0 x0Var, dl0.j<nx.b> jVar) {
        return new b1(x0Var, jVar);
    }

    public static AuthInterceptorProvider c(x0 x0Var, nx.b bVar) {
        return (AuthInterceptorProvider) dl0.i.e(x0Var.d(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthInterceptorProvider get() {
        return c(this.module, (nx.b) this.guestSwidProvider.get());
    }
}
