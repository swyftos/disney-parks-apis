package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t4 implements dl0.e<gs.h> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<gs.f> discoverySearchManagerProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<b30.j> geofencePolygonCoordinatesProvider;
    private final r4 module;
    private final dl0.j<gs.k> searchManagerProvider;
    private final dl0.j<y20.u> secretConfigProvider;

    private t4(r4 r4Var, dl0.j<bp.a> jVar, dl0.j<y20.u> jVar2, dl0.j<js.j> jVar3, dl0.j<gs.f> jVar4, dl0.j<gs.k> jVar5, dl0.j<b30.j> jVar6) {
        this.module = r4Var;
        this.appVersionUtilsProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.experienceRepositoryProvider = jVar3;
        this.discoverySearchManagerProvider = jVar4;
        this.searchManagerProvider = jVar5;
        this.geofencePolygonCoordinatesProvider = jVar6;
    }

    public static t4 a(r4 r4Var, dl0.j<bp.a> jVar, dl0.j<y20.u> jVar2, dl0.j<js.j> jVar3, dl0.j<gs.f> jVar4, dl0.j<gs.k> jVar5, dl0.j<b30.j> jVar6) {
        return new t4(r4Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static gs.h c(r4 r4Var, bp.a aVar, y20.u uVar, js.j jVar, gs.f fVar, gs.k kVar, b30.j jVar2) {
        return (gs.h) dl0.i.e(r4Var.b(aVar, uVar, jVar, fVar, kVar, jVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gs.h get() {
        return c(this.module, (bp.a) this.appVersionUtilsProvider.get(), (y20.u) this.secretConfigProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (gs.f) this.discoverySearchManagerProvider.get(), (gs.k) this.searchManagerProvider.get(), (b30.j) this.geofencePolygonCoordinatesProvider.get());
    }
}
