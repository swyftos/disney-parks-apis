package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationDAO;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderRawConfiguration;
import com.google.gson.Gson;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0011\u001a\u00020\u000e2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/cms/di/RecommenderMerlinConfigurationModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/google/gson/Gson;", "gson", "", "documentId", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderRawConfiguration;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfigurationContent;", "mapper", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "provideRecommenderConfigurationDAO$recommender_lib_release", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "provideRecommenderConfigurationDAO", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderMerlinConfigurationModule {
    public static final int $stable = 0;

    @NotNull
    public final GenieRecommenderConfiguration provideRecommenderConfigurationDAO$recommender_lib_release(@Named("finderDB") @NotNull w database, @NotNull Gson gson, @RecommenderConfigurationDocumentId @NotNull String documentId, @NotNull ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> mapper) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GenieRecommenderConfigurationDAO(database, gson, documentId, mapper);
    }
}
