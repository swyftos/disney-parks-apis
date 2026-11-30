package nw;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a> assetMapToAssetDataMapperProvider;

    private b(j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a> jVar) {
        this.assetMapToAssetDataMapperProvider = jVar;
    }

    public static b a(j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a) this.assetMapToAssetDataMapperProvider.get());
    }
}
