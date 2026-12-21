package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;

/* JADX INFO: compiled from: TpsTicketSelectModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F7 implements p022b7.d<TpsTicketSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D7 f37837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<TpsTicketSelectActivity> f37838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37839c;

    public F7(D7 d10, p139k7.b<TpsTicketSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37837a = d10;
        this.f37838b = bVar;
        this.f37839c = bVar2;
    }

    public static F7 a(D7 d10, p139k7.b<TpsTicketSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new F7(d10, bVar, bVar2);
    }

    public static TpsTicketSelectScreenStore c(D7 d10, TpsTicketSelectActivity tpsTicketSelectActivity, androidx.lifecycle.K.b bVar) {
        return (TpsTicketSelectScreenStore) p022b7.g.e(d10.b(tpsTicketSelectActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TpsTicketSelectScreenStore get() {
        return c(this.f37837a, this.f37838b.get(), this.f37839c.get());
    }
}
