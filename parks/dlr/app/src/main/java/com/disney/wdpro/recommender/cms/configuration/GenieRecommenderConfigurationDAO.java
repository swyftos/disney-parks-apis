package com.disney.wdpro.recommender.cms.configuration;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfigurationDAO;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/google/gson/Gson;", "gson", "", "documentId", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderRawConfiguration;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfigurationContent;", "mapper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lkotlin/Result;", "getConfiguration-d1pmJ48", "()Ljava/lang/Object;", "getConfiguration", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenieRecommenderConfigurationDAO implements GenieRecommenderConfiguration {

    @NotNull
    private final w database;

    @NotNull
    private final String documentId;

    @NotNull
    private final Gson gson;

    @NotNull
    private final ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> mapper;

    public GenieRecommenderConfigurationDAO(@NotNull w wVar, @NotNull Gson gson, @NotNull String str, @NotNull ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> modelMapper) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.database = wVar;
        this.gson = gson;
        this.documentId = str;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration
    @NotNull
    /* JADX INFO: renamed from: getConfiguration-d1pmJ48 */
    public Object mo1getConfigurationd1pmJ48() {
        GenieRecommenderRawConfiguration genieRecommenderRawConfiguration;
        try {
            Result.Companion companion = Result.Companion;
            g document = this.database.getDocument(this.documentId, GenieRecommenderRawConfiguration.class, new RecommenderDocumentDeserializer(this.gson, GenieRecommenderRawConfiguration.class));
            if (document == null || (genieRecommenderRawConfiguration = (GenieRecommenderRawConfiguration) CollectionsKt.firstOrNull(document)) == null) {
                throw new RecommenderCMSException(this.documentId, null, 2, null);
            }
            return Result.constructor-impl((GenieRecommenderConfigurationContent) this.mapper.map(genieRecommenderRawConfiguration));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
