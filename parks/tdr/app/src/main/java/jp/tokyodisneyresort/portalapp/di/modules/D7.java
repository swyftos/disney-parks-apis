package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;

/* JADX INFO: compiled from: TpsTicketSelectModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D7 implements p015f7.d<TpsTicketSelectScreenStore> {
    private final B7 a;
    private final p042o7.b<TpsTicketSelectActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public D7(B7 b9, p042o7.b<TpsTicketSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = b9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static D7 a(B7 b9, p042o7.b<TpsTicketSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new D7(b9, bVar, bVar2);
    }

    public static TpsTicketSelectScreenStore c(B7 b9, TpsTicketSelectActivity tpsTicketSelectActivity, androidx.lifecycle.K.b bVar) {
        return (TpsTicketSelectScreenStore) p015f7.g.e(b9.b(tpsTicketSelectActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TpsTicketSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
