package com.disney.wdpro.mmdp.services.models.get_passes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.ticket_sales_booking_lib.business.utils.NewRelicConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;", "", NewRelicConstants.ANALYTICS_STATUS_CODE, "", "statusMessage", "guest", "Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestInfo;", "passId", "state", "Lcom/disney/wdpro/mmdp/services/models/get_passes/State;", "provStatus", "Lcom/disney/wdpro/mmdp/services/models/get_passes/ProvStatus;", "themeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestInfo;Ljava/lang/String;Lcom/disney/wdpro/mmdp/services/models/get_passes/State;Lcom/disney/wdpro/mmdp/services/models/get_passes/ProvStatus;Ljava/lang/String;)V", "getStatusCode", "()Ljava/lang/String;", "getStatusMessage", "getGuest", "()Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestInfo;", "getPassId", "getState", "()Lcom/disney/wdpro/mmdp/services/models/get_passes/State;", "getProvStatus", "()Lcom/disney/wdpro/mmdp/services/models/get_passes/ProvStatus;", "getThemeId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassInfo {

    @Nullable
    private final GuestInfo guest;

    @Nullable
    private final String passId;

    @Nullable
    private final ProvStatus provStatus;

    @Nullable
    private final State state;

    @NotNull
    private final String statusCode;

    @NotNull
    private final String statusMessage;

    @Nullable
    private final String themeId;

    public PassInfo(@NotNull String str, @NotNull String str2, @Nullable GuestInfo guestInfo, @Nullable String str3, @Nullable State state, @Nullable ProvStatus provStatus, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, NewRelicConstants.ANALYTICS_STATUS_CODE);
        Intrinsics.checkNotNullParameter(str2, "statusMessage");
        this.statusCode = str;
        this.statusMessage = str2;
        this.guest = guestInfo;
        this.passId = str3;
        this.state = state;
        this.provStatus = provStatus;
        this.themeId = str4;
    }

    public static /* synthetic */ PassInfo copy$default(PassInfo passInfo, String str, String str2, GuestInfo guestInfo, String str3, State state, ProvStatus provStatus, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passInfo.statusCode;
        }
        if ((i & 2) != 0) {
            str2 = passInfo.statusMessage;
        }
        if ((i & 4) != 0) {
            guestInfo = passInfo.guest;
        }
        if ((i & 8) != 0) {
            str3 = passInfo.passId;
        }
        if ((i & 16) != 0) {
            state = passInfo.state;
        }
        if ((i & 32) != 0) {
            provStatus = passInfo.provStatus;
        }
        if ((i & 64) != 0) {
            str4 = passInfo.themeId;
        }
        ProvStatus provStatus2 = provStatus;
        String str5 = str4;
        State state2 = state;
        GuestInfo guestInfo2 = guestInfo;
        return passInfo.copy(str, str2, guestInfo2, str3, state2, provStatus2, str5);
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

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GuestInfo getGuest() {
        return this.guest;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassId() {
        return this.passId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final State getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ProvStatus getProvStatus() {
        return this.provStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    @NotNull
    public final PassInfo copy(@NotNull String statusCode, @NotNull String statusMessage, @Nullable GuestInfo guest, @Nullable String passId, @Nullable State state, @Nullable ProvStatus provStatus, @Nullable String themeId) {
        Intrinsics.checkNotNullParameter(statusCode, NewRelicConstants.ANALYTICS_STATUS_CODE);
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        return new PassInfo(statusCode, statusMessage, guest, passId, state, provStatus, themeId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassInfo)) {
            return false;
        }
        PassInfo passInfo = (PassInfo) other;
        return Intrinsics.areEqual(this.statusCode, passInfo.statusCode) && Intrinsics.areEqual(this.statusMessage, passInfo.statusMessage) && Intrinsics.areEqual(this.guest, passInfo.guest) && Intrinsics.areEqual(this.passId, passInfo.passId) && this.state == passInfo.state && this.provStatus == passInfo.provStatus && Intrinsics.areEqual(this.themeId, passInfo.themeId);
    }

    @Nullable
    public final GuestInfo getGuest() {
        return this.guest;
    }

    @Nullable
    public final String getPassId() {
        return this.passId;
    }

    @Nullable
    public final ProvStatus getProvStatus() {
        return this.provStatus;
    }

    @Nullable
    public final State getState() {
        return this.state;
    }

    @NotNull
    public final String getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    @Nullable
    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        int iHashCode = ((this.statusCode.hashCode() * 31) + this.statusMessage.hashCode()) * 31;
        GuestInfo guestInfo = this.guest;
        int iHashCode2 = (iHashCode + (guestInfo == null ? 0 : guestInfo.hashCode())) * 31;
        String str = this.passId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        State state = this.state;
        int iHashCode4 = (iHashCode3 + (state == null ? 0 : state.hashCode())) * 31;
        ProvStatus provStatus = this.provStatus;
        int iHashCode5 = (iHashCode4 + (provStatus == null ? 0 : provStatus.hashCode())) * 31;
        String str2 = this.themeId;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PassInfo(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", guest=" + this.guest + ", passId=" + this.passId + ", state=" + this.state + ", provStatus=" + this.provStatus + ", themeId=" + this.themeId + ")";
    }
}
