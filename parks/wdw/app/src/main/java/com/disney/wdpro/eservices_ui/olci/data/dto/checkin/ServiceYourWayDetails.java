package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Do not use")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ServiceYourWayDetails;", "", SelfEncodeAnalyticsUtils.IS_ELIGIBLE, "", "amount", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Amount;", "additionalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "<init>", "(ZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Amount;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;)V", "()Z", "setEligible", "(Z)V", "getAmount", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Amount;", "getAdditionalInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ServiceYourWayDetails {
    public static final int $stable = 8;

    @Nullable
    private final AdditionalInfo additionalInfo;

    @Nullable
    private final Amount amount;

    @SerializedName("eligibility")
    private boolean isEligible;

    public ServiceYourWayDetails(boolean z, @Nullable Amount amount, @Nullable AdditionalInfo additionalInfo) {
        this.isEligible = z;
        this.amount = amount;
        this.additionalInfo = additionalInfo;
    }

    public static /* synthetic */ ServiceYourWayDetails copy$default(ServiceYourWayDetails serviceYourWayDetails, boolean z, Amount amount, AdditionalInfo additionalInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            z = serviceYourWayDetails.getIsEligible();
        }
        if ((i & 2) != 0) {
            amount = serviceYourWayDetails.getAmount();
        }
        if ((i & 4) != 0) {
            additionalInfo = serviceYourWayDetails.getAdditionalInfo();
        }
        return serviceYourWayDetails.copy(z, amount, additionalInfo);
    }

    public final boolean component1() {
        return getIsEligible();
    }

    @Nullable
    public final Amount component2() {
        return getAmount();
    }

    @Nullable
    public final AdditionalInfo component3() {
        return getAdditionalInfo();
    }

    @NotNull
    public final ServiceYourWayDetails copy(boolean isEligible, @Nullable Amount amount, @Nullable AdditionalInfo additionalInfo) {
        return new ServiceYourWayDetails(isEligible, amount, additionalInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceYourWayDetails)) {
            return false;
        }
        ServiceYourWayDetails serviceYourWayDetails = (ServiceYourWayDetails) other;
        return getIsEligible() == serviceYourWayDetails.getIsEligible() && Intrinsics.areEqual(getAmount(), serviceYourWayDetails.getAmount()) && Intrinsics.areEqual(getAdditionalInfo(), serviceYourWayDetails.getAdditionalInfo());
    }

    @Nullable
    public AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    @Nullable
    public Amount getAmount() {
        return this.amount;
    }

    public int hashCode() {
        return (((Boolean.hashCode(getIsEligible()) * 31) + (getAmount() == null ? 0 : getAmount().hashCode())) * 31) + (getAdditionalInfo() != null ? getAdditionalInfo().hashCode() : 0);
    }

    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public boolean getIsEligible() {
        return this.isEligible;
    }

    public void setEligible(boolean z) {
        this.isEligible = z;
    }

    @NotNull
    public String toString() {
        return "ServiceYourWayDetails(isEligible=" + getIsEligible() + ", amount=" + getAmount() + ", additionalInfo=" + getAdditionalInfo() + ")";
    }
}
