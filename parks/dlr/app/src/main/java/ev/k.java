package ev;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: classes31.dex */
public final class k implements tk0.e<hs.b> {
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> mbpTokensMapperProvider;
    private final i module;
    private final tk0.j<cu.m> productsResourceProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> tokensDaoProvider;

    private k(i iVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar, tk0.j<cu.m> jVar2, tk0.j<o> jVar3, tk0.j<ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> jVar4) {
        this.module = iVar;
        this.tokensDaoProvider = jVar;
        this.productsResourceProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.mbpTokensMapperProvider = jVar4;
    }

    public static k a(i iVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar, tk0.j<cu.m> jVar2, tk0.j<o> jVar3, tk0.j<ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> jVar4) {
        return new k(iVar, jVar, jVar2, jVar3, jVar4);
    }

    public static hs.b c(i iVar, com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, cu.m mVar, o oVar, ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> modelMapper) {
        return (hs.b) tk0.i.e(iVar.b(bVar, mVar, oVar, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hs.b get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.db.b) this.tokensDaoProvider.get(), (cu.m) this.productsResourceProvider.get(), (o) this.crashHelperProvider.get(), (ModelMapper) this.mbpTokensMapperProvider.get());
    }
}
