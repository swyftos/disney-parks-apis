package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.AffiliationPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.BipaJurisdictionPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.ConsentPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.GatePrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.GeoLocationPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.UnderAgePrecondition;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LensValidatorImpl_Factory implements e<LensValidatorImpl> {
    private final j<AffiliationPrecondition> affiliationPreconditionProvider;
    private final j<BipaJurisdictionPrecondition> bipaJurisdictionPreconditionProvider;
    private final j<ConsentPrecondition> consentPreconditionProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<GatePrecondition> gatePreconditionProvider;
    private final j<GeoLocationPrecondition> geoLocationPreconditionProvider;
    private final j<UnderAgePrecondition> underAgePreconditionProvider;

    private LensValidatorImpl_Factory(j<CoroutineContext> jVar, j<UnderAgePrecondition> jVar2, j<ConsentPrecondition> jVar3, j<BipaJurisdictionPrecondition> jVar4, j<GatePrecondition> jVar5, j<GeoLocationPrecondition> jVar6, j<AffiliationPrecondition> jVar7) {
        this.coroutineContextProvider = jVar;
        this.underAgePreconditionProvider = jVar2;
        this.consentPreconditionProvider = jVar3;
        this.bipaJurisdictionPreconditionProvider = jVar4;
        this.gatePreconditionProvider = jVar5;
        this.geoLocationPreconditionProvider = jVar6;
        this.affiliationPreconditionProvider = jVar7;
    }

    public static LensValidatorImpl_Factory create(j<CoroutineContext> jVar, j<UnderAgePrecondition> jVar2, j<ConsentPrecondition> jVar3, j<BipaJurisdictionPrecondition> jVar4, j<GatePrecondition> jVar5, j<GeoLocationPrecondition> jVar6, j<AffiliationPrecondition> jVar7) {
        return new LensValidatorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static LensValidatorImpl newInstance(CoroutineContext coroutineContext, UnderAgePrecondition underAgePrecondition, ConsentPrecondition consentPrecondition, BipaJurisdictionPrecondition bipaJurisdictionPrecondition, GatePrecondition gatePrecondition, GeoLocationPrecondition geoLocationPrecondition, AffiliationPrecondition affiliationPrecondition) {
        return new LensValidatorImpl(coroutineContext, underAgePrecondition, consentPrecondition, bipaJurisdictionPrecondition, gatePrecondition, geoLocationPrecondition, affiliationPrecondition);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LensValidatorImpl m12get() {
        return newInstance((CoroutineContext) this.coroutineContextProvider.get(), (UnderAgePrecondition) this.underAgePreconditionProvider.get(), (ConsentPrecondition) this.consentPreconditionProvider.get(), (BipaJurisdictionPrecondition) this.bipaJurisdictionPreconditionProvider.get(), (GatePrecondition) this.gatePreconditionProvider.get(), (GeoLocationPrecondition) this.geoLocationPreconditionProvider.get(), (AffiliationPrecondition) this.affiliationPreconditionProvider.get());
    }
}
