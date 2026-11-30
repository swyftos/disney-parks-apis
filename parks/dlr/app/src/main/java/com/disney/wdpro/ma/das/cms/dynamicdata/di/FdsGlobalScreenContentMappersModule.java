package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsFinder;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/di/FdsGlobalScreenContentMappersModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "providePrimarySelectionMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContent;", "contentMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderCmsToScreenContentMapper;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FdsGlobalScreenContentMappersModule {
    @NotNull
    public final ModelMapper<FdsFinder, FdsFinderScreenContent> providePrimarySelectionMapper(@NotNull FdsFinderCmsToScreenContentMapper contentMapper) {
        Intrinsics.checkNotNullParameter(contentMapper, "contentMapper");
        return contentMapper;
    }
}
