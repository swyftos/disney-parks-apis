package kw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<com.disney.wdpro.hawkeye.domain.mbp.update.repository.c> {
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<us.a> fileSystemDatasourceProvider;
    private final s module;
    private final jm0.j<us.c> networkDatasourceProvider;

    private u(s sVar, jm0.j<MADispatchers> jVar, jm0.j<us.a> jVar2, jm0.j<us.c> jVar3) {
        this.module = sVar;
        this.dispatchersProvider = jVar;
        this.fileSystemDatasourceProvider = jVar2;
        this.networkDatasourceProvider = jVar3;
    }

    public static u a(s sVar, jm0.j<MADispatchers> jVar, jm0.j<us.a> jVar2, jm0.j<us.c> jVar3) {
        return new u(sVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.repository.c c(s sVar, MADispatchers mADispatchers, us.a aVar, us.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.repository.c) jm0.i.e(sVar.b(mADispatchers, aVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.repository.c get() {
        return c(this.module, (MADispatchers) this.dispatchersProvider.get(), (us.a) this.fileSystemDatasourceProvider.get(), (us.c) this.networkDatasourceProvider.get());
    }
}
