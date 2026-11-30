package v10;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c0 implements dl0.e<b0> {
    private final dl0.j<s> deepLinkDispatcherProvider;
    private final dl0.j<v> dynamicDeepLinkProcessorProvider;
    private final dl0.j<a0> interceptorHandlerProvider;
    private final dl0.j<ep.v> performanceTrackingUtilProvider;

    private c0(dl0.j<s> jVar, dl0.j<ep.v> jVar2, dl0.j<a0> jVar3, dl0.j<v> jVar4) {
        this.deepLinkDispatcherProvider = jVar;
        this.performanceTrackingUtilProvider = jVar2;
        this.interceptorHandlerProvider = jVar3;
        this.dynamicDeepLinkProcessorProvider = jVar4;
    }

    public static c0 a(dl0.j<s> jVar, dl0.j<ep.v> jVar2, dl0.j<a0> jVar3, dl0.j<v> jVar4) {
        return new c0(jVar, jVar2, jVar3, jVar4);
    }

    public static b0 c(s sVar, ep.v vVar, a0 a0Var, v vVar2) {
        return new b0(sVar, vVar, a0Var, vVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((s) this.deepLinkDispatcherProvider.get(), (ep.v) this.performanceTrackingUtilProvider.get(), (a0) this.interceptorHandlerProvider.get(), (v) this.dynamicDeepLinkProcessorProvider.get());
    }
}
