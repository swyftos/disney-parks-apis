package ev;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: classes31.dex */
public final class b implements tk0.e<tq.b<xq.a.b.a>> {
    private final tk0.j<tq.b<xq.a>> configurationRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final a module;

    private b(a aVar, tk0.j<tq.b<xq.a>> jVar, tk0.j<o> jVar2) {
        this.module = aVar;
        this.configurationRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static b a(a aVar, tk0.j<tq.b<xq.a>> jVar, tk0.j<o> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static tq.b<xq.a.b.a> c(a aVar, tq.b<xq.a> bVar, o oVar) {
        return (tq.b) tk0.i.e(aVar.a(bVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<xq.a.b.a> get() {
        return c(this.module, (tq.b) this.configurationRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
