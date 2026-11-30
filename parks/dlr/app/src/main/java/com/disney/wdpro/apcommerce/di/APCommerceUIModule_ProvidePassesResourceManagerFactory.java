package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvidePassesResourceManagerFactory implements e<PassesResourceManager> {
    private final APCommerceUIModule module;
    private final j<CommercePassesRepository> repositoryProvider;

    private APCommerceUIModule_ProvidePassesResourceManagerFactory(APCommerceUIModule aPCommerceUIModule, j<CommercePassesRepository> jVar) {
        this.module = aPCommerceUIModule;
        this.repositoryProvider = jVar;
    }

    public static APCommerceUIModule_ProvidePassesResourceManagerFactory create(APCommerceUIModule aPCommerceUIModule, j<CommercePassesRepository> jVar) {
        return new APCommerceUIModule_ProvidePassesResourceManagerFactory(aPCommerceUIModule, jVar);
    }

    public static PassesResourceManager providePassesResourceManager(APCommerceUIModule aPCommerceUIModule, CommercePassesRepository commercePassesRepository) {
        return (PassesResourceManager) i.e(aPCommerceUIModule.providePassesResourceManager(commercePassesRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PassesResourceManager m204get() {
        return providePassesResourceManager(this.module, (CommercePassesRepository) this.repositoryProvider.get());
    }
}
