package com.disney.wdpro.service.model.cag;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "", "<init>", "()V", "claimableCast", "Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "getClaimableCast", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "setClaimableCast", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", "affiliatedGuests", "", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "getAffiliatedGuests", "()Ljava/util/List;", "setAffiliatedGuests", "(Ljava/util/List;)V", "isAssignStatus", "", "()Z", "setAssignStatus", "(Z)V", "atsCode", "", "getAtsCode", "()Ljava/lang/String;", "setAtsCode", "(Ljava/lang/String;)V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastAsGuestDto {

    @Nullable
    private List<AffiliatedGuestsResponse.Guest> affiliatedGuests;

    @Nullable
    private String atsCode;

    @Nullable
    private ClaimableCast claimableCast;
    private boolean isAssignStatus;

    @Nullable
    public final List<AffiliatedGuestsResponse.Guest> getAffiliatedGuests() {
        return this.affiliatedGuests;
    }

    @Nullable
    public final String getAtsCode() {
        return this.atsCode;
    }

    @Nullable
    public final ClaimableCast getClaimableCast() {
        return this.claimableCast;
    }

    /* JADX INFO: renamed from: isAssignStatus, reason: from getter */
    public final boolean getIsAssignStatus() {
        return this.isAssignStatus;
    }

    public final void setAffiliatedGuests(@Nullable List<AffiliatedGuestsResponse.Guest> list) {
        this.affiliatedGuests = list;
    }

    public final void setAssignStatus(boolean z) {
        this.isAssignStatus = z;
    }

    public final void setAtsCode(@Nullable String str) {
        this.atsCode = str;
    }

    public final void setClaimableCast(@Nullable ClaimableCast claimableCast) {
        this.claimableCast = claimableCast;
    }
}
