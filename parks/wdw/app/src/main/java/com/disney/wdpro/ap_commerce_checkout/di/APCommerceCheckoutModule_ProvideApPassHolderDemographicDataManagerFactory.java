package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class APCommerceCheckoutModule_ProvideApPassHolderDemographicDataManagerFactory implements e<ApPassHolderDemographicDataManager> {
    private final j<APCommerceCheckoutManager> apCommerceCheckoutManagerProvider;
    private final APCommerceCheckoutModule module;

    private APCommerceCheckoutModule_ProvideApPassHolderDemographicDataManagerFactory(APCommerceCheckoutModule aPCommerceCheckoutModule, j<APCommerceCheckoutManager> jVar) {
        this.module = aPCommerceCheckoutModule;
        this.apCommerceCheckoutManagerProvider = jVar;
    }

    public static APCommerceCheckoutModule_ProvideApPassHolderDemographicDataManagerFactory create(APCommerceCheckoutModule aPCommerceCheckoutModule, j<APCommerceCheckoutManager> jVar) {
        return new APCommerceCheckoutModule_ProvideApPassHolderDemographicDataManagerFactory(aPCommerceCheckoutModule, jVar);
    }

    public static ApPassHolderDemographicDataManager provideApPassHolderDemographicDataManager(APCommerceCheckoutModule aPCommerceCheckoutModule, APCommerceCheckoutManager aPCommerceCheckoutManager) {
        return (ApPassHolderDemographicDataManager) i.e(aPCommerceCheckoutModule.provideApPassHolderDemographicDataManager(aPCommerceCheckoutManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApPassHolderDemographicDataManager m6get() {
        return provideApPassHolderDemographicDataManager(this.module, (APCommerceCheckoutManager) this.apCommerceCheckoutManagerProvider.get());
    }
}
