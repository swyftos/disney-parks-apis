package xv;

import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class v1 implements dl0.e<LocationRegionsEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final s1 module;

    private v1(s1 s1Var, dl0.j<jw.f> jVar) {
        this.module = s1Var;
        this.environmentProvider = jVar;
    }

    public static v1 a(s1 s1Var, dl0.j<jw.f> jVar) {
        return new v1(s1Var, jVar);
    }

    public static LocationRegionsEnvironment c(s1 s1Var, jw.f fVar) {
        return (LocationRegionsEnvironment) dl0.i.e(s1Var.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
