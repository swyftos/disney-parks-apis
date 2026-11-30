package pv;

import android.app.Application;
import android.content.Context;
import android.webkit.WebView;
import com.baidu.location.LocationClient;
import com.baidu.mapapi.SDKInitializer;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import w00.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BÍ\u0002\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002\u0012\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002\u0012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0002\u0012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0002\u0012\u0006\u0010/\u001a\u00020.\u0012\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0002\u0012\f\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0002\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020<2\u0006\u0010C\u001a\u00020?H\u0016¢\u0006\u0004\bD\u0010BJ\u001d\u0010I\u001a\u00020<2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010KR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010KR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010KR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010KR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010KR\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010KR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010LR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010MR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010NR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010OR\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010KR\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010KR\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010PR\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010QR\u0018\u0010C\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010R¨\u0006S"}, d2 = {"Lpv/e0;", "Lw00/f0;", "Lbl0/a;", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lb30/v;", "performanceTrackingUtil", "Le30/a;", "parkWorkManagerUtils", "Lr60/a;", "subscriptionListsManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "La10/c;", "adobeExperiencePlatformConfig", "La10/n;", "mobileAdobeCampaignHelper", "Ly20/t;", "parkLibEnvironment", "Lcom/disney/wdpro/park/analytics/s;", "playInstallReferrerManager", "Lcom/squareup/picasso/w;", "picassoDownloader", "Lv10/w;", "dynamicDeeplinkConfigHelper", "Lm20/a;", "profileListener", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "commerceResourceManager", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lkw/a;", "akamaiManager", "Lx20/e;", "oneTrustManager", "Lqm/n;", "crashHelper", "Lqm/r;", "timeTracker", "Lxt/e;", "baiduMapStatus", "Lzo/b;", "screenReporter", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationRegionsMonitor", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "locationRegionConfig", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "hkdlAuthNotifier", "<init>", "(Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lm20/a;Lcom/disney/wdpro/park/analytics/i;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;Ljava/util/Optional;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lxt/e;Lbl0/a;Lbl0/a;Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "s", "(Landroid/content/Context;)V", "Lw00/l0;", "application", "r", "(Lw00/l0;)V", "parkApplication", "a", "Ljw/f;", "hkdlEnvironment", "", "isEnabled", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Ljw/f;Z)V", "Lbl0/a;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "Ljava/util/Optional;", "Lxt/e;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "Lw00/l0;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 extends w00.f0 {
    private final xt.e baiduMapStatus;
    private final HKDLCommerceResourceManager commerceResourceManager;
    private final HKDLCommonResourceManager commonResourceManager;
    private final Optional<com.disney.wdpro.dash.dash_secure.h> dashSecureManager;
    private final bl0.a<v10.w> dynamicDeeplinkConfigHelper;
    private final bl0.a<com.disney.wdpro.park.analytics.n> feedbackHandler;
    private final HKDLOAuthNotifier hkdlAuthNotifier;
    private final LocationRegionsConfiguration locationRegionConfig;
    private final bl0.a<DisneyLocationRegionsMonitor> locationRegionsMonitor;
    private l0 parkApplication;
    private final bl0.a<y20.t> parkLibEnvironment;
    private final bl0.a<e30.a> parkWorkManagerUtils;
    private final bl0.a<b30.v> performanceTrackingUtil;
    private final bl0.a<com.disney.wdpro.park.analytics.s> playInstallReferrerManager;
    private final bl0.a<zo.b> screenReporter;
    private final bl0.a<r60.a> subscriptionListsManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.HkdlStartUpEntities$initializeEntities$2", f = "HkdlStartUpEntities.kt", i = {}, l = {135, 137, 140}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ p0 $scope;
        int label;

        /* JADX INFO: renamed from: pv.e0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hkdl.HkdlStartUpEntities$initializeEntities$2$1$1", f = "HkdlStartUpEntities.kt", i = {}, l = {145, 147}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0115a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ e0 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0115a(e0 e0Var, Continuation<? super C0115a> continuation) {
                super(2, continuation);
                this.this$0 = e0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0115a(this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
            
                if (r5.onBaseAppInitialCheckingCompleted(r4) == r0) goto L18;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        HKDLCommonResourceManager hKDLCommonResourceManager = this.this$0.commonResourceManager;
                        this.label = 1;
                        if (hKDLCommonResourceManager.updateVersionCode(this) == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                    HKDLCommerceResourceManager hKDLCommerceResourceManager = this.this$0.commerceResourceManager;
                    this.label = 2;
                } catch (Exception unused) {
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p0 p0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$scope = p0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(p0 p0Var, e0 e0Var) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0115a(e0Var, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e0.this.new a(this.$scope, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:7:0x0011, B:11:0x001d, B:23:0x0057, B:12:0x0021, B:18:0x0037, B:20:0x003f, B:15:0x0028), top: B:29:0x0009 }] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
        
            if (r6.checkUpdate(r4, r5) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HKDLCommonResourceManager hKDLCommonResourceManager = e0.this.commonResourceManager;
                    this.label = 1;
                    obj = hKDLCommonResourceManager.isVersionUpgrade(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    HKDLCommonResourceManager hKDLCommonResourceManager2 = e0.this.commonResourceManager;
                    final p0 p0Var = this.$scope;
                    final e0 e0Var = e0.this;
                    Function0 function0 = new Function0() { // from class: pv.d0
                        public final Object invoke() {
                            return e0.a.c(p0Var, e0Var);
                        }
                    };
                    this.label = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                if (((Boolean) obj).booleanValue()) {
                    e0.this.commerceResourceManager.onVersionUpgrade();
                    HKDLCommonResourceManager hKDLCommonResourceManager3 = e0.this.commonResourceManager;
                    this.label = 2;
                    if (hKDLCommonResourceManager3.onVersionUpgrade(this) != coroutine_suspended) {
                        HKDLCommonResourceManager hKDLCommonResourceManager4 = e0.this.commonResourceManager;
                        final p0 p0Var2 = this.$scope;
                        final e0 e0Var2 = e0.this;
                        Function0 function1 = new Function0() { // from class: pv.d0
                            public final Object invoke() {
                                return e0.a.c(p0Var2, e0Var2);
                            }
                        };
                        this.label = 3;
                    }
                } else {
                    HKDLCommonResourceManager hKDLCommonResourceManager5 = e0.this.commonResourceManager;
                    final p0 p0Var3 = this.$scope;
                    final e0 e0Var3 = e0.this;
                    Function0 function2 = new Function0() { // from class: pv.d0
                        public final Object invoke() {
                            return e0.a.c(p0Var3, e0Var3);
                        }
                    };
                    this.label = 3;
                }
                return coroutine_suspended;
            } catch (Exception unused) {
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public e0(bl0.a<qm.j> aVar, bl0.a<com.disney.wdpro.park.analytics.n> aVar2, bl0.a<b30.v> aVar3, bl0.a<e30.a> aVar4, bl0.a<r60.a> aVar5, bl0.a<AuthenticationManager> aVar6, bl0.a<a10.c> aVar7, bl0.a<a10.n> aVar8, bl0.a<y20.t> aVar9, bl0.a<com.disney.wdpro.park.analytics.s> aVar10, bl0.a<com.squareup.picasso.w> aVar11, bl0.a<v10.w> aVar12, m20.a aVar13, com.disney.wdpro.park.analytics.i iVar, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, Optional<com.disney.wdpro.dash.dash_secure.h> optional, bl0.a<kw.a> aVar14, bl0.a<x20.e> aVar15, bl0.a<qm.n> aVar16, bl0.a<qm.r> aVar17, xt.e eVar, bl0.a<zo.b> aVar18, bl0.a<DisneyLocationRegionsMonitor> aVar19, LocationRegionsConfiguration locationRegionsConfiguration, HKDLOAuthNotifier hKDLOAuthNotifier) {
        super(aVar, aVar2, aVar3, aVar4, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, iVar, aVar14, aVar15, aVar16, aVar17, (kotlinx.coroutines.l0) null, 131072, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar2, "feedbackHandler");
        Intrinsics.checkNotNullParameter(aVar3, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(aVar4, "parkWorkManagerUtils");
        Intrinsics.checkNotNullParameter(aVar5, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(aVar6, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar7, "adobeExperiencePlatformConfig");
        Intrinsics.checkNotNullParameter(aVar8, "mobileAdobeCampaignHelper");
        Intrinsics.checkNotNullParameter(aVar9, "parkLibEnvironment");
        Intrinsics.checkNotNullParameter(aVar10, "playInstallReferrerManager");
        Intrinsics.checkNotNullParameter(aVar11, "picassoDownloader");
        Intrinsics.checkNotNullParameter(aVar12, "dynamicDeeplinkConfigHelper");
        Intrinsics.checkNotNullParameter(aVar13, "profileListener");
        Intrinsics.checkNotNullParameter(iVar, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "commerceResourceManager");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(aVar14, "akamaiManager");
        Intrinsics.checkNotNullParameter(aVar15, "oneTrustManager");
        Intrinsics.checkNotNullParameter(aVar16, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar17, "timeTracker");
        Intrinsics.checkNotNullParameter(eVar, "baiduMapStatus");
        Intrinsics.checkNotNullParameter(aVar18, "screenReporter");
        Intrinsics.checkNotNullParameter(aVar19, "locationRegionsMonitor");
        Intrinsics.checkNotNullParameter(locationRegionsConfiguration, "locationRegionConfig");
        Intrinsics.checkNotNullParameter(hKDLOAuthNotifier, "hkdlAuthNotifier");
        this.feedbackHandler = aVar2;
        this.performanceTrackingUtil = aVar3;
        this.parkWorkManagerUtils = aVar4;
        this.subscriptionListsManager = aVar5;
        this.parkLibEnvironment = aVar9;
        this.playInstallReferrerManager = aVar10;
        this.dynamicDeeplinkConfigHelper = aVar12;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.commerceResourceManager = hKDLCommerceResourceManager;
        this.dashSecureManager = optional;
        this.baiduMapStatus = eVar;
        this.screenReporter = aVar18;
        this.locationRegionsMonitor = aVar19;
        this.locationRegionConfig = locationRegionsConfiguration;
        this.hkdlAuthNotifier = hKDLOAuthNotifier;
    }

    public void a(l0 parkApplication) {
        Intrinsics.checkNotNullParameter(parkApplication, "parkApplication");
        String processName = Application.getProcessName();
        if (!Intrinsics.areEqual(parkApplication.getApplicationContext().getPackageName(), processName)) {
            WebView.setDataDirectorySuffix(processName);
        }
        super.a(parkApplication);
        this.parkApplication = parkApplication;
        jw.f fVar = (jw.f) this.parkLibEnvironment.get();
        if (fVar != null) {
            v(fVar, this.baiduMapStatus.a());
        }
        ((DisneyLocationRegionsMonitor) this.locationRegionsMonitor.get()).initialize(this.locationRegionConfig);
        v10.w wVar = (v10.w) this.dynamicDeeplinkConfigHelper.get();
        if (wVar != null) {
            wVar.a(parkApplication);
        }
        p0 p0VarA = q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)));
        kotlinx.coroutines.i.d(p0VarA, (CoroutineContext) null, (r0) null, new a(p0VarA, null), 3, (Object) null);
        ((zo.b) this.screenReporter.get()).init();
    }

    public void r(l0 application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.hkdlAuthNotifier.notifySubscribersStartUp(HKDLProfileUtils.isLoggedIn(application.getApplicationContext()), TrustLevel.Anonymous);
    }

    public void s(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Intrinsics.checkNotNullExpressionValue(googleApiAvailability, "getInstance(...)");
        if (googleApiAvailability.isGooglePlayServicesAvailable(context) == 0) {
            ((r60.a) this.subscriptionListsManager.get()).c();
        }
    }

    public final void v(jw.f hkdlEnvironment, boolean isEnabled) {
        Intrinsics.checkNotNullParameter(hkdlEnvironment, "hkdlEnvironment");
        if (!isEnabled) {
            SDKInitializer.setAgreePrivacy(this.parkApplication, isEnabled);
            LocationClient.setAgreePrivacy(isEnabled);
        } else {
            SDKInitializer.setAgreePrivacy(this.parkApplication, isEnabled);
            SDKInitializer.setApiKey(hkdlEnvironment.q());
            SDKInitializer.initialize(this.parkApplication);
            LocationClient.setAgreePrivacy(isEnabled);
        }
    }
}
