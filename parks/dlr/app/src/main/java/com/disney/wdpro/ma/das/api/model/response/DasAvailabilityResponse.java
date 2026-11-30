package com.disney.wdpro.ma.das.api.model.response;

import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContent;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "", "facilities", "", "Lcom/disney/wdpro/ma/das/api/model/response/DasFacilityResponse;", "contentResult", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentError;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/das/api/model/DasResult;)V", "getFacilities", "()Ljava/util/List;", "getContentResult", "()Lcom/disney/wdpro/ma/das/api/model/DasResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class DasAvailabilityResponse {

    @Nullable
    private final DasResult<DasContent, DasContentError> contentResult;

    @NotNull
    private final List<DasFacilityResponse> facilities;

    public DasAvailabilityResponse(@NotNull List<DasFacilityResponse> list, @Nullable DasResult<DasContent, DasContentError> dasResult) {
        Intrinsics.checkNotNullParameter(list, "facilities");
        this.facilities = list;
        this.contentResult = dasResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasAvailabilityResponse copy$default(DasAvailabilityResponse dasAvailabilityResponse, List list, DasResult dasResult, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dasAvailabilityResponse.facilities;
        }
        if ((i & 2) != 0) {
            dasResult = dasAvailabilityResponse.contentResult;
        }
        return dasAvailabilityResponse.copy(list, dasResult);
    }

    @NotNull
    public final List<DasFacilityResponse> component1() {
        return this.facilities;
    }

    @Nullable
    public final DasResult<DasContent, DasContentError> component2() {
        return this.contentResult;
    }

    @NotNull
    public final DasAvailabilityResponse copy(@NotNull List<DasFacilityResponse> facilities, @Nullable DasResult<DasContent, DasContentError> contentResult) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        return new DasAvailabilityResponse(facilities, contentResult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasAvailabilityResponse)) {
            return false;
        }
        DasAvailabilityResponse dasAvailabilityResponse = (DasAvailabilityResponse) other;
        return Intrinsics.areEqual(this.facilities, dasAvailabilityResponse.facilities) && Intrinsics.areEqual(this.contentResult, dasAvailabilityResponse.contentResult);
    }

    @Nullable
    public final DasResult<DasContent, DasContentError> getContentResult() {
        return this.contentResult;
    }

    @NotNull
    public final List<DasFacilityResponse> getFacilities() {
        return this.facilities;
    }

    public int hashCode() {
        int iHashCode = this.facilities.hashCode() * 31;
        DasResult<DasContent, DasContentError> dasResult = this.contentResult;
        return iHashCode + (dasResult == null ? 0 : dasResult.hashCode());
    }

    @NotNull
    public String toString() {
        return "DasAvailabilityResponse(facilities=" + this.facilities + ", contentResult=" + this.contentResult + ")";
    }
}
