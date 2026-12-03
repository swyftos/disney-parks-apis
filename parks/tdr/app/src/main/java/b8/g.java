package b8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;

/* JADX INFO: compiled from: MobileOrderLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class g implements p015f7.d<f> {
    private final p042o7.b<CtokenMobileOrderService> a;

    public g(p042o7.b<CtokenMobileOrderService> bVar) {
        this.a = bVar;
    }

    public static g a(p042o7.b<CtokenMobileOrderService> bVar) {
        return new g(bVar);
    }

    public static f c(CtokenMobileOrderService ctokenMobileOrderService) {
        return new f(ctokenMobileOrderService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.a.get());
    }
}
