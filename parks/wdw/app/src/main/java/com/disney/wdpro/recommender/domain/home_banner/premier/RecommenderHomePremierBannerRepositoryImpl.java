package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepositoryImpl;", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "recommenderGenieVASServiceApi", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerServiceToDomainMapper;", "mapper", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper;", "premierPassMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerServiceToDomainMapper;Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "shouldShowPremierPurchaseBanner", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "request", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPremierPassHomeBanner", "(Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerServiceToDomainMapper;", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderPremierPassHomeBannerServiceToDomainMapper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderHomePremierBannerRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderHomePremierBannerRepositoryImpl.kt\ncom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,80:1\n27#2,5:81\n27#2,5:86\n*S KotlinDebug\n*F\n+ 1 RecommenderHomePremierBannerRepositoryImpl.kt\ncom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepositoryImpl\n*L\n54#1:81,5\n68#1:86,5\n*E\n"})
public final class RecommenderHomePremierBannerRepositoryImpl implements RecommenderHomePremierBannerRepository {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderHomePremierBannerServiceToDomainMapper mapper;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final RecommenderPremierPassHomeBannerServiceToDomainMapper premierPassMapper;

    @NotNull
    private final RecommenderGenieVASServiceApi recommenderGenieVASServiceApi;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl", f = "RecommenderHomePremierBannerRepositoryImpl.kt", i = {0, 0, 0, 0}, l = {69}, m = "getPremierPassHomeBanner", n = {"request", "crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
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
            return RecommenderHomePremierBannerRepositoryImpl.this.getPremierPassHomeBanner(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl", f = "RecommenderHomePremierBannerRepositoryImpl.kt", i = {0, 0, 0}, l = {55}, m = "shouldShowPremierPurchaseBanner", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    static final class C00251 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00251(Continuation<? super C00251> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderHomePremierBannerRepositoryImpl.this.shouldShowPremierPurchaseBanner(this);
        }
    }

    @Inject
    public RecommenderHomePremierBannerRepositoryImpl(@NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull RecommenderHomePremierBannerServiceToDomainMapper recommenderHomePremierBannerServiceToDomainMapper, @NotNull RecommenderPremierPassHomeBannerServiceToDomainMapper recommenderPremierPassHomeBannerServiceToDomainMapper, @NotNull o oVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderGenieVASServiceApi");
        Intrinsics.checkNotNullParameter(recommenderHomePremierBannerServiceToDomainMapper, "mapper");
        Intrinsics.checkNotNullParameter(recommenderPremierPassHomeBannerServiceToDomainMapper, "premierPassMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recommenderGenieVASServiceApi = recommenderGenieVASServiceApi;
        this.mapper = recommenderHomePremierBannerServiceToDomainMapper;
        this.premierPassMapper = recommenderPremierPassHomeBannerServiceToDomainMapper;
        this.crashHelper = oVar;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.authenticationManager = authenticationManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository
    @Nullable
    public Object getPremierPassHomeBanner(@NotNull GetPremierPassHomeBannerRequest getPremierPassHomeBannerRequest, @NotNull Continuation<? super Result<RecommenderPremierPassHomeBannerDisplayData>> continuation) {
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
                RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1 recommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1 = new RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1(this, getPremierPassHomeBannerRequest, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(getPremierPassHomeBannerRequest);
                anonymousClass1.L$1 = oVar2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                Object objG = i.g(l0VarB, recommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1, anonymousClass1);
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
        return new Result.Success((RecommenderPremierPassHomeBannerDisplayData) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository
    @Nullable
    public Object shouldShowPremierPurchaseBanner(@NotNull Continuation<? super Boolean> continuation) {
        C00251 c00251;
        Exception e;
        o oVar;
        Result.Success failure;
        if (continuation instanceof C00251) {
            c00251 = (C00251) continuation;
            int i = c00251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00251.label = i - Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(continuation);
            }
        } else {
            c00251 = new C00251(continuation);
        }
        Object obj = c00251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00251.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.authenticationManager.isUserAuthenticated()) {
                return Boxing.boxBoolean(false);
            }
            if (this.parkAppConfiguration.isWDW()) {
                return Boxing.boxBoolean(true);
            }
            o oVar2 = this.crashHelper;
            try {
                l0 l0VarB = g1.b();
                RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1 recommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1 = new RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1(this, null);
                c00251.L$0 = oVar2;
                c00251.I$0 = 0;
                c00251.I$1 = 0;
                c00251.label = 1;
                Object objG = i.g(l0VarB, recommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1, c00251);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objG;
                oVar = oVar2;
            } catch (Exception e2) {
                e = e2;
                oVar = oVar2;
                oVar.recordHandledException(e);
                failure = new Result.Failure(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) c00251.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e3) {
                e = e3;
                oVar.recordHandledException(e);
                failure = new Result.Failure(e);
            }
        }
        failure = new Result.Success(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
        Boolean bool = (Boolean) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure);
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : true);
    }
}
