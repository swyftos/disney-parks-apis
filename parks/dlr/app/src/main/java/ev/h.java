package ev;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: classes31.dex */
public final class h implements tk0.e<ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> mbpTokensMapperProvider;
    private final g module;

    private h(g gVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> jVar) {
        this.module = gVar;
        this.mbpTokensMapperProvider = jVar;
    }

    public static h a(g gVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> jVar) {
        return new h(gVar, jVar);
    }

    public static ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> c(g gVar, com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c cVar) {
        return (ModelMapper) tk0.i.e(gVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c) this.mbpTokensMapperProvider.get());
    }
}
