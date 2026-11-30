package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.IssuePickupMaterialApi;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.IssuePickupMaterialApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideIssuePickupMaterialApiFactory implements e<IssuePickupMaterialApi> {
    private final j<IssuePickupMaterialApiImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideIssuePickupMaterialApiFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<IssuePickupMaterialApiImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideIssuePickupMaterialApiFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<IssuePickupMaterialApiImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideIssuePickupMaterialApiFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static IssuePickupMaterialApi provideIssuePickupMaterialApi(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, IssuePickupMaterialApiImpl issuePickupMaterialApiImpl) {
        return (IssuePickupMaterialApi) i.e(wasabiFoodPodOrderDetailModule.provideIssuePickupMaterialApi(issuePickupMaterialApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IssuePickupMaterialApi m336get() {
        return provideIssuePickupMaterialApi(this.module, (IssuePickupMaterialApiImpl) this.implProvider.get());
    }
}
