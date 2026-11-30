package rw;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b> {
    private final jm0.j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> mapperProvider;
    private final l module;
    private final jm0.j<ku.a> vasApiProvider;

    private p(l lVar, jm0.j<ku.a> jVar, jm0.j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> jVar2) {
        this.module = lVar;
        this.vasApiProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static p a(l lVar, jm0.j<ku.a> jVar, jm0.j<ModelMapper<su.o, HawkeyeMagicBandPlusDetails>> jVar2) {
        return new p(lVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b c(l lVar, ku.a aVar, ModelMapper<su.o, HawkeyeMagicBandPlusDetails> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b) jm0.i.e(lVar.d(aVar, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b get() {
        return c(this.module, (ku.a) this.vasApiProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
