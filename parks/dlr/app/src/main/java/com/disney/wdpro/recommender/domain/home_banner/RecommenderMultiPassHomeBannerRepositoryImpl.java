package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000ej\b\u0012\u0004\u0012\u00020\b`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepositoryImpl;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "recommenderGenieVASServiceApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "mapper", "<init>", "(Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "request", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getMultiPassHomeBanner", "(Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMultiPassHomeBannerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMultiPassHomeBannerRepository.kt\ncom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,39:1\n27#2,5:40\n*S KotlinDebug\n*F\n+ 1 RecommenderMultiPassHomeBannerRepository.kt\ncom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepositoryImpl\n*L\n27#1:40,5\n*E\n"})
public final class RecommenderMultiPassHomeBannerRepositoryImpl implements RecommenderMultiPassHomeBannerRepository {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> mapper;

    @NotNull
    private final RecommenderGenieVASServiceApi recommenderGenieVASServiceApi;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepositoryImpl", f = "RecommenderMultiPassHomeBannerRepository.kt", i = {0, 0, 0, 0}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_NEXT_GENIE_PLUS}, m = "getMultiPassHomeBanner", n = {"request", "crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderMultiPassHomeBannerRepositoryImpl.this.getMultiPassHomeBanner(null, this);
        }
    }

    @Inject
    public RecommenderMultiPassHomeBannerRepositoryImpl(@NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull o oVar, @NotNull ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> modelMapper) {
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderGenieVASServiceApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.recommenderGenieVASServiceApi = recommenderGenieVASServiceApi;
        this.crashHelper = oVar;
        this.mapper = modelMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepository
    @Nullable
    public Object getMultiPassHomeBanner(@NotNull GetMultiPassHomeBannerRequestV3 getMultiPassHomeBannerRequestV3, @NotNull Continuation<? super Result<RecommenderMultiPassHomeBannerDisplayData>> continuation) {
        AnonymousClass1 anonymousClass1;
        o oVar;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar2 = this.crashHelper;
            try {
                l0 l0VarB = g1.b();
                RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1 recommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1 = new RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1(this, getMultiPassHomeBannerRequestV3, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(getMultiPassHomeBannerRequestV3);
                anonymousClass1.L$1 = oVar2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                Object objG = i.g(l0VarB, recommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objG;
                oVar = oVar2;
            } catch (Exception e) {
                e = e;
                oVar = oVar2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        return new Result.Success((RecommenderMultiPassHomeBannerDisplayData) obj);
    }
}
