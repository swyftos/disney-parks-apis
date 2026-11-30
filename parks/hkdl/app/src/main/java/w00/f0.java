package w00;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.http.HttpResponseCache;
import com.braze.Braze;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.BrazeUser;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.io.File;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B÷\u0001\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0002\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002\u0012\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H'¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020+2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020+2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020+H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020+H\u0007¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b6\u0010-J\u0017\u00108\u001a\u00020+2\u0006\u0010/\u001a\u000207H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020+2\u0006\u0010/\u001a\u000207H\u0007¢\u0006\u0004\b:\u00109J\u0017\u0010<\u001a\u00020+2\u0006\u0010;\u001a\u00020.H\u0007¢\u0006\u0004\b<\u00101J\u001f\u0010?\u001a\u00020+2\u0006\u0010/\u001a\u0002072\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020+2\u0006\u0010;\u001a\u00020.H\u0007¢\u0006\u0004\bA\u00101J\u000f\u0010B\u001a\u00020+H\u0007¢\u0006\u0004\bB\u00104J\u0017\u0010C\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\bC\u0010-R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010DR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010DR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010DR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010DR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010DR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010DR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010DR\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010DR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010GR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010HR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010DR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010DR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010DR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010DR\"\u0010&\u001a\u00020%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lw00/f0;", "Lw00/a;", "Lbl0/a;", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lb30/v;", "performanceTrackingUtil", "Le30/a;", "parkWorkManagerUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "La10/c;", "adobeExperiencePlatformConfig", "La10/n;", "mobileAdobeCampaignHelper", "Ly20/t;", "parkLibEnvironment", "Lcom/disney/wdpro/park/analytics/s;", "playInstallReferrerManager", "Lcom/squareup/picasso/w;", "picassoDownloader", "Lv10/w;", "dynamicDeeplinkConfigHelper", "Lm20/a;", "profileListener", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lkw/a;", "akamaiManager", "Lx20/e;", "oneTrustManager", "Lqm/n;", "crashHelper", "Lqm/r;", "timeTracker", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lm20/a;Lcom/disney/wdpro/park/analytics/i;Lbl0/a;Lbl0/a;Lbl0/a;Lbl0/a;Lkotlinx/coroutines/l0;)V", "Landroid/content/Context;", "context", "", "s", "(Landroid/content/Context;)V", "Lw00/l0;", "application", "a", "(Lw00/l0;)V", "r", "p", "()V", "j", "q", "Landroid/app/Application;", "h", "(Landroid/app/Application;)V", "m", "parkApplication", "g", "Lw00/o0;", "parkLibComponent", "n", "(Landroid/app/Application;Lw00/o0;)V", "o", "l", "k", "Lbl0/a;", "getAuthenticationManager", "()Lbl0/a;", "Lm20/a;", "Lcom/disney/wdpro/park/analytics/i;", "Lkotlinx/coroutines/l0;", "f", "()Lkotlinx/coroutines/l0;", "setCoroutineDispatcher$park_lib_release", "(Lkotlinx/coroutines/l0;)V", "", "notificationChannelId", "Ljava/lang/String;", "", "updateLocationJobId", "I", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkAppStartupEntities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkAppStartupEntities.kt\ncom/disney/wdpro/park/ParkAppStartupEntities\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public abstract class f0 implements w00.a {
    private final bl0.a<a10.c> adobeExperiencePlatformConfig;
    private final bl0.a<kw.a> akamaiManager;
    private final bl0.a<qm.j> analyticsHelper;
    private final com.disney.wdpro.park.analytics.i appInstanceIdProvider;
    private final bl0.a<AuthenticationManager> authenticationManager;
    private kotlinx.coroutines.l0 coroutineDispatcher;
    private final bl0.a<qm.n> crashHelper;
    private final bl0.a<v10.w> dynamicDeeplinkConfigHelper;
    private final bl0.a<com.disney.wdpro.park.analytics.n> feedbackHandler;
    private final bl0.a<a10.n> mobileAdobeCampaignHelper;
    private final String notificationChannelId;
    private final bl0.a<x20.e> oneTrustManager;
    private final bl0.a<y20.t> parkLibEnvironment;
    private final bl0.a<e30.a> parkWorkManagerUtils;
    private final bl0.a<ep.v> performanceTrackingUtil;
    private final bl0.a<com.squareup.picasso.w> picassoDownloader;
    private final bl0.a<com.disney.wdpro.park.analytics.s> playInstallReferrerManager;
    private final m20.a profileListener;
    private final bl0.a<qm.r> timeTracker;
    private final int updateLocationJobId;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$1", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ l0 $application;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l0 l0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$application = l0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new a(this.$application, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f0.this.r(this.$application);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2", f = "ParkAppStartupEntities.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super kotlinx.coroutines.f2>, Object> {
        final /* synthetic */ l0 $application;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super kotlinx.coroutines.f2>, Object> {
            final /* synthetic */ l0 $application;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ f0 this$0;

            /* JADX INFO: renamed from: w00.f0$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$10", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class C0083a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0083a(f0 f0Var, l0 l0Var, Continuation<? super C0083a> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0083a(this.this$0, this.$application, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.o(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: w00.f0$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$11", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class C0084b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0084b(f0 f0Var, Continuation<? super C0084b> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0084b(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.p();
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$12", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(f0 f0Var, l0 l0Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.this$0, this.$application, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    v10.w wVar = (v10.w) this.this$0.dynamicDeeplinkConfigHelper.get();
                    if (wVar != null) {
                        wVar.a(this.$application);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$1", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(f0 f0Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.l();
                    this.this$0.j();
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$2", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(f0 f0Var, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new e(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((com.disney.wdpro.park.analytics.s) this.this$0.playInstallReferrerManager.get()).d();
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$3", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                f(f0 f0Var, Continuation<? super f> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new f(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((e30.a) this.this$0.parkWorkManagerUtils.get()).c();
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$4", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(f0 f0Var, l0 l0Var, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new g(this.this$0, this.$application, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.s(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$5", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(f0 f0Var, l0 l0Var, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new h(this.this$0, this.$application, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.h(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$6", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(f0 f0Var, l0 l0Var, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new i(this.this$0, this.$application, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.m(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$7", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(f0 f0Var, l0 l0Var, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new j(this.this$0, this.$application, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.g(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$8", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                k(f0 f0Var, l0 l0Var, Continuation<? super k> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new k(this.this$0, this.$application, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    f0 f0Var = this.this$0;
                    com.disney.wdpro.aligator.a aVar = this.$application;
                    o0 o0VarG = aVar.g();
                    Intrinsics.checkNotNullExpressionValue(o0VarG, "getParkLibComponent(...)");
                    f0Var.n(aVar, o0VarG);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.park.ParkAppStartupEntities$initializeEntities$2$1$9", f = "ParkAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
            static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ l0 $application;
                int label;
                final /* synthetic */ f0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                l(f0 f0Var, l0 l0Var, Continuation<? super l> continuation) {
                    super(2, continuation);
                    this.this$0 = f0Var;
                    this.$application = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new l(this.this$0, this.$application, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.k(this.$application);
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var, l0 l0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = f0Var;
                this.$application = l0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$application, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, kotlinx.coroutines.g1.c().getImmediate(), (kotlinx.coroutines.r0) null, new d(this.this$0, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new e(this.this$0, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new f(this.this$0, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new g(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new h(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new i(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new j(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new k(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new l(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new C0083a(this.this$0, this.$application, null), 2, (Object) null);
                kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new C0084b(this.this$0, null), 2, (Object) null);
                return kotlinx.coroutines.i.d(p0Var, this.this$0.getCoroutineDispatcher(), (kotlinx.coroutines.r0) null, new c(this.this$0, this.$application, null), 2, (Object) null);
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super kotlinx.coroutines.f2> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l0 l0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$application = l0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new b(this.$application, continuation);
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
            a aVar = new a(f0.this, this.$application, null);
            this.label = 1;
            Object objC = kotlinx.coroutines.b3.c(aVar, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super kotlinx.coroutines.f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmOverloads
    public f0(bl0.a<qm.j> aVar, bl0.a<com.disney.wdpro.park.analytics.n> aVar2, bl0.a<ep.v> aVar3, bl0.a<e30.a> aVar4, bl0.a<AuthenticationManager> aVar5, bl0.a<a10.c> aVar6, bl0.a<a10.n> aVar7, bl0.a<y20.t> aVar8, bl0.a<com.disney.wdpro.park.analytics.s> aVar9, bl0.a<com.squareup.picasso.w> aVar10, bl0.a<v10.w> aVar11, m20.a aVar12, com.disney.wdpro.park.analytics.i iVar, bl0.a<kw.a> aVar13, bl0.a<x20.e> aVar14, bl0.a<qm.n> aVar15, bl0.a<qm.r> aVar16, kotlinx.coroutines.l0 l0Var) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar2, "feedbackHandler");
        Intrinsics.checkNotNullParameter(aVar3, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(aVar4, "parkWorkManagerUtils");
        Intrinsics.checkNotNullParameter(aVar5, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar6, "adobeExperiencePlatformConfig");
        Intrinsics.checkNotNullParameter(aVar7, "mobileAdobeCampaignHelper");
        Intrinsics.checkNotNullParameter(aVar8, "parkLibEnvironment");
        Intrinsics.checkNotNullParameter(aVar9, "playInstallReferrerManager");
        Intrinsics.checkNotNullParameter(aVar10, "picassoDownloader");
        Intrinsics.checkNotNullParameter(aVar11, "dynamicDeeplinkConfigHelper");
        Intrinsics.checkNotNullParameter(aVar12, "profileListener");
        Intrinsics.checkNotNullParameter(iVar, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(aVar13, "akamaiManager");
        Intrinsics.checkNotNullParameter(aVar14, "oneTrustManager");
        Intrinsics.checkNotNullParameter(aVar15, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar16, "timeTracker");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.analyticsHelper = aVar;
        this.feedbackHandler = aVar2;
        this.performanceTrackingUtil = aVar3;
        this.parkWorkManagerUtils = aVar4;
        this.authenticationManager = aVar5;
        this.adobeExperiencePlatformConfig = aVar6;
        this.mobileAdobeCampaignHelper = aVar7;
        this.parkLibEnvironment = aVar8;
        this.playInstallReferrerManager = aVar9;
        this.picassoDownloader = aVar10;
        this.dynamicDeeplinkConfigHelper = aVar11;
        this.profileListener = aVar12;
        this.appInstanceIdProvider = iVar;
        this.akamaiManager = aVar13;
        this.oneTrustManager = aVar14;
        this.crashHelper = aVar15;
        this.timeTracker = aVar16;
        this.coroutineDispatcher = l0Var;
        this.notificationChannelId = "default";
        this.updateLocationJobId = 77;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(f0 f0Var, Application application) {
        ((qm.j) f0Var.analyticsHelper.get()).a(application);
        ((a10.n) f0Var.mobileAdobeCampaignHelper.get()).p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w00.a
    public void a(l0 application) {
        Intrinsics.checkNotNullParameter(application, "application");
        q(application);
        kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(this.coroutineDispatcher.plus(kotlinx.coroutines.b3.b((kotlinx.coroutines.f2) null, 1, (Object) null))), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(application, null), 3, (Object) null);
        ((com.disney.wdpro.park.analytics.n) this.feedbackHandler.get()).a(application);
        ((ep.v) this.performanceTrackingUtil.get()).u();
        kotlinx.coroutines.i.f((CoroutineContext) null, new b(application, null), 1, (Object) null);
        ((qm.r) this.timeTracker.get()).k();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final kotlinx.coroutines.l0 getCoroutineDispatcher() {
        return this.coroutineDispatcher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(l0 parkApplication) {
        Intrinsics.checkNotNullParameter(parkApplication, "parkApplication");
        e20.b.b(parkApplication, parkApplication.g());
    }

    public final void h(final Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ((a10.c) this.adobeExperiencePlatformConfig.get()).b(application, new a10.c.a() { // from class: w00.e0
            @Override // a10.c.a
            public final void onComplete() {
                f0.i(this.a, application);
            }
        }, (a10.a) this.parkLibEnvironment.get());
        ((qm.j) this.analyticsHelper.get()).h("app.instance.id", this.appInstanceIdProvider.getAppId());
        ((qm.j) this.analyticsHelper.get()).h("applocale", ((y20.t) this.parkLibEnvironment.get()).n().d());
    }

    public final void j() {
        ((kw.a) this.akamaiManager.get()).initialize();
    }

    public void k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((AuthenticationManager) this.authenticationManager.get()).getUserSwid() != null) {
            Braze.Companion companion = Braze.Companion;
            BrazeUser currentUser = companion.getInstance(context).getCurrentUser();
            if (currentUser == null || !Intrinsics.areEqual(((AuthenticationManager) this.authenticationManager.get()).getUserSwid(), currentUser.getUserId())) {
                companion.getInstance(context).changeUser(((AuthenticationManager) this.authenticationManager.get()).getUserSwid());
            }
        }
        Braze.Companion.getInstance(context).requestLocationInitialization();
    }

    public final void l() {
        ((qm.n) this.crashHelper.get()).init();
    }

    public final void m(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            HttpResponseCache.install(new File(application.getCacheDir(), "http-cache"), 419430400L);
        } catch (IOException unused) {
        }
    }

    public final void n(Application application, o0 parkLibComponent) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(parkLibComponent, "parkLibComponent");
        application.registerActivityLifecycleCallbacks(parkLibComponent.a());
        application.registerActivityLifecycleCallbacks(new BrazeActivityLifecycleCallbackListener(false, false, (Set) null, (Set) null, 15, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(l0 parkApplication) {
        Intrinsics.checkNotNullParameter(parkApplication, "parkApplication");
        String strA = bp.m.a(parkApplication.getString(o6.default_notification_channel_name));
        if (StringsKt.isBlank(strA)) {
            strA = null;
        }
        if (strA == null) {
            strA = this.notificationChannelId;
        }
        NotificationChannel notificationChannel = new NotificationChannel(this.notificationChannelId, strA, 4);
        Object systemService = parkApplication.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        notificationChannel.toString();
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    public final void p() {
        ((x20.e) this.oneTrustManager.get()).initialize();
    }

    public final void q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.squareup.picasso.v.b bVar = new com.squareup.picasso.v.b(context);
        bVar.c((com.squareup.picasso.j) this.picassoDownloader.get());
        com.squareup.picasso.v.o(bVar.b());
    }

    public abstract void r(l0 application);

    public abstract void s(Context context);

    public /* synthetic */ f0(bl0.a aVar, bl0.a aVar2, bl0.a aVar3, bl0.a aVar4, bl0.a aVar5, bl0.a aVar6, bl0.a aVar7, bl0.a aVar8, bl0.a aVar9, bl0.a aVar10, bl0.a aVar11, m20.a aVar12, com.disney.wdpro.park.analytics.i iVar, bl0.a aVar13, bl0.a aVar14, bl0.a aVar15, bl0.a aVar16, kotlinx.coroutines.l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, iVar, aVar13, aVar14, aVar15, aVar16, (i & 131072) != 0 ? kotlinx.coroutines.g1.b() : l0Var);
    }
}
