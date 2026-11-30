package com.disney.wdpro.recommender.cms.myday_banners;

import com.disney.wdpro.recommender.cms.database.dto.model.PreArrivalCommonData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentRepository;", "", "getPreArrivalCommonContent", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreArrivalCommonData;", "getPreArrivalCommonContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderPreArrivalCommonContentRepository {
    @Nullable
    /* JADX INFO: renamed from: getPreArrivalCommonContent-IoAF18A */
    Object mo9getPreArrivalCommonContentIoAF18A(@NotNull Continuation<? super Result<PreArrivalCommonData>> continuation);
}
