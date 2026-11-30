package com.disney.wdpro.recommender.cms.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContentMapper;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderRawConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\u0017\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/di/RecommenderCommonConfigurationModule;", "", "<init>", "()V", "provideConfigurationContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderRawConfiguration;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfigurationContent;", "mapper", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfigurationContentMapper;", "provideConfigurationContentMapper$recommender_cms_release", "provideConfigurationDocumentId", "", "channelId", "provideConfigurationDocumentId$recommender_cms_release", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderCommonConfigurationModule {
    @NotNull
    public final ModelMapper<GenieRecommenderRawConfiguration, GenieRecommenderConfigurationContent> provideConfigurationContentMapper$recommender_cms_release(@NotNull GenieRecommenderConfigurationContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @RecommenderConfigurationDocumentId
    @NotNull
    public final String provideConfigurationDocumentId$recommender_cms_release(@RecommenderCBChannel @NotNull String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        return channelId + "merlin-config";
    }
}
