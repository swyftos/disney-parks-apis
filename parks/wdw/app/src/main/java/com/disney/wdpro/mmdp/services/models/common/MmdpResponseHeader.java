package com.disney.wdpro.mmdp.services.models.common;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.NewRelicConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/common/MmdpResponseHeader;", "", NewRelicConstants.ANALYTICS_STATUS_CODE, "", "statusMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStatusCode", "()Ljava/lang/String;", "getStatusMessage", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpResponseHeader {

    @NotNull
    private final String statusCode;

    @NotNull
    private final String statusMessage;

    public MmdpResponseHeader(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, NewRelicConstants.ANALYTICS_STATUS_CODE);
        Intrinsics.checkNotNullParameter(str2, "statusMessage");
        this.statusCode = str;
        this.statusMessage = str2;
    }

    public static /* synthetic */ MmdpResponseHeader copy$default(MmdpResponseHeader mmdpResponseHeader, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpResponseHeader.statusCode;
        }
        if ((i & 2) != 0) {
            str2 = mmdpResponseHeader.statusMessage;
        }
        return mmdpResponseHeader.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    @NotNull
    public final MmdpResponseHeader copy(@NotNull String statusCode, @NotNull String statusMessage) {
        Intrinsics.checkNotNullParameter(statusCode, NewRelicConstants.ANALYTICS_STATUS_CODE);
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        return new MmdpResponseHeader(statusCode, statusMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpResponseHeader)) {
            return false;
        }
        MmdpResponseHeader mmdpResponseHeader = (MmdpResponseHeader) other;
        return Intrinsics.areEqual(this.statusCode, mmdpResponseHeader.statusCode) && Intrinsics.areEqual(this.statusMessage, mmdpResponseHeader.statusMessage);
    }

    @NotNull
    public final String getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        return (this.statusCode.hashCode() * 31) + this.statusMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpResponseHeader(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ")";
    }
}
