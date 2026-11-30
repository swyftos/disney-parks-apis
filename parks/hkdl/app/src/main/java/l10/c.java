package l10;

import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements e<b> {
    private final j<a.InterfaceC0053a> dashboardDasServiceProvider;
    private final j<l0> ioDispatcherProvider;

    private c(j<a.InterfaceC0053a> jVar, j<l0> jVar2) {
        this.dashboardDasServiceProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static c a(j<a.InterfaceC0053a> jVar, j<l0> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(a.InterfaceC0053a interfaceC0053a, l0 l0Var) {
        return new b(interfaceC0053a, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((a.InterfaceC0053a) this.dashboardDasServiceProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
