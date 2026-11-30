package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelperImpl;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;", "deviceTime", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "millisTimeLimit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;J)V", "isOverTimeLimit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "date", "Ljava/util/Date;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateTimeHelperImpl implements DateTimeHelper {

    @NotNull
    private final DeviceTime deviceTime;
    private final long millisTimeLimit;

    @Inject
    public DateTimeHelperImpl(@NotNull DeviceTime deviceTime, long j) {
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        this.deviceTime = deviceTime;
        this.millisTimeLimit = j;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper
    public boolean isOverTimeLimit(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.deviceTime.getTime().getTime() > date.getTime() + this.millisTimeLimit;
    }
}
