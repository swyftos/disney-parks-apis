package rs;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class b implements e<a> {
    private final j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> assetMapperProvider;
    private final j<o> crashHelperProvider;

    private b(j<o> jVar, j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetMapperProvider = jVar2;
    }

    public static b a(j<o> jVar, j<ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData>> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(o oVar, ModelMapper<su.b, HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData> modelMapper) {
        return new a(oVar, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((o) this.crashHelperProvider.get(), (ModelMapper) this.assetMapperProvider.get());
    }
}
