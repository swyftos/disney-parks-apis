package com.go.disney.disneycruise.dcl_vga.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper;
import com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapperImpl;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import com.go.disney.disneycruise.dcl_vga.data.local.VirtualAssistantPreferences;
import com.go.disney.disneycruise.dcl_vga.data.mappers.VirtualAssistantAuthenticationRequestMapper;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiClient;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiService;
import com.go.disney.disneycruise.dcl_vga.data.repository.VirtualAssistantRepositoryImpl;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.gson.Gson;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: VirtualAssistantModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u000bH\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0007J@\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0007J\b\u0010*\u001a\u00020)H\u0007J\u0018\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u0002002\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J \u00101\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/di/VirtualAssistantModule;", "", "context", "Landroid/content/Context;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Landroid/content/Context;Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "provideVirtualAssistantManager", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "ujetSDKWrapper", "Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;", "authenticationRepository", "Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "virtualAssistantAnalyticsManager", "Lcom/go/disney/disneycruise/dcl_vga/analytics/VirtualAssistantAnalyticsManager;", "ujetCustomDataMapper", "Lcom/go/disney/disneycruise/dcl_vga/domain/UjetCustomDataMapper;", "provideVirtualAssistantAnalyticsManager", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "provideUjetSDKWrapper", "provideVirtualAssistantPreferences", "Landroid/content/SharedPreferences;", "provideAuthenticationRepository", "authenticationApiClient", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiClient;", "virtualAssistantPreferences", "Lcom/go/disney/disneycruise/dcl_vga/data/local/VirtualAssistantPreferences;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "appConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "requestMapper", "Lcom/go/disney/disneycruise/dcl_vga/data/mappers/VirtualAssistantAuthenticationRequestMapper;", "provideVirtualAssistantAuthenticationRequestMapper", "gson", "Lcom/google/gson/Gson;", "provideGson", "provideAuthenticationApiClient", "service", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/VirtualAssistantAuthenticationApiService;", "provideAuthenticationApiService", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "provideUjetCustomDataManager", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
@SourceDebugExtension({"SMAP\nVirtualAssistantModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualAssistantModule.kt\ncom/go/disney/disneycruise/dcl_vga/di/VirtualAssistantModule\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,154:1\n47#2,4:155\n*S KotlinDebug\n*F\n+ 1 VirtualAssistantModule.kt\ncom/go/disney/disneycruise/dcl_vga/di/VirtualAssistantModule\n*L\n50#1:155,4\n*E\n"})
public final class VirtualAssistantModule {
    private final Context context;
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    public VirtualAssistantModule(Context context, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        this.context = context;
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    @Provides
    public final VirtualAssistantManager provideVirtualAssistantManager(UjetSDKWrapper ujetSDKWrapper, VirtualAssistantRepository authenticationRepository, RemoteConfig remoteConfig, VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager, UjetCustomDataMapper ujetCustomDataMapper) {
        Intrinsics.checkNotNullParameter(ujetSDKWrapper, "ujetSDKWrapper");
        Intrinsics.checkNotNullParameter(authenticationRepository, "authenticationRepository");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(virtualAssistantAnalyticsManager, "virtualAssistantAnalyticsManager");
        Intrinsics.checkNotNullParameter(ujetCustomDataMapper, "ujetCustomDataMapper");
        CoroutineDispatcher io = Dispatchers.getIO();
        return new VirtualAssistantManagerImpl(this.context, ujetSDKWrapper, remoteConfig, authenticationRepository, CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new VirtualAssistantModule$provideVirtualAssistantManager$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key))), io, virtualAssistantAnalyticsManager, ujetCustomDataMapper);
    }

    @Provides
    public final VirtualAssistantAnalyticsManager provideVirtualAssistantAnalyticsManager(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        return new VirtualAssistantAnalyticsManager(this.dclOnBoardAnalyticsHelper, appMetricsHelper);
    }

    @Provides
    public final UjetSDKWrapper provideUjetSDKWrapper() {
        return new UjetSDKWrapperImpl();
    }

    @Provides
    @Named("VirtualAssistantPreferences")
    public final SharedPreferences provideVirtualAssistantPreferences() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("VirtualAssistantPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Provides
    public final VirtualAssistantRepository provideAuthenticationRepository(VirtualAssistantAuthenticationApiClient authenticationApiClient, VirtualAssistantPreferences virtualAssistantPreferences, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration appConfiguration, VirtualAssistantAuthenticationRequestMapper requestMapper, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(authenticationApiClient, "authenticationApiClient");
        Intrinsics.checkNotNullParameter(virtualAssistantPreferences, "virtualAssistantPreferences");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(requestMapper, "requestMapper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        return new VirtualAssistantRepositoryImpl(authenticationApiClient, virtualAssistantPreferences, voyageShipData, guestData, appConfiguration, requestMapper, remoteConfig);
    }

    @Provides
    public final VirtualAssistantAuthenticationRequestMapper provideVirtualAssistantAuthenticationRequestMapper(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new VirtualAssistantAuthenticationRequestMapper(gson);
    }

    @Provides
    public final Gson provideGson() {
        return new Gson();
    }

    @Provides
    public final VirtualAssistantAuthenticationApiClient provideAuthenticationApiClient(VirtualAssistantAuthenticationApiService service, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        return new VirtualAssistantAuthenticationApiClient(service, remoteConfig);
    }

    @Provides
    public final VirtualAssistantAuthenticationApiService provideAuthenticationApiService(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        String urlCcaiToken = remoteConfig.getUrlCcaiToken();
        Intrinsics.checkNotNull(urlCcaiToken);
        if (!StringsKt.endsWith$default(urlCcaiToken, "/", false, 2, (Object) null)) {
            urlCcaiToken = urlCcaiToken + "/";
        }
        Object objCreateService = retrofitHelper.createService(urlCcaiToken, VirtualAssistantAuthenticationApiService.class, false);
        Intrinsics.checkNotNullExpressionValue(objCreateService, "createService(...)");
        return (VirtualAssistantAuthenticationApiService) objCreateService;
    }

    @Provides
    public final UjetCustomDataMapper provideUjetCustomDataManager(ParkAppConfiguration appConfiguration, VirtualAssistantRepository authenticationRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(authenticationRepository, "authenticationRepository");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        return new UjetCustomDataMapper(authenticationRepository, appConfiguration, remoteConfig);
    }
}
