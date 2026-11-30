package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import java.time.LocalDate;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCaseImpl;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "bannerInteractionRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;)V", "Ljava/time/LocalDate;", "itineraryDate", "", RecommenderThemerConstants.TYPE, "", "invoke", "(Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderIsLLBundleBannerVisibleUseCaseImpl implements RecommenderIsLLBundleBannerVisibleUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final RecommenderLLBundleBannerInteractionRepository bannerInteractionRepository;

    @NotNull
    private final o crashHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCaseImpl$invoke$2", f = "RecommenderIsLLBundleBannerVisibleUseCase.kt", i = {0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_INDIVIDUAL_EA_GENIE_PLUS}, m = "invokeSuspend", n = {"currentLoggedInGuestSwid"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ LocalDate $itineraryDate;
        final /* synthetic */ String $type;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocalDate localDate, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$itineraryDate = localDate;
            this.$type = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderIsLLBundleBannerVisibleUseCaseImpl.this.new AnonymousClass2(this.$itineraryDate, this.$type, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo295getBWLJW6A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(RecommenderIsLLBundleBannerVisibleUseCaseImpl.this.authenticationManager);
                if (loggedInUserSwid == null) {
                    return Boxing.boxBoolean(false);
                }
                RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository = RecommenderIsLLBundleBannerVisibleUseCaseImpl.this.bannerInteractionRepository;
                LocalDate localDate = this.$itineraryDate;
                String str = this.$type;
                this.L$0 = SpillingKt.nullOutSpilledVariable(loggedInUserSwid);
                this.label = 1;
                objMo295getBWLJW6A = recommenderLLBundleBannerInteractionRepository.mo295getBWLJW6A(loggedInUserSwid, localDate, str, this);
                if (objMo295getBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo295getBWLJW6A = ((Result) obj).unbox-impl();
            }
            RecommenderIsLLBundleBannerVisibleUseCaseImpl recommenderIsLLBundleBannerVisibleUseCaseImpl = RecommenderIsLLBundleBannerVisibleUseCaseImpl.this;
            Throwable th = Result.exceptionOrNull-impl(objMo295getBWLJW6A);
            if (th != null) {
                if (th instanceof Exception) {
                    recommenderIsLLBundleBannerVisibleUseCaseImpl.crashHelper.recordHandledException((Exception) th);
                } else {
                    recommenderIsLLBundleBannerVisibleUseCaseImpl.crashHelper.recordHandledException(new Exception(th));
                }
                return Boxing.boxBoolean(false);
            }
            if (Result.isFailure-impl(objMo295getBWLJW6A)) {
                objMo295getBWLJW6A = null;
            }
            RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction = (RecommenderLLBundleBannerInteraction) objMo295getBWLJW6A;
            Objects.toString(recommenderLLBundleBannerInteraction);
            return Boxing.boxBoolean(recommenderLLBundleBannerInteraction == null || !recommenderLLBundleBannerInteraction.getRemovedByUser());
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderIsLLBundleBannerVisibleUseCaseImpl(@NotNull RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository, @NotNull AuthenticationManager authenticationManager, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerInteractionRepository, "bannerInteractionRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.bannerInteractionRepository = recommenderLLBundleBannerInteractionRepository;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCase
    @Nullable
    public Object invoke(@NotNull LocalDate localDate, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return i.g(g1.b(), new AnonymousClass2(localDate, str, null), continuation);
    }
}
