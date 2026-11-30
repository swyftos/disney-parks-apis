package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCardInfoManager_Factory implements tk0.e<ResortCardInfoManager> {
    private final j<AccessManager> accessManagerProvider;
    private final j<Executor> executorProvider;
    private final j<ResortStaticContentRepository> resortStaticContentRepositoryProvider;

    private ResortCardInfoManager_Factory(j<ResortStaticContentRepository> jVar, j<AccessManager> jVar2, j<Executor> jVar3) {
        this.resortStaticContentRepositoryProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static ResortCardInfoManager_Factory create(j<ResortStaticContentRepository> jVar, j<AccessManager> jVar2, j<Executor> jVar3) {
        return new ResortCardInfoManager_Factory(jVar, jVar2, jVar3);
    }

    public static ResortCardInfoManager newInstance(ResortStaticContentRepository resortStaticContentRepository, AccessManager accessManager, Executor executor) {
        return new ResortCardInfoManager(resortStaticContentRepository, accessManager, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardInfoManager m33get() {
        return newInstance((ResortStaticContentRepository) this.resortStaticContentRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get(), (Executor) this.executorProvider.get());
    }
}
