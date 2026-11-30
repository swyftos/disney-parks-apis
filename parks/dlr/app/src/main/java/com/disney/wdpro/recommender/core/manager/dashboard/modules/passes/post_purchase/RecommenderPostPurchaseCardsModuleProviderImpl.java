package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.recommender.cms.database.dto.model.PremierCommonData;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentRepository;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseMultiPassBannerContentRepository;
import com.disney.wdpro.recommender.cms.passes.post_purchase.premier.RecommenderPostPurchasePremierBannerContentRepository;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.RecommenderPassesFilterProductsByDateUseCase;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.factory.RecommenderPostPurchaseCardsFactory;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderGetPostPurchaseMultiPassDocIDUseCase;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderGetPostPurchasePremierPassDocIDUseCase;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepository;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import com.disney.wdpro.recommender.services.model.GuestIdentifier;
import com.disney.wdpro.recommender.services.model.MultiPassHomeBannerProductV3;
import com.disney.wdpro.recommender.services.model.PremierPassHomeBannerProduct;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001IBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010!\u001a\u0004\u0018\u00010 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0082@¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u0004\u0018\u00010$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0082@¢\u0006\u0004\b%\u0010\"J\u001d\u0010'\u001a\u00020&2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b+\u0010,J,\u0010/\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010 2\b\u0010.\u001a\u0004\u0018\u00010$H\u0082@¢\u0006\u0004\b/\u00100J0\u00106\u001a\u00020\u001a2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u0010\u0019\u001a\u00020\u00182\b\u00105\u001a\u0004\u0018\u000104H\u0082@¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b8\u0010\u001cJ#\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b:\u0010;J#\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010GR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010H¨\u0006J"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProviderImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentRepository;", "postPurchaseMultiPassBannerContentRepository", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;", "postPurchasePremierBannerContentRepository", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "multiPassHomeBannerRepository", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "premierPassHomeBannerRepository", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "recommenderPlanDataRepository", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase;", "recommenderGetPostPurchaseMultiPassDocIDUseCase", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchasePremierPassDocIDUseCase;", "recommenderGetPostPurchasePremierPassDocIDUseCase", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;", "recommenderPremierCommonContentRepository", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/factory/RecommenderPostPurchaseCardsFactory;", "recommenderPostPurchaseCardsFactory", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;", "passesFilterProductsByDateUseCase", "<init>", "(Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentRepository;Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchasePremierPassDocIDUseCase;Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/factory/RecommenderPostPurchaseCardsFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;)V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;", "callback", "", "provideCallbackToParkApps", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataProduct;", "multiPassProducts", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "callMultiPassHomeBannerService", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "premierProducts", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "callPremierPassHomeBannerService", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "createMultiPassHomeBannerRequestV3", "(Ljava/util/List;)Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "premierPassProducts", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "createPremierPassHomeBannerRequest", "(Ljava/util/List;)Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "buildModule", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleResult;", "response", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "postPurchaseMultiPassBanner", "notifySuccess", "(Lcom/disney/wdpro/commons/t;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyFailure", "products", "getPremierProducts", "(Ljava/util/List;)Ljava/util/List;", "getMultiPassProducts", "getPostPurchaseCardsModuleDataModel", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;)V", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentRepository;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchasePremierPassDocIDUseCase;", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/factory/RecommenderPostPurchaseCardsFactory;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPostPurchaseCardsModuleProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPostPurchaseCardsModuleProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1563#2:208\n1634#2,2:209\n1563#2:211\n1634#2,3:212\n1636#2:215\n1563#2:216\n1634#2,2:217\n1563#2:219\n1634#2,3:220\n1636#2:223\n774#2:224\n865#2,2:225\n774#2:227\n865#2,2:228\n*S KotlinDebug\n*F\n+ 1 RecommenderPostPurchaseCardsModuleProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProviderImpl\n*L\n95#1:208\n95#1:209,2\n96#1:211\n96#1:212,3\n95#1:215\n114#1:216\n114#1:217,2\n115#1:219\n115#1:220,3\n114#1:223\n194#1:224\n194#1:225,2\n198#1:227\n198#1:228,2\n*E\n"})
public final class RecommenderPostPurchaseCardsModuleProviderImpl implements RecommenderPostPurchaseCardsModuleProvider {

    @NotNull
    private static final String MULTI_PASS_DLR_SUBTYPE = "EXABDL";

    @NotNull
    private static final String MULTI_PASS_WDW_SUBTYPE = "EXAMP";

    @NotNull
    private static final String PREMIER_PASS_SUBTYPE = "EXAPP";

    @NotNull
    private final RecommenderMultiPassHomeBannerRepository multiPassHomeBannerRepository;

    @NotNull
    private final RecommenderPassesFilterProductsByDateUseCase passesFilterProductsByDateUseCase;

    @NotNull
    private final RecommenderPostPurchaseMultiPassBannerContentRepository postPurchaseMultiPassBannerContentRepository;

    @NotNull
    private final RecommenderPostPurchasePremierBannerContentRepository postPurchasePremierBannerContentRepository;

    @NotNull
    private final RecommenderHomePremierBannerRepository premierPassHomeBannerRepository;

    @NotNull
    private final RecommenderGetPostPurchaseMultiPassDocIDUseCase recommenderGetPostPurchaseMultiPassDocIDUseCase;

    @NotNull
    private final RecommenderGetPostPurchasePremierPassDocIDUseCase recommenderGetPostPurchasePremierPassDocIDUseCase;

    @NotNull
    private final RecommenderPlanDataRepository recommenderPlanDataRepository;

    @NotNull
    private final RecommenderPostPurchaseCardsFactory recommenderPostPurchaseCardsFactory;

