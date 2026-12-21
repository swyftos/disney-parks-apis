package com.go.disney.flutter.di;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.engines.FinderSearchEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.engines.SecretSettingsEngine;
import com.go.disney.flutter.helpers.DatabaseHelper;
import com.go.disney.flutter.managers.ChatManager;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.AtHomeMenuHandler;
import com.go.disney.flutter.utils.FlutterUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dagger.Module;
import dagger.Provides;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FlutterModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007JH\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\tH\u0007J\b\u0010\u001f\u001a\u00020 H\u0007J\u0018\u0010!\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J8\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0007J\b\u0010*\u001a\u00020\rH\u0007J \u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J(\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010.\u001a\u00020/H\u0007J\b\u00100\u001a\u000201H\u0007J \u00102\u001a\u00020\u00192\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0007J\b\u00109\u001a\u00020\u0003H\u0007J\u001a\u0010:\u001a\u00020\u00152\b\b\u0001\u0010;\u001a\u00020<2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010=\u001a\u00020<H\u0007J\b\u0010>\u001a\u00020?H\u0007J@\u0010@\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020B2\u0006\u00105\u001a\u0002062\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/go/disney/flutter/di/FlutterModule;", "", "dclDatabaseHelper", "Lcom/go/disney/flutter/helpers/DatabaseHelper;", "context", "Landroid/content/Context;", "<init>", "(Lcom/go/disney/flutter/helpers/DatabaseHelper;Landroid/content/Context;)V", "flutterEngineManager", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "atHomeExploreEngine", "Lcom/go/disney/flutter/engines/AtHomeExploreEngine;", "secretSettingsEngine", "Lcom/go/disney/flutter/engines/SecretSettingsEngine;", "provideFinderSearchEngine", "Lcom/go/disney/flutter/engines/FinderSearchEngine;", "voyageStateManager", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "flutterUtils", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterJsonMapper", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "provideContextualDashboardEngine", "Lcom/go/disney/flutter/engines/ContextualDashboardEngine;", "chatManager", "Lcom/go/disney/flutter/managers/ChatManager;", "contextualDashboardPreferences", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "providesFlutterEngineManager", "providesAtHomeMenuHandler", "Lcom/go/disney/flutter/utils/AtHomeMenuHandler;", "providesAtHomeExploreEngine", "providesFlutterEngineFactory", "Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "journeyDashboardEngine", "Lcom/go/disney/flutter/engines/JourneyDashboardEngine;", "contextualDashboardEngine", "finderSearchEngine", "onboardSDUIEngine", "Lcom/go/disney/flutter/engines/OnboardSDUIEngine;", "providesSecretSettingsEngine", "providesDclFlutterEngine", "engine", "providesDclFlutterOnboardSDUIEngine", "provideIODispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "provideMainHandler", "Landroid/os/Handler;", "provideChatManager", "chatMessageRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ChatMessageRepository;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "provideDclDatabaseManager", "provideFlutterJsonMapper", "gson", "Lcom/google/gson/Gson;", "provideGson", "provideContextualDashboardPreferences", "Landroid/content/SharedPreferences;", "provideFlutterUtils", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "cryptoSecurityUtils", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class FlutterModule {
    private final AtHomeExploreEngine atHomeExploreEngine;
    private final Context context;
    private final DatabaseHelper dclDatabaseHelper;
    private final FlutterEngineManager flutterEngineManager;
    private final SecretSettingsEngine secretSettingsEngine;

    public FlutterModule(DatabaseHelper databaseHelper, Context context) {
        Intrinsics.checkNotNullParameter(databaseHelper, "dclDatabaseHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.dclDatabaseHelper = databaseHelper;
        this.context = context;
        MethodChannel methodChannel = null;
        FlutterUtils flutterUtils = null;
        FlutterJsonMapper flutterJsonMapper = null;
        FlutterEngineManager flutterEngineManager = new FlutterEngineManager(null, null, null, 7, null);
        this.flutterEngineManager = flutterEngineManager;
        MethodChannel methodChannel2 = null;
        MethodChannel methodChannel3 = null;
        Map map = null;
        this.atHomeExploreEngine = new AtHomeExploreEngine(flutterEngineManager, flutterUtils, flutterJsonMapper, methodChannel2, methodChannel, methodChannel3, null, map, false, false, null, 2046, null);
        this.secretSettingsEngine = new SecretSettingsEngine(flutterEngineManager, flutterUtils, flutterJsonMapper, methodChannel2, methodChannel, methodChannel3, 62, map);
    }

    @Provides
    public final FinderSearchEngine provideFinderSearchEngine(FlutterEngineManager flutterEngineManager, VoyageStateManager voyageStateManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        return new FinderSearchEngine(flutterEngineManager, null, null, null, null, null, null, voyageStateManager, flutterUtils, flutterJsonMapper, false, 1150, null);
    }

    @Provides
    public final ContextualDashboardEngine provideContextualDashboardEngine(FlutterEngineManager flutterEngineManager, ChatManager chatManager, DatabaseHelper dclDatabaseHelper, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, ContextualDashboardPreferences contextualDashboardPreferences, VoyageStateManager voyageStateManager, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(dclDatabaseHelper, "dclDatabaseHelper");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(contextualDashboardPreferences, "contextualDashboardPreferences");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        return new ContextualDashboardEngine(flutterEngineManager, chatManager, dclDatabaseHelper, flutterJsonMapper, flutterUtils, contextualDashboardPreferences, null, null, null, null, null, null, null, null, null, null, null, null, voyageStateManager, remoteConfig, 262080, null);
    }

    @Provides
    /* JADX INFO: renamed from: providesFlutterEngineManager, reason: from getter */
    public final FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    @Provides
    public final AtHomeMenuHandler providesAtHomeMenuHandler() {
        return new AtHomeMenuHandler(null, 1, null);
    }

    @Provides
    public final AtHomeExploreEngine providesAtHomeExploreEngine(FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        this.atHomeExploreEngine.setFlutterUtils(flutterUtils);
        this.atHomeExploreEngine.setFlutterJsonMapper(flutterJsonMapper);
        return this.atHomeExploreEngine;
    }

    @Provides
    public final FlutterEngineFactory providesFlutterEngineFactory(AtHomeExploreEngine atHomeExploreEngine, SecretSettingsEngine secretSettingsEngine, JourneyDashboardEngine journeyDashboardEngine, ContextualDashboardEngine contextualDashboardEngine, FinderSearchEngine finderSearchEngine, OnboardSDUIEngine onboardSDUIEngine) {
        Intrinsics.checkNotNullParameter(atHomeExploreEngine, "atHomeExploreEngine");
        Intrinsics.checkNotNullParameter(secretSettingsEngine, "secretSettingsEngine");
        Intrinsics.checkNotNullParameter(journeyDashboardEngine, "journeyDashboardEngine");
        Intrinsics.checkNotNullParameter(contextualDashboardEngine, "contextualDashboardEngine");
        Intrinsics.checkNotNullParameter(finderSearchEngine, "finderSearchEngine");
        Intrinsics.checkNotNullParameter(onboardSDUIEngine, "onboardSDUIEngine");
        return new FlutterEngineFactory(atHomeExploreEngine, secretSettingsEngine, journeyDashboardEngine, contextualDashboardEngine, finderSearchEngine, onboardSDUIEngine);
    }

    @Provides
    /* JADX INFO: renamed from: providesSecretSettingsEngine, reason: from getter */
    public final SecretSettingsEngine getSecretSettingsEngine() {
        return this.secretSettingsEngine;
    }

    @Provides
    public final JourneyDashboardEngine providesDclFlutterEngine(FlutterEngineManager engine, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        return new JourneyDashboardEngine(engine, flutterUtils, flutterJsonMapper, null, null, null, null, false, 248, null);
    }

    @Provides
    public final OnboardSDUIEngine providesDclFlutterOnboardSDUIEngine(FlutterEngineManager engine, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, VoyageStateManager voyageStateManager) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        return new OnboardSDUIEngine(engine, flutterJsonMapper, flutterUtils, null, null, null, null, voyageStateManager, 120, null);
    }

    @Provides
    @Named("FLUTTER_IO_DISPATCHER")
    public final CoroutineDispatcher provideIODispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    @Named("mainHandler")
    public final Handler provideMainHandler() {
        return new Handler(Looper.getMainLooper());
    }

    @Provides
    public final ChatManager provideChatManager(ChatMessageRepository chatMessageRepository, GuestData guestData, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        Intrinsics.checkNotNullParameter(chatMessageRepository, "chatMessageRepository");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        return new ChatManager(chatMessageRepository, guestData, refreshSchedulerLiveData);
    }

    @Provides
    /* JADX INFO: renamed from: provideDclDatabaseManager, reason: from getter */
    public final DatabaseHelper getDclDatabaseHelper() {
        return this.dclDatabaseHelper;
    }

    @Provides
    public final FlutterJsonMapper provideFlutterJsonMapper(@Named("flutter_gson") Gson gson, FlutterUtils flutterUtils) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        return new FlutterJsonMapper(gson, flutterUtils);
    }

    @Provides
    @Named("flutter_gson")
    public final Gson provideGson() {
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @Provides
    @Named("ContextualDashboardPreferences")
    public final SharedPreferences provideContextualDashboardPreferences() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("ContextualDashboardPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Provides
    public final FlutterUtils provideFlutterUtils(RemoteConfig remoteConfig, GtmConfig gtmConfig, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration parkAppConfiguration, ApiHeaderProvider apiHeaderProvider, CryptoSecurityUtils cryptoSecurityUtils) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(cryptoSecurityUtils, "cryptoSecurityUtils");
        return new FlutterUtils(remoteConfig, gtmConfig, guestData, voyageShipData, parkAppConfiguration, apiHeaderProvider, cryptoSecurityUtils, this.context);
    }
}
