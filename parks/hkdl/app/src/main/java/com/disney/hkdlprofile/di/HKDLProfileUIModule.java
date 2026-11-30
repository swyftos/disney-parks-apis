package com.disney.hkdlprofile.di;

import android.content.Context;
import android.net.Uri;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteDashboardDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import com.disney.hkdlprofile.data.repository.MagicAccessesRepository;
import com.disney.hkdlprofile.data.repository.MeRepository;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.disney.wdpro.commons.monitor.v;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001cH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'JG\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020.2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002022\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b;\u0010<R*\u0010?\u001a\n >*\u0004\u0018\u00010=0=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/disney/hkdlprofile/di/HKDLProfileUIModule;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "provideHKDLProfileEnvironment", "(Landroid/content/Context;)Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "provideLightBoxSession", "(Lcom/disney/wdpro/commons/monitor/v;)Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "lightBoxSession", "Lcom/squareup/otto/StickyEventBus;", "bus", "Ljavax/inject/Provider;", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "hkdlOAuthNotifier", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "provideLightBoxSessionManager", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSession;Lcom/squareup/otto/StickyEventBus;Landroid/content/Context;Ljavax/inject/Provider;)Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/LightBoxNavigator;", "providesLightBoxNavigator", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)Lcom/disney/hkdlprofile/LightBoxNavigator;", "lightBoxNavigator", "Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;", "providesProfileNavigationListener", "(Lcom/disney/hkdlprofile/LightBoxNavigator;)Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;", "navigationListener", "Lcom/disney/wdpro/aligator/c$b;", "providesNavigationListener", "(Lcom/disney/hkdlprofile/listeners/HKDLProfileNavigationListener;)Lcom/disney/wdpro/aligator/c$b;", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "retrofitManager", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "provideProfileAPIService", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)Lcom/disney/hkdlprofile/network/ProfileApiService;", "Lcom/disney/hkdlprofile/data/repository/MeRepository;", "meRepository", "Lcom/disney/hkdlprofile/data/repository/MagicAccessesRepository;", "magicAccessesRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;", "remoteLoginDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteDashboardDataSource;", "remoteDashboardDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;", "remoteCollectableDataSource", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "provideProfileUseCase", "(Landroid/content/Context;Lcom/disney/hkdlprofile/data/repository/MeRepository;Lcom/disney/hkdlprofile/data/repository/MagicAccessesRepository;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;Lcom/disney/hkdlprofile/data/datasource/RemoteDashboardDataSource;Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;)Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "provideRemoteLoginDataSource", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;", "provideCollectableDataSource", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class HKDLProfileUIModule {
    private String TAG = HKDLProfileUIModule.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean providesNavigationListener$lambda$0(HKDLProfileNavigationListener hKDLProfileNavigationListener, c cVar, NavigationEntry navigationEntry) {
        if (navigationEntry instanceof DeepLinkNavigationEntry) {
            DeepLinkNavigationEntry deepLinkNavigationEntry = (DeepLinkNavigationEntry) navigationEntry;
            Uri target = deepLinkNavigationEntry.getTarget();
            if (StringsKt.equals$default(target.getHost(), "profile", false, 2, (Object) null) || StringsKt.equals$default(target.getScheme(), "profile", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(target);
                new DeepLinkData(target, deepLinkNavigationEntry.h());
            }
        }
        Intrinsics.checkNotNull(cVar);
        return hKDLProfileNavigationListener.onNavigate(cVar, navigationEntry);
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final RemoteCollectableDataSource provideCollectableDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        return new RemoteCollectableDataSource(networkManager);
    }

    @Singleton
    public final HKDLProfileEnvironment provideHKDLProfileEnvironment(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return HKDLProfileEnvironmentKt.hkdlProfileEnvironment(context);
    }

    @Singleton
    public final LightBoxSession provideLightBoxSession(v reachabilityMonitor) {
        Intrinsics.checkNotNull(reachabilityMonitor);
        LightBoxSession lightBoxSession = new LightBoxSession(reachabilityMonitor);
        LogInstrumentation.d(this.TAG, "provideLightBoxSession: ");
        return lightBoxSession;
    }

    @Singleton
    public final LightBoxSessionManager provideLightBoxSessionManager(LightBoxSession lightBoxSession, StickyEventBus bus, Context context, Provider<HKDLOAuthNotifier> hkdlOAuthNotifier) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(hkdlOAuthNotifier, "hkdlOAuthNotifier");
        return new LightBoxSessionManager(lightBoxSession, bus, context, hkdlOAuthNotifier);
    }

    @Singleton
    public final ProfileApiService provideProfileAPIService(HKDLRetrofitManager retrofitManager) {
        Intrinsics.checkNotNullParameter(retrofitManager, "retrofitManager");
        Object objCreate = HKDLRetrofitManager.uds$default(retrofitManager, (Function1) null, 1, (Object) null).create(ProfileApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ProfileApiService) objCreate;
    }

    public final ProfileUseCase provideProfileUseCase(Context context, MeRepository meRepository, MagicAccessesRepository magicAccessesRepository, LoginTokenRepository loginTokenRepository, RemoteLoginDataSource remoteLoginDataSource, RemoteDashboardDataSource remoteDashboardDataSource, RemoteCollectableDataSource remoteCollectableDataSource) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(meRepository, "meRepository");
        Intrinsics.checkNotNullParameter(magicAccessesRepository, "magicAccessesRepository");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(remoteLoginDataSource, "remoteLoginDataSource");
        Intrinsics.checkNotNullParameter(remoteDashboardDataSource, "remoteDashboardDataSource");
        Intrinsics.checkNotNullParameter(remoteCollectableDataSource, "remoteCollectableDataSource");
        return new ProfileUseCase(context, meRepository, magicAccessesRepository, loginTokenRepository, remoteLoginDataSource, remoteDashboardDataSource, remoteCollectableDataSource);
    }

    public final RemoteLoginDataSource provideRemoteLoginDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        return new RemoteLoginDataSource(networkManager);
    }

    @Singleton
    public final LightBoxNavigator providesLightBoxNavigator(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        return new LightBoxNavigator(lightBoxSessionManager);
    }

    @Singleton
    public final c.b providesNavigationListener(final HKDLProfileNavigationListener navigationListener) {
        Intrinsics.checkNotNullParameter(navigationListener, "navigationListener");
        return new c.b() { // from class: com.disney.hkdlprofile.di.a
            @Override // com.disney.wdpro.aligator.c.b
            public final boolean onNavigate(c cVar, NavigationEntry navigationEntry) {
                return HKDLProfileUIModule.providesNavigationListener$lambda$0(navigationListener, cVar, navigationEntry);
            }
        };
    }

    @Singleton
    public final HKDLProfileNavigationListener providesProfileNavigationListener(LightBoxNavigator lightBoxNavigator) {
        Intrinsics.checkNotNullParameter(lightBoxNavigator, "lightBoxNavigator");
        return new HKDLProfileNavigationListener(lightBoxNavigator);
    }

    public final void setTAG(String str) {
        this.TAG = str;
    }
}
