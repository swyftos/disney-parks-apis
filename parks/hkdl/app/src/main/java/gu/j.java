package gu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<ps.a> extraMagicHoursAnalyticsProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private j(dl0.j<ps.a> jVar, dl0.j<js.j> jVar2, dl0.j<bp.l> jVar3) {
        this.extraMagicHoursAnalyticsProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static j a(dl0.j<ps.a> jVar, dl0.j<js.j> jVar2, dl0.j<bp.l> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(ps.a aVar, js.j jVar) {
        return new i(aVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        i iVarC = c((ps.a) this.extraMagicHoursAnalyticsProvider.get(), (js.j) this.experienceRepositoryProvider.get());
        k.a(iVarC, (bp.l) this.glueTextUtilProvider.get());
        return iVarC;
    }
}
