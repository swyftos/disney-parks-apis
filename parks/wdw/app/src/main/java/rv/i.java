package rv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import su.GetBleTokensResponse;

/* JADX INFO: loaded from: classes37.dex */
public final class i implements jm0.e<ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>>> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> mbpTokensMapperProvider;
    private final h module;

    private i(h hVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> jVar) {
        this.module = hVar;
        this.mbpTokensMapperProvider = jVar;
    }

    public static i a(h hVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c> jVar) {
        return new i(hVar, jVar);
    }

    public static ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> c(h hVar, com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c cVar) {
        return (ModelMapper) jm0.i.e(hVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<GetBleTokensResponse, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.mapper.c) this.mbpTokensMapperProvider.get());
    }
}
