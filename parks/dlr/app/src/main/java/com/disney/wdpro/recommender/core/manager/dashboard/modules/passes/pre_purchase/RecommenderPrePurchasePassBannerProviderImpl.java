package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContent;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass.RecommenderPrePurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.RecommenderPassesFilterProductsByDateUseCase;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.factory.RecommenderPrePurchasePassBannerFactory;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProviderImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentRepository;", "prePurchaseMultiPassBannerContentRepository", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/factory/RecommenderPrePurchasePassBannerFactory;", "prePurchasePassBannerFactory", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "recommenderPlanDataRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;", "passesFilterProductsByDateUseCase", "<init>", "(Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentRepository;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/factory/RecommenderPrePurchasePassBannerFactory;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;)V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerListener;", "callback", "", "provideCallbackToParkApps", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "multiPassContent", "onSuccessResponse", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerListener;Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyFailure", "getRecommenderPrePurchaseBannerDataModel", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerListener;)V", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentRepository;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/factory/RecommenderPrePurchasePassBannerFactory;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPrePurchasePassBannerProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPrePurchasePassBannerProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1761#2,3:85\n*S KotlinDebug\n*F\n+ 1 RecommenderPrePurchasePassBannerProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProviderImpl\n*L\n44#1:85,3\n*E\n"})
public final class RecommenderPrePurchasePassBannerProviderImpl implements RecommenderPrePurchasePassBannerProvider {

    @NotNull
    private static final String MULTI_PASS_SUBTYPE = "EXAMP";

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderPassesFilterProductsByDateUseCase passesFilterProductsByDateUseCase;

    @NotNull
    private final RecommenderPrePurchaseMultiPassBannerContentRepository prePurchaseMultiPassBannerContentRepository;

    @NotNull
    private final RecommenderPrePurchasePassBannerFactory prePurchasePassBannerFactory;

