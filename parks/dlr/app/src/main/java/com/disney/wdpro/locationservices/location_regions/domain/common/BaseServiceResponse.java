package com.disney.wdpro.locationservices.location_regions.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseServiceResponse;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isSuccess", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "errorMessage", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(ZLjava/lang/String;)V", "()Z", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BaseServiceResponse {

    @Nullable
    private final String errorMessage;
    private final boolean isSuccess;

    public BaseServiceResponse(boolean z, @Nullable String str) {
        this.isSuccess = z;
        this.errorMessage = str;
    }

    public static /* synthetic */ BaseServiceResponse copy$default(BaseServiceResponse baseServiceResponse, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = baseServiceResponse.isSuccess;
        }
        if ((i & 2) != 0) {
            str = baseServiceResponse.errorMessage;
        }
        return baseServiceResponse.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final BaseServiceResponse copy(boolean isSuccess, @Nullable String errorMessage) {
        return new BaseServiceResponse(isSuccess, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseServiceResponse)) {
            return false;
        }
        BaseServiceResponse baseServiceResponse = (BaseServiceResponse) other;
        return this.isSuccess == baseServiceResponse.isSuccess && Intrinsics.areEqual(this.errorMessage, baseServiceResponse.errorMessage);
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccess) * 31;
        String str = this.errorMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public String toString() {
        return "BaseServiceResponse(isSuccess=" + this.isSuccess + ", errorMessage=" + this.errorMessage + ")";
    }

    public /* synthetic */ BaseServiceResponse(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }
}
