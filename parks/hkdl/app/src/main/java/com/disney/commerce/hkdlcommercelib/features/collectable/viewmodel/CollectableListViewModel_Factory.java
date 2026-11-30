package com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CollectableListViewModel_Factory implements e<CollectableListViewModel> {
    private final j<Context> applicationContextProvider;
    private final j<CollectableUseCase> collectableUseCaseProvider;
    private final j<HKDLCommonResourceManager> commonResourceManagerProvider;

    private CollectableListViewModel_Factory(j<Context> jVar, j<HKDLCommonResourceManager> jVar2, j<CollectableUseCase> jVar3) {
        this.applicationContextProvider = jVar;
        this.commonResourceManagerProvider = jVar2;
        this.collectableUseCaseProvider = jVar3;
    }

    public static CollectableListViewModel_Factory create(j<Context> jVar, j<HKDLCommonResourceManager> jVar2, j<CollectableUseCase> jVar3) {
        return new CollectableListViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static CollectableListViewModel newInstance(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, CollectableUseCase collectableUseCase) {
        return new CollectableListViewModel(context, hKDLCommonResourceManager, collectableUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CollectableListViewModel m169get() {
        return newInstance((Context) this.applicationContextProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (CollectableUseCase) this.collectableUseCaseProvider.get());
    }
}
