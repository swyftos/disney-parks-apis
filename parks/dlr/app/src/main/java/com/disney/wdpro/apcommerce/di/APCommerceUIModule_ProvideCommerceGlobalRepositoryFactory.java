package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideCommerceGlobalRepositoryFactory implements e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final APCommerceUIModule module;

    private APCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(APCommerceUIModule aPCommerceUIModule, j<w> jVar) {
        this.module = aPCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static APCommerceUIModule_ProvideCommerceGlobalRepositoryFactory create(APCommerceUIModule aPCommerceUIModule, j<w> jVar) {
        return new APCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(aPCommerceUIModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(APCommerceUIModule aPCommerceUIModule, w wVar) {
        return (CommerceGlobalRepository) i.e(aPCommerceUIModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m201get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
