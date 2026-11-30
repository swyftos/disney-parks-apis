package xv;

import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h1 implements dl0.e<MAFacilityRepository> {
    private final dl0.j<MAFacilityRepositoryImpl> implProvider;
    private final x0 module;

    private h1(x0 x0Var, dl0.j<MAFacilityRepositoryImpl> jVar) {
        this.module = x0Var;
        this.implProvider = jVar;
    }

    public static h1 a(x0 x0Var, dl0.j<MAFacilityRepositoryImpl> jVar) {
        return new h1(x0Var, jVar);
    }

    public static MAFacilityRepository c(x0 x0Var, MAFacilityRepositoryImpl mAFacilityRepositoryImpl) {
        return (MAFacilityRepository) dl0.i.e(x0Var.j(mAFacilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAFacilityRepository get() {
        return c(this.module, (MAFacilityRepositoryImpl) this.implProvider.get());
    }
}
