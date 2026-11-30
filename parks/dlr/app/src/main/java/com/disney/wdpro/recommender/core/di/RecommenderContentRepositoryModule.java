package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.recommender.cms.database.CBRecommenderContentDAO;
import com.disney.wdpro.recommender.cms.database.RecommenderRepository;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderContentRepositoryModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "providesRecommenderRepository", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderContentRepositoryModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final RecommenderRepository providesRecommenderRepository(@Named("finderDB") @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBRecommenderContentDAO(database);
    }
}
