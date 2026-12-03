package i8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;

/* JADX INFO: compiled from: PriorityPassLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i implements p015f7.d<h> {
    private final p042o7.b<CtokenPriorityPassService> a;

    public i(p042o7.b<CtokenPriorityPassService> bVar) {
        this.a = bVar;
    }

    public static i a(p042o7.b<CtokenPriorityPassService> bVar) {
        return new i(bVar);
    }

    public static h c(CtokenPriorityPassService ctokenPriorityPassService) {
        return new h(ctokenPriorityPassService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.a.get());
    }
}
