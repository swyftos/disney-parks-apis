package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/LocationRegionsMonitorUseCaseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;)V", "getError", "()Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationRegionsMonitorUseCaseException extends Exception {
    private final DisneyLocationRegionsMonitorError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError disneyLocationRegionsMonitorError) {
        super(disneyLocationRegionsMonitorError.toString());
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitorError, "error");
        this.error = disneyLocationRegionsMonitorError;
    }

    public final DisneyLocationRegionsMonitorError getError() {
        return this.error;
    }
}
