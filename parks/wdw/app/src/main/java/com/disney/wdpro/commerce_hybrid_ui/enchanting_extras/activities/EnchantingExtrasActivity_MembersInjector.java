package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;
import vm.a;

/* JADX INFO: loaded from: classes35.dex */
public final class EnchantingExtrasActivity_MembersInjector implements b<EnchantingExtrasActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private EnchantingExtrasActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.profileConfigurationProvider = jVar15;
        this.universalCheckoutDataManagerProvider = jVar16;
    }

    public static b<EnchantingExtrasActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16) {
        return new EnchantingExtrasActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAppVersionUtils(EnchantingExtrasActivity enchantingExtrasActivity, com.disney.wdpro.commons.utils.a aVar) {
        enchantingExtrasActivity.appVersionUtils = aVar;
    }

    public static void injectProfileConfiguration(EnchantingExtrasActivity enchantingExtrasActivity, ProfileConfiguration profileConfiguration) {
        enchantingExtrasActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectRemoteConfiguration(EnchantingExtrasActivity enchantingExtrasActivity, RemoteConfiguration remoteConfiguration) {
        enchantingExtrasActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(EnchantingExtrasActivity enchantingExtrasActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        enchantingExtrasActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(EnchantingExtrasActivity enchantingExtrasActivity) {
        e.e(enchantingExtrasActivity, (StickyEventBus) this.busProvider.get());
        e.d(enchantingExtrasActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(enchantingExtrasActivity, (c.b) this.navigationListenerProvider.get());
        e.b(enchantingExtrasActivity, (k) this.analyticsHelperProvider.get());
        e.f(enchantingExtrasActivity, (o) this.crashHelperProvider.get());
        e.a(enchantingExtrasActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(enchantingExtrasActivity, (f) this.androidInjectorProvider.get());
        e.h(enchantingExtrasActivity, (Optional) this.screenReporterProvider.get());
        e.i(enchantingExtrasActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(enchantingExtrasActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(enchantingExtrasActivity, (x) this.timeProvider.get());
        g.a(enchantingExtrasActivity, (i0) this.navigationBarStrategyProvider.get());
        injectRemoteConfiguration(enchantingExtrasActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(enchantingExtrasActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectProfileConfiguration(enchantingExtrasActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(enchantingExtrasActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
    }
}
