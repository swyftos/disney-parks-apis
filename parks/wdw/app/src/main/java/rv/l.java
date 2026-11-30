package rv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import su.GetBleTokensResponse;

/* JADX INFO: loaded from: classes37.dex */
public final class l implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.repository.b> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> mbpTokensMapperProvider;
    private final j module;
    private final jm0.j<pu.m> productsResourceProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> tokensDaoProvider;

    private l(j jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar2, jm0.j<pu.m> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> jVar5) {
        this.module = jVar;
        this.tokensDaoProvider = jVar2;
        this.productsResourceProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.mbpTokensMapperProvider = jVar5;
    }

    public static l a(j jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> jVar2, jm0.j<pu.m> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> jVar5) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.repository.b c(j jVar, com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, pu.m mVar, com.disney.wdpro.analytics.o oVar, ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.repository.b) jm0.i.e(jVar.b(bVar, mVar, oVar, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.repository.b get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.db.b) this.tokensDaoProvider.get(), (pu.m) this.productsResourceProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (ModelMapper) this.mbpTokensMapperProvider.get());
    }
}
