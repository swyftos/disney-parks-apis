package com.disney.wdpro.park.activities.hybrid;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.authentication.h;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import javax.inject.Named;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements sk0.b<ContactUsHybridActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<u30.a> contactUsEnvironmentProvider;
    private final j<ContactUsValidator> contactUsValidatorProvider;
    private final j<o> crashHelperProvider;
    private final j<h> disneyAccountManagerProvider;
    private final j<w> finderDBProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<u> parkLibSecretConfigProvider;
    private final j<t> performanceTrackingUtilProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    public static void a(ContactUsHybridActivity contactUsHybridActivity, u30.a aVar) {
        contactUsHybridActivity.contactUsEnvironment = aVar;
    }

    public static void b(ContactUsHybridActivity contactUsHybridActivity, ContactUsValidator contactUsValidator) {
        contactUsHybridActivity.contactUsValidator = contactUsValidator;
    }

    public static void c(ContactUsHybridActivity contactUsHybridActivity, h hVar) {
        contactUsHybridActivity.disneyAccountManager = hVar;
    }

    @Named("finderDB")
    public static void d(ContactUsHybridActivity contactUsHybridActivity, w wVar) {
        contactUsHybridActivity.finderDB = wVar;
    }

    public static void e(ContactUsHybridActivity contactUsHybridActivity, n nVar) {
        contactUsHybridActivity.parkAppConfiguration = nVar;
    }

    public static void f(ContactUsHybridActivity contactUsHybridActivity, u uVar) {
        contactUsHybridActivity.parkLibSecretConfig = uVar;
    }

    public static void g(ContactUsHybridActivity contactUsHybridActivity, t tVar) {
        contactUsHybridActivity.performanceTrackingUtil = tVar;
    }
}
