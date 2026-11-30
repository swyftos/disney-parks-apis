package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideCommercePassesRepositoryFactory implements e<CommercePassesRepository> {
    private final j<w> databaseProvider;
    private final APCommerceUIModule module;

    private APCommerceUIModule_ProvideCommercePassesRepositoryFactory(APCommerceUIModule aPCommerceUIModule, j<w> jVar) {
        this.module = aPCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static APCommerceUIModule_ProvideCommercePassesRepositoryFactory create(APCommerceUIModule aPCommerceUIModule, j<w> jVar) {
        return new APCommerceUIModule_ProvideCommercePassesRepositoryFactory(aPCommerceUIModule, jVar);
    }

    public static CommercePassesRepository provideCommercePassesRepository(APCommerceUIModule aPCommerceUIModule, w wVar) {
        return (CommercePassesRepository) i.e(aPCommerceUIModule.provideCommercePassesRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommercePassesRepository m202get() {
        return provideCommercePassesRepository(this.module, (w) this.databaseProvider.get());
    }
}
