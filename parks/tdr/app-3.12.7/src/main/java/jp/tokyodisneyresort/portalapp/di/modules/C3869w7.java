package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketDetailScreenModule_ProvideAsyncTicketDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3869w7 implements p022b7.d<TicketDetailScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3860v7 f38348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<TicketDetailActivity> f38349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38350c;

    public C3869w7(C3860v7 c3860v7, p139k7.b<TicketDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38348a = c3860v7;
        this.f38349b = bVar;
        this.f38350c = bVar2;
    }

    public static C3869w7 a(C3860v7 c3860v7, p139k7.b<TicketDetailActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3869w7(c3860v7, bVar, bVar2);
    }

    public static TicketDetailScreenStore c(C3860v7 c3860v7, TicketDetailActivity ticketDetailActivity, androidx.lifecycle.K.b bVar) {
        return (TicketDetailScreenStore) p022b7.g.e(c3860v7.a(ticketDetailActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketDetailScreenStore get() {
        return c(this.f38348a, this.f38349b.get(), this.f38350c.get());
    }
}
