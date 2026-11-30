package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.opp.dine.di.MobileOrderFeatureInitializer;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.deeplink.w;
import com.disney.wdpro.park.i0;
import com.disney.wdpro.park.o0;
import com.disney.wdpro.park.util.t;
import com.disney.wdpro.profile_ui.di.ProfileStartup;
import com.disney.wdpro.recommender.core.di.RecommenderInitializer;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.PicassoDownloader;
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

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bí\u0002\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0002\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0002\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0002\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0002\u0012\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u0002\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0002\u0012\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0002\u0012\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0002\u0012\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020=2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\bD\u0010?J\u0017\u0010F\u001a\u00020=2\u0006\u0010E\u001a\u00020@H\u0016¢\u0006\u0004\bF\u0010CR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010GR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010GR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010GR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010GR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010GR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010HR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010GR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010GR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010GR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010IR\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010GR\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010J¨\u0006K"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/i;", "Lcom/disney/wdpro/park/i0;", "Lim0/a;", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "mdxSecretConfig", "Lcom/disney/wdpro/android/mdx/application/g;", "mdxSession", "Lol/a;", "mdxBeaconManager", "Lcom/disney/wdpro/opp/dine/di/MobileOrderFeatureInitializer;", "mobileOrderFeatureInitializer", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "mbleManager", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "locationRegionConfig", "Lcom/disney/wdpro/recommender/core/di/RecommenderInitializer;", "recommenderInitializer", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "digitalPass", "Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "subscriptionListsManager", "Lcom/disney/wdpro/profile_ui/di/ProfileStartup;", "profileStartup", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lv40/a;", "parkWorkManagerUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/adobe/c;", "adobeExperiencePlatformConfig", "Lcom/disney/wdpro/park/adobe/q;", "mobileAdobeCampaignHelper", "Lcom/disney/wdpro/park/settings/t;", "parkLibEnvironment", "Lcom/disney/wdpro/park/analytics/t;", "playInstallReferrerManager", "Lcom/squareup/picasso/PicassoDownloader;", "picassoDownloader", "Lcom/disney/wdpro/park/deeplink/w;", "dynamicDeeplinkConfigHelper", "Lcom/disney/wdpro/park/listeners/j;", "profileListener", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Laz/a;", "akamaiManager", "Lcom/disney/wdpro/park/onetrust/e;", "oneTrustManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/t;", "timeTracker", "<init>", "(Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lim0/a;Lim0/a;Lim0/a;Lcom/disney/wdpro/profile_ui/di/ProfileStartup;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lim0/a;Lcom/disney/wdpro/park/listeners/j;Lcom/disney/wdpro/park/analytics/i;Lim0/a;Lim0/a;Lim0/a;Lim0/a;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, C4Constants.LogDomain.DEFAULT, "x", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/park/o0;", "application", "r", "(Lcom/disney/wdpro/park/o0;)V", "s", "parkApplication", "a", "Lim0/a;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "Lcom/disney/wdpro/profile_ui/di/ProfileStartup;", "Lcom/disney/wdpro/park/analytics/i;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class i extends i0 {

    @NotNull
    private final com.disney.wdpro.park.analytics.i appInstanceIdProvider;

    @NotNull
    private final im0.a<DigitalPass> digitalPass;

    @NotNull
    private final im0.a<w> dynamicDeeplinkConfigHelper;

    @NotNull
    private final LocationRegionsConfiguration locationRegionConfig;

    @NotNull
    private final im0.a<MbleManager> mbleManager;

    @NotNull
    private final im0.a<ol.a> mdxBeaconManager;

    @NotNull
    private final im0.a<c5> mdxSecretConfig;

    @NotNull
    private final im0.a<g> mdxSession;

    @NotNull
    private final im0.a<MobileOrderFeatureInitializer> mobileOrderFeatureInitializer;

    @NotNull
    private final ProfileStartup profileStartup;

    @NotNull
    private final im0.a<RecommenderInitializer> recommenderInitializer;

    @NotNull
    private final im0.a<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1", f = "MdxStartupEntities.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {
        final /* synthetic */ o0 $parkApplication;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.application.i$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1$1", f = "MdxStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0027a extends SuspendLambda implements Function2<p0, Continuation<? super f2>, Object> {
            final /* synthetic */ o0 $parkApplication;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ i this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.application.i$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1$1$1", f = "MdxStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0028a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ o0 $parkApplication;
                int label;
                final /* synthetic */ i this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0028a(i iVar, o0 o0Var, Continuation<? super C0028a> continuation) {
                    super(2, continuation);
                    this.this$0 = iVar;
                    this.$parkApplication = o0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0028a(this.this$0, this.$parkApplication, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ol.a aVar = (ol.a) this.this$0.mdxBeaconManager.get();
                    o0 o0Var = this.$parkApplication;
                    Intrinsics.checkNotNull(o0Var, "null cannot be cast to non-null type com.disney.wdpro.android.mdx.application.MdxApplication");
                    aVar.a((MdxApplication) o0Var);
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.application.i$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1$1$2", f = "MdxStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ i this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(i iVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.this$0 = iVar;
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

            /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.application.i$a$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1$1$3", f = "MdxStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ i this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(i iVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.this$0 = iVar;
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

            /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.application.i$a$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.android.mdx.application.MdxStartupEntities$initializeEntities$1$1$4", f = "MdxStartupEntities.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ i this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(i iVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.this$0 = iVar;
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
            C0027a(i iVar, o0 o0Var, Continuation<? super C0027a> continuation) {
                super(2, continuation);
                this.this$0 = iVar;
                this.$parkApplication = o0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0027a c0027a = new C0027a(this.this$0, this.$parkApplication, continuation);
                c0027a.L$0 = obj;
                return c0027a;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0028a(this.this$0, this.$parkApplication, null), 3, (Object) null);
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
            this.$parkApplication = o0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new a(this.$parkApplication, continuation);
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
            C0027a c0027a = new C0027a(i.this, this.$parkApplication, null);
            this.label = 1;
            Object objC = b3.c(c0027a, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(p0 p0Var, Continuation<? super f2> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(@NotNull im0.a<c5> aVar, @NotNull im0.a<g> aVar2, @NotNull im0.a<ol.a> aVar3, @NotNull im0.a<MobileOrderFeatureInitializer> aVar4, @NotNull im0.a<MbleManager> aVar5, @NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull im0.a<RecommenderInitializer> aVar6, @NotNull im0.a<DigitalPass> aVar7, @NotNull im0.a<com.disney.wdpro.ref_unify_messaging.manager.a> aVar8, @NotNull ProfileStartup profileStartup, @NotNull im0.a<com.disney.wdpro.analytics.k> aVar9, @NotNull im0.a<com.disney.wdpro.park.analytics.n> aVar10, @NotNull im0.a<t> aVar11, @NotNull im0.a<v40.a> aVar12, @NotNull im0.a<AuthenticationManager> aVar13, @NotNull im0.a<com.disney.wdpro.park.adobe.c> aVar14, @NotNull im0.a<q> aVar15, @NotNull im0.a<com.disney.wdpro.park.settings.t> aVar16, @NotNull im0.a<com.disney.wdpro.park.analytics.t> aVar17, @NotNull im0.a<PicassoDownloader> aVar18, @NotNull im0.a<w> aVar19, @NotNull com.disney.wdpro.park.listeners.j jVar, @NotNull com.disney.wdpro.park.analytics.i iVar, @NotNull im0.a<az.a> aVar20, @NotNull im0.a<com.disney.wdpro.park.onetrust.e> aVar21, @NotNull im0.a<com.disney.wdpro.analytics.o> aVar22, @NotNull im0.a<com.disney.wdpro.analytics.t> aVar23) {
        super(aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, jVar, iVar, aVar20, aVar21, aVar22, aVar23, (l0) null, 131072, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(aVar, "mdxSecretConfig");
        Intrinsics.checkNotNullParameter(aVar2, "mdxSession");
        Intrinsics.checkNotNullParameter(aVar3, "mdxBeaconManager");
        Intrinsics.checkNotNullParameter(aVar4, "mobileOrderFeatureInitializer");
        Intrinsics.checkNotNullParameter(aVar5, "mbleManager");
        Intrinsics.checkNotNullParameter(locationRegionsConfiguration, "locationRegionConfig");
        Intrinsics.checkNotNullParameter(aVar6, "recommenderInitializer");
        Intrinsics.checkNotNullParameter(aVar7, "digitalPass");
        Intrinsics.checkNotNullParameter(aVar8, "subscriptionListsManager");
        Intrinsics.checkNotNullParameter(profileStartup, "profileStartup");
        Intrinsics.checkNotNullParameter(aVar9, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar10, "feedbackHandler");
        Intrinsics.checkNotNullParameter(aVar11, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(aVar12, "parkWorkManagerUtils");
        Intrinsics.checkNotNullParameter(aVar13, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar14, "adobeExperiencePlatformConfig");
        Intrinsics.checkNotNullParameter(aVar15, "mobileAdobeCampaignHelper");
        Intrinsics.checkNotNullParameter(aVar16, "parkLibEnvironment");
        Intrinsics.checkNotNullParameter(aVar17, "playInstallReferrerManager");
        Intrinsics.checkNotNullParameter(aVar18, "picassoDownloader");
        Intrinsics.checkNotNullParameter(aVar19, "dynamicDeeplinkConfigHelper");
        Intrinsics.checkNotNullParameter(jVar, "profileListener");
        Intrinsics.checkNotNullParameter(iVar, "appInstanceIdProvider");
        Intrinsics.checkNotNullParameter(aVar20, "akamaiManager");
        Intrinsics.checkNotNullParameter(aVar21, "oneTrustManager");
        Intrinsics.checkNotNullParameter(aVar22, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar23, "timeTracker");
        this.mdxSecretConfig = aVar;
        this.mdxSession = aVar2;
        this.mdxBeaconManager = aVar3;
        this.mobileOrderFeatureInitializer = aVar4;
        this.mbleManager = aVar5;
        this.locationRegionConfig = locationRegionsConfiguration;
        this.recommenderInitializer = aVar6;
        this.digitalPass = aVar7;
        this.subscriptionListsManager = aVar8;
        this.profileStartup = profileStartup;
        this.dynamicDeeplinkConfigHelper = aVar19;
        this.appInstanceIdProvider = iVar;
    }

    private final void x(Context context) {
        androidx.preference.j.n(context, vk.m.mdx_settings, false);
        boolean debugPicasso = ((c5) this.mdxSecretConfig.get()).getDebugPicasso();
        Picasso.get().setIndicatorsEnabled(debugPicasso);
        Picasso.get().setLoggingEnabled(debugPicasso);
        FragmentManager.c0(((c5) this.mdxSecretConfig.get()).getDebugFragments());
        yn.e.j(((c5) this.mdxSecretConfig.get()).getLogLevel());
    }

    public void a(@NotNull o0 parkApplication) {
        Intrinsics.checkNotNullParameter(parkApplication, "parkApplication");
        super.a(parkApplication);
        x(parkApplication);
        try {
            ((g) this.mdxSession.get()).e();
        } catch (Exception unused) {
        }
        ((DigitalPass) this.digitalPass.get()).initialize();
        kotlinx.coroutines.i.e(g1.b(), new a(parkApplication, null));
    }

    public void r(@NotNull o0 application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ProfileStartup.initialize$default(this.profileStartup, (Function1) null, 1, (Object) null);
    }

    public void s(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ((com.disney.wdpro.ref_unify_messaging.manager.a) this.subscriptionListsManager.get()).d();
    }
}
