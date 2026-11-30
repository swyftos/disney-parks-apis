package com.disney.wdpro.photopasslib.ezprint.ui;

import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EZPrintsUrlViewModel_Factory implements e<EZPrintsUrlViewModel> {
    private final j<CoroutineContext> coroutineCtxProvider;
    private final j<EZPrintsUrlManager> ezPrintsUrlManagerProvider;

    private EZPrintsUrlViewModel_Factory(j<EZPrintsUrlManager> jVar, j<CoroutineContext> jVar2) {
        this.ezPrintsUrlManagerProvider = jVar;
        this.coroutineCtxProvider = jVar2;
    }

    public static EZPrintsUrlViewModel_Factory create(j<EZPrintsUrlManager> jVar, j<CoroutineContext> jVar2) {
        return new EZPrintsUrlViewModel_Factory(jVar, jVar2);
    }

    public static EZPrintsUrlViewModel newInstance(EZPrintsUrlManager eZPrintsUrlManager, CoroutineContext coroutineContext) {
        return new EZPrintsUrlViewModel(eZPrintsUrlManager, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EZPrintsUrlViewModel m221get() {
        return newInstance((EZPrintsUrlManager) this.ezPrintsUrlManagerProvider.get(), (CoroutineContext) this.coroutineCtxProvider.get());
    }
}
