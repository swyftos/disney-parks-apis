package com.disney.wdpro.commercecheckout.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutTotalDueManager;
import com.disney.wdpro.commercecheckout.ui.FriendsAndFamilyManager;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivity_MembersInjector implements b<CheckoutActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CheckoutPaymentMethodsManager> checkoutPaymentMethodsManagerProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<CheckoutTotalDueManager> checkoutTotalDueManagerProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<FastPassCheckoutManager> fastPassCheckoutManagerProvider;
    private final j<FriendsAndFamilyManager> friendsAndFamilyManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PaymentWidgetHandler> paymentWidgetHandlerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private CheckoutActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommerceCheckoutDataManager> jVar13, j<CheckoutPaymentMethodsManager> jVar14, j<FriendsAndFamilyManager> jVar15, j<CheckoutTotalDueManager> jVar16, j<n> jVar17, j<FastPassCheckoutManager> jVar18, j<PaymentWidgetHandler> jVar19, j<ProfileManager> jVar20, j<CommerceCheckoutEnvironment> jVar21, j<ProfileConfiguration> jVar22, j<RemoteConfiguration> jVar23, j<CheckoutResourceManager> jVar24) {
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
        this.commerceCheckoutDataManagerProvider = jVar13;
        this.checkoutPaymentMethodsManagerProvider = jVar14;
        this.friendsAndFamilyManagerProvider = jVar15;
        this.checkoutTotalDueManagerProvider = jVar16;
        this.parkAppConfigurationProvider = jVar17;
        this.fastPassCheckoutManagerProvider = jVar18;
        this.paymentWidgetHandlerProvider = jVar19;
        this.profileManagerProvider = jVar20;
        this.commerceCheckoutEnvironmentProvider = jVar21;
        this.profileConfigurationProvider = jVar22;
        this.remoteConfigurationProvider = jVar23;
        this.checkoutResourceManagerProvider = jVar24;
    }

    public static b<CheckoutActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommerceCheckoutDataManager> jVar13, j<CheckoutPaymentMethodsManager> jVar14, j<FriendsAndFamilyManager> jVar15, j<CheckoutTotalDueManager> jVar16, j<n> jVar17, j<FastPassCheckoutManager> jVar18, j<PaymentWidgetHandler> jVar19, j<ProfileManager> jVar20, j<CommerceCheckoutEnvironment> jVar21, j<ProfileConfiguration> jVar22, j<RemoteConfiguration> jVar23, j<CheckoutResourceManager> jVar24) {
        return new CheckoutActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static void injectCheckoutPaymentMethodsManager(CheckoutActivity checkoutActivity, CheckoutPaymentMethodsManager checkoutPaymentMethodsManager) {
        checkoutActivity.checkoutPaymentMethodsManager = checkoutPaymentMethodsManager;
    }

    public static void injectCheckoutResourceManager(CheckoutActivity checkoutActivity, CheckoutResourceManager checkoutResourceManager) {
        checkoutActivity.checkoutResourceManager = checkoutResourceManager;
    }

    public static void injectCheckoutTotalDueManager(CheckoutActivity checkoutActivity, CheckoutTotalDueManager checkoutTotalDueManager) {
        checkoutActivity.checkoutTotalDueManager = checkoutTotalDueManager;
    }

    public static void injectCommerceCheckoutDataManager(CheckoutActivity checkoutActivity, CommerceCheckoutDataManager commerceCheckoutDataManager) {
        checkoutActivity.commerceCheckoutDataManager = commerceCheckoutDataManager;
    }

    public static void injectCommerceCheckoutEnvironment(CheckoutActivity checkoutActivity, CommerceCheckoutEnvironment commerceCheckoutEnvironment) {
        checkoutActivity.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
    }

    public static void injectFastPassCheckoutManager(CheckoutActivity checkoutActivity, FastPassCheckoutManager fastPassCheckoutManager) {
        checkoutActivity.fastPassCheckoutManager = fastPassCheckoutManager;
    }

    public static void injectFriendsAndFamilyManager(CheckoutActivity checkoutActivity, FriendsAndFamilyManager friendsAndFamilyManager) {
        checkoutActivity.friendsAndFamilyManager = friendsAndFamilyManager;
    }

    public static void injectParkAppConfiguration(CheckoutActivity checkoutActivity, n nVar) {
        checkoutActivity.parkAppConfiguration = nVar;
    }

    public static void injectPaymentWidgetHandler(CheckoutActivity checkoutActivity, PaymentWidgetHandler paymentWidgetHandler) {
        checkoutActivity.paymentWidgetHandler = paymentWidgetHandler;
    }

    public static void injectProfileConfiguration(CheckoutActivity checkoutActivity, ProfileConfiguration profileConfiguration) {
        checkoutActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(CheckoutActivity checkoutActivity, ProfileManager profileManager) {
        checkoutActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(CheckoutActivity checkoutActivity, RemoteConfiguration remoteConfiguration) {
        checkoutActivity.remoteConfiguration = remoteConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(CheckoutActivity checkoutActivity) {
        e.e(checkoutActivity, (StickyEventBus) this.busProvider.get());
        e.d(checkoutActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(checkoutActivity, (c.b) this.navigationListenerProvider.get());
        e.b(checkoutActivity, (k) this.analyticsHelperProvider.get());
        e.f(checkoutActivity, (o) this.crashHelperProvider.get());
        e.a(checkoutActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(checkoutActivity, (f) this.androidInjectorProvider.get());
        e.h(checkoutActivity, (Optional) this.screenReporterProvider.get());
        e.i(checkoutActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(checkoutActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(checkoutActivity, (x) this.timeProvider.get());
        g.a(checkoutActivity, (i0) this.navigationBarStrategyProvider.get());
        injectCommerceCheckoutDataManager(checkoutActivity, (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get());
        injectCheckoutPaymentMethodsManager(checkoutActivity, (CheckoutPaymentMethodsManager) this.checkoutPaymentMethodsManagerProvider.get());
        injectFriendsAndFamilyManager(checkoutActivity, (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get());
        injectCheckoutTotalDueManager(checkoutActivity, (CheckoutTotalDueManager) this.checkoutTotalDueManagerProvider.get());
        injectParkAppConfiguration(checkoutActivity, (n) this.parkAppConfigurationProvider.get());
        injectFastPassCheckoutManager(checkoutActivity, (FastPassCheckoutManager) this.fastPassCheckoutManagerProvider.get());
        injectPaymentWidgetHandler(checkoutActivity, (PaymentWidgetHandler) this.paymentWidgetHandlerProvider.get());
        injectProfileManager(checkoutActivity, (ProfileManager) this.profileManagerProvider.get());
        injectCommerceCheckoutEnvironment(checkoutActivity, (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get());
        injectProfileConfiguration(checkoutActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectRemoteConfiguration(checkoutActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectCheckoutResourceManager(checkoutActivity, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
    }
}
