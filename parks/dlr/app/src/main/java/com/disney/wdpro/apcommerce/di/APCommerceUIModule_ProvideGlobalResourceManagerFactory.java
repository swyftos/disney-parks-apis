package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideGlobalResourceManagerFactory implements e<GlobalResourceManager> {
    private final j<a> appVersionUtilsProvider;
    private final APCommerceUIModule module;
    private final j<CommerceGlobalRepository> repositoryProvider;

    private APCommerceUIModule_ProvideGlobalResourceManagerFactory(APCommerceUIModule aPCommerceUIModule, j<CommerceGlobalRepository> jVar, j<a> jVar2) {
        this.module = aPCommerceUIModule;
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static APCommerceUIModule_ProvideGlobalResourceManagerFactory create(APCommerceUIModule aPCommerceUIModule, j<CommerceGlobalRepository> jVar, j<a> jVar2) {
        return new APCommerceUIModule_ProvideGlobalResourceManagerFactory(aPCommerceUIModule, jVar, jVar2);
    }

    public static GlobalResourceManager provideGlobalResourceManager(APCommerceUIModule aPCommerceUIModule, CommerceGlobalRepository commerceGlobalRepository, a aVar) {
        return (GlobalResourceManager) i.e(aPCommerceUIModule.provideGlobalResourceManager(commerceGlobalRepository, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalResourceManager m203get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
