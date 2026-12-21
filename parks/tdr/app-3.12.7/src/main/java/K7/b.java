package K7;

import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import p022b7.d;

/* JADX INFO: compiled from: CreditLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements d<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<PaymentService> f4912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<VeriTransService> f4913b;

    public b(p139k7.b<PaymentService> bVar, p139k7.b<VeriTransService> bVar2) {
        this.f4912a = bVar;
        this.f4913b = bVar2;
    }

    public static b a(p139k7.b<PaymentService> bVar, p139k7.b<VeriTransService> bVar2) {
        return new b(bVar, bVar2);
    }

    public static a c(PaymentService paymentService, VeriTransService veriTransService) {
        return new a(paymentService, veriTransService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.f4912a.get(), this.f4913b.get());
    }
}
