package N7;

import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import p015f7.d;

/* JADX INFO: compiled from: CreditLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b implements d<a> {
    private final p042o7.b<PaymentService> a;
    private final p042o7.b<VeriTransService> b;

    public b(p042o7.b<PaymentService> bVar, p042o7.b<VeriTransService> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static b a(p042o7.b<PaymentService> bVar, p042o7.b<VeriTransService> bVar2) {
        return new b(bVar, bVar2);
    }

    public static a c(PaymentService paymentService, VeriTransService veriTransService) {
        return new a(paymentService, veriTransService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.a.get(), this.b.get());
    }
}
