package com.disney.wdpro.recommender.cms.passes.post_purchase.premier;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.disney.wdpro.recommender.cms.di.RecommenderExpDocumentId;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import com.google.gson.Gson;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentDAO;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/premier/RecommenderPostPurchasePremierBannerContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "expContentId", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;", "contentMapper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/google/gson/Gson;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "docID", "Lkotlin/Result;", "getContent-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContent", "Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPostPurchasePremierBannerContentDAO implements RecommenderPostPurchasePremierBannerContentRepository {

    @NotNull
    private final ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> contentMapper;

    @NotNull
    private final w database;

    @NotNull
    private final String expContentId;

    @NotNull
    private final Gson gson;

    @Inject
    public RecommenderPostPurchasePremierBannerContentDAO(@Named("finderDB") @NotNull w wVar, @RecommenderExpDocumentId @NotNull String str, @NotNull Gson gson, @NotNull ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> modelMapper) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "expContentId");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        this.database = wVar;
        this.expContentId = str;
        this.gson = gson;
        this.contentMapper = modelMapper;
    }

    @Override // com.disney.wdpro.recommender.cms.passes.post_purchase.premier.RecommenderPostPurchasePremierBannerContentRepository
    @Nullable
    /* JADX INFO: renamed from: getContent-gIAlu-s, reason: not valid java name */
    public Object mo25getContentgIAlus(@Nullable String str, @NotNull Continuation<? super Result<RecommenderPostPurchaseBannerContent>> continuation) {
        RecommenderPostPurchaseBannerContent recommenderPostPurchaseBannerContent;
        try {
            Result.Companion companion = Result.Companion;
            if (str == null) {
                throw new RecommenderCMSException("Post purchase premier pass doc ID is null", null, 2, null);
            }
            g document = this.database.getDocument(this.expContentId + str, GeniePassData.class, new RecommenderDocumentDeserializer(this.gson, GeniePassData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            GeniePassData geniePassData = (GeniePassData) CollectionsKt.firstOrNull(document);
            if (geniePassData != null && (recommenderPostPurchaseBannerContent = (RecommenderPostPurchaseBannerContent) this.contentMapper.map(geniePassData)) != null) {
                return Result.constructor-impl(recommenderPostPurchaseBannerContent);
            }
            throw new RecommenderCMSException(this.expContentId + str, null, 2, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
