package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.PreArrivalCommonData;
import com.disney.wdpro.recommender.cms.di.RecommenderMobileMADocumentId;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentDAO;", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/google/gson/Gson;", "gson", "", "mobileMADocumentId", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/google/gson/Gson;Ljava/lang/String;)V", "getDocumentId", "()Ljava/lang/String;", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData;", "getPreArrivalCommonContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreArrivalCommonContent", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPreArrivalCommonContentDAO implements RecommenderPreArrivalCommonContentRepository {

    @NotNull
    private static final String PRE_ARRIVAL_COMMON_DOCUMENT = "prearrival-common";

    @NotNull
    private final w database;

    @NotNull
    private final Gson gson;

    @NotNull
    private final String mobileMADocumentId;

    @Inject
    public RecommenderPreArrivalCommonContentDAO(@Named("finderDB") @NotNull w wVar, @NotNull Gson gson, @RecommenderMobileMADocumentId @NotNull String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "mobileMADocumentId");
        this.database = wVar;
        this.gson = gson;
        this.mobileMADocumentId = str;
    }

    private final String getDocumentId() {
        return this.mobileMADocumentId + PRE_ARRIVAL_COMMON_DOCUMENT;
    }

    @Override // com.disney.wdpro.recommender.cms.myday_banners.RecommenderPreArrivalCommonContentRepository
    @Nullable
    /* JADX INFO: renamed from: getPreArrivalCommonContent-IoAF18A, reason: not valid java name */
    public Object mo9getPreArrivalCommonContentIoAF18A(@NotNull Continuation<? super Result<PreArrivalCommonData>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            g document = this.database.getDocument(getDocumentId(), PreArrivalCommonData.class, new RecommenderDocumentDeserializer(this.gson, PreArrivalCommonData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            PreArrivalCommonData preArrivalCommonData = (PreArrivalCommonData) CollectionsKt.firstOrNull(document);
            if (preArrivalCommonData != null) {
                return Result.constructor-impl(preArrivalCommonData);
            }
            throw new RecommenderCMSException(getDocumentId(), null, 2, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
