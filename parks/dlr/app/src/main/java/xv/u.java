package xv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class u implements tk0.e<com.disney.wdpro.hawkeye.domain.mbp.update.repository.c> {
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<gs.a> fileSystemDatasourceProvider;
    private final s module;
    private final tk0.j<gs.c> networkDatasourceProvider;

    private u(s sVar, tk0.j<MADispatchers> jVar, tk0.j<gs.a> jVar2, tk0.j<gs.c> jVar3) {
        this.module = sVar;
        this.dispatchersProvider = jVar;
        this.fileSystemDatasourceProvider = jVar2;
        this.networkDatasourceProvider = jVar3;
    }

    public static u a(s sVar, tk0.j<MADispatchers> jVar, tk0.j<gs.a> jVar2, tk0.j<gs.c> jVar3) {
        return new u(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.repository.c c(s sVar, MADispatchers mADispatchers, gs.a aVar, gs.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.repository.c) tk0.i.e(sVar.b(mADispatchers, aVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.repository.c get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (gs.a) this.fileSystemDatasourceProvider.get(), (gs.c) this.networkDatasourceProvider.get());
    }
}
