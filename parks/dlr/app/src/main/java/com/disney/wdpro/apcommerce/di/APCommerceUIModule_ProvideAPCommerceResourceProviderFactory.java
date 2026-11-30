package com.disney.wdpro.apcommerce.di;

import android.content.Context;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceUIModule_ProvideAPCommerceResourceProviderFactory implements e<APCommerceResourceProvider> {
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<Context> contextProvider;
    private final APCommerceUIModule module;

    private APCommerceUIModule_ProvideAPCommerceResourceProviderFactory(APCommerceUIModule aPCommerceUIModule, j<Context> jVar, j<APCommerceConfiguration> jVar2) {
        this.module = aPCommerceUIModule;
        this.contextProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
    }

    public static APCommerceUIModule_ProvideAPCommerceResourceProviderFactory create(APCommerceUIModule aPCommerceUIModule, j<Context> jVar, j<APCommerceConfiguration> jVar2) {
        return new APCommerceUIModule_ProvideAPCommerceResourceProviderFactory(aPCommerceUIModule, jVar, jVar2);
    }

    public static APCommerceResourceProvider provideAPCommerceResourceProvider(APCommerceUIModule aPCommerceUIModule, Context context, APCommerceConfiguration aPCommerceConfiguration) {
        return (APCommerceResourceProvider) i.e(aPCommerceUIModule.provideAPCommerceResourceProvider(context, aPCommerceConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APCommerceResourceProvider m197get() {
        return provideAPCommerceResourceProvider(this.module, (Context) this.contextProvider.get(), (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
    }
}
