package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderHideLLBundleBannerUseCase;", "", "raInteractionsRepository", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBundleBannerInteractionRepository;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "invoke", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "", "(Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderHideLLBundleBannerUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final RecommenderLLBundleBannerInteractionRepository raInteractionsRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderHideLLBundleBannerUseCase$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderHideLLBundleBannerUseCase$invoke$2", f = "RecommenderHideLLBundleBannerUseCase.kt", i = {0, 0}, l = {18}, m = "invokeSuspend", n = {"currentLoggedInGuestSwid", "$i$a$-runCatching-RecommenderHideLLBundleBannerUseCase$invoke$2$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $itineraryDate;
        final /* synthetic */ String $type;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocalDate localDate, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$itineraryDate = localDate;
            this.$type = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderHideLLBundleBannerUseCase.this.new AnonymousClass2(this.$itineraryDate, this.$type, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecommenderHideLLBundleBannerUseCase recommenderHideLLBundleBannerUseCase = RecommenderHideLLBundleBannerUseCase.this;
                    LocalDate localDate = this.$itineraryDate;
                    String str = this.$type;
                    Result.Companion companion = Result.Companion;
                    String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(recommenderHideLLBundleBannerUseCase.authenticationManager);
                    if (loggedInUserSwid == null) {
                        return Unit.INSTANCE;
                    }
                    RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository = recommenderHideLLBundleBannerUseCase.raInteractionsRepository;
                    RecommenderLLBundleBannerInteraction recommenderLLBundleBannerInteraction = new RecommenderLLBundleBannerInteraction(loggedInUserSwid, localDate, str, true);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(loggedInUserSwid);
                    this.I$0 = 0;
                    this.label = 1;
                    if (recommenderLLBundleBannerInteractionRepository.save(recommenderLLBundleBannerInteraction, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RecommenderHideLLBundleBannerUseCase(@NotNull RecommenderLLBundleBannerInteractionRepository recommenderLLBundleBannerInteractionRepository, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(recommenderLLBundleBannerInteractionRepository, "raInteractionsRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.raInteractionsRepository = recommenderLLBundleBannerInteractionRepository;
        this.authenticationManager = authenticationManager;
    }

    @Nullable
    public final Object invoke(@NotNull LocalDate localDate, @NotNull String str, @NotNull Continuation<Object> continuation) {
        return i.g(g1.b(), new AnonymousClass2(localDate, str, null), continuation);
    }
}
