package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import android.content.Context;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class IsGuestOnPropertyUseCase_Factory implements e<IsGuestOnPropertyUseCase> {
    private final j<Context> contextProvider;
    private final j<b> dispatcherProvider;
    private final j<r> mapConfigurationProvider;
    private final j<OppConfiguration> oppConfigurationProvider;

    private IsGuestOnPropertyUseCase_Factory(j<r> jVar, j<Context> jVar2, j<OppConfiguration> jVar3, j<b> jVar4) {
        this.mapConfigurationProvider = jVar;
        this.contextProvider = jVar2;
        this.oppConfigurationProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static IsGuestOnPropertyUseCase_Factory create(j<r> jVar, j<Context> jVar2, j<OppConfiguration> jVar3, j<b> jVar4) {
        return new IsGuestOnPropertyUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static IsGuestOnPropertyUseCase newInstance(r rVar, Context context, OppConfiguration oppConfiguration, b bVar) {
        return new IsGuestOnPropertyUseCase(rVar, context, oppConfiguration, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IsGuestOnPropertyUseCase m155get() {
        return newInstance((r) this.mapConfigurationProvider.get(), (Context) this.contextProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (b) this.dispatcherProvider.get());
    }
}
