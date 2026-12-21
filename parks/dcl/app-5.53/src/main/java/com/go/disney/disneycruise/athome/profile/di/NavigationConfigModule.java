package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.DefaultModelValidator;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import com.disney.wdpro.midichlorian.StickyEventPoster;
import com.disney.wdpro.midichlorian.UIThreadEnforcer;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.profile.settings.Environment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedAuthEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedEnvironment;
import com.go.disney.disneycruise.athome.um.UmEnvironment;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.common.collect.Lists;
import com.squareup.otto.StickyEventBus;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationConfigModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u001dH\u0007J\u001d\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\b!J \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020(H\u0007J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020(H\u0007J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020*H\u0007J \u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/di/NavigationConfigModule;", "", "<init>", "()V", "BUILD_VARIANT_RELEASE", "", "provideAuthenticationConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "provideHttpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "decoder", "Lcom/disney/wdpro/httpclient/Decoder;", "provideDecoder", "provideAuthenticationEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "backing", "Lcom/go/disney/disneycruise/athome/profile/settings/SettingsBackedAuthEnvironment;", "provideDisneyLocale", "Lcom/disney/wdpro/commons/i18n/DisneyLocale;", "provideSettings", "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "context", "Landroid/app/Application;", "decryptionHandler", "Lcom/disney/wdpro/commons/security/DecryptionHandler;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "provideProfileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/go/disney/disneycruise/athome/profile/settings/SettingsBackedEnvironment;", "provideUMEnvironment", "Lcom/go/disney/disneycruise/athome/um/UmEnvironment;", "settings", "provideUMEnvironment$dcl_athome_release", "provideUmConfiguration", "Lcom/disney/messaging/mobile/android/lib/config/UmConfiguration;", "umEnvironment", "Landroid/content/Context;", "getUMLogLevel", "provideInvocationCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "provideInvocationCallableFactory", "Lcom/disney/wdpro/midichlorian/InvocationCallableFactory;", "bus", "Lcom/squareup/otto/StickyEventBus;", "invocationCache", "provideProxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "invocationCallableFactory", "providePreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "application", "appConfiguration", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {AuthNavigationModule.class})
public final class NavigationConfigModule {
    public static final int $stable = 0;
    private static final String BUILD_VARIANT_RELEASE = "release";
    public static final NavigationConfigModule INSTANCE = new NavigationConfigModule();

    @Provides
    @JvmStatic
    @Reusable
    public static final AuthEnvironment provideAuthenticationEnvironment(SettingsBackedAuthEnvironment backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        return backing;
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final ProfileEnvironment provideProfileEnvironment(SettingsBackedEnvironment backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        return backing;
    }

    private NavigationConfigModule() {
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final AuthConfig provideAuthenticationConfig() {
        AuthConfig authConfigBuild = new AuthConfig.Builder().withGuestControllerVersion(AuthConfig.ProfileSecurityGuestController.VERSION_5).build();
        Intrinsics.checkNotNullExpressionValue(authConfigBuild, "build(...)");
        return authConfigBuild;
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final HttpApiClient provideHttpApiClient(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new HttpApiClient(new HttpUrlConnectionClientAdapter(), new HttpApiClient.InterceptorFactory() { // from class: com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule$$ExternalSyntheticLambda0
            public final List createInterceptors() {
                return Lists.newArrayList();
            }
        }, decoder);
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final Decoder provideDecoder() {
        return new Decoder.GsonDecoder(new DefaultModelValidator());
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final DisneyLocale provideDisneyLocale() {
        return new DisneyLocale("en", "us");
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final Settings provideSettings(Application context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return new Settings(context, decryptionHandler, parkAppConfiguration);
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final UmEnvironment provideUMEnvironment$dcl_athome_release(Settings settings, Application context) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(context, "context");
        Environment uMEnvironment = settings.getUMEnvironment(context);
        Intrinsics.checkNotNullExpressionValue(uMEnvironment, "getUMEnvironment(...)");
        return uMEnvironment;
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final UmConfiguration provideUmConfiguration(UmEnvironment umEnvironment, Context context, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(umEnvironment, "umEnvironment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        UmConfiguration umConfigurationBuild = new UmConfiguration.Builder().withUmServiceBaseUrl(umEnvironment.getBaseServiceUrl()).withAuthzClientid(umEnvironment.getUmClientId()).withAuthzClientSecret(umEnvironment.getUmClientSecret()).withAuthzServiceUrl(umEnvironment.getAuthServiceUrl()).withBusinessUnit(context.getString(R.string.refUnifyBu)).withAppId(umEnvironment.getUmAppId()).withLogLevel(INSTANCE.getUMLogLevel(parkAppConfiguration)).build();
        Intrinsics.checkNotNullExpressionValue(umConfigurationBuild, "build(...)");
        return umConfigurationBuild;
    }

    private final String getUMLogLevel(ParkAppConfiguration parkAppConfiguration) {
        return Intrinsics.areEqual(parkAppConfiguration.getAppBuildInfo(), "release") ? "NONE" : "FULL";
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final InvocationCache provideInvocationCache() {
        return new InvocationCache(new SimpleInvocationCacheLoader(), new CacheSpec("maximumSize=10000,expireAfterWrite=5m"));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule$provideInvocationCallableFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigationConfigModule.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"com/go/disney/disneycruise/athome/profile/di/NavigationConfigModule$provideInvocationCallableFactory$1", "Lcom/disney/wdpro/midichlorian/StickyEventPoster;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "postEvent", "", DataLayer.EVENT_KEY, "", "idsSet", "", "", "getStickyListenerIds", "Ljava/lang/Class;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class AnonymousClass1 implements StickyEventPoster {
        final /* synthetic */ StickyEventBus $bus;
        private final Handler handler = new Handler(Looper.getMainLooper());

        AnonymousClass1(StickyEventBus stickyEventBus) {
            this.$bus = stickyEventBus;
        }

        public final Handler getHandler() {
            return this.handler;
        }

        public void postEvent(final Object event, final Set<String> idsSet) {
            Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
            Intrinsics.checkNotNullParameter(idsSet, "idsSet");
            Handler handler = this.handler;
            final StickyEventBus stickyEventBus = this.$bus;
            handler.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule$provideInvocationCallableFactory$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    stickyEventBus.postSticky(event, idsSet);
                }
            });
        }

        public Set<String> getStickyListenerIds(Class<?> event) {
            Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
            Set<String> instanceEventListerIds = this.$bus.getInstanceEventListerIds(event);
            Intrinsics.checkNotNullExpressionValue(instanceEventListerIds, "getInstanceEventListerIds(...)");
            return instanceEventListerIds;
        }
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final InvocationCallableFactory provideInvocationCallableFactory(StickyEventBus bus, InvocationCache invocationCache) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        return new InvocationCallableFactory(invocationCache, new AnonymousClass1(bus));
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final ProxyFactory provideProxyFactory(InvocationCallableFactory invocationCallableFactory) {
        Intrinsics.checkNotNullParameter(invocationCallableFactory, "invocationCallableFactory");
        return new ProxyFactory(invocationCallableFactory, new UIThreadEnforcer());
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final AtHomeConfigPreference providePreference(Application application, ParkAppConfiguration appConfiguration, Settings settings) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new AtHomeConfigPreference(application.getSharedPreferences(AtHomeConfigPreference.PREFS_KEY_ATHOME_CONFIG, 0), appConfiguration, settings, MapsKt.mapOf(new Pair[]{new Pair(AtHomeConfigPreference.DEFAULT_VALUES, application.getApplicationContext().getResources().openRawResource(R.raw.vendomatic_default_values)), new Pair(AtHomeConfigPreference.DEFAULT_STRINGS, application.getApplicationContext().getResources().openRawResource(R.raw.vendomatic_default_error_strings))}));
    }
}
