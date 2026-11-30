package com.disney.wdpro.park;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.net.http.HttpResponseCache;
import com.baidu.location.LocationConst;
import com.baidu.platform.comapi.map.MapSceneModeConst;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.http.monitor.api.HttpMonitorAgent;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.shdr.deeplink.DeeplinkComponentProvider;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.meicam.sdk.NvsStreamingContext;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001>B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010$\u001a\u00020%H\u0016J\u0006\u0010&\u001a\u00020%J\b\u0010'\u001a\u00020%H$J\b\u0010(\u001a\u00020%H&J\u0006\u0010)\u001a\u00020%J\u0006\u0010*\u001a\u00020%J\b\u00107\u001a\u00020%H\u0016J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020:H\u0014J\b\u0010;\u001a\u00020%H\u0002J\u000e\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\u001aR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001c\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0011\u0010+\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00103\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b4\u0010.R\u0011\u00105\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b6\u0010.¨\u0006?"}, d2 = {"Lcom/disney/wdpro/park/ParkApplication;", "Landroid/app/Application;", "Lcom/disney/wdpro/park/ParkLibComponentProvider;", "Lcom/disney/wdpro/facilityui/FacilityUIComponentProvider;", "Lcom/disney/wdpro/profile_ui/di/ProfileUIComponentProvider;", "Lcom/disney/wdpro/commons/di/CommonsComponentProvider;", "Lcom/disney/wdpro/shdr/deeplink/DeeplinkComponentProvider;", "<init>", "()V", "appConfiguration", "Lcom/disney/wdpro/support/AppConfiguration;", "applicationScope", "Lkotlinx/coroutines/CoroutineScope;", "tangramDataRepository", "Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;", "getTangramDataRepository", "()Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;", "setTangramDataRepository", "(Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", UIProperty.action_value, "", "isDatabaseInitialized", "()Z", "isManualSwitching", "setManualSwitching", "(Z)V", "isKilled", "setKilled", "originalDeviceLocale", "Ljava/util/Locale;", "onCreate", "", "initTangram", "createDaggerComponent", "reCreateDaggerComponent", "initDatabase", "forceLocale", "versionName", "", "getVersionName", "()Ljava/lang/String;", "versionCode", "", "getVersionCode", "()I", "buildInfo", "getBuildInfo", "buildNumber", "getBuildNumber", "onTerminate", "attachBaseContext", "newBase", "Landroid/content/Context;", "initHttpMonitorSDK", "toggleHttpMonitor", "isOn", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ParkApplication extends Application implements ParkLibComponentProvider, FacilityUIComponentProvider, ProfileUIComponentProvider, CommonsComponentProvider, DeeplinkComponentProvider {
    private static ParkApplication instance;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private AppConfiguration appConfiguration;
    private boolean isDatabaseInitialized;
    private boolean isManualSwitching;
    protected Locale originalDeviceLocale;

    @Inject
    public TangramDataRepository tangramDataRepository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DB_EN_PATH = "/en_cn/facilities.db";
    private static final String DB_CN_PATH = "/zh-cn_cn/facilities.db";
    private final CoroutineScope applicationScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(HelperKt.getDefaultExceptionHandler()));
    private boolean isKilled = true;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087.¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/ParkApplication$Companion;", "", "<init>", "()V", UIProperty.action_value, "Lcom/disney/wdpro/park/ParkApplication;", "instance", "getInstance$annotations", "getInstance", "()Lcom/disney/wdpro/park/ParkApplication;", "DB_EN_PATH", "", "DB_CN_PATH", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ParkApplication getInstance() {
            ParkApplication parkApplication = ParkApplication.instance;
            if (parkApplication != null) {
                return parkApplication;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.ParkApplication$initTangram$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.ParkApplication$initTangram$1", f = "ParkApplication.kt", l = {MapSceneModeConst.SCENE_MODE_NAVI_TRAFFIC_LIGHT_CRUISE}, m = "invokeSuspend")
    static final class C04181 extends SuspendLambda implements Function2 {
        int label;

        C04181(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParkApplication.this.new C04181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = ParkApplication.this.getTangramDataRepository();
                int i2 = R.raw.preload_home_page;
                this.label = 1;
                if (TangramDataRepository.preloadFormRaw$default(tangramDataRepository, i2, "preload_home_page", 1, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.ParkApplication$initTangram$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.ParkApplication$initTangram$2", f = "ParkApplication.kt", l = {105}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParkApplication.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = ParkApplication.this.getTangramDataRepository();
                int i2 = R.raw.preload_my_center;
                this.label = 1;
                if (TangramDataRepository.preloadFormRaw$default(tangramDataRepository, i2, "preload_my_center", 1, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.ParkApplication$initTangram$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.ParkApplication$initTangram$3", f = "ParkApplication.kt", l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend")
    static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParkApplication.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = ParkApplication.this.getTangramDataRepository();
                int i2 = R.raw.preload_privacy_legal;
                this.label = 1;
                if (TangramDataRepository.preloadFormRaw$default(tangramDataRepository, i2, "preload_privacy_legal", 1, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.ParkApplication$initTangram$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.ParkApplication$initTangram$4", f = "ParkApplication.kt", l = {121}, m = "invokeSuspend")
    static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParkApplication.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = ParkApplication.this.getTangramDataRepository();
                int i2 = R.raw.preload_about_rules;
                this.label = 1;
                if (TangramDataRepository.preloadFormRaw$default(tangramDataRepository, i2, "preload_about_rules", 1, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final ParkApplication getInstance() {
        return INSTANCE.getInstance();
    }

    private final void initHttpMonitorSDK() {
        HttpMonitorAgent.Options options = new HttpMonitorAgent.Options();
        options.setIgnoreDomains(new HashSet());
        options.getIgnoreDomains().add("jpush.cn");
        options.getIgnoreDomains().add("sfo.sensors.shanghaidisneyresort.com");
        HttpMonitorAgent.Companion.getInstance().initSDK(this, options);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(LanguageChangeManager.INSTANCE.wrap(newBase));
    }

    protected abstract void createDaggerComponent();

    public final void forceLocale() {
        Locale appLocale = LanguageChangeManager.INSTANCE.getAppLocale(this);
        this.originalDeviceLocale = appLocale;
        Locale.setDefault(appLocale);
        Configuration configuration = new Configuration(getResources().getConfiguration());
        configuration.locale = appLocale;
        getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final String getBuildInfo() {
        AppConfiguration appConfiguration = this.appConfiguration;
        Intrinsics.checkNotNull(appConfiguration);
        String appBuildInfo = appConfiguration.getAppBuildInfo();
        Intrinsics.checkNotNullExpressionValue(appBuildInfo, "getAppBuildInfo(...)");
        return appBuildInfo;
    }

    public final String getBuildNumber() {
        AppConfiguration appConfiguration = this.appConfiguration;
        Intrinsics.checkNotNull(appConfiguration);
        String appBuildNumber = appConfiguration.getAppBuildNumber();
        Intrinsics.checkNotNullExpressionValue(appBuildNumber, "getAppBuildNumber(...)");
        return appBuildNumber;
    }

    public final TangramDataRepository getTangramDataRepository() {
        TangramDataRepository tangramDataRepository = this.tangramDataRepository;
        if (tangramDataRepository != null) {
            return tangramDataRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tangramDataRepository");
        return null;
    }

    public final int getVersionCode() {
        AppConfiguration appConfiguration = this.appConfiguration;
        Intrinsics.checkNotNull(appConfiguration);
        return appConfiguration.getAppVersionCode();
    }

    public final String getVersionName() {
        AppConfiguration appConfiguration = this.appConfiguration;
        Intrinsics.checkNotNull(appConfiguration);
        String appVersionName = appConfiguration.getAppVersionName();
        Intrinsics.checkNotNullExpressionValue(appVersionName, "getAppVersionName(...)");
        return appVersionName;
    }

    public final void initDatabase() {
        new Thread(new Runnable() { // from class: com.disney.wdpro.park.ParkApplication.initDatabase.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ParkApplication.this.getIsDatabaseInitialized() && !ParkApplication.this.getIsManualSwitching()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                String appLanguage = LanguageChangeManager.INSTANCE.getAppLanguage(ParkApplication.this);
                InputStream resourceAsStream = DisneySqliteOpenHelper.class.getResourceAsStream(Intrinsics.areEqual(appLanguage, "en") ? ParkApplication.DB_EN_PATH : ParkApplication.DB_CN_PATH);
                if (resourceAsStream != null) {
                    String string = ParkApplication.this.getString(R.string.environment_region);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DisneySqliteOpenHelper.init(ParkApplication.this, resourceAsStream, new DisneyLocale(appLanguage, string));
                    Utils.close(resourceAsStream);
                    ParkApplication.this.isDatabaseInitialized = true;
                    ParkApplication.this.setManualSwitching(false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    public final void initTangram() {
        TangramBuilder.init(this);
        BuildersKt__Builders_commonKt.launch$default(this.applicationScope, null, null, new C04181(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.applicationScope, null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.applicationScope, null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.applicationScope, null, null, new AnonymousClass4(null), 3, null);
    }

    /* JADX INFO: renamed from: isDatabaseInitialized, reason: from getter */
    public final boolean getIsDatabaseInitialized() {
        return this.isDatabaseInitialized;
    }

    /* JADX INFO: renamed from: isKilled, reason: from getter */
    public final boolean getIsKilled() {
        return this.isKilled;
    }

    /* JADX INFO: renamed from: isManualSwitching, reason: from getter */
    public final boolean getIsManualSwitching() {
        return this.isManualSwitching;
    }

    @Override // android.app.Application
    public void onCreate() {
        forceLocale();
        super.onCreate();
        initHttpMonitorSDK();
        LanguageChangeManager.INSTANCE.initAppLanguage(this);
        instance = this;
        createDaggerComponent();
        initDatabase();
        ParkLibComponent parkLibComponent = getParkLibComponent();
        try {
            HttpResponseCache.install(new File(getCacheDir(), "http-cache"), 26214400L);
        } catch (IOException unused) {
        }
        this.appConfiguration = parkLibComponent.getAppConfig();
        registerActivityLifecycleCallbacks(getParkLibComponent().getActivityLifecycleCallbacks());
        VideoTemplateContext.INSTANCE.getInstance().attach(this);
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        NvsStreamingContext.close();
        getTangramDataRepository();
        TangramDataRepository.onDestroy();
    }

    public abstract void reCreateDaggerComponent();

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setKilled(boolean z) {
        this.isKilled = z;
    }

    public final void setManualSwitching(boolean z) {
        this.isManualSwitching = z;
    }

    public final void setTangramDataRepository(TangramDataRepository tangramDataRepository) {
        Intrinsics.checkNotNullParameter(tangramDataRepository, "<set-?>");
        this.tangramDataRepository = tangramDataRepository;
    }

    public final void toggleHttpMonitor(boolean isOn) {
        HttpMonitorAgent.Companion.getInstance().setShowNotification(isOn);
    }
}
