package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class EntitlementLinkingModule_ProvideCommerceLinkingRepositoryFactory implements e<CommerceLinkingRepository> {
    private final j<w> databaseProvider;
    private final EntitlementLinkingModule module;

    private EntitlementLinkingModule_ProvideCommerceLinkingRepositoryFactory(EntitlementLinkingModule entitlementLinkingModule, j<w> jVar) {
        this.module = entitlementLinkingModule;
        this.databaseProvider = jVar;
    }

    public static EntitlementLinkingModule_ProvideCommerceLinkingRepositoryFactory create(EntitlementLinkingModule entitlementLinkingModule, j<w> jVar) {
        return new EntitlementLinkingModule_ProvideCommerceLinkingRepositoryFactory(entitlementLinkingModule, jVar);
    }

    public static CommerceLinkingRepository provideCommerceLinkingRepository(EntitlementLinkingModule entitlementLinkingModule, w wVar) {
        return (CommerceLinkingRepository) i.e(entitlementLinkingModule.provideCommerceLinkingRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceLinkingRepository m160get() {
        return provideCommerceLinkingRepository(this.module, (w) this.databaseProvider.get());
    }
}
