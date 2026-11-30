package com.disney.wdpro.park.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.l1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.park.monitor.ParkLibMessagingService;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010\u001bJ)\u0010+\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.J3\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u0010\tJ\u0019\u00107\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u000105H\u0014¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b9\u0010\u001bJ\u000f\u0010:\u001a\u00020\u0004H\u0014¢\u0006\u0004\b:\u0010\u0003J\r\u0010;\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\u0003R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010L\u001a\b\u0012\u0004\u0012\u00020K0C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR)\u0010z\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0019\n\u0004\bz\u0010{\u0012\u0005\b\u0080\u0001\u0010\u0003\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0090\u0001R!\u0010\u0097\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/park/activities/SplashActivity;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "", "Z1", "Q1", "", "I1", "()Z", "R1", "Landroid/app/Activity;", "activity", "", "message", "b2", "(Landroid/app/Activity;I)V", "Lcom/disney/wdpro/park/splash/d;", "config", "Y1", "(Lcom/disney/wdpro/park/splash/d;)V", "Landroid/content/Intent;", "intent", "d2", "(Landroid/content/Intent;)Z", "originalIntent", "e2", "(Landroid/content/Intent;)V", "Lkotlin/Function0;", "otherwise", "Lkotlinx/coroutines/f2;", "V1", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/f2;", "", "messageId", "T1", "(Ljava/lang/String;)V", "s1", "Lcom/disney/wdpro/commons/policy/a$b;", "result", "Lcom/disney/wdpro/commons/policy/a$a;", "band", SplashActivity.ATTR_ERROR_CODE, "N1", "(Lcom/disney/wdpro/commons/policy/a$b;Lcom/disney/wdpro/commons/policy/a$a;Ljava/lang/String;)V", "M1", "(Lcom/disney/wdpro/commons/policy/a$b;Lcom/disney/wdpro/commons/policy/a$a;)V", "action", "O1", "(Ljava/lang/String;Lcom/disney/wdpro/commons/policy/a$b;Lcom/disney/wdpro/commons/policy/a$a;Ljava/lang/String;)V", "K1", "(Ljava/lang/String;)Z", "L1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onResume", "H1", "Lcom/disney/wdpro/commons/n;", "parkAppConfig", "Lcom/disney/wdpro/commons/n;", "A1", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfig", "(Lcom/disney/wdpro/commons/n;)V", "Lim0/a;", "Lcom/disney/wdpro/commons/monitor/d;", "timeTracker", "Lim0/a;", "E1", "()Lim0/a;", "setTimeTracker", "(Lim0/a;)V", "Lcom/disney/wdpro/park/v;", "finderNavigationEntriesProvider", "w1", "setFinderNavigationEntriesProvider", "Lcom/disney/wdpro/park/splash/f;", "splashAnimationHelper", "Lcom/disney/wdpro/park/splash/f;", "D1", "()Lcom/disney/wdpro/park/splash/f;", "setSplashAnimationHelper", "(Lcom/disney/wdpro/park/splash/f;)V", "Lcom/disney/wdpro/park/deeplink/b0;", "mainDeepLinkHandler", "Lcom/disney/wdpro/park/deeplink/b0;", "z1", "()Lcom/disney/wdpro/park/deeplink/b0;", "setMainDeepLinkHandler", "(Lcom/disney/wdpro/park/deeplink/b0;)V", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/analytics/f;", "v1", "()Lcom/disney/wdpro/park/analytics/f;", "setAnalyticsUtil", "(Lcom/disney/wdpro/park/analytics/f;)V", "Ldm/g;", "pushNav", "Ldm/g;", "C1", "()Ldm/g;", "setPushNav", "(Ldm/g;)V", "Lcom/disney/wdpro/commons/policy/a;", "ageBandPolicy", "Lcom/disney/wdpro/commons/policy/a;", "t1", "()Lcom/disney/wdpro/commons/policy/a;", "setAgeBandPolicy", "(Lcom/disney/wdpro/commons/policy/a;)V", "Lt40/a;", "ageBlockingNavigator", "Lt40/a;", "u1", "()Lt40/a;", "setAgeBlockingNavigator", "(Lt40/a;)V", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "y1", "()Lkotlinx/coroutines/l0;", "setIoDispatcher", "(Lkotlinx/coroutines/l0;)V", "getIoDispatcher$annotations", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/util/t;", "B1", "()Lcom/disney/wdpro/park/util/t;", "setPerformanceTrackingUtil", "(Lcom/disney/wdpro/park/util/t;)V", "Lcom/disney/wdpro/park/tutorial/p;", "tutorialUtils", "Lcom/disney/wdpro/park/tutorial/p;", "F1", "()Lcom/disney/wdpro/park/tutorial/p;", "setTutorialUtils", "(Lcom/disney/wdpro/park/tutorial/p;)V", "isUnderaged", "Z", "isDeepLinkLaunch", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "x1", "()Lcom/google/gson/Gson;", "gson", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSplashActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashActivity.kt\ncom/disney/wdpro/park/activities/SplashActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,483:1\n1#2:484\n774#3:485\n865#3,2:486\n1869#3,2:488\n*S KotlinDebug\n*F\n+ 1 SplashActivity.kt\ncom/disney/wdpro/park/activities/SplashActivity\n*L\n383#1:485\n383#1:486,2\n391#1:488,2\n*E\n"})
public final class SplashActivity extends com.disney.wdpro.commons.d {

    @NotNull
    private static final String ACTION_USER_ALLOWED = "UserAllowed";

    @NotNull
    private static final String ACTION_USER_BLOCKED = "UserBlocked";

    @NotNull
    private static final String ATTR_ERROR_CODE = "errorCode";

    @NotNull
    private static final String ATTR_REASON = "reason";

    @NotNull
    private static final String ATTR_USING_MOCK = "usingMock";

    @NotNull
    private static final String EVENT_TYPE_APP_STORE_ACCOUNTABILITY = "AppStoreAccountability";

    @NotNull
    private static final String TAG = "SplashActivity";

    @Inject
    public com.disney.wdpro.commons.policy.a ageBandPolicy;

    @Inject
    public t40.a ageBlockingNavigator;

    @Inject
    public com.disney.wdpro.park.analytics.f analyticsUtil;

    @Inject
    public im0.a<com.disney.wdpro.park.v> finderNavigationEntriesProvider;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.activities.e0
        public final Object invoke() {
            return SplashActivity.G1();
        }
    });

    @Inject
    public l0 ioDispatcher;
    private boolean isDeepLinkLaunch;
    private boolean isUnderaged;

    @Inject
    public com.disney.wdpro.park.deeplink.b0 mainDeepLinkHandler;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfig;

    @Inject
    public com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;

    @Inject
    public dm.g pushNav;

    @Inject
    public com.disney.wdpro.park.splash.f splashAnimationHelper;

    @Inject
    public im0.a<com.disney.wdpro.commons.monitor.d> timeTracker;

    @Inject
    public com.disney.wdpro.park.tutorial.p tutorialUtils;
    public static final int $stable = 8;

    @NotNull
    private static final Set<String> NON_BLOCKING_ERROR_CODES = SetsKt.setOf(new String[]{"-1", "-9", "-5", "-4", "-7", "-2", "-6", "-10"});

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.activities.SplashActivity$navigateToAgeBlockingOr$1", f = "SplashActivity.kt", i = {1}, l = {322, 323}, m = "invokeSuspend", n = {"ageGatingResult"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $otherwise;
        Object L$0;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.disney.wdpro.commons.policy.a.b.values().length];
                try {
                    iArr[com.disney.wdpro.commons.policy.a.b.UNDERAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.disney.wdpro.commons.policy.a.b.APPROVAL_DENIED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.disney.wdpro.commons.policy.a.b.APPROVAL_PENDING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.disney.wdpro.commons.policy.a.b.ERROR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$otherwise = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashActivity.this.new b(this.$otherwise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0090  */
        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.commons.policy.a.b bVar;
            com.disney.wdpro.commons.policy.a.a aVar;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.commons.policy.a aVarT1 = SplashActivity.this.t1();
                this.label = 1;
                obj = aVarT1.d(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (com.disney.wdpro.commons.policy.a.b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            aVar = (com.disney.wdpro.commons.policy.a.a) obj;
            boolean zL1 = SplashActivity.this.L1();
            i = a.$EnumSwitchMapping$0[bVar.ordinal()];
            if (i != 1 || i == 2 || i == 3) {
                SplashActivity.this.N1(bVar, aVar, SplashActivity.this.t1().b());
                SplashActivity.this.T1("genericBlockScreenAndroid");
            } else {
                if (i == 4) {
                    if (!SplashActivity.this.K1(SplashActivity.this.t1().b()) && (SplashActivity.this.A1().j() || zL1)) {
                        SplashActivity.this.N1(bVar, aVar, SplashActivity.this.t1().b());
                        SplashActivity.this.T1("genericBlockScreenAndroid");
                    }
                }
                SplashActivity.this.M1(bVar, aVar);
                this.$otherwise.invoke();
            }
            return Unit.INSTANCE;
            com.disney.wdpro.commons.policy.a.b bVar2 = (com.disney.wdpro.commons.policy.a.b) obj;
            com.disney.wdpro.commons.policy.a aVarT2 = SplashActivity.this.t1();
            this.L$0 = bVar2;
            this.label = 2;
            Object objC = aVarT2.c(this);
            if (objC != coroutine_suspended) {
                bVar = bVar2;
                obj = objC;
                aVar = (com.disney.wdpro.commons.policy.a.a) obj;
                boolean zL2 = SplashActivity.this.L1();
                i = a.$EnumSwitchMapping$0[bVar.ordinal()];
                if (i != 1) {
                    SplashActivity.this.N1(bVar, aVar, SplashActivity.this.t1().b());
                    SplashActivity.this.T1("genericBlockScreenAndroid");
                } else {
                    SplashActivity.this.N1(bVar, aVar, SplashActivity.this.t1().b());
                    SplashActivity.this.T1("genericBlockScreenAndroid");
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.activities.SplashActivity$onResume$1", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = SplashActivity.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((com.disney.wdpro.commons.d) SplashActivity.this).analyticsHelper.d("content/splash", p0Var.getClass().getSimpleName(), ((com.disney.wdpro.commons.d) SplashActivity.this).analyticsHelper.r());
            if (((com.disney.wdpro.commons.d) SplashActivity.this).authenticationManager.isUserAuthenticated()) {
                ((com.disney.wdpro.commons.d) SplashActivity.this).analyticsHelper.e("SignInComplete", new Map.Entry[]{new AbstractMap.SimpleImmutableEntry("login.count", "1"), new AbstractMap.SimpleImmutableEntry(com.disney.wdpro.park.analytics.a.LOGIN_TYPE, "Relaxed"), new AbstractMap.SimpleImmutableEntry("link.category", com.disney.wdpro.park.analytics.a.SIGN_IN_LINK_CATEGORY)});
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson G1() {
        return new Gson();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean I1() {
        com.disney.wdpro.park.deeplink.b0 b0VarZ1 = z1();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (!b0VarZ1.b(intent, this) || isTaskRoot()) {
            return false;
        }
        this.isDeepLinkLaunch = true;
        V1(new Function0() { // from class: com.disney.wdpro.park.activities.d0
            public final Object invoke() {
                return SplashActivity.J1(this.a);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J1(SplashActivity splashActivity) {
        splashActivity.H1();
        splashActivity.finish();
        splashActivity.overridePendingTransition(0, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K1(String errorCode) {
        return errorCode != null && NON_BLOCKING_ERROR_CODES.contains(errorCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean L1() {
        return com.disney.wdpro.commons.utils.x.c(getApplicationContext(), "age_gating_fake_enabled", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M1(com.disney.wdpro.commons.policy.a.b result, com.disney.wdpro.commons.policy.a.a band) {
        P1(this, ACTION_USER_ALLOWED, result, band, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N1(com.disney.wdpro.commons.policy.a.b result, com.disney.wdpro.commons.policy.a.a band, String errorCode) {
        O1(ACTION_USER_BLOCKED, result, band, errorCode);
    }

    private final void O1(String action, com.disney.wdpro.commons.policy.a.b result, com.disney.wdpro.commons.policy.a.a band, String errorCode) {
        boolean zL1 = L1();
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put(ATTR_REASON, result.name() + "-" + band);
        if (errorCode != null) {
        }
        mapCreateMapBuilder.put(ATTR_USING_MOCK, String.valueOf(zL1));
        ((com.disney.wdpro.commons.d) this).crashHelper.recordCustomEvent(EVENT_TYPE_APP_STORE_ACCOUNTABILITY, action, MapsKt.build(mapCreateMapBuilder));
        if (errorCode != null) {
            String str = ", errorCode=" + errorCode;
        }
        result.name();
        Objects.toString(band);
    }

    static /* synthetic */ void P1(SplashActivity splashActivity, String str, com.disney.wdpro.commons.policy.a.b bVar, com.disney.wdpro.commons.policy.a.a aVar, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        splashActivity.O1(str, bVar, aVar, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q1() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra(ParkLibMessagingService.NOTIFICATION_EVENT)) == null) {
            return;
        }
        Gson gsonX1 = x1();
        Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.wdpro.park.activities.SplashActivity$logParkLibMessagingServiceNotification$data$1
        }.getType();
        Object objFromJson = gsonX1 == null ? gsonX1.fromJson(stringExtra, type) : GsonInstrumentation.fromJson(gsonX1, stringExtra, type);
        vm.a aVar = ((com.disney.wdpro.commons.d) this).adobeNotificationTrackingHelper;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        aVar.i((Map) objFromJson, intent2);
    }

    private final void R1() {
        ((ImageView) findViewById(v6.splash_logo)).post(new Runnable() { // from class: com.disney.wdpro.park.activities.j0
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.S1(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void S1(SplashActivity splashActivity) {
        Intent intent = new Intent(splashActivity.getIntent());
        splashActivity.s1(intent);
        if (!splashActivity.d2(intent)) {
            splashActivity.e2(intent);
        }
        if (!splashActivity.F1().b()) {
            splashActivity.B1().w();
        }
        splashActivity.finish();
        splashActivity.overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void T1(final String messageId) {
        runOnUiThread(new Runnable() { // from class: com.disney.wdpro.park.activities.i0
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.U1(this.a, messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void U1(SplashActivity splashActivity, String str) {
        Object obj;
        Unit unit;
        NavigationEntry<?> navigationEntryA = splashActivity.u1().a(str);
        if (navigationEntryA != null) {
            try {
                Result.Companion companion = Result.Companion;
                com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) splashActivity).navigator;
                if (cVar != null) {
                    cVar.o(navigationEntryA);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.d) splashActivity).crashHelper;
                Exception exc = th2 instanceof Exception ? (Exception) th2 : null;
                if (exc == null) {
                    exc = new Exception(th2);
                }
                oVar.recordHandledException(exc);
            }
            Result.box-impl(obj);
        }
        splashActivity.finish();
        splashActivity.overridePendingTransition(0, 0);
    }

    private final f2 V1(Function0<Unit> otherwise) {
        return kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (r0) null, new b(otherwise, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W1(SplashActivity splashActivity) {
        splashActivity.H1();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X1(SplashActivity splashActivity) {
        splashActivity.R1();
        return Unit.INSTANCE;
    }

    private final void Y1(com.disney.wdpro.park.splash.d config) {
        if (!D1().b() || config == null) {
            return;
        }
        findViewById(v6.splash_content_container).setBackground(config.b());
        ((ImageView) findViewById(v6.splash_logo)).setImageDrawable(config.f());
        ((TextView) findViewById(v6.splash_copyright_view)).setTextColor(config.h());
        try {
            TextView textView = (TextView) findViewById(v6.splash_sponsor_view);
            if (textView != null) {
                textView.setTextColor(config.h());
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, config.g());
            }
        } catch (NoSuchFieldError unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z1() {
        androidx.core.view.r0.A0(getWindow().getDecorView(), new androidx.core.view.d0() { // from class: com.disney.wdpro.park.activities.h0
            public final l1 a(View view, l1 l1Var) {
                return SplashActivity.a2(view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 a2(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        m4.e eVarG = l1Var.g(l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, 0, eVarG.c, eVarG.d);
        return l1Var;
    }

    private final void b2(final Activity activity, int message) {
        new AlertDialog.Builder(activity).setMessage(message).setPositiveButton(z6.exception_dialog_button_title, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.g0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SplashActivity.c2(activity, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(Activity activity, DialogInterface dialogInterface, int i) {
        activity.finishAffinity();
        Process.killProcess(Process.myPid());
    }

    private final boolean d2(Intent intent) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ((com.disney.wdpro.commons.d) this).navigator.o(((com.disney.wdpro.park.v) w1().get()).a(intent));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.d) this).crashHelper;
            Exception exc = th2 instanceof Exception ? (Exception) th2 : null;
            if (exc == null) {
                exc = new Exception(th2);
            }
            oVar.recordHandledException(exc);
        }
        return Result.isSuccess-impl(obj);
    }

    private final void e2(Intent originalIntent) {
        Object obj;
        Intent intent = new Intent(originalIntent);
        intent.replaceExtras((Bundle) null);
        try {
            Result.Companion companion = Result.Companion;
            ((com.disney.wdpro.commons.d) this).navigator.o(((com.disney.wdpro.park.v) w1().get()).a(intent));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.d) this).crashHelper;
            Exception exc = th2 instanceof Exception ? (Exception) th2 : null;
            if (exc == null) {
                exc = new Exception(th2);
            }
            oVar.recordHandledException(exc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s1(Intent intent) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            extras.setClassLoader(getApplicationContext().getClassLoader());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        Set<String> setKeySet = extras.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setKeySet) {
            String str = (String) obj2;
            try {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(extras.get(str));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Removing problematic extra: ");
                sb.append(str);
                com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.d) this).crashHelper;
                Exception exc = th3 instanceof Exception ? (Exception) th3 : null;
                if (exc == null) {
                    exc = new Exception(th3);
                }
                oVar.recordHandledException(exc);
            }
            if (Result.isFailure-impl(obj)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            extras.remove((String) it.next());
        }
    }

    private final Gson x1() {
        return (Gson) this.gson.getValue();
    }

    @NotNull
    public final com.disney.wdpro.commons.n A1() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfig;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfig");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.t B1() {
        com.disney.wdpro.dash.couchbase.t tVar = this.performanceTrackingUtil;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    @NotNull
    public final dm.g C1() {
        dm.g gVar = this.pushNav;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushNav");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.splash.f D1() {
        com.disney.wdpro.park.splash.f fVar = this.splashAnimationHelper;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("splashAnimationHelper");
        return null;
    }

    @NotNull
    public final im0.a<com.disney.wdpro.commons.monitor.d> E1() {
        im0.a<com.disney.wdpro.commons.monitor.d> aVar = this.timeTracker;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.tutorial.p F1() {
        com.disney.wdpro.park.tutorial.p pVar = this.tutorialUtils;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tutorialUtils");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H1() {
        com.disney.wdpro.park.deeplink.b0 b0VarZ1 = z1();
        Uri data = getIntent().getData();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        b0VarZ1.a(data, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Z1();
        if (!isTaskRoot() && intent.hasCategory("android.intent.category.LAUNCHER") && Intrinsics.areEqual("android.intent.action.MAIN", intent.getAction())) {
            dm.g gVarC1 = C1();
            Intrinsics.checkNotNull(intent);
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            gVarC1.a(this, intent, cVar);
            finish();
            return;
        }
        Q1();
        if (I1()) {
            return;
        }
        setContentView(x6.splash_content);
        com.disney.wdpro.park.deeplink.b0 b0VarZ1 = z1();
        Intrinsics.checkNotNull(intent);
        if (b0VarZ1.b(intent, this)) {
            this.isDeepLinkLaunch = true;
            V1(new Function0() { // from class: com.disney.wdpro.park.activities.c0
                public final Object invoke() {
                    return SplashActivity.W1(this.a);
                }
            });
            return;
        }
        ((com.disney.wdpro.commons.monitor.d) E1().get()).b();
        Y1(D1().a());
        if (((com.disney.wdpro.commons.d) this).authenticationManager.hasSecurityExceptions()) {
            b2(this, z6.signature_exception_dialog_message);
        } else {
            com.disney.wdpro.park.analytics.f.z(v1(), null, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        I1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super.onResume();
        if (!this.isDeepLinkLaunch || isTaskRoot()) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), y1(), (r0) null, new c(null), 2, (Object) null);
            V1(new Function0() { // from class: com.disney.wdpro.park.activities.f0
                public final Object invoke() {
                    return SplashActivity.X1(this.a);
                }
            });
        }
    }

    @NotNull
    public final com.disney.wdpro.commons.policy.a t1() {
        com.disney.wdpro.commons.policy.a aVar = this.ageBandPolicy;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ageBandPolicy");
        return null;
    }

    @NotNull
    public final t40.a u1() {
        t40.a aVar = this.ageBlockingNavigator;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ageBlockingNavigator");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.analytics.f v1() {
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtil");
        return null;
    }

    @NotNull
    public final im0.a<com.disney.wdpro.park.v> w1() {
        im0.a<com.disney.wdpro.park.v> aVar = this.finderNavigationEntriesProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderNavigationEntriesProvider");
        return null;
    }

    @NotNull
    public final l0 y1() {
        l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.deeplink.b0 z1() {
        com.disney.wdpro.park.deeplink.b0 b0Var = this.mainDeepLinkHandler;
        if (b0Var != null) {
            return b0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainDeepLinkHandler");
        return null;
    }
}