    @NotNull
    private final RecommenderPlanDataRepository recommenderPlanDataRepository;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$getRecommenderPrePurchaseBannerDataModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$getRecommenderPrePurchaseBannerDataModel$1", f = "RecommenderPrePurchasePassBannerProviderImpl.kt", i = {1}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_RESORT, 33}, m = "invokeSuspend", n = {"exception"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPrePurchasePassBannerListener $callback;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = recommenderPrePurchasePassBannerListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderPrePurchasePassBannerProviderImpl.this.new AnonymousClass1(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            if (r4 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        
            if (r1.notifyFailure(r3, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$getRecommenderPrePurchaseBannerDataModel$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$getRecommenderPrePurchaseBannerDataModel$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RecommenderPrePurchasePassBannerProviderImpl recommenderPrePurchasePassBannerProviderImpl = RecommenderPrePurchasePassBannerProviderImpl.this;
                RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener = this.$callback;
                this.label = 1;
                Object objProvideCallbackToParkApps = recommenderPrePurchasePassBannerProviderImpl.provideCallbackToParkApps(recommenderPrePurchasePassBannerListener, this);
                this = objProvideCallbackToParkApps;
            } catch (Exception e) {
                RecommenderPrePurchasePassBannerProviderImpl.this.crashHelper.recordHandledException(e);
                RecommenderPrePurchasePassBannerProviderImpl recommenderPrePurchasePassBannerProviderImpl2 = RecommenderPrePurchasePassBannerProviderImpl.this;
                RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener2 = this.$callback;
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$notifyFailure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$notifyFailure$2", f = "RecommenderPrePurchasePassBannerProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPrePurchasePassBannerListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = recommenderPrePurchasePassBannerListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            t<RecommenderPrePurchasePassBannerResult> tVar = new t<RecommenderPrePurchasePassBannerResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$notifyFailure$2$response$1
            };
            tVar.setResult(false);
            this.$callback.onChange(tVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$2", f = "RecommenderPrePurchasePassBannerProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00172 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPrePurchasePassBannerListener $callback;
        final /* synthetic */ RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1 $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00172(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1 recommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1, Continuation<? super C00172> continuation) {
            super(2, continuation);
            this.$callback = recommenderPrePurchasePassBannerListener;
            this.$response = recommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00172(this.$callback, this.$response, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.onChange(this.$response);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$provideCallbackToParkApps$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl", f = "RecommenderPrePurchasePassBannerProviderImpl.kt", i = {0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4}, l = {39, 46, 51, 54, 56}, m = "provideCallbackToParkApps", n = {"callback", "callback", "planData", "products", "multiPassProducts", "callback", "planData", "callback", "planData", "multiPassContent", "callback", "planData", "multiPassContent"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00181 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPrePurchasePassBannerProviderImpl.this.provideCallbackToParkApps(null, this);
        }
    }

    @Inject
    public RecommenderPrePurchasePassBannerProviderImpl(@NotNull RecommenderPrePurchaseMultiPassBannerContentRepository recommenderPrePurchaseMultiPassBannerContentRepository, @NotNull RecommenderPrePurchasePassBannerFactory recommenderPrePurchasePassBannerFactory, @NotNull a aVar, @NotNull RecommenderPlanDataRepository recommenderPlanDataRepository, @NotNull o oVar, @NotNull RecommenderPassesFilterProductsByDateUseCase recommenderPassesFilterProductsByDateUseCase) {
        Intrinsics.checkNotNullParameter(recommenderPrePurchaseMultiPassBannerContentRepository, "prePurchaseMultiPassBannerContentRepository");
        Intrinsics.checkNotNullParameter(recommenderPrePurchasePassBannerFactory, "prePurchasePassBannerFactory");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(recommenderPlanDataRepository, "recommenderPlanDataRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderPassesFilterProductsByDateUseCase, "passesFilterProductsByDateUseCase");
        this.prePurchaseMultiPassBannerContentRepository = recommenderPrePurchaseMultiPassBannerContentRepository;
        this.prePurchasePassBannerFactory = recommenderPrePurchasePassBannerFactory;
        this.appVersionUtils = aVar;
        this.recommenderPlanDataRepository = recommenderPlanDataRepository;
        this.crashHelper = oVar;
        this.passesFilterProductsByDateUseCase = recommenderPassesFilterProductsByDateUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notifyFailure(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new AnonymousClass2(recommenderPrePurchasePassBannerListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.commons.t, com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1] */
    public final Object onSuccessResponse(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, RecommenderPrePurchaseBannerContent recommenderPrePurchaseBannerContent, Continuation<? super Unit> continuation) {
        ?? r0 = new t<RecommenderPrePurchasePassBannerResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl$onSuccessResponse$response$1
        };
        r0.setResult(new RecommenderPrePurchasePassBannerResult(true, this.prePurchasePassBannerFactory.getBanner(recommenderPrePurchaseBannerContent)));
        r0.setResult(true);
        Object objG = i.g(g1.c(), new C00172(recommenderPrePurchasePassBannerListener, r0, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0105, code lost:
    
        if (notifyFailure(r4, r2) == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0155, code lost:
    
        if (onSuccessResponse(r8, r5, r2) == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
    
        if (notifyFailure(r8, r2) == r3) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object provideCallbackToParkApps(RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener, Continuation<? super Unit> continuation) {
        C00181 c00181;
        RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener2;
        Object objMo20getPlanDataIoAF18A;
        Object objMo28getContentIoAF18A;
        RecommenderPlanDataContent recommenderPlanDataContent;
        Object obj;
        RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener3;
        RecommenderPrePurchaseBannerContent recommenderPrePurchaseBannerContent;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            int i = c00181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00181.label = i - Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        Object obj2 = c00181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00181.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            RecommenderPlanDataRepository recommenderPlanDataRepository = this.recommenderPlanDataRepository;
            recommenderPrePurchasePassBannerListener2 = recommenderPrePurchasePassBannerListener;
            c00181.L$0 = recommenderPrePurchasePassBannerListener2;
            c00181.label = 1;
            objMo20getPlanDataIoAF18A = recommenderPlanDataRepository.mo20getPlanDataIoAF18A(c00181);
            if (objMo20getPlanDataIoAF18A != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    ResultKt.throwOnFailure(obj2);
                    return Unit.INSTANCE;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            recommenderPlanDataContent = (RecommenderPlanDataContent) c00181.L$1;
            recommenderPrePurchasePassBannerListener3 = (RecommenderPrePurchasePassBannerListener) c00181.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
            recommenderPrePurchaseBannerContent = (RecommenderPrePurchaseBannerContent) (Result.isFailure-impl(obj) ? null : obj);
            if (recommenderPrePurchaseBannerContent == null && this.appVersionUtils.b(recommenderPrePurchaseBannerContent.getMinAppVersion(), false)) {
                c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                c00181.label = 4;
            } else {
                c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                c00181.label = 5;
            }
            return coroutine_suspended;
        }
        recommenderPrePurchasePassBannerListener2 = (RecommenderPrePurchasePassBannerListener) c00181.L$0;
        ResultKt.throwOnFailure(obj2);
        objMo20getPlanDataIoAF18A = ((Result) obj2).unbox-impl();
        if (Result.isFailure-impl(objMo20getPlanDataIoAF18A)) {
            objMo20getPlanDataIoAF18A = null;
        }
        RecommenderPlanDataContent recommenderPlanDataContent2 = (RecommenderPlanDataContent) objMo20getPlanDataIoAF18A;
        if (recommenderPlanDataContent2 != null) {
            List<RecommenderPlanDataContent.PlanDataProduct> listInvoke = this.passesFilterProductsByDateUseCase.invoke(recommenderPlanDataContent2.getProducts());
            List<RecommenderPlanDataContent.PlanDataProduct> list = listInvoke;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        i3 = 0;
                        break;
                    }
                } while (!Intrinsics.areEqual(((RecommenderPlanDataContent.PlanDataProduct) it.next()).getSubtype(), MULTI_PASS_SUBTYPE));
            } else {
                i3 = 0;
                break;
            }
            if (i3 != 0) {
                c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener2);
                c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent2);
                c00181.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                c00181.I$0 = i3;
                c00181.label = 2;
            } else {
                RecommenderPrePurchaseMultiPassBannerContentRepository recommenderPrePurchaseMultiPassBannerContentRepository = this.prePurchaseMultiPassBannerContentRepository;
                c00181.L$0 = recommenderPrePurchasePassBannerListener2;
                c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent2);
                c00181.label = 3;
                objMo28getContentIoAF18A = recommenderPrePurchaseMultiPassBannerContentRepository.mo28getContentIoAF18A(c00181);
                if (objMo28getContentIoAF18A != coroutine_suspended) {
                    RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener4 = recommenderPrePurchasePassBannerListener2;
                    recommenderPlanDataContent = recommenderPlanDataContent2;
                    obj = objMo28getContentIoAF18A;
                    recommenderPrePurchasePassBannerListener3 = recommenderPrePurchasePassBannerListener4;
                    recommenderPrePurchaseBannerContent = (RecommenderPrePurchaseBannerContent) (Result.isFailure-impl(obj) ? null : obj);
                    if (recommenderPrePurchaseBannerContent == null) {
                        c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                        c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                        c00181.label = 5;
                    } else {
                        c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                        c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                        c00181.label = 5;
                    }
                }
            }
        } else {
            RecommenderPrePurchaseMultiPassBannerContentRepository recommenderPrePurchaseMultiPassBannerContentRepository2 = this.prePurchaseMultiPassBannerContentRepository;
            c00181.L$0 = recommenderPrePurchasePassBannerListener2;
            c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent2);
            c00181.label = 3;
            objMo28getContentIoAF18A = recommenderPrePurchaseMultiPassBannerContentRepository2.mo28getContentIoAF18A(c00181);
            if (objMo28getContentIoAF18A != coroutine_suspended) {
                RecommenderPrePurchasePassBannerListener recommenderPrePurchasePassBannerListener5 = recommenderPrePurchasePassBannerListener2;
                recommenderPlanDataContent = recommenderPlanDataContent2;
                obj = objMo28getContentIoAF18A;
                recommenderPrePurchasePassBannerListener3 = recommenderPrePurchasePassBannerListener5;
                recommenderPrePurchaseBannerContent = (RecommenderPrePurchaseBannerContent) (Result.isFailure-impl(obj) ? null : obj);
                if (recommenderPrePurchaseBannerContent == null) {
                    c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                    c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                    c00181.label = 5;
                } else {
                    c00181.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchasePassBannerListener3);
                    c00181.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00181.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPrePurchaseBannerContent);
                    c00181.label = 5;
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProvider
    public void getRecommenderPrePurchaseBannerDataModel(@NotNull RecommenderPrePurchasePassBannerListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new AnonymousClass1(callback, null), 3, (Object) null);
    }
}
