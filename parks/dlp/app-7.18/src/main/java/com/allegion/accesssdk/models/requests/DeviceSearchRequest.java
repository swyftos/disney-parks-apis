package com.allegion.accesssdk.models.requests;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/allegion/accesssdk/models/requests/DeviceSearchRequest;", "", "searchDurationSeconds", "", "(I)V", "getSearchDurationSeconds", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceSearchRequest {
    private final int searchDurationSeconds;

    public DeviceSearchRequest() {
        this(0, 1, null);
    }

    public static /* synthetic */ DeviceSearchRequest copy$default(DeviceSearchRequest deviceSearchRequest, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deviceSearchRequest.searchDurationSeconds;
        }
        return deviceSearchRequest.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSearchDurationSeconds() {
        return this.searchDurationSeconds;
    }

    @NotNull
    public final DeviceSearchRequest copy(int searchDurationSeconds) {
        return new DeviceSearchRequest(searchDurationSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceSearchRequest) && this.searchDurationSeconds == ((DeviceSearchRequest) other).searchDurationSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.searchDurationSeconds);
    }

    @NotNull
    public String toString() {
        return "DeviceSearchRequest(searchDurationSeconds=" + this.searchDurationSeconds + ")";
    }

    public DeviceSearchRequest(int i) {
        this.searchDurationSeconds = i;
    }

    public /* synthetic */ DeviceSearchRequest(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i);
    }

    public final int getSearchDurationSeconds() {
        return this.searchDurationSeconds;
    }
}
