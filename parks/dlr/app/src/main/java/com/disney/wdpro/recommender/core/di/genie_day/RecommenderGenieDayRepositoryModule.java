package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.recommender.cms.di.RecommenderCBChannel;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentDAO;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.google.gson.Gson;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayRepositoryModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/google/gson/Gson;", "gson", "", "merlinContentId", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "bindRecommenderMyDayBannersContentRepository", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/google/gson/Gson;Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGenieDayRepositoryModule {
    public static final int $stable = 0;

    @NotNull
    public final RecommenderMyDayBannersContentRepository bindRecommenderMyDayBannersContentRepository(@Named("finderDB") @NotNull w database, @NotNull Gson gson, @RecommenderCBChannel @NotNull String merlinContentId) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(merlinContentId, "merlinContentId");
        return new RecommenderMyDayBannersContentDAO(database, gson, merlinContentId);
    }
}
