package com.disney.wdpro.ticketsandpasses.linking.data;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.ModelConstants;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/data/ValidationSuccessResult;", "Ljava/io/Serializable;", ModelConstants.ENTITLEMENT_RESPONSE, "Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;)V", "getEntitlementResponse", "()Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class ValidationSuccessResult implements Serializable {

    @Nullable
    private final EntitlementResponse entitlementResponse;

    /* JADX WARN: Illegal instructions before constructor call */
    public ValidationSuccessResult() {
        EntitlementResponse entitlementResponse = null;
        this(entitlementResponse, 1, entitlementResponse);
    }

    public static /* synthetic */ ValidationSuccessResult copy$default(ValidationSuccessResult validationSuccessResult, EntitlementResponse entitlementResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            entitlementResponse = validationSuccessResult.entitlementResponse;
        }
        return validationSuccessResult.copy(entitlementResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntitlementResponse getEntitlementResponse() {
        return this.entitlementResponse;
    }

    @NotNull
    public final ValidationSuccessResult copy(@Nullable EntitlementResponse entitlementResponse) {
        return new ValidationSuccessResult(entitlementResponse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ValidationSuccessResult) && Intrinsics.areEqual(this.entitlementResponse, ((ValidationSuccessResult) other).entitlementResponse);
    }

    @Nullable
    public final EntitlementResponse getEntitlementResponse() {
        return this.entitlementResponse;
    }

    public int hashCode() {
        EntitlementResponse entitlementResponse = this.entitlementResponse;
        if (entitlementResponse == null) {
            return 0;
        }
        return entitlementResponse.hashCode();
    }

    @NotNull
    public String toString() {
        return "ValidationSuccessResult(entitlementResponse=" + this.entitlementResponse + ")";
    }

    public ValidationSuccessResult(@Nullable EntitlementResponse entitlementResponse) {
        this.entitlementResponse = entitlementResponse;
    }

    public /* synthetic */ ValidationSuccessResult(EntitlementResponse entitlementResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : entitlementResponse);
    }
}
