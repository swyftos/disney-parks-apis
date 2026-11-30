package com.disney.wdpro.mmdp.data.repositories.content.manage.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory implements e<MmdpManagePassesDynamicContentToScreenContentModelMapper> {
    private final j<AssetUrlHelper> assetUrlHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpDeeplinkRepository> deeplinkRepositoryProvider;

    private MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory(j<MmdpDeeplinkRepository> jVar, j<o> jVar2, j<AssetUrlHelper> jVar3) {
        this.deeplinkRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.assetUrlHelperProvider = jVar3;
    }

    public static MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory create(j<MmdpDeeplinkRepository> jVar, j<o> jVar2, j<AssetUrlHelper> jVar3) {
        return new MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpManagePassesDynamicContentToScreenContentModelMapper newInstance(MmdpDeeplinkRepository mmdpDeeplinkRepository, o oVar, AssetUrlHelper assetUrlHelper) {
        return new MmdpManagePassesDynamicContentToScreenContentModelMapper(mmdpDeeplinkRepository, oVar, assetUrlHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesDynamicContentToScreenContentModelMapper m94get() {
        return newInstance((MmdpDeeplinkRepository) this.deeplinkRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (AssetUrlHelper) this.assetUrlHelperProvider.get());
    }
}
