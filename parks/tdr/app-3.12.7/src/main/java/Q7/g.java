package Q7;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;

/* JADX INFO: compiled from: FacilityLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class g implements p022b7.d<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<FacilityService> f10138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FacilitiesService> f10139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<ETagFacilityService> f10140c;

    public g(p139k7.b<FacilityService> bVar, p139k7.b<FacilitiesService> bVar2, p139k7.b<ETagFacilityService> bVar3) {
        this.f10138a = bVar;
        this.f10139b = bVar2;
        this.f10140c = bVar3;
    }

    public static g a(p139k7.b<FacilityService> bVar, p139k7.b<FacilitiesService> bVar2, p139k7.b<ETagFacilityService> bVar3) {
        return new g(bVar, bVar2, bVar3);
    }

    public static f c(FacilityService facilityService, FacilitiesService facilitiesService, ETagFacilityService eTagFacilityService) {
        return new f(facilityService, facilitiesService, eTagFacilityService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.f10138a.get(), this.f10139b.get(), this.f10140c.get());
    }
}
