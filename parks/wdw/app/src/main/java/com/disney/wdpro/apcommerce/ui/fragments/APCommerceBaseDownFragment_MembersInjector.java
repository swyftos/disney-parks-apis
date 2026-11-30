package com.disney.wdpro.apcommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class APCommerceBaseDownFragment_MembersInjector implements im0.b<APCommerceBaseDownFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private APCommerceBaseDownFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<com.disney.wdpro.commons.j> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.apCommerceConfigurationProvider = jVar9;
        this.commonsEnvironmentProvider = jVar10;
    }

    public static im0.b<APCommerceBaseDownFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<com.disney.wdpro.commons.j> jVar10) {
        return new APCommerceBaseDownFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectApCommerceConfiguration(APCommerceBaseDownFragment aPCommerceBaseDownFragment, APCommerceConfiguration aPCommerceConfiguration) {
        aPCommerceBaseDownFragment.apCommerceConfiguration = aPCommerceConfiguration;
    }

    public static void injectCommonsEnvironment(APCommerceBaseDownFragment aPCommerceBaseDownFragment, com.disney.wdpro.commons.j jVar) {
        aPCommerceBaseDownFragment.commonsEnvironment = jVar;
    }

    public void injectMembers(APCommerceBaseDownFragment aPCommerceBaseDownFragment) {
        com.disney.wdpro.commons.g.d(aPCommerceBaseDownFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(aPCommerceBaseDownFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(aPCommerceBaseDownFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aPCommerceBaseDownFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aPCommerceBaseDownFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aPCommerceBaseDownFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aPCommerceBaseDownFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(aPCommerceBaseDownFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectApCommerceConfiguration(aPCommerceBaseDownFragment, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        injectCommonsEnvironment(aPCommerceBaseDownFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
