package T7;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;

/* JADX INFO: compiled from: FacilityLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class g implements p015f7.d<f> {
    private final p042o7.b<FacilityService> a;
    private final p042o7.b<FacilitiesService> b;
    private final p042o7.b<ETagFacilityService> c;

    public g(p042o7.b<FacilityService> bVar, p042o7.b<FacilitiesService> bVar2, p042o7.b<ETagFacilityService> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static g a(p042o7.b<FacilityService> bVar, p042o7.b<FacilitiesService> bVar2, p042o7.b<ETagFacilityService> bVar3) {
        return new g(bVar, bVar2, bVar3);
    }

    public static f c(FacilityService facilityService, FacilitiesService facilitiesService, ETagFacilityService eTagFacilityService) {
        return new f(facilityService, facilitiesService, eTagFacilityService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.a.get(), this.b.get(), this.c.get());
    }
}
