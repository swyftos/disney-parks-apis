package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1791q6 implements p015f7.d<TicketSelectScreenStore> {
    private final C1647a6 a;
    private final p042o7.b<RefactoredFastPassScreenStore> b;

    public C1791q6(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        this.a = c1647a6;
        this.b = bVar;
    }

    public static C1791q6 a(C1647a6 c1647a6, p042o7.b<RefactoredFastPassScreenStore> bVar) {
        return new C1791q6(c1647a6, bVar);
    }

    public static TicketSelectScreenStore c(C1647a6 c1647a6, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        return (TicketSelectScreenStore) p015f7.g.e(c1647a6.i(refactoredFastPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.a, this.b.get());
    }
}
