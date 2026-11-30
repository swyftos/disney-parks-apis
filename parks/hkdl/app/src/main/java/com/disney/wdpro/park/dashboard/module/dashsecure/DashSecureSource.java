package com.disney.wdpro.park.dashboard.module.dashsecure;

import android.graphics.Bitmap;
import com.disney.wdpro.dash.dash_secure.h;
import com.disney.wdpro.dash.dash_secure.u;
import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.dashsecure.ColorsDTO;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.facility.feature.dashsecure.TextDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.park.dashboard.sources.r;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.MultiSinglePassBannerCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseBannerCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import dp.g;
import ep.m;
import ep.w;
import hp.j;
import hp.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.v1;
import kp.d;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0002\u0089\u0001B\u008b\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#JQ\u0010,\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130$2\u001c\u0010)\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020!0&2\u0014\u0010+\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020!0*H\u0002¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b/\u00100J!\u00102\u001a\n\u0012\u0004\u0012\u00020'\u0018\u0001012\b\u0010.\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b2\u00103J!\u00105\u001a\n\u0012\u0004\u0012\u00020'\u0018\u0001042\b\u0010.\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\n\u0012\u0004\u0012\u00020'\u0018\u0001092\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020<H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020<H\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010A\u001a\u00020<H\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bN\u0010OJ\u0019\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0004\bN\u0010PJ%\u0010U\u001a\u0004\u0018\u00010T2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bU\u0010VJE\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0W2\u0014\u0010X\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010W2\b\u0010Y\u001a\u0004\u0018\u00010(2\b\u0010S\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bZ\u0010[J\u001b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b_\u0010`J%\u0010_\u001a\u0004\u0018\u00010^2\b\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010a\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b_\u0010bJ\u001f\u0010f\u001a\u00020(2\u0006\u0010d\u001a\u00020c2\u0006\u0010=\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gJ%\u0010j\u001a\u0004\u0018\u00010(2\b\u0010h\u001a\u0004\u0018\u00010(2\b\u0010i\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020!H\u0016¢\u0006\u0004\bl\u0010#J\u001f\u0010q\u001a\u00020!2\u0006\u0010n\u001a\u00020m2\u0006\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bq\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010sR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010tR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010uR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010vR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010wR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010xR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010yR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010zR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010{R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010|R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010}R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010~R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u007fR&\u0010\u0081\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'090\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource;", "Lcom/disney/wdpro/park/dashboard/sources/r;", "Lep/w;", "publicDB", "semiPrivateDB", "Lbp/a;", "appVersionUtils", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lep/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lhp/i;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigDto;", "dashSecureConfigPublicDao", "Lm10/h;", "dashboardCache", "Lqm/n;", "crashHelper", "Lg50/a;", "premierBannerApi", "Lkp/d;", "cbAuthStorage", "Ljava/util/concurrent/ScheduledExecutorService;", "executorService", "<init>", "(Lep/w;Lep/w;Lbp/a;Lcom/disney/wdpro/park/analytics/i;Ljava/util/Optional;Lep/m;Lcom/disney/wdpro/dash/dash_secure/b;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lhp/i;Lm10/h;Lqm/n;Lg50/a;Lkp/d;Ljava/util/concurrent/ScheduledExecutorService;)V", "", "clearOrchestrators", "()V", "Ldp/g;", "result", "Lkotlin/Function2;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardDto;", "", "orchestratorListener", "Lkotlin/Function1;", "orchestratorRemoveListener", "initListenerOrchestrator", "(Ldp/g;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "documentId", "buildPublicDb", "(Ljava/lang/String;)Lhp/i;", "Lhp/k;", "buildSemiPrivateDb", "(Ljava/lang/String;)Lhp/k;", "Lhp/h;", "buildPrivateDb", "(Ljava/lang/String;)Lhp/h;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigEntryDto;", "entry", "Lcom/disney/wdpro/dash/dash_secure/u;", "buildOrchestrator", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigEntryDto;)Lcom/disney/wdpro/dash/dash_secure/u;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;", "module", "Lcom/disney/wdpro/support/dashboard/CardItem;", "buildCardItem", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;)Lcom/disney/wdpro/support/dashboard/CardItem;", "model", "Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "buildShowcaseBanner", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;)Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "buildShowcaseLarge", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;)Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "buildShowcaseLargeVariant", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;)Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "buildText", "(Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;)Lcom/disney/wdpro/support/dashboard/Text;", "(Lcom/disney/wdpro/support/dashboard/Text;)Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "cta", "orderingId", "Lcom/disney/wdpro/support/dashboard/CTA;", "buildCta", "(Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "analytics", "action", "buildAnalytics", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/facility/dto/MediaDTO;", "image", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "buildImageDefinition", "(Lcom/disney/wdpro/facility/dto/MediaDTO;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "accessibilityText", "(Lcom/disney/wdpro/facility/dto/MediaDTO;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "", "index", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "ctaSList1", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;)Ljava/lang/String;", "title", "subtitle", "buildFullTitle", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "onStopRefresh", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lep/w;", "Lbp/a;", "Lcom/disney/wdpro/park/analytics/i;", "Ljava/util/Optional;", "Lep/m;", "Lcom/disney/wdpro/dash/dash_secure/b;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lhp/i;", "Lm10/h;", "Lqm/n;", "Lg50/a;", "Lkp/d;", "Ljava/util/concurrent/ScheduledExecutorService;", "", "orchestrators", "Ljava/util/List;", "Lkotlinx/coroutines/t1;", "dispatcher", "Lkotlinx/coroutines/t1;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashSecureSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashSecureSource.kt\ncom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1617#2,9:515\n1869#2:524\n1870#2:527\n1626#2:528\n1869#2,2:529\n774#2:531\n865#2,2:532\n1#3:525\n1#3:526\n*S KotlinDebug\n*F\n+ 1 DashSecureSource.kt\ncom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource\n*L\n272#1:515,9\n272#1:524\n272#1:527\n272#1:528\n280#1:529,2\n510#1:531\n510#1:532,2\n272#1:526\n*E\n"})
public final class DashSecureSource extends r {
    public static final String ERROR_CLEAN_MESSAGE = "DashSecure: error cleaning orchestrator";
    public static final String ERROR_INIT_MESSAGE = "DashSecure: error init orchestrator";
    private final i appInstanceIdProvider;
    private final bp.a appVersionUtils;
    private final AuthenticationManager authenticationManager;
    private final d cbAuthStorage;
    private final p0 coroutineScope;
    private final n crashHelper;
    private final com.disney.wdpro.dash.dash_secure.b dashSecureConfig;
    private final hp.i<DashSecureConfigDto> dashSecureConfigPublicDao;
    private final Optional<h> dashSecureManager;
    private final m10.h dashboardCache;
    private final m dbManager;
    private final t1 dispatcher;
    private final ScheduledExecutorService executorService;
    private List<u<DashSecureCardDto>> orchestrators;
    private final g50.a premierBannerApi;
    private final w publicDB;
    private final w semiPrivateDB;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource$clearOrchestrators$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource$clearOrchestrators$1", f = "DashSecureSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C01071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C01071(Continuation<? super C01071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01071 c01071 = DashSecureSource.this.new C01071(continuation);
            c01071.L$0 = obj;
            return c01071;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = DashSecureSource.this.orchestrators;
            DashSecureSource dashSecureSource = DashSecureSource.this;
            synchronized (list) {
                try {
                    Result.Companion companion = Result.Companion;
                    Iterator it = dashSecureSource.orchestrators.iterator();
                    while (it.hasNext()) {
                        ((u) it.next()).clearListeners();
                        it.remove();
                    }
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
                    dashSecureSource.orchestrators = listSynchronizedList;
                    dashSecureSource.crashHelper.recordHandledException(new Exception(DashSecureSource.ERROR_CLEAN_MESSAGE, th2));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DashSecureSource(@Named("finderDB") w wVar, @Named("finderSemiPrivateDb") w wVar2, bp.a aVar, i iVar, Optional<h> optional, m mVar, com.disney.wdpro.dash.dash_secure.b bVar, AuthenticationManager authenticationManager, hp.i<DashSecureConfigDto> iVar2, @Named("DashboardCache") m10.h hVar, n nVar, g50.a aVar2, d dVar, ScheduledExecutorService scheduledExecutorService) {
        super(hVar);
        Intrinsics.checkNotNullParameter(wVar, "publicDB");
        Intrinsics.checkNotNullParameter(wVar2, "semiPrivateDB");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(iVar, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(bVar, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(iVar2, "dashSecureConfigPublicDao");
        Intrinsics.checkNotNullParameter(hVar, "dashboardCache");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar2, "premierBannerApi");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "executorService");
        this.publicDB = wVar;
        this.semiPrivateDB = wVar2;
        this.appVersionUtils = aVar;
        this.appInstanceIdProvider = iVar;
        this.dashSecureManager = optional;
        this.dbManager = mVar;
        this.dashSecureConfig = bVar;
        this.authenticationManager = authenticationManager;
        this.dashSecureConfigPublicDao = iVar2;
        this.dashboardCache = hVar;
        this.crashHelper = nVar;
        this.premierBannerApi = aVar2;
        this.cbAuthStorage = dVar;
        this.executorService = scheduledExecutorService;
        List<u<DashSecureCardDto>> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.orchestrators = listSynchronizedList;
        t1 t1VarC = v1.c(scheduledExecutorService);
        this.dispatcher = t1VarC;
        this.coroutineScope = q0.a(t1VarC.plus(b3.b((f2) null, 1, (Object) null)));
    }

    private final Map<String, String> buildAnalytics(Map<String, String> analytics, String action, String orderingId) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (action != null) {
            linkedHashMap.put("action", action);
        }
        if (analytics != null) {
            linkedHashMap.putAll(analytics);
        }
        if (orderingId != null) {
            linkedHashMap.put("contentid", orderingId);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardItem buildCardItem(DashSecureCardModuleDto module) {
        if (Intrinsics.areEqual(CardItem.Module.PREMIER_PASS_BANNER.getId(), module.getOrderingId()) && !((Boolean) kotlinx.coroutines.i.f((CoroutineContext) null, new DashSecureSource$buildCardItem$1$shouldShowBanner$1(this, null), 1, (Object) null)).booleanValue()) {
            return null;
        }
        if (module.getTemplateId() == null) {
            this.crashHelper.recordHandledException(new Exception("DASH-SECURE: Null template id for CardItem: " + module.getTemplateId()));
            return null;
        }
        String templateId = module.getTemplateId();
        if (Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE_BANNER.getId())) {
            return buildShowcaseBanner(module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE.getId())) {
            return buildShowcaseLarge(module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE_LARGE_VARIANT1.getId())) {
            return buildShowcaseLargeVariant(module);
        }
        this.crashHelper.recordHandledException(new IllegalArgumentException("DASH-SECURE: Unknown template id for CardItem: " + module.getTemplateId() + " (orderingId=" + module.getOrderingId() + ")"));
        return null;
    }

    private final CTA buildCta(CtaDTO cta, String orderingId) {
        String deepLink;
        if (cta == null || (deepLink = cta.getDeepLink()) == null || StringsKt.isBlank(deepLink)) {
            return null;
        }
        String title = cta.getTitle();
        if (title == null) {
            title = "";
        }
        Text text = new Text(title, cta.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        String deepLink2 = cta.getDeepLink();
        Intrinsics.checkNotNull(deepLink2);
        Action.DeepLink deepLink3 = new Action.DeepLink(deepLink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        DynamicAnalytics analytics = cta.getAnalytics();
        Map<String, String> data = analytics != null ? analytics.getData() : null;
        DynamicAnalytics analytics2 = cta.getAnalytics();
        Map<String, String> mapBuildAnalytics = buildAnalytics(data, analytics2 != null ? analytics2.getAction() : null, orderingId);
        ColorsDTO defaultColors = cta.getDefaultColors();
        String textColor = defaultColors != null ? defaultColors.getTextColor() : null;
        ColorsDTO defaultColors2 = cta.getDefaultColors();
        String backgroundColor = defaultColors2 != null ? defaultColors2.getBackgroundColor() : null;
        ColorsDTO defaultColors3 = cta.getDefaultColors();
        String borderColor = defaultColors3 != null ? defaultColors3.getBorderColor() : null;
        ColorsDTO filledColors = cta.getFilledColors();
        String textColor2 = filledColors != null ? filledColors.getTextColor() : null;
        ColorsDTO filledColors2 = cta.getFilledColors();
        String backgroundColor2 = filledColors2 != null ? filledColors2.getBackgroundColor() : null;
        ColorsDTO filledColors3 = cta.getFilledColors();
        String borderColor2 = filledColors3 != null ? filledColors3.getBorderColor() : null;
        ColorsDTO disabledColors = cta.getDisabledColors();
        String textColor3 = disabledColors != null ? disabledColors.getTextColor() : null;
        ColorsDTO disabledColors2 = cta.getDisabledColors();
        String backgroundColor3 = disabledColors2 != null ? disabledColors2.getBackgroundColor() : null;
        ColorsDTO disabledColors3 = cta.getDisabledColors();
        return new CTA(text, deepLink3, mapBuildAnalytics, (String) null, (String) null, false, textColor, backgroundColor, borderColor, textColor2, backgroundColor2, borderColor2, textColor3, backgroundColor3, disabledColors3 != null ? disabledColors3.getBorderColor() : null, (DynamicAnalytics) null, (Set) null, 98360, (DefaultConstructorMarker) null);
    }

    private final String buildFullTitle(String title, String subtitle) {
        List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{title, subtitle});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(arrayList, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final ImageDefinition buildImageDefinition(MediaDTO image) {
        if (image == null || image.getUrl() == null) {
            return null;
        }
        return new ImageDefinition(image.getUrl(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
    }

    private final u<DashSecureCardDto> buildOrchestrator(DashSecureConfigEntryDto entry) {
        hp.i<DashSecureCardDto> iVarBuildPublicDb = buildPublicDb(entry.getDocumentId());
        k<DashSecureCardDto> kVarBuildSemiPrivateDb = buildSemiPrivateDb(entry.getDocumentId());
        hp.h<DashSecureCardDto> hVarBuildPrivateDb = buildPrivateDb(entry.getDocumentId());
        if (iVarBuildPublicDb == null || kVarBuildSemiPrivateDb == null || hVarBuildPrivateDb == null) {
            return null;
        }
        return new u<DashSecureCardDto>(new j(iVarBuildPublicDb, kVarBuildSemiPrivateDb, hVarBuildPrivateDb), this.dashSecureManager, entry.getId()) { // from class: com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource.buildOrchestrator.1
            /* JADX INFO: Access modifiers changed from: protected */
            public boolean isDocumentExpired(DashSecureCardDto data) {
                return false;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public boolean shouldShowModule(DashSecureCardDto data) {
                DashSecureCardModuleDto module;
                DashSecureCardModuleDto module2;
                bp.a aVar = this.appVersionUtils;
                String maxAppVersion = null;
                String minAppVersion = (data == null || (module2 = data.getModule()) == null) ? null : module2.getMinAppVersion();
                if (data != null && (module = data.getModule()) != null) {
                    maxAppVersion = module.getMaxAppVersion();
                }
                return aVar.c(minAppVersion, maxAppVersion);
            }
        };
    }

    private final hp.h<DashSecureCardDto> buildPrivateDb(String documentId) {
        if (documentId == null) {
            return null;
        }
        ep.i iVarF = this.publicDB.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new hp.h<>(documentId, iVarF, DashSecureCardDto.class, this.dbManager, this.dashSecureConfig, (Function2) null, this.cbAuthStorage);
    }

    private final hp.i<DashSecureCardDto> buildPublicDb(String documentId) {
        if (documentId == null) {
            return null;
        }
        w wVar = this.publicDB;
        ep.i iVarF = wVar.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new hp.i<>(wVar, documentId, iVarF, DashSecureCardDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
    }

    private final k<DashSecureCardDto> buildSemiPrivateDb(String documentId) {
        if (documentId == null) {
            return null;
        }
        String appId = this.appInstanceIdProvider.getAppId();
        w wVar = this.semiPrivateDB;
        ep.i iVarF = this.publicDB.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new k<>(appId, wVar, documentId, iVarF, DashSecureCardDto.class, (Function2) null, 32, (DefaultConstructorMarker) null);
    }

    private final ShowcaseBannerCardItem buildShowcaseBanner(DashSecureCardModuleDto model) {
        CardItem.Module module = CardItem.Module.DYNAMIC_ID;
        String orderingId = model.getOrderingId();
        if (orderingId == null) {
            orderingId = "";
        }
        Text textBuildText = buildText(model.getTitle());
        Text textBuildText2 = buildText(model.getSubtitle());
        ImageDefinition imageDefinitionBuildImageDefinition = buildImageDefinition(model.getImage());
        return new ShowcaseBannerCardItem(module, orderingId, (String) null, (Text) null, model.getAnalyticsListValue(), textBuildText, textBuildText2, (String) null, (String) null, false, model.getBackgroundColor(), imageDefinitionBuildImageDefinition, buildCta(model.getPrimaryCta(), model.getOrderingId()), buildCta(model.getSecondaryCta(), model.getOrderingId()), buildCta(model.getModuleCta(), model.getOrderingId()), Boolean.valueOf(Intrinsics.areEqual(model.getDarkMode(), Boolean.TRUE)), (Map) null, (CardItem.Feature) null, 197516, (DefaultConstructorMarker) null);
    }

    private final ShowcaseBaseCardItem buildShowcaseLarge(DashSecureCardModuleDto model) {
        CardItem.Module module = CardItem.Module.DYNAMIC_ID;
        String orderingId = model.getOrderingId();
        if (orderingId == null) {
            orderingId = "";
        }
        Text textBuildText = buildText(model.getTitle());
        Text textBuildText2 = buildText(model.getSubtitle());
        ImageDefinition imageDefinitionBuildImageDefinition = buildImageDefinition(model.getImage());
        return new ShowcaseBaseCardItem(module, orderingId, (String) null, (Text) null, model.getAnalyticsListValue(), buildCta(model.getPrimaryCta(), model.getOrderingId()), buildCta(model.getSecondaryCta(), model.getOrderingId()), buildCta(model.getModuleCta(), model.getOrderingId()), imageDefinitionBuildImageDefinition, textBuildText, textBuildText2, (Text) null, (ImageOrientation) null, (Map) null, (CardItem.Feature) null, 30732, (DefaultConstructorMarker) null);
    }

    private final MultiSinglePassBannerCardItem buildShowcaseLargeVariant(DashSecureCardModuleDto model) {
        String orderingId = model.getOrderingId();
        if (orderingId != null && orderingId.length() != 0) {
            TextDTO description = model.getDescription();
            String text = description != null ? description.getText() : null;
            if (text != null && text.length() != 0) {
                MediaDTO image = model.getImage();
                String url = image != null ? image.getUrl() : null;
                if (url != null && url.length() != 0) {
                    String accessibility = model.getAccessibility();
                    if (accessibility == null) {
                        TextDTO title = model.getTitle();
                        String text2 = title != null ? title.getText() : null;
                        TextDTO subtitle = model.getSubtitle();
                        accessibility = buildFullTitle(text2, subtitle != null ? subtitle.getText() : null);
                    }
                    CardItem.Module module = CardItem.Module.PREMIER_PASS_BANNER;
                    String orderingId2 = model.getOrderingId();
                    Text textBuildText = buildText(model.getDescription());
                    ImageDefinition imageDefinitionBuildImageDefinition = buildImageDefinition(model.getImage(), accessibility);
                    TextDTO description2 = model.getDescription();
                    return new MultiSinglePassBannerCardItem(module, orderingId2, (String) null, (Text) null, model.getAnalyticsListValue(), imageDefinitionBuildImageDefinition, textBuildText, description2 != null ? description2.getAccessibility() : null, v80.i.j(model.getGradientColor()), buildImageDefinition(model.getBackgroundImage()), buildCta(model.getPrimaryCta(), model.getOrderingId()), buildCta(model.getSecondaryCta(), model.getOrderingId()), buildCta(model.getModuleCta(), model.getOrderingId()), (Map) null, (CardItem.Feature) null, 24588, (DefaultConstructorMarker) null);
                }
            }
        }
        return null;
    }

    private final Text buildText(TextDTO text) {
        String text2;
        if (text == null || (text2 = text.getText()) == null) {
            text2 = "";
        }
        String str = text2;
        String accessibility = text != null ? text.getAccessibility() : null;
        ColorUI colorUIJ = v80.i.j(text != null ? text.getTextColor() : null);
        if (colorUIJ == null) {
            colorUIJ = new ColorUI("000000");
        }
        return new Text(str, accessibility, (TextStyle) null, (String) null, (ColorUI) null, colorUIJ, 28, (DefaultConstructorMarker) null);
    }

    private final void clearOrchestrators() {
        kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C01071(null), 3, (Object) null);
    }

    private final String ctaSList1(int index, ModuleDTO module) {
        return index + ":" + module.getAnalyticsListValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initListenerOrchestrator(g<DashSecureConfigDto> result, Function2<? super DashSecureCardDto, ? super String, Unit> orchestratorListener, Function1<? super DashSecureCardDto, Unit> orchestratorRemoveListener) {
        Function2<? super DashSecureCardDto, ? super String, Unit> function2;
        Function1<? super DashSecureCardDto, Unit> function1;
        Object obj;
        Object obj2;
        DashSecureConfigDto dashSecureConfigDto = (DashSecureConfigDto) CollectionsKt.lastOrNull(result);
        List<DashSecureConfigEntryDto> config = dashSecureConfigDto != null ? dashSecureConfigDto.getConfig() : null;
        if (config == null || config.isEmpty()) {
            return;
        }
        List<DashSecureConfigEntryDto> config2 = dashSecureConfigDto.getConfig();
        Intrinsics.checkNotNull(config2);
        ArrayList<u> arrayList = new ArrayList();
        for (DashSecureConfigEntryDto dashSecureConfigEntryDto : config2) {
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(buildOrchestrator(dashSecureConfigEntryDto));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            u uVar = (u) obj2;
            if (uVar != null) {
                arrayList.add(uVar);
            }
        }
        synchronized (this.orchestrators) {
            this.orchestrators.addAll(arrayList);
        }
        for (u uVar2 : arrayList) {
            try {
                Result.Companion companion3 = Result.Companion;
                function2 = orchestratorListener;
                function1 = orchestratorRemoveListener;
                try {
                    u.onInit$default(uVar2, function2, function1, (Function0) null, 4, (Object) null);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th3));
                }
            } catch (Throwable th4) {
                th = th4;
                function2 = orchestratorListener;
                function1 = orchestratorRemoveListener;
            }
            Throwable th5 = Result.exceptionOrNull-impl(obj);
            if (th5 != null) {
                th5.getMessage();
                synchronized (this.orchestrators) {
                    this.orchestrators.remove(uVar2);
                    Unit unit = Unit.INSTANCE;
                }
            }
            orchestratorListener = function2;
            orchestratorRemoveListener = function1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRefreshRequested$lambda$0(DashSecureSource dashSecureSource, ConcurrentHashMap.KeySetView keySetView, CardsWriter cardsWriter, Ref.ObjectRef objectRef, g gVar) {
        kotlinx.coroutines.i.d(dashSecureSource.coroutineScope, (CoroutineContext) null, (r0) null, new DashSecureSource$onRefreshRequested$1$1(dashSecureSource, keySetView, cardsWriter, objectRef, gVar, null), 3, (Object) null);
    }

    public void onRefreshRequested(final CardsWriter writer, Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        clearOrchestrators();
        final ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        g gVarB = this.dashSecureConfigPublicDao.b();
        if (gVarB != null) {
            gVarB.V(new dp.a() { // from class: com.disney.wdpro.park.dashboard.module.dashsecure.a
                public final void a(Object obj) {
                    DashSecureSource.onRefreshRequested$lambda$0(this.a, keySetViewNewKeySet, writer, objectRef, (g) obj);
                }
            });
        }
    }

    @Override // com.disney.wdpro.park.dashboard.sources.r
    public synchronized void onStopRefresh() {
        super.onStopRefresh();
        clearOrchestrators();
    }

    private final Text buildText(Text text) {
        String text2;
        ColorUI colorUI;
        if (text == null || (text2 = text.getText()) == null) {
            text2 = "";
        }
        String str = text2;
        String accessibilityText = text != null ? text.getAccessibilityText() : null;
        if (text == null || (colorUI = text.getTextColor()) == null) {
            colorUI = new ColorUI("000000");
        }
        return new Text(str, accessibilityText, (TextStyle) null, (String) null, (ColorUI) null, colorUI, 28, (DefaultConstructorMarker) null);
    }

    private final ImageDefinition buildImageDefinition(MediaDTO image, String accessibilityText) {
        if (image == null || image.getUrl() == null) {
            return null;
        }
        return new ImageDefinition(image.getUrl(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, accessibilityText, (String) null, 0, (Bitmap) null, (String) null, 3966, (DefaultConstructorMarker) null);
    }
}
