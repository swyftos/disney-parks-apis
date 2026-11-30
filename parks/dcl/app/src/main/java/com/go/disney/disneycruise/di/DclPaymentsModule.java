package com.go.disney.disneycruise.di;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.products.ProductsConfiguration;
import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.DefaultModelValidator;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import com.disney.wdpro.midichlorian.StickyEventPoster;
import com.disney.wdpro.midichlorian.UIThreadEnforcer;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.go.disney.disneycruise.di.video.EmptyUserDataStorage;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.squareup.otto.StickyEventBus;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclPaymentsModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J8\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0007J(\u0010%\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020(H\u0007J\b\u0010)\u001a\u00020\"H\u0007J\u001c\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010.H\u0007J\u001a\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0012H\u0007J\b\u00103\u001a\u000204H\u0007J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0007J\b\u00109\u001a\u00020$H\u0007J\u0010\u0010:\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\u0010\u0010;\u001a\u00020<2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010=\u001a\u00020>H\u0007J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0007J\b\u0010C\u001a\u00020BH\u0007¨\u0006D"}, d2 = {"Lcom/go/disney/disneycruise/di/DclPaymentsModule;", "", "<init>", "()V", "providesHttpUrlConnectionClientAdapter", "Lcom/disney/wdpro/httpclient/HttpUrlConnectionClientAdapter;", "provideProxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "invocationCallableFactory", "Lcom/disney/wdpro/midichlorian/InvocationCallableFactory;", "providePaymentsEnvironment", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "dclCommonsEnvironment", "Lcom/go/disney/disneycruise/paymentmethod/DclCommonsEnvironment;", "provideCommonsEnvironment", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "dclCommonsEnvironments", "provideInvocationCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "provideDecoder", "Lcom/disney/wdpro/httpclient/Decoder;", "provideAuthConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "provideAuthenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "context", "Landroid/content/Context;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "authListener", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "provideDisneyAccountManager", "authConfig", "authenticationAnalyticsHelper", "Lcom/disney/wdpro/httpclient/AuthenticationAnalyticsHelper;", "provideAuthenticatorHandler", "provideHttpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", AssuranceConstants.AssuranceEventType.CLIENT, "decoder", "Lcom/disney/wdpro/httpclient/Decoder$GsonDecoder;", "provideInvocationCallableFactory", "bus", "Lcom/squareup/otto/StickyEventBus;", "invocationCache", "provideCrashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "provideAnalyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "adobeAnalyticsHelper", "Lcom/disney/wdpro/analytics/AdobeAnalyticsHelper;", "provideAuthenticationDataProvider", "provideAuthEnvironment", "provideAnalyticsEnvironment", "Lcom/disney/wdpro/analytics/AnalyticsEnvironment;", "providesTime", "Lcom/disney/wdpro/commons/Time;", "provideProductsCustomFormattingUtil", "Lcom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil;", "productsConfiguration", "Lcom/disney/wdpro/analytics/products/ProductsConfiguration;", "provideProductsConfiguration", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module(includes = {DclCommonsModule.class})
public final class DclPaymentsModule {
    @Provides
    @Singleton
    public final AnalyticsEnvironment provideAnalyticsEnvironment(DclCommonsEnvironment dclCommonsEnvironments) {
        Intrinsics.checkNotNullParameter(dclCommonsEnvironments, "dclCommonsEnvironments");
        return dclCommonsEnvironments;
    }

    @Provides
    @Singleton
    public final AnalyticsHelper provideAnalyticsHelper(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "adobeAnalyticsHelper");
        return adobeAnalyticsHelper;
    }

    @Provides
    @Singleton
    public final AuthEnvironment provideAuthEnvironment(DclCommonsEnvironment dclCommonsEnvironments) {
        Intrinsics.checkNotNullParameter(dclCommonsEnvironments, "dclCommonsEnvironments");
        return dclCommonsEnvironments;
    }

    @Provides
    @Singleton
    public final CommonsEnvironment provideCommonsEnvironment(DclCommonsEnvironment dclCommonsEnvironments) {
        Intrinsics.checkNotNullParameter(dclCommonsEnvironments, "dclCommonsEnvironments");
        return dclCommonsEnvironments;
    }

    @Provides
    @Singleton
    public final PaymentsEnvironment providePaymentsEnvironment(DclCommonsEnvironment dclCommonsEnvironment) {
        Intrinsics.checkNotNullParameter(dclCommonsEnvironment, "dclCommonsEnvironment");
        return dclCommonsEnvironment;
    }

    @Provides
    @Singleton
    public final HttpUrlConnectionClientAdapter providesHttpUrlConnectionClientAdapter() {
        return new HttpUrlConnectionClientAdapter();
    }

    @Provides
    @Singleton
    public final ProxyFactory provideProxyFactory(InvocationCallableFactory invocationCallableFactory) {
        return new ProxyFactory(invocationCallableFactory, new UIThreadEnforcer());
    }

    @Provides
    @Singleton
    public final InvocationCache provideInvocationCache() {
        return new InvocationCache(new SimpleInvocationCacheLoader(), new CacheSpec("maximumSize=10000,expireAfterWrite=5m"));
    }

    @Provides
    @Singleton
    public final Decoder provideDecoder() {
        return new Decoder.GsonDecoder(new DefaultModelValidator());
    }

    @Provides
    @Singleton
    public final AuthConfig provideAuthConfig() {
        AuthConfig authConfigBuild = new AuthConfig.Builder().build();
        Intrinsics.checkNotNullExpressionValue(authConfigBuild, "build(...)");
        return authConfigBuild;
    }

    @Provides
    @Singleton
    public final AuthenticationManager provideAuthenticationManager(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authApiClient, AuthenticatorListener authListener, AuthenticationDataProvider authenticationDataProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disneyAccountManager, "disneyAccountManager");
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnvironment");
        Intrinsics.checkNotNullParameter(authApiClient, "authApiClient");
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        return new OAuthAuthenticationManager(context, disneyAccountManager, authEnvironment, authApiClient, authListener, authenticationDataProvider, null, null);
    }

    @Provides
    @Singleton
    public final DisneyAccountManager provideDisneyAccountManager(Context context, AuthConfig authConfig, AuthenticatorListener authListener, AuthenticationAnalyticsHelper authenticationAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter(authenticationAnalyticsHelper, "authenticationAnalyticsHelper");
        return new DisneyAccountManager(context, authConfig, authListener, authenticationAnalyticsHelper, new EmptyUserDataStorage());
    }

    @Provides
    @Singleton
    public final AuthenticatorListener provideAuthenticatorHandler() {
        return new AuthenticatorListener() { // from class: com.go.disney.disneycruise.di.DclPaymentsModule.provideAuthenticatorHandler.1
            @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
            public void onNewUserData() {
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
            public void showSignIn() {
            }
        };
    }

    @Provides
    @Singleton
    public final HttpApiClient provideHttpApiClient(HttpUrlConnectionClientAdapter client, Decoder.GsonDecoder decoder) {
        HttpApiClient.setLogLevel(HttpApiClient.LogLevel.FULL);
        return new HttpApiClient(client, new HttpApiClient.InterceptorFactory() { // from class: com.go.disney.disneycruise.di.DclPaymentsModule$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.httpclient.HttpApiClient.InterceptorFactory
            public final List createInterceptors() {
                return CollectionsKt.emptyList();
            }
        }, decoder);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.di.DclPaymentsModule$provideInvocationCallableFactory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclPaymentsModule.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"com/go/disney/disneycruise/di/DclPaymentsModule$provideInvocationCallableFactory$1", "Lcom/disney/wdpro/midichlorian/StickyEventPoster;", "", "event", "", "", "idsSet", "", "postEvent", "(Ljava/lang/Object;Ljava/util/Set;)V", "Ljava/lang/Class;", "getStickyListenerIds", "(Ljava/lang/Class;)Ljava/util/Set;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C13911 implements StickyEventPoster {
        final /* synthetic */ StickyEventBus $bus;
        private Handler handler = new Handler(Looper.getMainLooper());

        C13911(StickyEventBus stickyEventBus) {
            this.$bus = stickyEventBus;
        }

        @Override // com.disney.wdpro.midichlorian.StickyEventPoster
        public void postEvent(final Object event, final Set<String> idsSet) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(idsSet, "idsSet");
            Handler handler = this.handler;
            final StickyEventBus stickyEventBus = this.$bus;
            handler.post(new Runnable() { // from class: com.go.disney.disneycruise.di.DclPaymentsModule$provideInvocationCallableFactory$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    stickyEventBus.postSticky(event, idsSet);
                }
            });
        }

        @Override // com.disney.wdpro.midichlorian.StickyEventPoster
        public Set<String> getStickyListenerIds(Class<?> event) {
            Set<String> instanceEventListerIds = this.$bus.getInstanceEventListerIds(event);
            Intrinsics.checkNotNullExpressionValue(instanceEventListerIds, "getInstanceEventListerIds(...)");
            return instanceEventListerIds;
        }
    }

    @Provides
    @Singleton
    public final InvocationCallableFactory provideInvocationCallableFactory(StickyEventBus bus, InvocationCache invocationCache) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        return new InvocationCallableFactory(invocationCache, new C13911(bus));
    }

    @Provides
    @Singleton
    public final CrashHelper provideCrashHelper() {
        return new CrashHelper() { // from class: com.go.disney.disneycruise.di.DclPaymentsModule.provideCrashHelper.1
            @Override // com.disney.wdpro.analytics.CrashHelper
            public void logHandledException(Throwable exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // com.disney.wdpro.analytics.CrashHelper
            public void sendBreadcrumb(String crumb) {
                Intrinsics.checkNotNullParameter(crumb, "crumb");
            }

            @Override // com.disney.wdpro.analytics.CrashHelper, com.disney.wdpro.dlog.AndroidRecordEventHelper
            public boolean recordCustomEvent(String eventType, String eventName, Map<String, ? extends Object> eventAttributes) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventAttributes, "eventAttributes");
                LogInstrumentation.d(eventType + SafeJsonPrimitive.NULL_CHAR + eventName, eventAttributes.toString());
                return false;
            }
        };
    }

    @Provides
    @Singleton
    public final AuthenticationDataProvider provideAuthenticationDataProvider() {
        return new AuthenticationDataProvider() { // from class: com.go.disney.disneycruise.di.DclPaymentsModule.provideAuthenticationDataProvider.1
            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public boolean isSSOEnabled() {
                return false;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public boolean isUserLoggedIn() {
                return false;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public String provideAccessToken() {
                return null;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public AccessTokenStatus provideAccessTokenStatus(String accessToken) {
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                return null;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public String provideAuthZJwtToken() {
                return null;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public String provideRefreshToken() {
                return null;
            }

            @Override // com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider
            public String provideUserSwid() {
                return null;
            }
        };
    }

    @Provides
    @Singleton
    public final Time providesTime() {
        return new Time();
    }

    @Provides
    @Singleton
    public final ProductsCustomFormattingUtil provideProductsCustomFormattingUtil(ProductsConfiguration productsConfiguration) {
        Intrinsics.checkNotNullParameter(productsConfiguration, "productsConfiguration");
        return new ProductsCustomFormattingUtil(productsConfiguration);
    }

    @Provides
    public final ProductsConfiguration provideProductsConfiguration() {
        return ProductsCustomFormattingUtil.INSTANCE.getDefaultConfig();
    }
}