    @NotNull
    private final RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {147, 153, 158, 169}, m = "buildModule", n = {"callback", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "response", "multiPassDocID", "premierPassDocID", "docID", "$i$a$-let-RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$multiPassContent$1", "callback", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "response", "multiPassDocID", "premierPassDocID", "multiPassContent", "docID", "$i$a$-let-RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$premierPassContent$1", "callback", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "response", "multiPassDocID", "premierPassDocID", "multiPassContent", "premierPassContent", "callback", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "response", "multiPassDocID", "premierPassDocID", "multiPassContent", "premierPassContent", "premierCommonContent", "homeScreenTitleContent", "postPurchaseMultiPassBanner"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPostPurchaseCardsModuleProviderImpl.this.buildModule(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$callMultiPassHomeBannerService$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {0, 0}, l = {86}, m = "callMultiPassHomeBannerService", n = {"multiPassProducts", "homeBannerRequest"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00121(Continuation<? super C00121> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPostPurchaseCardsModuleProviderImpl.this.callMultiPassHomeBannerService(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$callPremierPassHomeBannerService$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {0, 0}, l = {91}, m = "callPremierPassHomeBannerService", n = {"premierProducts", "homeBannerRequest"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00131(Continuation<? super C00131> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPostPurchaseCardsModuleProviderImpl.this.callPremierPassHomeBannerService(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$getPostPurchaseCardsModuleDataModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$getPostPurchaseCardsModuleDataModel$1", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00141 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPostPurchaseCardsModuleListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00141(RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, Continuation<? super C00141> continuation) {
            super(2, continuation);
            this.$callback = recommenderPostPurchaseCardsModuleListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommenderPostPurchaseCardsModuleProviderImpl.this.new C00141(this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderPostPurchaseCardsModuleProviderImpl recommenderPostPurchaseCardsModuleProviderImpl = RecommenderPostPurchaseCardsModuleProviderImpl.this;
                RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener = this.$callback;
                this.label = 1;
                if (recommenderPostPurchaseCardsModuleProviderImpl.provideCallbackToParkApps(recommenderPostPurchaseCardsModuleListener, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$notifyFailure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$notifyFailure$2", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPostPurchaseCardsModuleListener $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = recommenderPostPurchaseCardsModuleListener;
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
            t<RecommenderPostPurchaseCardsModuleResult> tVar = new t<RecommenderPostPurchaseCardsModuleResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$notifyFailure$2$response$1
            };
            tVar.setResult(false);
            this.$callback.onChange(tVar);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$notifySuccess$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$notifySuccess$2", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00152 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RecommenderPostPurchaseCardsModuleListener $callback;
        final /* synthetic */ t<RecommenderPostPurchaseCardsModuleResult> $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00152(t<RecommenderPostPurchaseCardsModuleResult> tVar, RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, Continuation<? super C00152> continuation) {
            super(2, continuation);
            this.$response = tVar;
            this.$callback = recommenderPostPurchaseCardsModuleListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00152(this.$response, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$response.setResult(true);
            this.$callback.onChange(this.$response);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$provideCallbackToParkApps$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl", f = "RecommenderPostPurchaseCardsModuleProviderImpl.kt", i = {0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {49, 52, 67, 71, RecommenderVirtualQueueDashboardProviderImpl.PROGRESS_75, 77}, m = "provideCallbackToParkApps", n = {"callback", "callback", "planData", "callback", "planData", "products", "multiPassProducts", "premierProducts", "callback", "planData", "products", "multiPassProducts", "premierProducts", "callback", "planData", "products", "multiPassProducts", "premierProducts", "multiPassHomeBannerResponse", "callback", "planData", "products", "multiPassProducts", "premierProducts", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
    static final class C00161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00161(Continuation<? super C00161> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPostPurchaseCardsModuleProviderImpl.this.provideCallbackToParkApps(null, this);
        }
    }

    @Inject
    public RecommenderPostPurchaseCardsModuleProviderImpl(@NotNull RecommenderPostPurchaseMultiPassBannerContentRepository recommenderPostPurchaseMultiPassBannerContentRepository, @NotNull RecommenderPostPurchasePremierBannerContentRepository recommenderPostPurchasePremierBannerContentRepository, @NotNull RecommenderMultiPassHomeBannerRepository recommenderMultiPassHomeBannerRepository, @NotNull RecommenderHomePremierBannerRepository recommenderHomePremierBannerRepository, @NotNull RecommenderPlanDataRepository recommenderPlanDataRepository, @NotNull RecommenderGetPostPurchaseMultiPassDocIDUseCase recommenderGetPostPurchaseMultiPassDocIDUseCase, @NotNull RecommenderGetPostPurchasePremierPassDocIDUseCase recommenderGetPostPurchasePremierPassDocIDUseCase, @NotNull RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository, @NotNull RecommenderPostPurchaseCardsFactory recommenderPostPurchaseCardsFactory, @NotNull RecommenderPassesFilterProductsByDateUseCase recommenderPassesFilterProductsByDateUseCase) {
        Intrinsics.checkNotNullParameter(recommenderPostPurchaseMultiPassBannerContentRepository, "postPurchaseMultiPassBannerContentRepository");
        Intrinsics.checkNotNullParameter(recommenderPostPurchasePremierBannerContentRepository, "postPurchasePremierBannerContentRepository");
        Intrinsics.checkNotNullParameter(recommenderMultiPassHomeBannerRepository, "multiPassHomeBannerRepository");
        Intrinsics.checkNotNullParameter(recommenderHomePremierBannerRepository, "premierPassHomeBannerRepository");
        Intrinsics.checkNotNullParameter(recommenderPlanDataRepository, "recommenderPlanDataRepository");
        Intrinsics.checkNotNullParameter(recommenderGetPostPurchaseMultiPassDocIDUseCase, "recommenderGetPostPurchaseMultiPassDocIDUseCase");
        Intrinsics.checkNotNullParameter(recommenderGetPostPurchasePremierPassDocIDUseCase, "recommenderGetPostPurchasePremierPassDocIDUseCase");
        Intrinsics.checkNotNullParameter(recommenderPremierCommonContentRepository, "recommenderPremierCommonContentRepository");
        Intrinsics.checkNotNullParameter(recommenderPostPurchaseCardsFactory, "recommenderPostPurchaseCardsFactory");
        Intrinsics.checkNotNullParameter(recommenderPassesFilterProductsByDateUseCase, "passesFilterProductsByDateUseCase");
        this.postPurchaseMultiPassBannerContentRepository = recommenderPostPurchaseMultiPassBannerContentRepository;
        this.postPurchasePremierBannerContentRepository = recommenderPostPurchasePremierBannerContentRepository;
        this.multiPassHomeBannerRepository = recommenderMultiPassHomeBannerRepository;
        this.premierPassHomeBannerRepository = recommenderHomePremierBannerRepository;
        this.recommenderPlanDataRepository = recommenderPlanDataRepository;
        this.recommenderGetPostPurchaseMultiPassDocIDUseCase = recommenderGetPostPurchaseMultiPassDocIDUseCase;
        this.recommenderGetPostPurchasePremierPassDocIDUseCase = recommenderGetPostPurchasePremierPassDocIDUseCase;
        this.recommenderPremierCommonContentRepository = recommenderPremierCommonContentRepository;
        this.recommenderPostPurchaseCardsFactory = recommenderPostPurchaseCardsFactory;
        this.passesFilterProductsByDateUseCase = recommenderPassesFilterProductsByDateUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0155  */
    /* JADX WARN: Code duplicated, block: B:36:0x017f  */
    /* JADX WARN: Code duplicated, block: B:39:0x018b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0197  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0228, code lost:
    
        if (notifySuccess(r9, r13, r1, r4) == r5) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildModule(RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData, RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        t<RecommenderPostPurchaseCardsModuleResult> tVar;
        String str;
        t<RecommenderPostPurchaseCardsModuleResult> tVar2;
        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData2;
        String str2;
        RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener2;
        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData2;
        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent;
        String str3;
        String str4;
        Object obj;
        String str5;
        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData3;
        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData3;
        RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener3;
        String str6;
        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent2;
        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent3;
        Object objMo25getContentgIAlus;
        t<RecommenderPostPurchaseCardsModuleResult> tVar3;
        Object obj2;
        Object objMo11getPremierCommonContentIoAF18A;
        t<RecommenderPostPurchaseCardsModuleResult> tVar4;
        Object obj3;
        PremierCommonData premierCommonData;
        PremierCommonData.HomeScreenTitle homeScreenTitle;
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
        Object obj4 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str3 = (String) anonymousClass1.L$5;
                str4 = (String) anonymousClass1.L$4;
                tVar = (RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$response$1) anonymousClass1.L$3;
                recommenderPremierPassHomeBannerDisplayData2 = (RecommenderPremierPassHomeBannerDisplayData) anonymousClass1.L$2;
                recommenderMultiPassHomeBannerDisplayData2 = (RecommenderMultiPassHomeBannerDisplayData) anonymousClass1.L$1;
                recommenderPostPurchaseCardsModuleListener2 = (RecommenderPostPurchaseCardsModuleListener) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj4);
                obj = ((Result) obj4).unbox-impl();
            } else {
                if (i2 == 2) {
                    recommenderPostPurchaseBannerContent = (RecommenderPostPurchaseBannerContent) anonymousClass1.L$6;
                    str2 = (String) anonymousClass1.L$5;
                    str = (String) anonymousClass1.L$4;
                    tVar3 = (RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$response$1) anonymousClass1.L$3;
                    recommenderPremierPassHomeBannerDisplayData3 = (RecommenderPremierPassHomeBannerDisplayData) anonymousClass1.L$2;
                    recommenderMultiPassHomeBannerDisplayData3 = (RecommenderMultiPassHomeBannerDisplayData) anonymousClass1.L$1;
                    recommenderPostPurchaseCardsModuleListener3 = (RecommenderPostPurchaseCardsModuleListener) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    obj2 = ((Result) obj4).unbox-impl();
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str7 = str2;
                    recommenderPostPurchaseBannerContent2 = recommenderPostPurchaseBannerContent;
                    recommenderPostPurchaseBannerContent3 = (RecommenderPostPurchaseBannerContent) obj2;
                    tVar2 = tVar3;
                    str5 = str;
                    str6 = str7;
                    RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository = this.recommenderPremierCommonContentRepository;
                    anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener3;
                    anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData3;
                    anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData3;
                    anonymousClass1.L$3 = tVar2;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$6 = recommenderPostPurchaseBannerContent2;
                    anonymousClass1.L$7 = recommenderPostPurchaseBannerContent3;
                    anonymousClass1.label = 3;
                    objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository.mo11getPremierCommonContentIoAF18A(anonymousClass1);
                    if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                        tVar4 = tVar2;
                        obj3 = objMo11getPremierCommonContentIoAF18A;
                        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent4 = recommenderPostPurchaseBannerContent3;
                        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent5 = recommenderPostPurchaseBannerContent2;
                        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData4 = recommenderPremierPassHomeBannerDisplayData3;
                        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData4 = recommenderMultiPassHomeBannerDisplayData3;
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        premierCommonData = (PremierCommonData) obj3;
                        if (premierCommonData != null) {
                            homeScreenTitle = premierCommonData.getHomeScreenTitle();
                        } else {
                            homeScreenTitle = null;
                        }
                        RecommenderPostPurchasePassesContainerModule postPurchaseContainer = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent5, recommenderPostPurchaseBannerContent4, recommenderMultiPassHomeBannerDisplayData4, recommenderPremierPassHomeBannerDisplayData4);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData4);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData4);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent5);
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent4);
                        anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                        anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                        anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer);
                        anonymousClass1.label = 4;
                    }
                    return coroutine_suspended;
                }
                if (i2 == 3) {
                    recommenderPostPurchaseBannerContent3 = (RecommenderPostPurchaseBannerContent) anonymousClass1.L$7;
                    recommenderPostPurchaseBannerContent2 = (RecommenderPostPurchaseBannerContent) anonymousClass1.L$6;
                    str6 = (String) anonymousClass1.L$5;
                    str5 = (String) anonymousClass1.L$4;
                    tVar4 = (RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$response$1) anonymousClass1.L$3;
                    recommenderPremierPassHomeBannerDisplayData3 = (RecommenderPremierPassHomeBannerDisplayData) anonymousClass1.L$2;
                    recommenderMultiPassHomeBannerDisplayData3 = (RecommenderMultiPassHomeBannerDisplayData) anonymousClass1.L$1;
                    recommenderPostPurchaseCardsModuleListener3 = (RecommenderPostPurchaseCardsModuleListener) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    obj3 = ((Result) obj4).unbox-impl();
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent6 = recommenderPostPurchaseBannerContent3;
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent7 = recommenderPostPurchaseBannerContent2;
                    RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData5 = recommenderPremierPassHomeBannerDisplayData3;
                    RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData5 = recommenderMultiPassHomeBannerDisplayData3;
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    premierCommonData = (PremierCommonData) obj3;
                    if (premierCommonData != null) {
                        homeScreenTitle = premierCommonData.getHomeScreenTitle();
                    } else {
                        homeScreenTitle = null;
                    }
                    RecommenderPostPurchasePassesContainerModule postPurchaseContainer2 = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent7, recommenderPostPurchaseBannerContent6, recommenderMultiPassHomeBannerDisplayData5, recommenderPremierPassHomeBannerDisplayData5);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData5);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData5);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent7);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent6);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer2);
                    anonymousClass1.label = 4;
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj4);
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj4);
        tVar = new t<RecommenderPostPurchaseCardsModuleResult>() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl$buildModule$response$1
        };
        String strInvoke = this.recommenderGetPostPurchaseMultiPassDocIDUseCase.invoke(recommenderMultiPassHomeBannerDisplayData);
        String strInvoke2 = this.recommenderGetPostPurchasePremierPassDocIDUseCase.invoke(recommenderPremierPassHomeBannerDisplayData);
        if (strInvoke != null) {
            RecommenderPostPurchaseMultiPassBannerContentRepository recommenderPostPurchaseMultiPassBannerContentRepository = this.postPurchaseMultiPassBannerContentRepository;
            anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener;
            anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData;
            anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData;
            anonymousClass1.L$3 = tVar;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(strInvoke);
            anonymousClass1.L$5 = strInvoke2;
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(strInvoke);
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            Object objMo22getContentgIAlus = recommenderPostPurchaseMultiPassBannerContentRepository.mo22getContentgIAlus(strInvoke, anonymousClass1);
            if (objMo22getContentgIAlus != coroutine_suspended) {
                recommenderMultiPassHomeBannerDisplayData2 = recommenderMultiPassHomeBannerDisplayData;
                str3 = strInvoke2;
                recommenderPremierPassHomeBannerDisplayData2 = recommenderPremierPassHomeBannerDisplayData;
                str4 = strInvoke;
                obj = objMo22getContentgIAlus;
                recommenderPostPurchaseCardsModuleListener2 = recommenderPostPurchaseCardsModuleListener;
            }
        } else {
            str = strInvoke;
            tVar2 = tVar;
            recommenderPremierPassHomeBannerDisplayData2 = recommenderPremierPassHomeBannerDisplayData;
            str2 = strInvoke2;
            recommenderPostPurchaseCardsModuleListener2 = recommenderPostPurchaseCardsModuleListener;
            recommenderMultiPassHomeBannerDisplayData2 = recommenderMultiPassHomeBannerDisplayData;
            recommenderPostPurchaseBannerContent = null;
            if (str2 != null) {
                RecommenderPostPurchasePremierBannerContentRepository recommenderPostPurchasePremierBannerContentRepository = this.postPurchasePremierBannerContentRepository;
                anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener2;
                anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData2;
                anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData2;
                anonymousClass1.L$3 = tVar2;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$6 = recommenderPostPurchaseBannerContent;
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 2;
                objMo25getContentgIAlus = recommenderPostPurchasePremierBannerContentRepository.mo25getContentgIAlus(str2, anonymousClass1);
                if (objMo25getContentgIAlus != coroutine_suspended) {
                    tVar3 = tVar2;
                    obj2 = objMo25getContentgIAlus;
                    recommenderPremierPassHomeBannerDisplayData3 = recommenderPremierPassHomeBannerDisplayData2;
                    recommenderMultiPassHomeBannerDisplayData3 = recommenderMultiPassHomeBannerDisplayData2;
                    recommenderPostPurchaseCardsModuleListener3 = recommenderPostPurchaseCardsModuleListener2;
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str8 = str2;
                    recommenderPostPurchaseBannerContent2 = recommenderPostPurchaseBannerContent;
                    recommenderPostPurchaseBannerContent3 = (RecommenderPostPurchaseBannerContent) obj2;
                    tVar2 = tVar3;
                    str5 = str;
                    str6 = str8;
                    RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository2 = this.recommenderPremierCommonContentRepository;
                    anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener3;
                    anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData3;
                    anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData3;
                    anonymousClass1.L$3 = tVar2;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$6 = recommenderPostPurchaseBannerContent2;
                    anonymousClass1.L$7 = recommenderPostPurchaseBannerContent3;
                    anonymousClass1.label = 3;
                    objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository2.mo11getPremierCommonContentIoAF18A(anonymousClass1);
                    if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                        tVar4 = tVar2;
                        obj3 = objMo11getPremierCommonContentIoAF18A;
                        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent8 = recommenderPostPurchaseBannerContent3;
                        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent9 = recommenderPostPurchaseBannerContent2;
                        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData6 = recommenderPremierPassHomeBannerDisplayData3;
                        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData6 = recommenderMultiPassHomeBannerDisplayData3;
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        premierCommonData = (PremierCommonData) obj3;
                        if (premierCommonData != null) {
                            homeScreenTitle = premierCommonData.getHomeScreenTitle();
                        } else {
                            homeScreenTitle = null;
                        }
                        RecommenderPostPurchasePassesContainerModule postPurchaseContainer3 = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent9, recommenderPostPurchaseBannerContent8, recommenderMultiPassHomeBannerDisplayData6, recommenderPremierPassHomeBannerDisplayData6);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData6);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData6);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent9);
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent8);
                        anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                        anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                        anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer3);
                        anonymousClass1.label = 4;
                    }
                }
            } else {
                str5 = str;
                recommenderPremierPassHomeBannerDisplayData3 = recommenderPremierPassHomeBannerDisplayData2;
                recommenderMultiPassHomeBannerDisplayData3 = recommenderMultiPassHomeBannerDisplayData2;
                recommenderPostPurchaseCardsModuleListener3 = recommenderPostPurchaseCardsModuleListener2;
                str6 = str2;
                recommenderPostPurchaseBannerContent2 = recommenderPostPurchaseBannerContent;
                recommenderPostPurchaseBannerContent3 = null;
                RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository3 = this.recommenderPremierCommonContentRepository;
                anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener3;
                anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData3;
                anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData3;
                anonymousClass1.L$3 = tVar2;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                anonymousClass1.L$6 = recommenderPostPurchaseBannerContent2;
                anonymousClass1.L$7 = recommenderPostPurchaseBannerContent3;
                anonymousClass1.label = 3;
                objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository3.mo11getPremierCommonContentIoAF18A(anonymousClass1);
                if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                    tVar4 = tVar2;
                    obj3 = objMo11getPremierCommonContentIoAF18A;
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent10 = recommenderPostPurchaseBannerContent3;
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent11 = recommenderPostPurchaseBannerContent2;
                    RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData7 = recommenderPremierPassHomeBannerDisplayData3;
                    RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData7 = recommenderMultiPassHomeBannerDisplayData3;
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    premierCommonData = (PremierCommonData) obj3;
                    if (premierCommonData != null) {
                        homeScreenTitle = premierCommonData.getHomeScreenTitle();
                    } else {
                        homeScreenTitle = null;
                    }
                    RecommenderPostPurchasePassesContainerModule postPurchaseContainer4 = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent11, recommenderPostPurchaseBannerContent10, recommenderMultiPassHomeBannerDisplayData7, recommenderPremierPassHomeBannerDisplayData7);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData7);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData7);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent11);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent10);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer4);
                    anonymousClass1.label = 4;
                }
            }
        }
        return coroutine_suspended;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str9 = str4;
        str2 = str3;
        recommenderPostPurchaseBannerContent = (RecommenderPostPurchaseBannerContent) obj;
        tVar2 = tVar;
        str = str9;
        if (str2 != null) {
            RecommenderPostPurchasePremierBannerContentRepository recommenderPostPurchasePremierBannerContentRepository2 = this.postPurchasePremierBannerContentRepository;
            anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener2;
            anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData2;
            anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData2;
            anonymousClass1.L$3 = tVar2;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$6 = recommenderPostPurchaseBannerContent;
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 2;
            objMo25getContentgIAlus = recommenderPostPurchasePremierBannerContentRepository2.mo25getContentgIAlus(str2, anonymousClass1);
            if (objMo25getContentgIAlus != coroutine_suspended) {
                tVar3 = tVar2;
                obj2 = objMo25getContentgIAlus;
                recommenderPremierPassHomeBannerDisplayData3 = recommenderPremierPassHomeBannerDisplayData2;
                recommenderMultiPassHomeBannerDisplayData3 = recommenderMultiPassHomeBannerDisplayData2;
                recommenderPostPurchaseCardsModuleListener3 = recommenderPostPurchaseCardsModuleListener2;
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                String str10 = str2;
                recommenderPostPurchaseBannerContent2 = recommenderPostPurchaseBannerContent;
                recommenderPostPurchaseBannerContent3 = (RecommenderPostPurchaseBannerContent) obj2;
                tVar2 = tVar3;
                str5 = str;
                str6 = str10;
                RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository4 = this.recommenderPremierCommonContentRepository;
                anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener3;
                anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData3;
                anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData3;
                anonymousClass1.L$3 = tVar2;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                anonymousClass1.L$6 = recommenderPostPurchaseBannerContent2;
                anonymousClass1.L$7 = recommenderPostPurchaseBannerContent3;
                anonymousClass1.label = 3;
                objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository4.mo11getPremierCommonContentIoAF18A(anonymousClass1);
                if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                    tVar4 = tVar2;
                    obj3 = objMo11getPremierCommonContentIoAF18A;
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent12 = recommenderPostPurchaseBannerContent3;
                    RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent13 = recommenderPostPurchaseBannerContent2;
                    RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData8 = recommenderPremierPassHomeBannerDisplayData3;
                    RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData8 = recommenderMultiPassHomeBannerDisplayData3;
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    premierCommonData = (PremierCommonData) obj3;
                    if (premierCommonData != null) {
                        homeScreenTitle = premierCommonData.getHomeScreenTitle();
                    } else {
                        homeScreenTitle = null;
                    }
                    RecommenderPostPurchasePassesContainerModule postPurchaseContainer5 = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent13, recommenderPostPurchaseBannerContent12, recommenderMultiPassHomeBannerDisplayData8, recommenderPremierPassHomeBannerDisplayData8);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData8);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData8);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent13);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent12);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer5);
                    anonymousClass1.label = 4;
                }
            }
        } else {
            str5 = str;
            recommenderPremierPassHomeBannerDisplayData3 = recommenderPremierPassHomeBannerDisplayData2;
            recommenderMultiPassHomeBannerDisplayData3 = recommenderMultiPassHomeBannerDisplayData2;
            recommenderPostPurchaseCardsModuleListener3 = recommenderPostPurchaseCardsModuleListener2;
            str6 = str2;
            recommenderPostPurchaseBannerContent2 = recommenderPostPurchaseBannerContent;
            recommenderPostPurchaseBannerContent3 = null;
            RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository5 = this.recommenderPremierCommonContentRepository;
            anonymousClass1.L$0 = recommenderPostPurchaseCardsModuleListener3;
            anonymousClass1.L$1 = recommenderMultiPassHomeBannerDisplayData3;
            anonymousClass1.L$2 = recommenderPremierPassHomeBannerDisplayData3;
            anonymousClass1.L$3 = tVar2;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
            anonymousClass1.L$6 = recommenderPostPurchaseBannerContent2;
            anonymousClass1.L$7 = recommenderPostPurchaseBannerContent3;
            anonymousClass1.label = 3;
            objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository5.mo11getPremierCommonContentIoAF18A(anonymousClass1);
            if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                tVar4 = tVar2;
                obj3 = objMo11getPremierCommonContentIoAF18A;
                RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent14 = recommenderPostPurchaseBannerContent3;
                RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent15 = recommenderPostPurchaseBannerContent2;
                RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData9 = recommenderPremierPassHomeBannerDisplayData3;
                RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData9 = recommenderMultiPassHomeBannerDisplayData3;
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                premierCommonData = (PremierCommonData) obj3;
                if (premierCommonData != null) {
                    homeScreenTitle = premierCommonData.getHomeScreenTitle();
                } else {
                    homeScreenTitle = null;
                }
                RecommenderPostPurchasePassesContainerModule postPurchaseContainer6 = this.recommenderPostPurchaseCardsFactory.getPostPurchaseContainer(homeScreenTitle, recommenderPostPurchaseBannerContent15, recommenderPostPurchaseBannerContent14, recommenderMultiPassHomeBannerDisplayData9, recommenderPremierPassHomeBannerDisplayData9);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener3);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData9);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData9);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(tVar4);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent15);
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseBannerContent14);
                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(premierCommonData);
                anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(homeScreenTitle);
                anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(postPurchaseContainer6);
                anonymousClass1.label = 4;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object callMultiPassHomeBannerService(List<RecommenderPlanDataContent.PlanDataProduct> list, Continuation<? super RecommenderMultiPassHomeBannerDisplayData> continuation) {
        C00121 c00121;
        if (continuation instanceof C00121) {
            c00121 = (C00121) continuation;
            int i = c00121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00121.label = i - Integer.MIN_VALUE;
            } else {
                c00121 = new C00121(continuation);
            }
        } else {
            c00121 = new C00121(continuation);
        }
        Object multiPassHomeBanner = c00121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(multiPassHomeBanner);
            GetMultiPassHomeBannerRequestV3 getMultiPassHomeBannerRequestV3CreateMultiPassHomeBannerRequestV3 = createMultiPassHomeBannerRequestV3(list);
            RecommenderMultiPassHomeBannerRepository recommenderMultiPassHomeBannerRepository = this.multiPassHomeBannerRepository;
            c00121.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c00121.L$1 = SpillingKt.nullOutSpilledVariable(getMultiPassHomeBannerRequestV3CreateMultiPassHomeBannerRequestV3);
            c00121.label = 1;
            multiPassHomeBanner = recommenderMultiPassHomeBannerRepository.getMultiPassHomeBanner(getMultiPassHomeBannerRequestV3CreateMultiPassHomeBannerRequestV3, c00121);
            if (multiPassHomeBanner == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(multiPassHomeBanner);
        }
        return com.disney.wdpro.ma.support.core.result.ResultKt.getData((com.disney.wdpro.ma.support.core.result.Result) multiPassHomeBanner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object callPremierPassHomeBannerService(List<RecommenderPlanDataContent.PlanDataProduct> list, Continuation<? super RecommenderPremierPassHomeBannerDisplayData> continuation) {
        C00131 c00131;
        if (continuation instanceof C00131) {
            c00131 = (C00131) continuation;
            int i = c00131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00131.label = i - Integer.MIN_VALUE;
            } else {
                c00131 = new C00131(continuation);
            }
        } else {
            c00131 = new C00131(continuation);
        }
        Object premierPassHomeBanner = c00131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(premierPassHomeBanner);
            GetPremierPassHomeBannerRequest getPremierPassHomeBannerRequestCreatePremierPassHomeBannerRequest = createPremierPassHomeBannerRequest(list);
            RecommenderHomePremierBannerRepository recommenderHomePremierBannerRepository = this.premierPassHomeBannerRepository;
            c00131.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c00131.L$1 = SpillingKt.nullOutSpilledVariable(getPremierPassHomeBannerRequestCreatePremierPassHomeBannerRequest);
            c00131.label = 1;
            premierPassHomeBanner = recommenderHomePremierBannerRepository.getPremierPassHomeBanner(getPremierPassHomeBannerRequestCreatePremierPassHomeBannerRequest, c00131);
            if (premierPassHomeBanner == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(premierPassHomeBanner);
        }
        return com.disney.wdpro.ma.support.core.result.ResultKt.getData((com.disney.wdpro.ma.support.core.result.Result) premierPassHomeBanner);
    }

    private final GetMultiPassHomeBannerRequestV3 createMultiPassHomeBannerRequestV3(List<RecommenderPlanDataContent.PlanDataProduct> multiPassProducts) {
        List<RecommenderPlanDataContent.PlanDataProduct> list = multiPassProducts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommenderPlanDataContent.PlanDataProduct planDataProduct : list) {
            List<RecommenderPlanDataContent.PlanDataGuestIdentifier> guestIdentifiers = planDataProduct.getGuestIdentifiers();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestIdentifiers, 10));
            for (RecommenderPlanDataContent.PlanDataGuestIdentifier planDataGuestIdentifier : guestIdentifiers) {
                arrayList2.add(new GuestIdentifier(planDataGuestIdentifier.getId(), planDataGuestIdentifier.getType()));
            }
            arrayList.add(new MultiPassHomeBannerProductV3(planDataProduct.getStartDate(), planDataProduct.getEndDate(), arrayList2));
        }
        return new GetMultiPassHomeBannerRequestV3(arrayList);
    }

    private final GetPremierPassHomeBannerRequest createPremierPassHomeBannerRequest(List<RecommenderPlanDataContent.PlanDataProduct> premierPassProducts) {
        List<RecommenderPlanDataContent.PlanDataProduct> list = premierPassProducts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommenderPlanDataContent.PlanDataProduct planDataProduct : list) {
            List<RecommenderPlanDataContent.PlanDataGuestIdentifier> guestIdentifiers = planDataProduct.getGuestIdentifiers();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestIdentifiers, 10));
            for (RecommenderPlanDataContent.PlanDataGuestIdentifier planDataGuestIdentifier : guestIdentifiers) {
                arrayList2.add(new GuestIdentifier(planDataGuestIdentifier.getId(), planDataGuestIdentifier.getType()));
            }
            arrayList.add(new PremierPassHomeBannerProduct(planDataProduct.getId(), planDataProduct.getType(), planDataProduct.getSubtype(), planDataProduct.getStartDate(), arrayList2));
        }
        return new GetPremierPassHomeBannerRequest(arrayList);
    }

    private final List<RecommenderPlanDataContent.PlanDataProduct> getMultiPassProducts(List<RecommenderPlanDataContent.PlanDataProduct> products) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : products) {
            RecommenderPlanDataContent.PlanDataProduct planDataProduct = (RecommenderPlanDataContent.PlanDataProduct) obj;
            if (Intrinsics.areEqual(planDataProduct.getSubtype(), MULTI_PASS_WDW_SUBTYPE) || Intrinsics.areEqual(planDataProduct.getSubtype(), MULTI_PASS_DLR_SUBTYPE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<RecommenderPlanDataContent.PlanDataProduct> getPremierProducts(List<RecommenderPlanDataContent.PlanDataProduct> products) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : products) {
            if (Intrinsics.areEqual(((RecommenderPlanDataContent.PlanDataProduct) obj).getSubtype(), PREMIER_PASS_SUBTYPE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notifyFailure(RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new AnonymousClass2(recommenderPostPurchaseCardsModuleListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object notifySuccess(t<RecommenderPostPurchaseCardsModuleResult> tVar, RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, RecommenderPostPurchasePassesContainerModule recommenderPostPurchasePassesContainerModule, Continuation<? super Unit> continuation) {
        tVar.setResult(new RecommenderPostPurchaseCardsModuleResult(true, recommenderPostPurchasePassesContainerModule));
        Object objG = i.g(g1.c(), new C00152(tVar, recommenderPostPurchaseCardsModuleListener, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:41:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x015c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0168  */
    /* JADX WARN: Code duplicated, block: B:51:0x018e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0196 A[PHI: r2 r3 r4 r5 r6 r10 r11
  0x0196: PHI (r2v14 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>) = 
  (r2v9 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
  (r2v15 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r3v8 com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData) = 
  (r3v0 com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData)
  (r3v10 com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r4v8 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>) = 
  (r4v4 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
  (r4v10 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r5v9 com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent) = 
  (r5v5 com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent)
  (r5v11 com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r6v14 com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleListener) = 
  (r6v10 com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleListener)
  (r6v15 com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleListener)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r10v14 com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData) = 
  (r10v9 com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData)
  (r10v15 com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r11v28 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>) = 
  (r11v23 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
  (r11v36 java.util.List<com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent$PlanDataProduct>)
 binds: [B:47:0x0166, B:52:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e7, code lost:
    
        if (notifyFailure(r10, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0125, code lost:
    
        if (notifyFailure(r10, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0151, code lost:
    
        if (r11 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c7, code lost:
    
        if (buildModule(r6, r10, r3, r0) == r1) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object provideCallbackToParkApps(RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener, Continuation<? super Unit> continuation) {
        C00161 c00161;
        Object objMo20getPlanDataIoAF18A;
        RecommenderPlanDataContent recommenderPlanDataContent;
        List<RecommenderPlanDataContent.PlanDataProduct> listInvoke;
        List<RecommenderPlanDataContent.PlanDataProduct> multiPassProducts;
        List<RecommenderPlanDataContent.PlanDataProduct> premierProducts;
        RecommenderPostPurchaseCardsModuleListener recommenderPostPurchaseCardsModuleListener2;
        List<RecommenderPlanDataContent.PlanDataProduct> list;
        List<RecommenderPlanDataContent.PlanDataProduct> list2;
        List<RecommenderPlanDataContent.PlanDataProduct> list3;
        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData;
        Object objCallPremierPassHomeBannerService;
        List<RecommenderPlanDataContent.PlanDataProduct> list4;
        if (continuation instanceof C00161) {
            c00161 = (C00161) continuation;
            int i = c00161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00161.label = i - Integer.MIN_VALUE;
            } else {
                c00161 = new C00161(continuation);
            }
        } else {
            c00161 = new C00161(continuation);
        }
        Object objCallMultiPassHomeBannerService = c00161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        RecommenderPremierPassHomeBannerDisplayData recommenderPremierPassHomeBannerDisplayData = null;
        switch (c00161.label) {
            case 0:
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                RecommenderPlanDataRepository recommenderPlanDataRepository = this.recommenderPlanDataRepository;
                c00161.L$0 = recommenderPostPurchaseCardsModuleListener;
                c00161.label = 1;
                objMo20getPlanDataIoAF18A = recommenderPlanDataRepository.mo20getPlanDataIoAF18A(c00161);
                if (objMo20getPlanDataIoAF18A != coroutine_suspended) {
                    if (Result.isFailure-impl(objMo20getPlanDataIoAF18A)) {
                        objMo20getPlanDataIoAF18A = null;
                    }
                    recommenderPlanDataContent = (RecommenderPlanDataContent) objMo20getPlanDataIoAF18A;
                    if (recommenderPlanDataContent != null) {
                        listInvoke = this.passesFilterProductsByDateUseCase.invoke(recommenderPlanDataContent.getProducts());
                        multiPassProducts = getMultiPassProducts(listInvoke);
                        premierProducts = getPremierProducts(listInvoke);
                        if (multiPassProducts.isEmpty() && premierProducts.isEmpty()) {
                            c00161.L$0 = recommenderPostPurchaseCardsModuleListener;
                            c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                            c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                            c00161.L$3 = multiPassProducts;
                            c00161.L$4 = premierProducts;
                            c00161.label = 3;
                        }
                        recommenderPostPurchaseCardsModuleListener2 = recommenderPostPurchaseCardsModuleListener;
                        list = premierProducts;
                        if (multiPassProducts.isEmpty()) {
                            c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                            c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                            c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                            c00161.L$3 = SpillingKt.nullOutSpilledVariable(multiPassProducts);
                            c00161.L$4 = list;
                            c00161.label = 4;
                            objCallMultiPassHomeBannerService = callMultiPassHomeBannerService(multiPassProducts, c00161);
                        } else {
                            list2 = multiPassProducts;
                            list3 = list;
                            recommenderMultiPassHomeBannerDisplayData = null;
                            if (!list3.isEmpty()) {
                                c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                                c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                                c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                                c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                                c00161.L$5 = recommenderMultiPassHomeBannerDisplayData;
                                c00161.label = 5;
                                objCallPremierPassHomeBannerService = callPremierPassHomeBannerService(list3, c00161);
                                if (objCallPremierPassHomeBannerService != coroutine_suspended) {
                                    list4 = list2;
                                    objCallMultiPassHomeBannerService = objCallPremierPassHomeBannerService;
                                    List<RecommenderPlanDataContent.PlanDataProduct> list5 = list4;
                                    recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                                    list2 = list5;
                                    c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                                    c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                                    c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                                    c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                    c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                                    c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                                    c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                                    c00161.label = 6;
                                }
                            } else {
                                c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                                c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                                c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                                c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                                c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                                c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                                c00161.label = 6;
                            }
                        }
                    } else {
                        c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener);
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.label = 2;
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                recommenderPostPurchaseCardsModuleListener = (RecommenderPostPurchaseCardsModuleListener) c00161.L$0;
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                objMo20getPlanDataIoAF18A = ((Result) objCallMultiPassHomeBannerService).unbox-impl();
                if (Result.isFailure-impl(objMo20getPlanDataIoAF18A)) {
                    objMo20getPlanDataIoAF18A = null;
                }
                recommenderPlanDataContent = (RecommenderPlanDataContent) objMo20getPlanDataIoAF18A;
                if (recommenderPlanDataContent != null) {
                    c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener);
                    c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00161.label = 2;
                    break;
                } else {
                    listInvoke = this.passesFilterProductsByDateUseCase.invoke(recommenderPlanDataContent.getProducts());
                    multiPassProducts = getMultiPassProducts(listInvoke);
                    premierProducts = getPremierProducts(listInvoke);
                    if (multiPassProducts.isEmpty()) {
                        c00161.L$0 = recommenderPostPurchaseCardsModuleListener;
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                        c00161.L$3 = multiPassProducts;
                        c00161.L$4 = premierProducts;
                        c00161.label = 3;
                    }
                    recommenderPostPurchaseCardsModuleListener2 = recommenderPostPurchaseCardsModuleListener;
                    list = premierProducts;
                    if (multiPassProducts.isEmpty()) {
                        list2 = multiPassProducts;
                        list3 = list;
                        recommenderMultiPassHomeBannerDisplayData = null;
                        if (!list3.isEmpty()) {
                            c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                            c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                            c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                            c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                            c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                            c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                            c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                            c00161.label = 6;
                        } else {
                            c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                            c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                            c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                            c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                            c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                            c00161.L$5 = recommenderMultiPassHomeBannerDisplayData;
                            c00161.label = 5;
                            objCallPremierPassHomeBannerService = callPremierPassHomeBannerService(list3, c00161);
                            if (objCallPremierPassHomeBannerService != coroutine_suspended) {
                                list4 = list2;
                                objCallMultiPassHomeBannerService = objCallPremierPassHomeBannerService;
                                List<RecommenderPlanDataContent.PlanDataProduct> list6 = list4;
                                recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                                list2 = list6;
                                c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                                c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                                c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                                c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                                c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                                c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                                c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                                c00161.label = 6;
                            }
                        }
                    } else {
                        c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                        c00161.L$3 = SpillingKt.nullOutSpilledVariable(multiPassProducts);
                        c00161.L$4 = list;
                        c00161.label = 4;
                        objCallMultiPassHomeBannerService = callMultiPassHomeBannerService(multiPassProducts, c00161);
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                return Unit.INSTANCE;
            case 3:
                list = (List) c00161.L$4;
                multiPassProducts = (List) c00161.L$3;
                listInvoke = (List) c00161.L$2;
                recommenderPlanDataContent = (RecommenderPlanDataContent) c00161.L$1;
                recommenderPostPurchaseCardsModuleListener2 = (RecommenderPostPurchaseCardsModuleListener) c00161.L$0;
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                if (multiPassProducts.isEmpty()) {
                    c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                    c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                    c00161.L$3 = SpillingKt.nullOutSpilledVariable(multiPassProducts);
                    c00161.L$4 = list;
                    c00161.label = 4;
                    objCallMultiPassHomeBannerService = callMultiPassHomeBannerService(multiPassProducts, c00161);
                    break;
                } else {
                    list2 = multiPassProducts;
                    list3 = list;
                    recommenderMultiPassHomeBannerDisplayData = null;
                    if (!list3.isEmpty()) {
                        c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                        c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                        c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                        c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                        c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                        c00161.label = 6;
                    } else {
                        c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                        c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                        c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                        c00161.L$5 = recommenderMultiPassHomeBannerDisplayData;
                        c00161.label = 5;
                        objCallPremierPassHomeBannerService = callPremierPassHomeBannerService(list3, c00161);
                        if (objCallPremierPassHomeBannerService != coroutine_suspended) {
                            list4 = list2;
                            objCallMultiPassHomeBannerService = objCallPremierPassHomeBannerService;
                            List<RecommenderPlanDataContent.PlanDataProduct> list7 = list4;
                            recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                            list2 = list7;
                            c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                            c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                            c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                            c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                            c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                            c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                            c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                            c00161.label = 6;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                list = (List) c00161.L$4;
                multiPassProducts = (List) c00161.L$3;
                listInvoke = (List) c00161.L$2;
                recommenderPlanDataContent = (RecommenderPlanDataContent) c00161.L$1;
                recommenderPostPurchaseCardsModuleListener2 = (RecommenderPostPurchaseCardsModuleListener) c00161.L$0;
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                List<RecommenderPlanDataContent.PlanDataProduct> list8 = multiPassProducts;
                list3 = list;
                recommenderMultiPassHomeBannerDisplayData = (RecommenderMultiPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                list2 = list8;
                if (!list3.isEmpty()) {
                    c00161.L$0 = recommenderPostPurchaseCardsModuleListener2;
                    c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                    c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                    c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                    c00161.L$5 = recommenderMultiPassHomeBannerDisplayData;
                    c00161.label = 5;
                    objCallPremierPassHomeBannerService = callPremierPassHomeBannerService(list3, c00161);
                    if (objCallPremierPassHomeBannerService != coroutine_suspended) {
                        list4 = list2;
                        objCallMultiPassHomeBannerService = objCallPremierPassHomeBannerService;
                        List<RecommenderPlanDataContent.PlanDataProduct> list9 = list4;
                        recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                        list2 = list9;
                        c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                        c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                        c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                        c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                        c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                        c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                        c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                        c00161.label = 6;
                    }
                    break;
                } else {
                    c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                    c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                    c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                    c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                    c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                    c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                    c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                    c00161.label = 6;
                    break;
                }
                return coroutine_suspended;
            case 5:
                recommenderMultiPassHomeBannerDisplayData = (RecommenderMultiPassHomeBannerDisplayData) c00161.L$5;
                list3 = (List) c00161.L$4;
                list4 = (List) c00161.L$3;
                listInvoke = (List) c00161.L$2;
                recommenderPlanDataContent = (RecommenderPlanDataContent) c00161.L$1;
                recommenderPostPurchaseCardsModuleListener2 = (RecommenderPostPurchaseCardsModuleListener) c00161.L$0;
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                List<RecommenderPlanDataContent.PlanDataProduct> list10 = list4;
                recommenderPremierPassHomeBannerDisplayData = (RecommenderPremierPassHomeBannerDisplayData) objCallMultiPassHomeBannerService;
                list2 = list10;
                c00161.L$0 = SpillingKt.nullOutSpilledVariable(recommenderPostPurchaseCardsModuleListener2);
                c00161.L$1 = SpillingKt.nullOutSpilledVariable(recommenderPlanDataContent);
                c00161.L$2 = SpillingKt.nullOutSpilledVariable(listInvoke);
                c00161.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                c00161.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                c00161.L$5 = SpillingKt.nullOutSpilledVariable(recommenderMultiPassHomeBannerDisplayData);
                c00161.L$6 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassHomeBannerDisplayData);
                c00161.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(objCallMultiPassHomeBannerService);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProvider
    public void getPostPurchaseCardsModuleDataModel(@NotNull RecommenderPostPurchaseCardsModuleListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new C00141(callback, null), 3, (Object) null);
    }
}
