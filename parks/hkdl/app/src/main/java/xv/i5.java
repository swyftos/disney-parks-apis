package xv;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import com.disney.wdpro.service.business.CastAsGuestApiClientImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i5 implements dl0.e<CastAsGuestApiClient> {
    private final dl0.j<CastAsGuestApiClientImpl> castAsGuestApiClientProvider;
    private final e5 module;
    private final dl0.j<ProxyFactory> proxyFactoryProvider;

    private i5(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<CastAsGuestApiClientImpl> jVar2) {
        this.module = e5Var;
        this.proxyFactoryProvider = jVar;
        this.castAsGuestApiClientProvider = jVar2;
    }

    public static i5 a(e5 e5Var, dl0.j<ProxyFactory> jVar, dl0.j<CastAsGuestApiClientImpl> jVar2) {
        return new i5(e5Var, jVar, jVar2);
    }

    public static CastAsGuestApiClient c(e5 e5Var, ProxyFactory proxyFactory, CastAsGuestApiClientImpl castAsGuestApiClientImpl) {
        return (CastAsGuestApiClient) dl0.i.e(e5Var.d(proxyFactory, castAsGuestApiClientImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CastAsGuestApiClient get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CastAsGuestApiClientImpl) this.castAsGuestApiClientProvider.get());
    }
}
