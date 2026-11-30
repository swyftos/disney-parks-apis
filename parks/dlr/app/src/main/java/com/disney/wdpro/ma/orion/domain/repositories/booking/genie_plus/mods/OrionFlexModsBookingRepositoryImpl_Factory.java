package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEncryptionHelper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsBookingRepositoryImpl_Factory implements e<OrionFlexModsBookingRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<OrionFlexModsBookingMapper> bookingResponseMapperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionEncryptionHelper> encryptionHelperProvider;

    private OrionFlexModsBookingRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<OrionFlexModsBookingMapper> jVar2, j<OrionEncryptionHelper> jVar3, j<o> jVar4) {
        this.apiClientProvider = jVar;
        this.bookingResponseMapperProvider = jVar2;
        this.encryptionHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static OrionFlexModsBookingRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<OrionFlexModsBookingMapper> jVar2, j<OrionEncryptionHelper> jVar3, j<o> jVar4) {
        return new OrionFlexModsBookingRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionFlexModsBookingRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, OrionFlexModsBookingMapper orionFlexModsBookingMapper, OrionEncryptionHelper orionEncryptionHelper, o oVar) {
        return new OrionFlexModsBookingRepositoryImpl(orionVASEaApiClient, orionFlexModsBookingMapper, orionEncryptionHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsBookingRepositoryImpl m8get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (OrionFlexModsBookingMapper) this.bookingResponseMapperProvider.get(), (OrionEncryptionHelper) this.encryptionHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
