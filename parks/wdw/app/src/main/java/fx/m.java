package fx;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<com.disney.wdpro.hawkeye.domain.pin.usecase.a> {
    private final jm0.j<MADispatchers> maDispatchersProvider;
    private final k module;
    private final jm0.j<ys.b> repositoryProvider;
    private final jm0.j<xs.a> ruleValidatorProvider;

    private m(k kVar, jm0.j<xs.a> jVar, jm0.j<ys.b> jVar2, jm0.j<MADispatchers> jVar3) {
        this.module = kVar;
        this.ruleValidatorProvider = jVar;
        this.repositoryProvider = jVar2;
        this.maDispatchersProvider = jVar3;
    }

    public static m a(k kVar, jm0.j<xs.a> jVar, jm0.j<ys.b> jVar2, jm0.j<MADispatchers> jVar3) {
        return new m(kVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.pin.usecase.a c(k kVar, xs.a aVar, ys.b bVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.pin.usecase.a) jm0.i.e(kVar.b(aVar, bVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.pin.usecase.a get() {
        return c(this.module, (xs.a) this.ruleValidatorProvider.get(), (ys.b) this.repositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
