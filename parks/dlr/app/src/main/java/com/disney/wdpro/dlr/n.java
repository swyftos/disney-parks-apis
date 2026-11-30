package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.opp.dine.di.MobileOrderFeatureInitializer;
import com.disney.wdpro.park.i0;
import com.disney.wdpro.park.o0;
import com.disney.wdpro.profile_ui.di.ProfileStartup;
import com.disney.wdpro.recommender.core.di.RecommenderInitializer;
import com.squareup.picasso.w;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BÃ\u0002\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0002\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002\u0012\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0002\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0002\u0012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0002\u0012\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0002\u0012\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0002¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u0002072\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0002072\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b>\u00109R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010?R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010?R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010?R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010?R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010@R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010AR\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010B¨\u0006C"}, d2 = {"Lcom/disney/wdpro/dlr/n;", "Lcom/disney/wdpro/park/i0;", "Lsk0/a;", "Lcom/disney/wdpro/dlr/beacon/a;", "dlrBeaconManager", "Lcom/disney/wdpro/opp/dine/di/MobileOrderFeatureInitializer;", "mobileOrderFeatureInitializer", "Lcom/disney/wdpro/recommender/core/di/RecommenderInitializer;", "recommenderInitializer", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "mbleManager", "Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "subscriptionListsManager", "Lcom/disney/wdpro/profile_ui/di/ProfileStartup;", "profileStartup", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Li40/a;", "parkWorkManagerUtils", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/park/adobe/c;", "adobeExperiencePlatformConfig", "Lcom/disney/wdpro/park/adobe/q;", "mobileAdobeCampaignHelper", "Lcom/disney/wdpro/park/settings/t;", "parkLibEnvironment", "Lcom/disney/wdpro/park/analytics/t;", "playInstallReferrerManager", "Lcom/squareup/picasso/w;", "picassoDownloader", "Lcom/disney/wdpro/park/deeplink/w;", "dynamicDeeplinkConfigHelper", "Lcom/disney/wdpro/park/listeners/j;", "profileListener", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "digitalPass", "Lmy/a;", "akamaiManager", "Lcom/disney/wdpro/park/onetrust/e;", "oneTrustManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/t;", "timeTracker", "<init>", "(Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lcom/disney/wdpro/profile_ui/di/ProfileStartup;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;Lcom/disney/wdpro/park/listeners/j;Lcom/disney/wdpro/park/analytics/i;Lcom/disney/wdpro/mmdp/api/DigitalPass;Lsk0/a;Lsk0/a;Lsk0/a;Lsk0/a;)V", "Lcom/disney/wdpro/park/o0;", "application", "", "r", "(Lcom/disney/wdpro/park/o0;)V", "Landroid/content/Context;", "context", "s", "(Landroid/content/Context;)V", "a", "Lsk0/a;", "Lcom/disney/wdpro/profile_ui/di/ProfileStartup;", "Lcom/disney/wdpro/park/analytics/i;", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n extends i0 {

    @NotNull
    private final com.disney.wdpro.park.analytics.i appInstanceIdProvider;

    @NotNull
    private final DigitalPass digitalPass;

    @NotNull
    private final sk0.a<com.disney.wdpro.dlr.beacon.a> dlrBeaconManager;

    @NotNull
    private final sk0.a<MbleManager> mbleManager;

    @NotNull
    private final sk0.a<MobileOrderFeatureInitializer> mobileOrderFeatureInitializer;

    @NotNull
    private final ProfileStartup profileStartup;

    @NotNull
    private final sk0.a<RecommenderInitializer> recommenderInitializer;

    @NotNull
    private final sk0.a<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1", f = "DlrAppStartupEntities.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {
        final /* synthetic */ o0 $application;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dlr.n$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1$1", f = "DlrAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0005a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {
            final /* synthetic */ o0 $application;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ n this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.dlr.n$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1$1$1", f = "DlrAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0006a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ o0 $application;
                int label;
                final /* synthetic */ n this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0006a(n nVar, o0 o0Var, Continuation<? super C0006a> continuation) {
                    super(2, continuation);
                    this.this$0 = nVar;
                    this.$application = o0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0006a(this.this$0, this.$application, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.dlr.beacon.a aVar = (com.disney.wdpro.dlr.beacon.a) this.this$0.dlrBeaconManager.get();
                    o0 o0Var = this.$application;
                    Intrinsics.checkNotNull(o0Var, "null cannot be cast to non-null type com.disney.wdpro.dlr.DLRApplication");
                    aVar.a((DLRApplication) o0Var);
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.dlr.n$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1$1$2", f = "DlrAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ n this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(n nVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.this$0 = nVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((MobileOrderFeatureInitializer) this.this$0.mobileOrderFeatureInitializer.get()).init();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.dlr.n$a$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1$1$3", f = "DlrAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ n this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(n nVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.this$0 = nVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((RecommenderInitializer) this.this$0.recommenderInitializer.get()).init();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.dlr.n$a$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.dlr.DlrAppStartupEntities$initializeEntities$1$1$4", f = "DlrAppStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ n this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(n nVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.this$0 = nVar;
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
                    ((MbleManager) this.this$0.mbleManager.get()).initialize();
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0005a(n nVar, o0 o0Var, Continuation<? super C0005a> continuation) {
                super(2, continuation);
                this.this$0 = nVar;
                this.$application = o0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0005a c0005a = new C0005a(this.this$0, this.$application, continuation);
                c0005a.L$0 = obj;
                return c0005a;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0006a(this.this$0, this.$application, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(this.this$0, null), 3, (Object) null);
                return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(this.this$0, null), 3, (Object) null);
            }

            public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$application = o0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new a(this.$application, continuation);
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
            C0005a c0005a = new C0005a(n.this, this.$application, null);
            this.label = 1;
            Object objC = b3.c(c0005a, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public n(@NotNull sk0.a<com.disney.wdpro.dlr.beacon.a> aVar, @NotNull sk0.a<MobileOrderFeatureInitializer> aVar2, @NotNull sk0.a<RecommenderInitializer> aVar3, @NotNull sk0.a<MbleManager> aVar4, @NotNull sk0.a<com.disney.wdpro.ref_unify_messaging.manager.a> aVar5, @NotNull ProfileStartup profileStartup, @NotNull sk0.a<com.disney.wdpro.analytics.k> aVar6, @NotNull sk0.a<com.disney.wdpro.park.analytics.n> aVar7, @NotNull sk0.a<com.disney.wdpro.park.util.t> aVar8, @NotNull sk0.a<i40.a> aVar9, @NotNull sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar10, @NotNull sk0.a<com.disney.wdpro.park.adobe.c> aVar11, @NotNull sk0.a<com.disney.wdpro.park.adobe.q> aVar12, @NotNull sk0.a<com.disney.wdpro.park.settings.t> aVar13, @NotNull sk0.a<com.disney.wdpro.park.analytics.t> aVar14, @NotNull sk0.a<w> aVar15, @NotNull sk0.a<com.disney.wdpro.park.deeplink.w> aVar16, @NotNull com.disney.wdpro.park.listeners.j jVar, @NotNull com.disney.wdpro.park.analytics.i iVar, @NotNull DigitalPass digitalPass, @NotNull sk0.a<my.a> aVar17, @NotNull sk0.a<com.disney.wdpro.park.onetrust.e> aVar18, @NotNull sk0.a<com.disney.wdpro.analytics.o> aVar19, @NotNull sk0.a<com.disney.wdpro.analytics.t> aVar20) {
        super(aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, jVar, iVar, aVar17, aVar18, aVar19, aVar20, (l0) null, 131072, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(aVar, "dlrBeaconManager");
        Intrinsics.checkNotNullParameter(aVar2, "mobileOrderFeatureInitializer");
        Intrinsics.checkNotNullParameter(aVar3, "recommenderInitializer");
        Intrinsics.checkNotNullParameter(aVar4, "mbleManager");
        Intrinsics.checkNotNullParameter(aVar5, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(profileStartup, "profileStartup");
        Intrinsics.checkNotNullParameter(aVar6, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar7, "feedbackHandler");
        Intrinsics.checkNotNullParameter(aVar8, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(aVar9, "parkWorkManagerUtils");
        Intrinsics.checkNotNullParameter(aVar10, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar11, "adobeExperiencePlatformConfig");
        Intrinsics.checkNotNullParameter(aVar12, "mobileAdobeCampaignHelper");
        Intrinsics.checkNotNullParameter(aVar13, "parkLibEnvironment");
        Intrinsics.checkNotNullParameter(aVar14, "playInstallReferrerManager");
        Intrinsics.checkNotNullParameter(aVar15, "picassoDownloader");
        Intrinsics.checkNotNullParameter(aVar16, "dynamicDeeplinkConfigHelper");
        Intrinsics.checkNotNullParameter(jVar, "profileListener");
        Intrinsics.checkNotNullParameter(iVar, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(digitalPass, "digitalPass");
        Intrinsics.checkNotNullParameter(aVar17, "akamaiManager");
        Intrinsics.checkNotNullParameter(aVar18, "oneTrustManager");
        Intrinsics.checkNotNullParameter(aVar19, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar20, "timeTracker");
        this.dlrBeaconManager = aVar;
        this.mobileOrderFeatureInitializer = aVar2;
        this.recommenderInitializer = aVar3;
        this.mbleManager = aVar4;
        this.subscriptionListsManager = aVar5;
        this.profileStartup = profileStartup;
        this.appInstanceIdProvider = iVar;
        this.digitalPass = digitalPass;
    }

    public void a(@NotNull o0 application) {
        Intrinsics.checkNotNullParameter(application, "application");
        super.a(application);
        this.digitalPass.initialize();
        kotlinx.coroutines.i.e(g1.b(), new a(application, null));
    }

    public void r(@NotNull o0 application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ProfileStartup.initialize$default(this.profileStartup, (Function1) null, 1, (Object) null);
    }

    public void s(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((com.disney.wdpro.ref_unify_messaging.manager.a) this.subscriptionListsManager.get()).d();
    }
}
