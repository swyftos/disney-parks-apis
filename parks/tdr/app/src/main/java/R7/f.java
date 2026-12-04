package R7;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;

/* JADX INFO: compiled from: EntryRequestLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f implements p015f7.d<e> {
    private final p042o7.b<CtokenShowEntryPrepareService> a;
    private final p042o7.b<CtokenShowEntryRequestService> b;
    private final p042o7.b<CtokenShowEntryUnprepareService> c;
    private final p042o7.b<CtokenEntryRequestFacilitiesService> d;

    public f(p042o7.b<CtokenShowEntryPrepareService> bVar, p042o7.b<CtokenShowEntryRequestService> bVar2, p042o7.b<CtokenShowEntryUnprepareService> bVar3, p042o7.b<CtokenEntryRequestFacilitiesService> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static f a(p042o7.b<CtokenShowEntryPrepareService> bVar, p042o7.b<CtokenShowEntryRequestService> bVar2, p042o7.b<CtokenShowEntryUnprepareService> bVar3, p042o7.b<CtokenEntryRequestFacilitiesService> bVar4) {
        return new f(bVar, bVar2, bVar3, bVar4);
    }

    public static e c(CtokenShowEntryPrepareService ctokenShowEntryPrepareService, CtokenShowEntryRequestService ctokenShowEntryRequestService, CtokenShowEntryUnprepareService ctokenShowEntryUnprepareService, CtokenEntryRequestFacilitiesService ctokenEntryRequestFacilitiesService) {
        return new e(ctokenShowEntryPrepareService, ctokenShowEntryRequestService, ctokenShowEntryUnprepareService, ctokenEntryRequestFacilitiesService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
