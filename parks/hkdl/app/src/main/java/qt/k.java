package qt;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<com.google.common.base.m<l>> facilityTypeOverridingResolverProvider;
    private final dl0.j<List<au.w>> facilityTypesProvider;

    private k(dl0.j<List<au.w>> jVar, dl0.j<com.google.common.base.m<l>> jVar2) {
        this.facilityTypesProvider = jVar;
        this.facilityTypeOverridingResolverProvider = jVar2;
    }

    public static k a(dl0.j<List<au.w>> jVar, dl0.j<com.google.common.base.m<l>> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(List<au.w> list, com.google.common.base.m<l> mVar) {
        return new j(list, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((List) this.facilityTypesProvider.get(), (com.google.common.base.m) this.facilityTypeOverridingResolverProvider.get());
    }
}
