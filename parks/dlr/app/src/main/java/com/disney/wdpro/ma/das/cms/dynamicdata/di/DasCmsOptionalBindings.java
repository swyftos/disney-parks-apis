package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultPeptasiaIconSize;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultUrlImagePlaceholder;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H!¢\u0006\u0002\b\u0006J\r\u0010\u0007\u001a\u00020\bH!¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/di/DasCmsOptionalBindings;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "defaultPlaceholder", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "defaultPlaceholder$ma_das_cms_release", "defaultPeptasiaIconSize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "defaultPeptasiaIconSize$ma_das_cms_release", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasCmsOptionalBindings {
    @MADefaultPeptasiaIconSize
    public abstract float defaultPeptasiaIconSize$ma_das_cms_release();

    @MADefaultUrlImagePlaceholder
    public abstract int defaultPlaceholder$ma_das_cms_release();
}
