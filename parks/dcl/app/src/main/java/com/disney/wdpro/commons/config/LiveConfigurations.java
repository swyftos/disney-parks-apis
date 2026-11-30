package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.LazyVar;
import com.disney.wdpro.commons.utils.LazyVarKt;
import com.disney.wdpro.dash.ChangeListener;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.facility.model.CacheTTLSection;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: LiveConfigurations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 R2\u00020\u0001:\u0001RBU\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0012X\u0092D¢\u0006\u0006\n\u0004\b \u0010!R/\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R/\u00101\u001a\u0004\u0018\u00010+2\b\u0010#\u001a\u0004\u0018\u00010+8R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R/\u00108\u001a\u0004\u0018\u0001022\b\u0010#\u001a\u0004\u0018\u0001028R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u00105\"\u0004\b6\u00107R;\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001092\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001098R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010%\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R/\u0010D\u001a\u0004\u0018\u00010\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001b8R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010%\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010CR/\u0010J\u001a\u0004\u0018\u00010\u00182\b\u0010#\u001a\u0004\u0018\u00010\u00188R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010%\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR/\u0010Q\u001a\u0004\u0018\u00010K2\b\u0010#\u001a\u0004\u0018\u00010K8R@RX\u0092\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/commons/config/LiveConfigurations;", "", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "experienceRepository", "Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;", "finderConfigurationRepository", "Lcom/disney/wdpro/facility/repository/GlueTextRepository;", "glueTextRepository", "Lcom/disney/wdpro/facility/repository/DashboardRepository;", "dashboardRepository", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "appVersionUtils", "Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "cacheTTlConfigUtil", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/facility/repository/ExperienceRepository;Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;Lcom/disney/wdpro/facility/repository/GlueTextRepository;Lcom/disney/wdpro/facility/repository/DashboardRepository;Lcom/disney/wdpro/commons/utils/AppVersionUtils;Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;Lcom/disney/wdpro/analytics/AnalyticsHelper;Landroid/content/Context;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "minVersionForAdobe", "", "isAdobeEdgeEnabled", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/facility/localization/GlueTextModel;", "getGlueTextModel", "()Lcom/disney/wdpro/facility/localization/GlueTextModel;", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "", "daysToShowDefault", "I", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "<set-?>", "_finderConfig$delegate", "Lcom/disney/wdpro/commons/utils/LazyVar;", "get_finderConfig", "()Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "set_finderConfig", "(Lcom/disney/wdpro/facility/model/FinderConfigurationModel;)V", "_finderConfig", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "_experienceInfo$delegate", "get_experienceInfo", "()Lcom/disney/wdpro/facility/model/ExperienceInfo;", "set_experienceInfo", "(Lcom/disney/wdpro/facility/model/ExperienceInfo;)V", "_experienceInfo", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "_ctasInfo$delegate", "get_ctasInfo", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "set_ctasInfo", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;)V", "_ctasInfo", "Lcom/disney/wdpro/dash/Result;", "_glueTextLiveData$delegate", "get_glueTextLiveData", "()Lcom/disney/wdpro/dash/Result;", "set_glueTextLiveData", "(Lcom/disney/wdpro/dash/Result;)V", "_glueTextLiveData", "_glueTextModel$delegate", "get_glueTextModel", "set_glueTextModel", "(Lcom/disney/wdpro/facility/localization/GlueTextModel;)V", "_glueTextModel", "_isOnPropertyByDefault$delegate", "get_isOnPropertyByDefault", "()Ljava/lang/Boolean;", "set_isOnPropertyByDefault", "(Ljava/lang/Boolean;)V", "_isOnPropertyByDefault", "Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "_dashboardConfiguration$delegate", "get_dashboardConfiguration", "()Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "set_dashboardConfiguration", "(Lcom/disney/wdpro/facility/model/DashboardConfiguration;)V", "_dashboardConfiguration", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nLiveConfigurations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveConfigurations.kt\ncom/disney/wdpro/commons/config/LiveConfigurations\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,368:1\n37#2,2:369\n*S KotlinDebug\n*F\n+ 1 LiveConfigurations.kt\ncom/disney/wdpro/commons/config/LiveConfigurations\n*L\n114#1:369,2\n*E\n"})
public class LiveConfigurations {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_finderConfig", "get_finderConfig()Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_experienceInfo", "get_experienceInfo()Lcom/disney/wdpro/facility/model/ExperienceInfo;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_ctasInfo", "get_ctasInfo()Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_glueTextLiveData", "get_glueTextLiveData()Lcom/disney/wdpro/dash/Result;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_glueTextModel", "get_glueTextModel()Lcom/disney/wdpro/facility/localization/GlueTextModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_isOnPropertyByDefault", "get_isOnPropertyByDefault()Ljava/lang/Boolean;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_dashboardConfiguration", "get_dashboardConfiguration()Lcom/disney/wdpro/facility/model/DashboardConfiguration;", 0))};

