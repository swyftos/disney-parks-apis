package p009a8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: MobileOrderLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g implements d<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<CtokenMobileOrderService> f14776a;

    public g(b<CtokenMobileOrderService> bVar) {
        this.f14776a = bVar;
    }

    public static g a(b<CtokenMobileOrderService> bVar) {
        return new g(bVar);
    }

    public static f c(CtokenMobileOrderService ctokenMobileOrderService) {
        return new f(ctokenMobileOrderService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.f14776a.get());
    }
}
