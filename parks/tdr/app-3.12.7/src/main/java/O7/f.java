package O7;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;

/* JADX INFO: compiled from: EntryRequestLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f implements p022b7.d<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<CtokenShowEntryPrepareService> f9524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<CtokenShowEntryRequestService> f9525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<CtokenShowEntryUnprepareService> f9526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<CtokenEntryRequestFacilitiesService> f9527d;

    public f(p139k7.b<CtokenShowEntryPrepareService> bVar, p139k7.b<CtokenShowEntryRequestService> bVar2, p139k7.b<CtokenShowEntryUnprepareService> bVar3, p139k7.b<CtokenEntryRequestFacilitiesService> bVar4) {
        this.f9524a = bVar;
        this.f9525b = bVar2;
        this.f9526c = bVar3;
        this.f9527d = bVar4;
    }

    public static f a(p139k7.b<CtokenShowEntryPrepareService> bVar, p139k7.b<CtokenShowEntryRequestService> bVar2, p139k7.b<CtokenShowEntryUnprepareService> bVar3, p139k7.b<CtokenEntryRequestFacilitiesService> bVar4) {
        return new f(bVar, bVar2, bVar3, bVar4);
    }

    public static e c(CtokenShowEntryPrepareService ctokenShowEntryPrepareService, CtokenShowEntryRequestService ctokenShowEntryRequestService, CtokenShowEntryUnprepareService ctokenShowEntryUnprepareService, CtokenEntryRequestFacilitiesService ctokenEntryRequestFacilitiesService) {
        return new e(ctokenShowEntryPrepareService, ctokenShowEntryRequestService, ctokenShowEntryUnprepareService, ctokenEntryRequestFacilitiesService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c(this.f9524a.get(), this.f9525b.get(), this.f9526c.get(), this.f9527d.get());
    }
}
