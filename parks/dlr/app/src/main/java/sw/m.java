package sw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<com.disney.wdpro.hawkeye.domain.pin.usecase.a> {
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final k module;
    private final tk0.j<ls.b> repositoryProvider;
    private final tk0.j<ks.a> ruleValidatorProvider;

    private m(k kVar, tk0.j<ks.a> jVar, tk0.j<ls.b> jVar2, tk0.j<MADispatchers> jVar3) {
        this.module = kVar;
        this.ruleValidatorProvider = jVar;
        this.repositoryProvider = jVar2;
        this.maDispatchersProvider = jVar3;
    }

    public static m a(k kVar, tk0.j<ks.a> jVar, tk0.j<ls.b> jVar2, tk0.j<MADispatchers> jVar3) {
        return new m(kVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.domain.pin.usecase.a c(k kVar, ks.a aVar, ls.b bVar, MADispatchers mADispatchers) {
        return (com.disney.wdpro.hawkeye.domain.pin.usecase.a) tk0.i.e(kVar.b(aVar, bVar, mADispatchers));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.pin.usecase.a get() {
        return c(this.module, (ks.a) this.ruleValidatorProvider.get(), (ls.b) this.repositoryProvider.get(), (MADispatchers) this.maDispatchersProvider.get());
    }
}
