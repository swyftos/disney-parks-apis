package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "", "getMyDayBannersContent", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;", "getMyDayBannersContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "documentID", "", "getDocumentID", "()Ljava/lang/String;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderMyDayBannersContentRepository {
    @NotNull
    String getDocumentID();

    @Nullable
    /* JADX INFO: renamed from: getMyDayBannersContent-IoAF18A */
    Object mo7getMyDayBannersContentIoAF18A(@NotNull Continuation<? super Result<MyDayBannersData>> continuation);
}
