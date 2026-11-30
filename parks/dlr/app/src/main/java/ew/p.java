package ew;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes32.dex */
public final class p implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b> {
    private final tk0.j<ModelMapper<fu.o, HawkeyeMagicBandPlusDetails>> mapperProvider;
    private final l module;
    private final tk0.j<xt.a> vasApiProvider;

    private p(l lVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<fu.o, HawkeyeMagicBandPlusDetails>> jVar2) {
        this.module = lVar;
        this.vasApiProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static p a(l lVar, tk0.j<xt.a> jVar, tk0.j<ModelMapper<fu.o, HawkeyeMagicBandPlusDetails>> jVar2) {
        return new p(lVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b c(l lVar, xt.a aVar, ModelMapper<fu.o, HawkeyeMagicBandPlusDetails> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b) tk0.i.e(lVar.d(aVar, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b get() {
        return c(this.module, (xt.a) this.vasApiProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