    /* JADX INFO: renamed from: _ctasInfo$delegate, reason: from kotlin metadata */
    private final LazyVar _ctasInfo;

    /* JADX INFO: renamed from: _dashboardConfiguration$delegate, reason: from kotlin metadata */
    private final LazyVar _dashboardConfiguration;

    /* JADX INFO: renamed from: _experienceInfo$delegate, reason: from kotlin metadata */
    private final LazyVar _experienceInfo;

    /* JADX INFO: renamed from: _finderConfig$delegate, reason: from kotlin metadata */
    private final LazyVar _finderConfig;

    /* JADX INFO: renamed from: _glueTextLiveData$delegate, reason: from kotlin metadata */
    private final LazyVar _glueTextLiveData;

    /* JADX INFO: renamed from: _glueTextModel$delegate, reason: from kotlin metadata */
    private final LazyVar _glueTextModel;

    /* JADX INFO: renamed from: _isOnPropertyByDefault$delegate, reason: from kotlin metadata */
    private final LazyVar _isOnPropertyByDefault;
    private final AppVersionUtils appVersionUtils;
    private final int daysToShowDefault;

    @Inject
    public LiveConfigurations(final ExperienceRepository experienceRepository, final FinderConfigurationRepository finderConfigurationRepository, final GlueTextRepository glueTextRepository, final DashboardRepository dashboardRepository, AppVersionUtils appVersionUtils, CacheTTlConfigUtil cacheTTlConfigUtil, AnalyticsHelper analyticsHelper, Context context, @Named("ioDispatcher") CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(experienceRepository, "experienceRepository");
        Intrinsics.checkNotNullParameter(finderConfigurationRepository, "finderConfigurationRepository");
        Intrinsics.checkNotNullParameter(dashboardRepository, "dashboardRepository");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(cacheTTlConfigUtil, "cacheTTlConfigUtil");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.appVersionUtils = appVersionUtils;
        this.daysToShowDefault = 42;
        this._finderConfig = LazyVarKt.lazyVar(new Function0<FinderConfigurationModel>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_finderConfig$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FinderConfigurationModel invoke() {
                Result<FinderConfigurationModel> finderConfiguration = finderConfigurationRepository.getFinderConfiguration();
                if (finderConfiguration != null) {
                    return (FinderConfigurationModel) CollectionsKt.firstOrNull((List) finderConfiguration);
                }
                return null;
            }
        });
        this._experienceInfo = LazyVarKt.lazyVar(new Function0<ExperienceInfo>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_experienceInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ExperienceInfo invoke() {
                Result<ExperienceInfo> experienceInfo = experienceRepository.getExperienceInfo();
                if (experienceInfo != null) {
                    return (ExperienceInfo) CollectionsKt.firstOrNull((List) experienceInfo);
                }
                return null;
            }
        });
        this._ctasInfo = LazyVarKt.lazyVar(new Function0<ExperienceInfo.Ctas>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_ctasInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ExperienceInfo.Ctas invoke() {
                ExperienceInfo experienceInfo = this.this$0.get_experienceInfo();
                if (experienceInfo != null) {
                    return experienceInfo.getCtasSection();
                }
                return null;
            }
        });
        this._glueTextLiveData = LazyVarKt.lazyVar(new Function0<Result<GlueTextModel>>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_glueTextLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Result<GlueTextModel> invoke() {
                GlueTextRepository glueTextRepository2 = glueTextRepository;
                if (glueTextRepository2 != null) {
                    return glueTextRepository2.getGlueTextData();
                }
                return null;
            }
        });
        this._glueTextModel = LazyVarKt.lazyVar(new Function0<GlueTextModel>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_glueTextModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final GlueTextModel invoke() {
                Result<GlueTextModel> glueTextData;
                GlueTextRepository glueTextRepository2 = glueTextRepository;
                if (glueTextRepository2 == null || (glueTextData = glueTextRepository2.getGlueTextData()) == null) {
                    return null;
                }
                return (GlueTextModel) CollectionsKt.lastOrNull((List) glueTextData);
            }
        });
        this._isOnPropertyByDefault = LazyVarKt.lazyVar(new Function0<Boolean>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_isOnPropertyByDefault$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Result<Boolean> resultIsOnPropertyByDefault = dashboardRepository.isOnPropertyByDefault();
                if (resultIsOnPropertyByDefault != null) {
                    return (Boolean) CollectionsKt.firstOrNull((List) resultIsOnPropertyByDefault);
                }
                return null;
            }
        });
        this._dashboardConfiguration = LazyVarKt.lazyVar(new Function0<DashboardConfiguration>() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$_dashboardConfiguration$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final DashboardConfiguration invoke() {
                Result<DashboardConfiguration> dashboardConfiguration = dashboardRepository.getDashboardConfiguration();
                if (dashboardConfiguration != null) {
                    return (DashboardConfiguration) CollectionsKt.firstOrNull((List) dashboardConfiguration);
                }
                return null;
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, ioDispatcher, null, new AnonymousClass1(finderConfigurationRepository, glueTextRepository, experienceRepository, dashboardRepository, this, analyticsHelper, cacheTTlConfigUtil, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_finderConfig(FinderConfigurationModel finderConfigurationModel) {
        this._finderConfig.setValue(this, $$delegatedProperties[0], finderConfigurationModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExperienceInfo get_experienceInfo() {
        return (ExperienceInfo) this._experienceInfo.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_experienceInfo(ExperienceInfo experienceInfo) {
        this._experienceInfo.setValue(this, $$delegatedProperties[1], experienceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_ctasInfo(ExperienceInfo.Ctas ctas) {
        this._ctasInfo.setValue(this, $$delegatedProperties[2], ctas);
    }

    private GlueTextModel get_glueTextModel() {
        return (GlueTextModel) this._glueTextModel.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_glueTextModel(GlueTextModel glueTextModel) {
        this._glueTextModel.setValue(this, $$delegatedProperties[4], glueTextModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_isOnPropertyByDefault(Boolean bool) {
        this._isOnPropertyByDefault.setValue(this, $$delegatedProperties[5], bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_dashboardConfiguration(DashboardConfiguration dashboardConfiguration) {
        this._dashboardConfiguration.setValue(this, $$delegatedProperties[6], dashboardConfiguration);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveConfigurations.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations$1", f = "LiveConfigurations.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsHelper $analyticsHelper;
        final /* synthetic */ CacheTTlConfigUtil $cacheTTlConfigUtil;
        final /* synthetic */ DashboardRepository $dashboardRepository;
        final /* synthetic */ ExperienceRepository $experienceRepository;
        final /* synthetic */ FinderConfigurationRepository $finderConfigurationRepository;
        final /* synthetic */ GlueTextRepository $glueTextRepository;
        int label;
        final /* synthetic */ LiveConfigurations this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FinderConfigurationRepository finderConfigurationRepository, GlueTextRepository glueTextRepository, ExperienceRepository experienceRepository, DashboardRepository dashboardRepository, LiveConfigurations liveConfigurations, AnalyticsHelper analyticsHelper, CacheTTlConfigUtil cacheTTlConfigUtil, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$finderConfigurationRepository = finderConfigurationRepository;
            this.$glueTextRepository = glueTextRepository;
            this.$experienceRepository = experienceRepository;
            this.$dashboardRepository = dashboardRepository;
            this.this$0 = liveConfigurations;
            this.$analyticsHelper = analyticsHelper;
            this.$cacheTTlConfigUtil = cacheTTlConfigUtil;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$finderConfigurationRepository, this.$glueTextRepository, this.$experienceRepository, this.$dashboardRepository, this.this$0, this.$analyticsHelper, this.$cacheTTlConfigUtil, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Result<GlueTextModel> glueTextData;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result<FinderConfigurationModel> finderConfiguration = this.$finderConfigurationRepository.getFinderConfiguration();
            if (finderConfiguration != null) {
                final LiveConfigurations liveConfigurations = this.this$0;
                finderConfiguration.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$1$$ExternalSyntheticLambda0
                    @Override // com.disney.wdpro.dash.ChangeListener
                    public final void onChange(Object obj2) {
                        LiveConfigurations.AnonymousClass1.invokeSuspend$lambda$0(liveConfigurations, (Result) obj2);
                    }
                });
            }
            GlueTextRepository glueTextRepository = this.$glueTextRepository;
            if (glueTextRepository != null && (glueTextData = glueTextRepository.getGlueTextData()) != null) {
                final LiveConfigurations liveConfigurations2 = this.this$0;
                glueTextData.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$1$$ExternalSyntheticLambda1
                    @Override // com.disney.wdpro.dash.ChangeListener
                    public final void onChange(Object obj2) {
                        LiveConfigurations.AnonymousClass1.invokeSuspend$lambda$1(liveConfigurations2, (Result) obj2);
                    }
                });
            }
            Result<ExperienceInfo> experienceInfo = this.$experienceRepository.getExperienceInfo();
            if (experienceInfo != null) {
                final LiveConfigurations liveConfigurations3 = this.this$0;
                final AnalyticsHelper analyticsHelper = this.$analyticsHelper;
                final CacheTTlConfigUtil cacheTTlConfigUtil = this.$cacheTTlConfigUtil;
                experienceInfo.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$1$$ExternalSyntheticLambda2
                    @Override // com.disney.wdpro.dash.ChangeListener
                    public final void onChange(Object obj2) {
                        LiveConfigurations.AnonymousClass1.invokeSuspend$lambda$4(liveConfigurations3, analyticsHelper, cacheTTlConfigUtil, (Result) obj2);
                    }
                });
            }
            Result<Boolean> resultIsOnPropertyByDefault = this.$dashboardRepository.isOnPropertyByDefault();
            if (resultIsOnPropertyByDefault != null) {
                final LiveConfigurations liveConfigurations4 = this.this$0;
                resultIsOnPropertyByDefault.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$1$$ExternalSyntheticLambda3
                    @Override // com.disney.wdpro.dash.ChangeListener
                    public final void onChange(Object obj2) {
                        LiveConfigurations.AnonymousClass1.invokeSuspend$lambda$5(liveConfigurations4, (Result) obj2);
                    }
                });
            }
            Result<DashboardConfiguration> dashboardConfiguration = this.$dashboardRepository.getDashboardConfiguration();
            if (dashboardConfiguration != null) {
                final LiveConfigurations liveConfigurations5 = this.this$0;
                dashboardConfiguration.addChangeListener(new ChangeListener() { // from class: com.disney.wdpro.commons.config.LiveConfigurations$1$$ExternalSyntheticLambda4
                    @Override // com.disney.wdpro.dash.ChangeListener
                    public final void onChange(Object obj2) {
                        LiveConfigurations.AnonymousClass1.invokeSuspend$lambda$6(liveConfigurations5, (Result) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(LiveConfigurations liveConfigurations, Result it) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            liveConfigurations.set_finderConfig((FinderConfigurationModel) CollectionsKt.lastOrNull((List) it));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(LiveConfigurations liveConfigurations, Result it) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            liveConfigurations.set_glueTextModel((GlueTextModel) CollectionsKt.lastOrNull((List) it));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$4(LiveConfigurations liveConfigurations, AnalyticsHelper analyticsHelper, CacheTTlConfigUtil cacheTTlConfigUtil, Result it) {
            ExperienceInfo.Config configSection;
            CacheTTLSection cacheTtlInMinutes;
            ExperienceInfo.Config configSection2;
            ExperienceInfo.General generalSection;
            String minAppVersionEnableAdobeEdge;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            liveConfigurations.set_experienceInfo((ExperienceInfo) CollectionsKt.lastOrNull((List) it));
            ExperienceInfo experienceInfo = liveConfigurations.get_experienceInfo();
            if (experienceInfo != null && (configSection2 = experienceInfo.getConfigSection()) != null && (generalSection = configSection2.getGeneralSection()) != null && (minAppVersionEnableAdobeEdge = generalSection.getMinAppVersionEnableAdobeEdge()) != null) {
                analyticsHelper.setEdgeAsDefaultTracker(Boolean.valueOf(liveConfigurations.isAdobeEdgeEnabled(minAppVersionEnableAdobeEdge)));
            }
            ExperienceInfo experienceInfo2 = liveConfigurations.get_experienceInfo();
            if (experienceInfo2 != null && (configSection = experienceInfo2.getConfigSection()) != null && (cacheTtlInMinutes = configSection.getCacheTtlInMinutes()) != null) {
                cacheTTlConfigUtil.saveCacheTTL(cacheTtlInMinutes);
            }
            ExperienceInfo experienceInfo3 = liveConfigurations.get_experienceInfo();
            liveConfigurations.set_ctasInfo(experienceInfo3 != null ? experienceInfo3.getCtasSection() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$5(LiveConfigurations liveConfigurations, Result it) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            liveConfigurations.set_isOnPropertyByDefault((Boolean) CollectionsKt.lastOrNull((List) it));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$6(LiveConfigurations liveConfigurations, Result it) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            liveConfigurations.set_dashboardConfiguration((DashboardConfiguration) CollectionsKt.lastOrNull((List) it));
        }
    }

    public boolean isAdobeEdgeEnabled(String minVersionForAdobe) {
        Intrinsics.checkNotNullParameter(minVersionForAdobe, "minVersionForAdobe");
        return this.appVersionUtils.lowerThanAppVersion(minVersionForAdobe, false);
    }

    public GlueTextModel getGlueTextModel() {
        return get_glueTextModel();
    }
}
