package com.disney.wdpro.locationservices.location_regions.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/common/NetworkStatusException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "statusCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NetworkStatusException extends Exception {

    @NotNull
    private final String message;
    private final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkStatusException(int i, @NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "message");
        this.statusCode = i;
        this.message = str;
    }

    public static /* synthetic */ NetworkStatusException copy$default(NetworkStatusException networkStatusException, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = networkStatusException.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = networkStatusException.message;
        }
        return networkStatusException.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final NetworkStatusException copy(int statusCode, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new NetworkStatusException(statusCode, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkStatusException)) {
            return false;
        }
        NetworkStatusException networkStatusException = (NetworkStatusException) other;
        return this.statusCode == networkStatusException.statusCode && Intrinsics.areEqual(this.message, networkStatusException.message);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.statusCode) * 31) + this.message.hashCode();
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "NetworkStatusException(statusCode=" + this.statusCode + ", message=" + this.message + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NetworkStatusException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            str = "Unexpected status code: " + i;
        }
        this(i, str);
    }
}
