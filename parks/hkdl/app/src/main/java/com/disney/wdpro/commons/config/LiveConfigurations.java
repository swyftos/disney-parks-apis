package com.disney.wdpro.commons.config;

import android.content.Context;
import android.text.TextUtils;
import bp.a0;
import bp.r;
import bp.s;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.facility.model.CacheTTLSection;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import js.q;
import js.x;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 ¶\u00012\u00020\u0001:\u0002¶\u0001B]\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u0004\u0018\u00010\u00182\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00180*¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b1\u0010.J\r\u00102\u001a\u00020\u001a¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u001a¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b5\u0010.J\u000f\u00106\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b6\u0010.J\r\u00107\u001a\u00020\u001a¢\u0006\u0004\b7\u00103J\r\u00108\u001a\u00020\u001a¢\u0006\u0004\b8\u00103J\u000f\u00109\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001a¢\u0006\u0004\b;\u00103J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b?\u0010.J\u000f\u0010@\u001a\u0004\u0018\u00010'¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bC\u0010DJO\u0010H\u001aD\u0012\f\u0012\n F*\u0004\u0018\u00010\u00180\u0018\u0012\f\u0012\n F*\u0004\u0018\u00010\u00180\u0018\u0018\u0001 F* \u0012\f\u0012\n F*\u0004\u0018\u00010\u00180\u0018\u0012\f\u0012\n F*\u0004\u0018\u00010\u00180\u0018\u0018\u00010G0E¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bJ\u00100J\u000f\u0010K\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bK\u0010.J\u0015\u0010M\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u0018¢\u0006\u0004\bM\u0010\u001cJ\u000f\u0010N\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bN\u0010.J\u000f\u0010O\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bO\u0010.J\u000f\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u0004\u0018\u00010Y¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\\¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u0004\u0018\u00010]¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020'¢\u0006\u0004\bh\u0010)J\u000f\u0010i\u001a\u0004\u0018\u00010S¢\u0006\u0004\bi\u0010UJ\r\u0010j\u001a\u00020'¢\u0006\u0004\bj\u0010)J\u0010\u0010k\u001a\u00020\u001aH\u0086@¢\u0006\u0004\bk\u0010lJ\u001f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001a0n2\b\b\u0002\u0010m\u001a\u00020\u0012H\u0007¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020\u001aH\u0086@¢\u0006\u0004\bq\u0010lJ\u001a\u0010s\u001a\u00020'2\b\b\u0002\u0010r\u001a\u00020'H\u0086@¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u00020\u001aH\u0086@¢\u0006\u0004\bu\u0010lJ\r\u0010v\u001a\u00020\u001a¢\u0006\u0004\bv\u00103J\u000f\u0010w\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bw\u0010.J\u0015\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180x¢\u0006\u0004\by\u0010zR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010{R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010|R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010}R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010~R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u007fR\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0080\u0001R\u0017\u0010\u0081\u0001\u001a\u00020'8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R6\u0010\u0089\u0001\u001a\u0004\u0018\u00010B2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010B8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010D\"\u0006\b\u0087\u0001\u0010\u0088\u0001R9\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008a\u00012\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u008a\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u0085\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R6\u0010\u0095\u0001\u001a\u0004\u0018\u00010S2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010S8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0085\u0001\u001a\u0005\b\u0092\u0001\u0010U\"\u0006\b\u0093\u0001\u0010\u0094\u0001RB\u0010\u009a\u0001\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\\2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\\8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010\u0085\u0001\u001a\u0005\b\u0097\u0001\u0010_\"\u0006\b\u0098\u0001\u0010\u0099\u0001R6\u0010\u009f\u0001\u001a\u0004\u0018\u00010]2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010]8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u0085\u0001\u001a\u0005\b\u009c\u0001\u0010a\"\u0006\b\u009d\u0001\u0010\u009e\u0001R6\u0010¤\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b \u0001\u0010\u0085\u0001\u001a\u0005\b¡\u0001\u0010:\"\u0006\b¢\u0001\u0010£\u0001R9\u0010«\u0001\u001a\u0005\u0018\u00010¥\u00012\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010¥\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u0085\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R \u0010\u00ad\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R$\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\\0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\\0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R%\u0010³\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008a\u00010\\0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R$\u0010´\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\\0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010±\u0001R%\u0010µ\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¥\u00010\\0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001¨\u0006·\u0001"}, d2 = {"Lcom/disney/wdpro/commons/config/LiveConfigurations;", "", "Ljs/j;", "experienceRepository", "Ljs/q;", "finderConfigurationRepository", "Ljs/x;", "glueTextRepository", "Ljs/f;", "dashboardRepository", "Lbp/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;", "cacheTTlConfigUtil", "Lqm/j;", "analyticsHelper", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "<init>", "(Ljs/j;Ljs/q;Ljs/x;Ljs/f;Lbp/a;Lcom/disney/wdpro/commons/config/CacheTTlConfigUtil;Lqm/j;Landroid/content/Context;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "", "minAppVersionCode", "", "isUpgradeRequired", "(Ljava/lang/String;)Z", "minVersion", "", "saveLocalizationToggle", "(Ljava/lang/String;)V", "observeNonEnglishLocaleGate", "()V", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Strings$KeyBuilder;", "key", "getFinderStringByKey", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$Strings$KeyBuilder;)Ljava/lang/String;", "", "getLiveChatExpiryPeriod", "()I", "", "getLiveChatEnabledResorts", "()Ljava/util/List;", "getMinAppVersionForAsyncMessaging", "()Ljava/lang/String;", "isAsyncMessagingEnabled", "(Lbp/a;)Z", "getMinAppVersionForSalesforceMessaging", "isOneTrustEnabled", "()Z", "isNRNativeCrashReportEnabled", "getMinAppVersionForDynamicMessagingIOS", "getMinVersionEnableInstallTutorial", "isNextBusAvailable", "isAPHybridBlockoutForParkHoursEnabled", "isOnPropertyByDefault", "()Ljava/lang/Boolean;", "shouldShowMap", "Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;", "getDefaultLocation", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;", "getDistinctlyDisneyAnimationUrl", "getDistinctlyDisneyMaxDuration", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "getFinderConfiguration", "()Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "", "kotlin.jvm.PlatformType", "", "getAnalyticsListValuesMap", "()Ljava/util/Map;", "isSkylinerEnabled", "getMinAppVersionForSkyliner", "minVersionForAdobe", "isAdobeEdgeEnabled", "getMinAppVersionForAdobeEdge", "getMinAppVersionForLinkToAccount", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel$DestinationConfig;", "getDestinationConfig", "()Lcom/disney/wdpro/facility/model/FinderConfigurationModel$DestinationConfig;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "getCtasInfo", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenConfig;", "getLoadingScreenConfig", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenConfig;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenStrings;", "getLoadingScreenStrings", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$LoadingScreenModel$LoadingScreenStrings;", "Ldp/g;", "Lcom/disney/wdpro/facility/localization/GlueTextModel;", "getGlueTextLiveData", "()Ldp/g;", "getGlueTextModel", "()Lcom/disney/wdpro/facility/localization/GlueTextModel;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$FDS;", "getFDSSection", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$FDS;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$PushNotificationsServiceConfig;", "getMobileNotificationServiceConfig", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$PushNotificationsServiceConfig;", "getParkDaysToShow", "getCTAsSection", "getMyPlansDaysToShow", "isSocketEnabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatcher", "Ljava/util/concurrent/CompletableFuture;", "awaitIsSocketEnabled", "(Lkotlinx/coroutines/l0;)Ljava/util/concurrent/CompletableFuture;", "awaitIsSpinnerTrackingEnabled", "threshold", "awaitMinSpinnerTimeOr", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitIsOneTrustSyncEnabled", "isSessionSyncCaptureEnabled", "getSessionSyncFilterJson", "Lln0/i;", "getMapTilesVersionFlow", "()Lln0/i;", "Ljs/j;", "Ljs/q;", "Lbp/a;", "Landroid/content/Context;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "daysToShowDefault", "I", "<set-?>", "_finderConfig$delegate", "Lbp/r;", "get_finderConfig", "set_finderConfig", "(Lcom/disney/wdpro/facility/model/FinderConfigurationModel;)V", "_finderConfig", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "_experienceInfo$delegate", "get_experienceInfo", "()Lcom/disney/wdpro/facility/model/ExperienceInfo;", "set_experienceInfo", "(Lcom/disney/wdpro/facility/model/ExperienceInfo;)V", "_experienceInfo", "_ctasInfo$delegate", "get_ctasInfo", "set_ctasInfo", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;)V", "_ctasInfo", "_glueTextLiveData$delegate", "get_glueTextLiveData", "set_glueTextLiveData", "(Ldp/g;)V", "_glueTextLiveData", "_glueTextModel$delegate", "get_glueTextModel", "set_glueTextModel", "(Lcom/disney/wdpro/facility/localization/GlueTextModel;)V", "_glueTextModel", "_isOnPropertyByDefault$delegate", "get_isOnPropertyByDefault", "set_isOnPropertyByDefault", "(Ljava/lang/Boolean;)V", "_isOnPropertyByDefault", "Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "_dashboardConfiguration$delegate", "get_dashboardConfiguration", "()Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "set_dashboardConfiguration", "(Lcom/disney/wdpro/facility/model/DashboardConfiguration;)V", "_dashboardConfiguration", "Lln0/d0;", "_mapTilesVersionFlow", "Lln0/d0;", "Ldp/a;", "finderConfigListener", "Ldp/a;", "glueTextListener", "experienceListener", "isOnPropertyListener", "dashboardListener", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLiveConfigurations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveConfigurations.kt\ncom/disney/wdpro/commons/config/LiveConfigurations\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n37#2,2:686\n1#3:688\n*S KotlinDebug\n*F\n+ 1 LiveConfigurations.kt\ncom/disney/wdpro/commons/config/LiveConfigurations\n*L\n222#1:686,2\n*E\n"})
public class LiveConfigurations {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_finderConfig", "get_finderConfig()Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_experienceInfo", "get_experienceInfo()Lcom/disney/wdpro/facility/model/ExperienceInfo;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_ctasInfo", "get_ctasInfo()Lcom/disney/wdpro/facility/model/ExperienceInfo$Ctas;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_glueTextLiveData", "get_glueTextLiveData()Lcom/disney/wdpro/dash/Result;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_glueTextModel", "get_glueTextModel()Lcom/disney/wdpro/facility/localization/GlueTextModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_isOnPropertyByDefault", "get_isOnPropertyByDefault()Ljava/lang/Boolean;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LiveConfigurations.class, "_dashboardConfiguration", "get_dashboardConfiguration()Lcom/disney/wdpro/facility/model/DashboardConfiguration;", 0))};
    private static final String MIN_VERSION_ENABLE_MAP = "minVersionEnableMap";
    public static final String PREF_NON_ENGLISH_LOCALE_ALLOWED = "nonEnglishLocaleAllowed";
    public static final String REGEX_LIVE_CHAT_RESORTS = "\\s*;\\s*";
    private static final String REMOTE_KEY_MIN_VERSION_FOR_LOCALE = "minAppVersionForSpanishSupport";
    public static final String REMOTE_KEY_SESSION_SYNC_FILTER = "sessionSyncStatusFilter";

    /* JADX INFO: renamed from: _ctasInfo$delegate, reason: from kotlin metadata */
    private final r _ctasInfo;

    /* JADX INFO: renamed from: _dashboardConfiguration$delegate, reason: from kotlin metadata */
    private final r _dashboardConfiguration;

    /* JADX INFO: renamed from: _experienceInfo$delegate, reason: from kotlin metadata */
    private final r _experienceInfo;

    /* JADX INFO: renamed from: _finderConfig$delegate, reason: from kotlin metadata */
    private final r _finderConfig;

    /* JADX INFO: renamed from: _glueTextLiveData$delegate, reason: from kotlin metadata */
    private final r _glueTextLiveData;

    /* JADX INFO: renamed from: _glueTextModel$delegate, reason: from kotlin metadata */
    private final r _glueTextModel;

    /* JADX INFO: renamed from: _isOnPropertyByDefault$delegate, reason: from kotlin metadata */
    private final r _isOnPropertyByDefault;
    private final d0<String> _mapTilesVersionFlow;
    private final bp.a appVersionUtils;
    private final Context context;
    private final dp.a<dp.g<DashboardConfiguration>> dashboardListener;
    private final int daysToShowDefault;
    private final dp.a<dp.g<ExperienceInfo>> experienceListener;
    private final js.j experienceRepository;
    private final dp.a<dp.g<FinderConfigurationModel>> finderConfigListener;
    private final q finderConfigurationRepository;
    private final dp.a<dp.g<GlueTextModel>> glueTextListener;
    private final l0 ioDispatcher;
    private final dp.a<dp.g<Boolean>> isOnPropertyListener;
    private final RemoteConfiguration remoteConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$awaitIsOneTrustSyncEnabled$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations", f = "LiveConfigurations.kt", i = {}, l = {600}, m = "awaitIsOneTrustSyncEnabled", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveConfigurations.this.awaitIsOneTrustSyncEnabled(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$awaitIsSocketEnabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations$awaitIsSocketEnabled$1", f = "LiveConfigurations.kt", i = {}, l = {556}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02931 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C02931(Continuation<? super C02931> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LiveConfigurations.this.new C02931(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            LiveConfigurations liveConfigurations = LiveConfigurations.this;
            this.label = 1;
            Object objIsSocketEnabled = liveConfigurations.isSocketEnabled(this);
            return objIsSocketEnabled == coroutine_suspended ? coroutine_suspended : objIsSocketEnabled;
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$awaitIsSpinnerTrackingEnabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations", f = "LiveConfigurations.kt", i = {}, l = {567}, m = "awaitIsSpinnerTrackingEnabled", n = {}, s = {}, v = 1)
    static final class C02941 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C02941(Continuation<? super C02941> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveConfigurations.this.awaitIsSpinnerTrackingEnabled(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$awaitMinSpinnerTimeOr$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations", f = "LiveConfigurations.kt", i = {0}, l = {586}, m = "awaitMinSpinnerTimeOr", n = {"threshold"}, s = {"I$0"}, v = 1)
    static final class C02951 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C02951(Continuation<? super C02951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveConfigurations.this.awaitMinSpinnerTimeOr(0, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$isSocketEnabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations", f = "LiveConfigurations.kt", i = {}, l = {540}, m = "isSocketEnabled", n = {}, s = {}, v = 1)
    static final class C02961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C02961(Continuation<? super C02961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveConfigurations.this.isSocketEnabled(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$observeNonEnglishLocaleGate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations$observeNonEnglishLocaleGate$1", f = "LiveConfigurations.kt", i = {}, l = {661}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02971 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.commons.config.LiveConfigurations$observeNonEnglishLocaleGate$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "minVersion", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations$observeNonEnglishLocaleGate$1$1", f = "LiveConfigurations.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00341 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LiveConfigurations this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(LiveConfigurations liveConfigurations, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.this$0 = liveConfigurations;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00341 c00341 = new C00341(this.this$0, continuation);
                c00341.L$0 = obj;
                return c00341;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.saveLocalizationToggle(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C02971(Continuation<? super C02971> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveConfigurations.this.new C02971(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarN = ln0.k.N(LiveConfigurations.this.remoteConfiguration.getAsTypeFlow(LiveConfigurations.REMOTE_KEY_MIN_VERSION_FOR_LOCALE, String.class), LiveConfigurations.this.ioDispatcher);
                C00341 c00341 = new C00341(LiveConfigurations.this, null);
                this.label = 1;
                if (ln0.k.l(iVarN, c00341, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public LiveConfigurations(js.j jVar, q qVar, final x xVar, final js.f fVar, bp.a aVar, final CacheTTlConfigUtil cacheTTlConfigUtil, final qm.j jVar2, Context context, @Named("ioDispatcher") l0 l0Var, RemoteConfiguration remoteConfiguration) {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel.DestinationConfig destinationConfig;
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(qVar, "finderConfigurationRepository");
        Intrinsics.checkNotNullParameter(fVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(cacheTTlConfigUtil, "cacheTTlConfigUtil");
        Intrinsics.checkNotNullParameter(jVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        this.experienceRepository = jVar;
        this.finderConfigurationRepository = qVar;
        this.appVersionUtils = aVar;
        this.context = context;
        this.ioDispatcher = l0Var;
        this.remoteConfiguration = remoteConfiguration;
        this.daysToShowDefault = 42;
        this._finderConfig = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.c
            public final Object invoke() {
                return LiveConfigurations._finderConfig_delegate$lambda$0(this.a);
            }
        });
        this._experienceInfo = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.l
            public final Object invoke() {
                return LiveConfigurations._experienceInfo_delegate$lambda$0(this.a);
            }
        });
        this._ctasInfo = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.m
            public final Object invoke() {
                return LiveConfigurations._ctasInfo_delegate$lambda$0(this.a);
            }
        });
        this._glueTextLiveData = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.n
            public final Object invoke() {
                return LiveConfigurations._glueTextLiveData_delegate$lambda$0(xVar);
            }
        });
        this._glueTextModel = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.o
            public final Object invoke() {
                return LiveConfigurations._glueTextModel_delegate$lambda$0(xVar);
            }
        });
        this._isOnPropertyByDefault = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.p
            public final Object invoke() {
                return LiveConfigurations._isOnPropertyByDefault_delegate$lambda$0(fVar);
            }
        });
        this._dashboardConfiguration = s.a(new Function0() { // from class: com.disney.wdpro.commons.config.d
            public final Object invoke() {
                return LiveConfigurations._dashboardConfiguration_delegate$lambda$0(fVar);
            }
        });
        FinderConfigurationModel finderConfigurationModel = get_finderConfig();
        this._mapTilesVersionFlow = s0.a((finderConfigurationModel == null || (config = finderConfigurationModel.getConfig()) == null || (destinationConfig = config.getDestinationConfig()) == null) ? null : destinationConfig.getMapTilesVersion());
        this.finderConfigListener = new dp.a() { // from class: com.disney.wdpro.commons.config.e
            @Override // dp.a
            public final void a(Object obj) {
                LiveConfigurations.finderConfigListener$lambda$0(this.a, (dp.g) obj);
            }
        };
        this.glueTextListener = new dp.a() { // from class: com.disney.wdpro.commons.config.f
            @Override // dp.a
            public final void a(Object obj) {
                LiveConfigurations.glueTextListener$lambda$0(this.a, (dp.g) obj);
            }
        };
        this.experienceListener = new dp.a() { // from class: com.disney.wdpro.commons.config.g
            @Override // dp.a
            public final void a(Object obj) {
                LiveConfigurations.experienceListener$lambda$0(this.a, jVar2, cacheTTlConfigUtil, (dp.g) obj);
            }
        };
        this.isOnPropertyListener = new dp.a() { // from class: com.disney.wdpro.commons.config.h
            @Override // dp.a
            public final void a(Object obj) {
                LiveConfigurations.isOnPropertyListener$lambda$0(this.a, (dp.g) obj);
            }
        };
        this.dashboardListener = new dp.a() { // from class: com.disney.wdpro.commons.config.i
            @Override // dp.a
            public final void a(Object obj) {
                LiveConfigurations.dashboardListener$lambda$0(this.a, (dp.g) obj);
            }
        };
        no.a.INSTANCE.d(new Function0() { // from class: com.disney.wdpro.commons.config.j
            public final Object invoke() {
                return LiveConfigurations._init_$lambda$0(this.a, xVar, fVar);
            }
        }, new Function0() { // from class: com.disney.wdpro.commons.config.k
            public final Object invoke() {
                return LiveConfigurations._init_$lambda$1(this.a, xVar, fVar);
            }
        });
        observeNonEnglishLocaleGate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExperienceInfo.Ctas _ctasInfo_delegate$lambda$0(LiveConfigurations liveConfigurations) {
        ExperienceInfo experienceInfo = liveConfigurations.get_experienceInfo();
        if (experienceInfo != null) {
            return experienceInfo.getCtasSection();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardConfiguration _dashboardConfiguration_delegate$lambda$0(js.f fVar) {
        dp.g<DashboardConfiguration> gVarC = fVar.c();
        if (gVarC != null) {
            return (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExperienceInfo _experienceInfo_delegate$lambda$0(LiveConfigurations liveConfigurations) {
        dp.g<ExperienceInfo> gVarD = liveConfigurations.experienceRepository.d();
        if (gVarD != null) {
            return (ExperienceInfo) CollectionsKt.firstOrNull(gVarD);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FinderConfigurationModel _finderConfig_delegate$lambda$0(LiveConfigurations liveConfigurations) {
        dp.g<FinderConfigurationModel> gVarA = liveConfigurations.finderConfigurationRepository.a();
        if (gVarA != null) {
            return (FinderConfigurationModel) CollectionsKt.firstOrNull(gVarA);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dp.g _glueTextLiveData_delegate$lambda$0(x xVar) {
        if (xVar != null) {
            return xVar.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlueTextModel _glueTextModel_delegate$lambda$0(x xVar) {
        dp.g<GlueTextModel> gVarB;
        if (xVar == null || (gVarB = xVar.b()) == null) {
            return null;
        }
        return (GlueTextModel) CollectionsKt.lastOrNull(gVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(LiveConfigurations liveConfigurations, x xVar, js.f fVar) {
        dp.g<GlueTextModel> gVarB;
        dp.g<FinderConfigurationModel> gVarA = liveConfigurations.finderConfigurationRepository.a();
        if (gVarA != null) {
            gVarA.V(liveConfigurations.finderConfigListener);
        }
        if (xVar != null && (gVarB = xVar.b()) != null) {
            gVarB.V(liveConfigurations.glueTextListener);
        }
        dp.g<ExperienceInfo> gVarD = liveConfigurations.experienceRepository.d();
        if (gVarD != null) {
            gVarD.V(liveConfigurations.experienceListener);
        }
        dp.g<Boolean> gVarE = fVar.e();
        if (gVarE != null) {
            gVarE.V(liveConfigurations.isOnPropertyListener);
        }
        dp.g<DashboardConfiguration> gVarC = fVar.c();
        if (gVarC != null) {
            gVarC.V(liveConfigurations.dashboardListener);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(LiveConfigurations liveConfigurations, x xVar, js.f fVar) {
        dp.g<GlueTextModel> gVarB;
        dp.g<FinderConfigurationModel> gVarA = liveConfigurations.finderConfigurationRepository.a();
        if (gVarA != null) {
            gVarA.y(liveConfigurations.finderConfigListener);
        }
        if (xVar != null && (gVarB = xVar.b()) != null) {
            gVarB.y(liveConfigurations.glueTextListener);
        }
        dp.g<ExperienceInfo> gVarD = liveConfigurations.experienceRepository.d();
        if (gVarD != null) {
            gVarD.y(liveConfigurations.experienceListener);
        }
        dp.g<Boolean> gVarE = fVar.e();
        if (gVarE != null) {
            gVarE.y(liveConfigurations.isOnPropertyListener);
        }
        dp.g<DashboardConfiguration> gVarC = fVar.c();
        if (gVarC != null) {
            gVarC.y(liveConfigurations.dashboardListener);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean _isOnPropertyByDefault_delegate$lambda$0(js.f fVar) {
        dp.g<Boolean> gVarE = fVar.e();
        if (gVarE != null) {
            return (Boolean) CollectionsKt.firstOrNull(gVarE);
        }
        return null;
    }

    public static /* synthetic */ CompletableFuture awaitIsSocketEnabled$default(LiveConfigurations liveConfigurations, l0 l0Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitIsSocketEnabled");
        }
        if ((i & 1) != 0) {
            l0Var = g1.b();
        }
        return liveConfigurations.awaitIsSocketEnabled(l0Var);
    }

    public static /* synthetic */ Object awaitMinSpinnerTimeOr$default(LiveConfigurations liveConfigurations, int i, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitMinSpinnerTimeOr");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return liveConfigurations.awaitMinSpinnerTimeOr(i, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dashboardListener$lambda$0(LiveConfigurations liveConfigurations, dp.g gVar) {
        Intrinsics.checkNotNull(gVar);
        liveConfigurations.set_dashboardConfiguration((DashboardConfiguration) CollectionsKt.lastOrNull(gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void experienceListener$lambda$0(LiveConfigurations liveConfigurations, qm.j jVar, CacheTTlConfigUtil cacheTTlConfigUtil, dp.g gVar) {
        ExperienceInfo.Config configSection;
        CacheTTLSection cacheTtlInMinutes;
        ExperienceInfo.Config configSection2;
        ExperienceInfo.General generalSection;
        String minAppVersionEnableAdobeEdge;
        Intrinsics.checkNotNull(gVar);
        liveConfigurations.set_experienceInfo((ExperienceInfo) CollectionsKt.lastOrNull(gVar));
        ExperienceInfo experienceInfo = liveConfigurations.get_experienceInfo();
        if (experienceInfo != null && (configSection2 = experienceInfo.getConfigSection()) != null && (generalSection = configSection2.getGeneralSection()) != null && (minAppVersionEnableAdobeEdge = generalSection.getMinAppVersionEnableAdobeEdge()) != null) {
            jVar.j(Boolean.valueOf(liveConfigurations.isAdobeEdgeEnabled(minAppVersionEnableAdobeEdge)));
        }
        ExperienceInfo experienceInfo2 = liveConfigurations.get_experienceInfo();
        if (experienceInfo2 != null && (configSection = experienceInfo2.getConfigSection()) != null && (cacheTtlInMinutes = configSection.getCacheTtlInMinutes()) != null) {
            cacheTTlConfigUtil.saveCacheTTL(cacheTtlInMinutes);
        }
        ExperienceInfo experienceInfo3 = liveConfigurations.get_experienceInfo();
        liveConfigurations.set_ctasInfo(experienceInfo3 != null ? experienceInfo3.getCtasSection() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finderConfigListener$lambda$0(LiveConfigurations liveConfigurations, dp.g gVar) {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel.DestinationConfig destinationConfig;
        Intrinsics.checkNotNull(gVar);
        liveConfigurations.set_finderConfig((FinderConfigurationModel) CollectionsKt.lastOrNull(gVar));
        d0<String> d0Var = liveConfigurations._mapTilesVersionFlow;
        FinderConfigurationModel finderConfigurationModel = liveConfigurations.get_finderConfig();
        d0Var.setValue((finderConfigurationModel == null || (config = finderConfigurationModel.getConfig()) == null || (destinationConfig = config.getDestinationConfig()) == null) ? null : destinationConfig.getMapTilesVersion());
    }

    private final ExperienceInfo.Ctas get_ctasInfo() {
        return (ExperienceInfo.Ctas) this._ctasInfo.getValue(this, $$delegatedProperties[2]);
    }

    private final DashboardConfiguration get_dashboardConfiguration() {
        return (DashboardConfiguration) this._dashboardConfiguration.getValue(this, $$delegatedProperties[6]);
    }

    private final ExperienceInfo get_experienceInfo() {
        return (ExperienceInfo) this._experienceInfo.getValue(this, $$delegatedProperties[1]);
    }

    private final FinderConfigurationModel get_finderConfig() {
        return (FinderConfigurationModel) this._finderConfig.getValue(this, $$delegatedProperties[0]);
    }

    private final dp.g<GlueTextModel> get_glueTextLiveData() {
        return (dp.g) this._glueTextLiveData.getValue(this, $$delegatedProperties[3]);
    }

    private final GlueTextModel get_glueTextModel() {
        return (GlueTextModel) this._glueTextModel.getValue(this, $$delegatedProperties[4]);
    }

    private final Boolean get_isOnPropertyByDefault() {
        return (Boolean) this._isOnPropertyByDefault.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void glueTextListener$lambda$0(LiveConfigurations liveConfigurations, dp.g gVar) {
        Intrinsics.checkNotNull(gVar);
        liveConfigurations.set_glueTextModel((GlueTextModel) CollectionsKt.lastOrNull(gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isOnPropertyListener$lambda$0(LiveConfigurations liveConfigurations, dp.g gVar) {
        Intrinsics.checkNotNull(gVar);
        liveConfigurations.set_isOnPropertyByDefault((Boolean) CollectionsKt.lastOrNull(gVar));
    }

    private final boolean isUpgradeRequired(String minAppVersionCode) {
        if (TextUtils.isEmpty(minAppVersionCode)) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionCode, false);
    }

    private final void observeNonEnglishLocaleGate() {
        kotlinx.coroutines.i.d(q0.a(b3.b((f2) null, 1, (Object) null).plus(this.ioDispatcher)), (CoroutineContext) null, (r0) null, new C02971(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveLocalizationToggle(String minVersion) {
        if (minVersion == null || StringsKt.isBlank(minVersion)) {
            minVersion = null;
        }
        bp.x.n(this.context, PREF_NON_ENGLISH_LOCALE_ALLOWED, this.appVersionUtils.b(minVersion, true));
    }

    private final void set_ctasInfo(ExperienceInfo.Ctas ctas) {
        this._ctasInfo.setValue(this, $$delegatedProperties[2], ctas);
    }

    private final void set_dashboardConfiguration(DashboardConfiguration dashboardConfiguration) {
        this._dashboardConfiguration.setValue(this, $$delegatedProperties[6], dashboardConfiguration);
    }

    private final void set_experienceInfo(ExperienceInfo experienceInfo) {
        this._experienceInfo.setValue(this, $$delegatedProperties[1], experienceInfo);
    }

    private final void set_finderConfig(FinderConfigurationModel finderConfigurationModel) {
        this._finderConfig.setValue(this, $$delegatedProperties[0], finderConfigurationModel);
    }

    private final void set_glueTextLiveData(dp.g<GlueTextModel> gVar) {
        this._glueTextLiveData.setValue(this, $$delegatedProperties[3], gVar);
    }

    private final void set_glueTextModel(GlueTextModel glueTextModel) {
        this._glueTextModel.setValue(this, $$delegatedProperties[4], glueTextModel);
    }

    private final void set_isOnPropertyByDefault(Boolean bool) {
        this._isOnPropertyByDefault.setValue(this, $$delegatedProperties[5], bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitIsOneTrustSyncEnabled(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            LiveConfigurations$awaitIsOneTrustSyncEnabled$version$1 liveConfigurations$awaitIsOneTrustSyncEnabled$version$1 = new LiveConfigurations$awaitIsOneTrustSyncEnabled$version$1(this, null);
            anonymousClass1.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, liveConfigurations$awaitIsOneTrustSyncEnabled$version$1, anonymousClass1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        return Boxing.boxBoolean(this.appVersionUtils.b((String) objG, false));
    }

    @JvmOverloads
    public final CompletableFuture<Boolean> awaitIsSocketEnabled() {
        return awaitIsSocketEnabled$default(this, null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitIsSpinnerTrackingEnabled(Continuation<? super Boolean> continuation) {
        C02941 c02941;
        if (continuation instanceof C02941) {
            c02941 = (C02941) continuation;
            int i = c02941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02941.label = i - Integer.MIN_VALUE;
            } else {
                c02941 = new C02941(continuation);
            }
        } else {
            c02941 = new C02941(continuation);
        }
        Object objG = c02941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            LiveConfigurations$awaitIsSpinnerTrackingEnabled$version$1 liveConfigurations$awaitIsSpinnerTrackingEnabled$version$1 = new LiveConfigurations$awaitIsSpinnerTrackingEnabled$version$1(this, null);
            c02941.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, liveConfigurations$awaitIsSpinnerTrackingEnabled$version$1, c02941);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        return Boxing.boxBoolean(this.appVersionUtils.b((String) objG, true));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitMinSpinnerTimeOr(int i, Continuation<? super Integer> continuation) {
        C02951 c02951;
        if (continuation instanceof C02951) {
            c02951 = (C02951) continuation;
            int i2 = c02951.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02951.label = i2 - Integer.MIN_VALUE;
            } else {
                c02951 = new C02951(continuation);
            }
        } else {
            c02951 = new C02951(continuation);
        }
        Object objG = c02951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c02951.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            LiveConfigurations$awaitMinSpinnerTimeOr$time$1 liveConfigurations$awaitMinSpinnerTimeOr$time$1 = new LiveConfigurations$awaitMinSpinnerTimeOr$time$1(this, null);
            c02951.I$0 = i;
            c02951.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, liveConfigurations$awaitMinSpinnerTimeOr$time$1, c02951);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c02951.I$0;
            ResultKt.throwOnFailure(objG);
        }
        Long l = (Long) objG;
        if (l != null) {
            i = (int) l.longValue();
        }
        return Boxing.boxInt(i);
    }

    public final Map<String, String> getAnalyticsListValuesMap() {
        DashboardConfiguration.Configuration config;
        DashboardConfiguration.Analytics analytics;
        DashboardConfiguration dashboardConfiguration = get_dashboardConfiguration();
        if (dashboardConfiguration == null || (config = dashboardConfiguration.getConfig()) == null || (analytics = config.getAnalytics()) == null) {
            return null;
        }
        return analytics.getAnalyticsListValueMapping();
    }

    public final ExperienceInfo.Ctas getCTAsSection() {
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo != null) {
            return experienceInfo.getCtasSection();
        }
        return null;
    }

    public final ExperienceInfo.Ctas getCtasInfo() {
        return get_ctasInfo();
    }

    public final ExperienceInfo.DefaultLocation getDefaultLocation() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getDefaultLocation();
    }

    public final FinderConfigurationModel.DestinationConfig getDestinationConfig() {
        FinderConfigurationModel.FinderConfig config;
        FinderConfigurationModel finderConfiguration = getFinderConfiguration();
        if (finderConfiguration == null || (config = finderConfiguration.getConfig()) == null) {
            return null;
        }
        return config.getDestinationConfig();
    }

    public final String getDistinctlyDisneyAnimationUrl() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getDistinctlyDisneyAnimationUrl();
    }

    public final Integer getDistinctlyDisneyMaxDuration() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return Integer.valueOf(generalSection.getDistinctlyDisneyMaxDuration());
    }

    public final ExperienceInfo.FDS getFDSSection() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getFds();
    }

    public final FinderConfigurationModel getFinderConfiguration() {
        return get_finderConfig();
    }

    public final String getFinderStringByKey(ExperienceInfo.Strings.KeyBuilder key) {
        ExperienceInfo.Strings stringsSection;
        Map<String, String> finder;
        Intrinsics.checkNotNullParameter(key, "key");
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (stringsSection = experienceInfo.getStringsSection()) == null || (finder = stringsSection.getFinder()) == null) {
            return null;
        }
        return finder.get(key.build());
    }

    public final dp.g<GlueTextModel> getGlueTextLiveData() {
        return get_glueTextLiveData();
    }

    public final GlueTextModel getGlueTextModel() {
        return get_glueTextModel();
    }

    public final List<String> getLiveChatEnabledResorts() {
        ExperienceInfo experienceInfo;
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        String asyncMessagingResorts;
        ExperienceInfo.Config configSection2;
        ExperienceInfo.Async asyncSection2;
        ArrayList arrayList = new ArrayList();
        ExperienceInfo experienceInfo2 = get_experienceInfo();
        String asyncMessagingResorts2 = (experienceInfo2 == null || (configSection2 = experienceInfo2.getConfigSection()) == null || (asyncSection2 = configSection2.getAsyncSection()) == null) ? null : asyncSection2.getAsyncMessagingResorts();
        if (asyncMessagingResorts2 != null && asyncMessagingResorts2.length() != 0 && (experienceInfo = get_experienceInfo()) != null && (configSection = experienceInfo.getConfigSection()) != null && (asyncSection = configSection.getAsyncSection()) != null && (asyncMessagingResorts = asyncSection.getAsyncMessagingResorts()) != null) {
            String[] strArr = (String[]) new Regex(REGEX_LIVE_CHAT_RESORTS).split(asyncMessagingResorts, 0).toArray(new String[0]);
            Collections.addAll(arrayList, Arrays.copyOf(strArr, strArr.length));
        }
        return arrayList;
    }

    public final int getLiveChatExpiryPeriod() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        String asyncMessagingEntryWindowDays = (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) ? null : asyncSection.getAsyncMessagingEntryWindowDays();
        if (asyncMessagingEntryWindowDays != null) {
            return Integer.parseInt(asyncMessagingEntryWindowDays);
        }
        return 0;
    }

    public final ExperienceInfo.LoadingScreenModel.LoadingScreenConfig getLoadingScreenConfig() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getLoadingScreen();
    }

    public final ExperienceInfo.LoadingScreenModel.LoadingScreenStrings getLoadingScreenStrings() {
        ExperienceInfo.Strings stringsSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (stringsSection = experienceInfo.getStringsSection()) == null) {
            return null;
        }
        return stringsSection.getLoadingScreen();
    }

    public final ln0.i<String> getMapTilesVersionFlow() {
        return ln0.k.c(this._mapTilesVersionFlow);
    }

    public final String getMinAppVersionForAdobeEdge() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinAppVersionEnableAdobeEdge();
    }

    public final String getMinAppVersionForAsyncMessaging() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) {
            return null;
        }
        return asyncSection.getMinAppVersionForAsyncMessaging();
    }

    public final String getMinAppVersionForDynamicMessagingIOS() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) {
            return null;
        }
        return asyncSection.getMinAppVersionForDynamicMessagingIOS();
    }

    public final String getMinAppVersionForLinkToAccount() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinAppVersionForLinkToAcctTab();
    }

    public final String getMinAppVersionForSalesforceMessaging() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Async asyncSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (asyncSection = configSection.getAsyncSection()) == null) {
            return null;
        }
        return asyncSection.getMinAppVersionForSalesforceMessaging();
    }

    public final String getMinAppVersionForSkyliner() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.Wayfinding wayFinding;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (wayFinding = configSection.getWayFinding()) == null) {
            return null;
        }
        return wayFinding.getMinAppVersionForSkyliner();
    }

    public final String getMinVersionEnableInstallTutorial() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) {
            return null;
        }
        return generalSection.getMinVersionEnableInstallTutorial();
    }

    public final ExperienceInfo.PushNotificationsServiceConfig getMobileNotificationServiceConfig() {
        ExperienceInfo.Config configSection;
        ExperienceInfo experienceInfo = get_experienceInfo();
        if (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null) {
            return null;
        }
        return configSection.getPushNotifications();
    }

    public final int getMyPlansDaysToShow() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.CalendarConfig calendar;
        String myPlanDaysToShow;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (calendar = configSection.getCalendar()) == null || (myPlanDaysToShow = calendar.getMyPlanDaysToShow()) == null) ? this.daysToShowDefault : a0.e(myPlanDaysToShow, this.daysToShowDefault);
    }

    public final int getParkDaysToShow() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.CalendarConfig calendar;
        String parkDaysToShow;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (calendar = configSection.getCalendar()) == null || (parkDaysToShow = calendar.getParkDaysToShow()) == null) ? this.daysToShowDefault : a0.e(parkDaysToShow, this.daysToShowDefault);
    }

    public final String getSessionSyncFilterJson() {
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, REMOTE_KEY_SESSION_SYNC_FILTER);
        if (asString == null || StringsKt.isBlank(asString)) {
            return null;
        }
        return asString;
    }

    public final boolean isAPHybridBlockoutForParkHoursEnabled() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        bp.a aVar = this.appVersionUtils;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return aVar.b((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForHybridAPBlockouts(), false);
    }

    public final boolean isAdobeEdgeEnabled(String minVersionForAdobe) {
        Intrinsics.checkNotNullParameter(minVersionForAdobe, "minVersionForAdobe");
        return this.appVersionUtils.b(minVersionForAdobe, false);
    }

    public final boolean isAsyncMessagingEnabled(bp.a appVersionUtils) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return appVersionUtils.b(getMinAppVersionForAsyncMessaging(), false);
    }

    public final boolean isNRNativeCrashReportEnabled() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        bp.a aVar = this.appVersionUtils;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return aVar.b((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForNRNativeCrashReportAndroid(), false);
    }

    public final boolean isNextBusAvailable() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        bp.a aVar = this.appVersionUtils;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return aVar.b((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForNextBusSchedules(), false);
    }

    public final Boolean isOnPropertyByDefault() {
        return get_isOnPropertyByDefault();
    }

    public final boolean isOneTrustEnabled() {
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        bp.a aVar = this.appVersionUtils;
        ExperienceInfo experienceInfo = get_experienceInfo();
        return aVar.b((experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.getMinAppVersionForOneTrust(), true);
    }

    public final boolean isSessionSyncCaptureEnabled() {
        return this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForCBSessionSyncStatus"), false);
    }

    public final boolean isSkylinerEnabled(bp.a appVersionUtils) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return appVersionUtils.b(getMinAppVersionForSkyliner(), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isSocketEnabled(Continuation<? super Boolean> continuation) {
        C02961 c02961;
        if (continuation instanceof C02961) {
            c02961 = (C02961) continuation;
            int i = c02961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02961.label = i - Integer.MIN_VALUE;
            } else {
                c02961 = new C02961(continuation);
            }
        } else {
            c02961 = new C02961(continuation);
        }
        Object objG = c02961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02961.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0Var = this.ioDispatcher;
            LiveConfigurations$isSocketEnabled$version$1 liveConfigurations$isSocketEnabled$version$1 = new LiveConfigurations$isSocketEnabled$version$1(this, null);
            c02961.label = 1;
            objG = kotlinx.coroutines.i.g(l0Var, liveConfigurations$isSocketEnabled$version$1, c02961);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        return Boxing.boxBoolean(this.appVersionUtils.b((String) objG, false));
    }

    public final boolean shouldShowMap() {
        DashboardConfiguration.Configuration config;
        Map<String, String> minAppVersions;
        bp.a aVar = this.appVersionUtils;
        DashboardConfiguration dashboardConfiguration = get_dashboardConfiguration();
        return aVar.b((dashboardConfiguration == null || (config = dashboardConfiguration.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null) ? null : minAppVersions.get(MIN_VERSION_ENABLE_MAP), false);
    }

    @JvmOverloads
    public final CompletableFuture<Boolean> awaitIsSocketEnabled(l0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return bp.h.a(dispatcher, new C02931(null));
    }
}
