package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;

/* JADX INFO: compiled from: TicketQRScanScreenModule_ProvideTicketQRScanScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class z7 implements p015f7.d<TicketQRScanScreenStore> {
    private final C1854x7 a;
    private final p042o7.b<TicketQRScanActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public z7(C1854x7 c1854x7, p042o7.b<TicketQRScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1854x7;
        this.b = bVar;
        this.c = bVar2;
    }

    public static z7 a(C1854x7 c1854x7, p042o7.b<TicketQRScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new z7(c1854x7, bVar, bVar2);
    }

    public static TicketQRScanScreenStore c(C1854x7 c1854x7, TicketQRScanActivity ticketQRScanActivity, androidx.lifecycle.K.b bVar) {
        return (TicketQRScanScreenStore) p015f7.g.e(c1854x7.b(ticketQRScanActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketQRScanScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
