package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import com.disney.wdpro.recommender.cms.di.RecommenderCBChannel;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentDAO;", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/google/gson/Gson;", "gson", "", "merlinContentId", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/google/gson/Gson;Ljava/lang/String;)V", "getDocumentId", "()Ljava/lang/String;", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;", "getMyDayBannersContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyDayBannersContent", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "getDocumentID", "documentID", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderMyDayBannersContentDAO implements RecommenderMyDayBannersContentRepository {

    @NotNull
    private final w database;

    @NotNull
    private final Gson gson;

    @NotNull
    private final String merlinContentId;

    @Inject
    public RecommenderMyDayBannersContentDAO(@Named("finderDB") @NotNull w wVar, @NotNull Gson gson, @RecommenderCBChannel @NotNull String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "merlinContentId");
        this.database = wVar;
        this.gson = gson;
        this.merlinContentId = str;
    }

    private final String getDocumentId() {
        return this.merlinContentId + getDocumentID();
    }

    @Override // com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository
    @NotNull
    public String getDocumentID() {
        return "myday-banner";
    }

    @Override // com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository
    @Nullable
    /* JADX INFO: renamed from: getMyDayBannersContent-IoAF18A, reason: not valid java name */
    public Object mo7getMyDayBannersContentIoAF18A(@NotNull Continuation<? super Result<MyDayBannersData>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            g document = this.database.getDocument(getDocumentId(), MyDayBannersData.class, new RecommenderDocumentDeserializer(this.gson, MyDayBannersData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            MyDayBannersData myDayBannersData = (MyDayBannersData) CollectionsKt.firstOrNull(document);
            if (myDayBannersData != null) {
                return Result.constructor-impl(myDayBannersData);
            }
            throw new RecommenderCMSException(getDocumentId(), null, 2, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
