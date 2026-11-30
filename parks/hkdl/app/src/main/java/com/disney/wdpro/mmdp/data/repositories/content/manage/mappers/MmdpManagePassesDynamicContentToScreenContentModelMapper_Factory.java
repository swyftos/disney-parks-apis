package com.disney.wdpro.mmdp.data.repositories.content.manage.mappers;

import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory implements e<MmdpManagePassesDynamicContentToScreenContentModelMapper> {
    private final j<AssetUrlHelper> assetUrlHelperProvider;
    private final j<n> crashHelperProvider;
    private final j<MmdpDeeplinkRepository> deeplinkRepositoryProvider;

    private MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory(j<MmdpDeeplinkRepository> jVar, j<n> jVar2, j<AssetUrlHelper> jVar3) {
        this.deeplinkRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.assetUrlHelperProvider = jVar3;
    }

    public static MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory create(j<MmdpDeeplinkRepository> jVar, j<n> jVar2, j<AssetUrlHelper> jVar3) {
        return new MmdpManagePassesDynamicContentToScreenContentModelMapper_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpManagePassesDynamicContentToScreenContentModelMapper newInstance(MmdpDeeplinkRepository mmdpDeeplinkRepository, n nVar, AssetUrlHelper assetUrlHelper) {
        return new MmdpManagePassesDynamicContentToScreenContentModelMapper(mmdpDeeplinkRepository, nVar, assetUrlHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesDynamicContentToScreenContentModelMapper m94get() {
        return newInstance((MmdpDeeplinkRepository) this.deeplinkRepositoryProvider.get(), (n) this.crashHelperProvider.get(), (AssetUrlHelper) this.assetUrlHelperProvider.get());
    }
}
