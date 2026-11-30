package com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.disney.wdpro.recommender.cms.di.RecommenderExpDocumentId;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContent;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentDAO;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/multipass/RecommenderPrePurchaseMultiPassBannerContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "expContentId", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "contentMapper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/google/gson/Gson;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getDocumentId", "()Ljava/lang/String;", "Lkotlin/Result;", "getContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContent", "Lcom/disney/wdpro/dash/couchbase/w;", "Ljava/lang/String;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPrePurchaseMultiPassBannerContentDAO implements RecommenderPrePurchaseMultiPassBannerContentRepository {

    @NotNull
    private static final String MULTI_NOT_PURCHASED_DOCUMENT = "mp-not-purchased";

    @NotNull
    private final ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent> contentMapper;

    @NotNull
    private final w database;

    @NotNull
    private final String expContentId;

    @NotNull
    private final Gson gson;

    @Inject
    public RecommenderPrePurchaseMultiPassBannerContentDAO(@Named("finderDB") @NotNull w wVar, @RecommenderExpDocumentId @NotNull String str, @NotNull Gson gson, @NotNull ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent> modelMapper) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "expContentId");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        this.database = wVar;
        this.expContentId = str;
        this.gson = gson;
        this.contentMapper = modelMapper;
    }

    private final String getDocumentId() {
        return this.expContentId + MULTI_NOT_PURCHASED_DOCUMENT;
    }

    @Override // com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass.RecommenderPrePurchaseMultiPassBannerContentRepository
    @Nullable
    /* JADX INFO: renamed from: getContent-IoAF18A, reason: not valid java name */
    public Object mo28getContentIoAF18A(@NotNull Continuation<? super Result<RecommenderPrePurchaseBannerContent>> continuation) {
        RecommenderPrePurchaseBannerContent recommenderPrePurchaseBannerContent;
        try {
            Result.Companion companion = Result.Companion;
            g document = this.database.getDocument(getDocumentId(), GeniePassData.class, new RecommenderDocumentDeserializer(this.gson, GeniePassData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            GeniePassData geniePassData = (GeniePassData) CollectionsKt.firstOrNull(document);
            if (geniePassData == null || (recommenderPrePurchaseBannerContent = (RecommenderPrePurchaseBannerContent) this.contentMapper.map(geniePassData)) == null) {
                throw new RecommenderCMSException(getDocumentId(), null, 2, null);
            }
            return Result.constructor-impl(recommenderPrePurchaseBannerContent);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
