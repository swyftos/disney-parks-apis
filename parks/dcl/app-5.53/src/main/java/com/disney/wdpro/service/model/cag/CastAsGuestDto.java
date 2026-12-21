package com.disney.wdpro.service.model.cag;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CastAsGuestDto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/CastAsGuestDto;", "", "()V", "affiliatedGuests", "", "Lcom/disney/wdpro/service/model/cag/AffiliatedGuestsResponse$Guest;", "getAffiliatedGuests", "()Ljava/util/List;", "setAffiliatedGuests", "(Ljava/util/List;)V", "atsCode", "", "getAtsCode", "()Ljava/lang/String;", "setAtsCode", "(Ljava/lang/String;)V", "claimableCast", "Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "getClaimableCast", "()Lcom/disney/wdpro/service/model/cag/ClaimableCast;", "setClaimableCast", "(Lcom/disney/wdpro/service/model/cag/ClaimableCast;)V", "isAssignStatus", "", "()Z", "setAssignStatus", "(Z)V", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CastAsGuestDto {
    private List<AffiliatedGuestsResponse.Guest> affiliatedGuests;
    private String atsCode;
    private ClaimableCast claimableCast;
    private boolean isAssignStatus;

    public final ClaimableCast getClaimableCast() {
        return this.claimableCast;
    }

    public final void setClaimableCast(ClaimableCast claimableCast) {
        this.claimableCast = claimableCast;
    }

    public final List<AffiliatedGuestsResponse.Guest> getAffiliatedGuests() {
        return this.affiliatedGuests;
    }

    public final void setAffiliatedGuests(List<AffiliatedGuestsResponse.Guest> list) {
        this.affiliatedGuests = list;
    }

    /* JADX INFO: renamed from: isAssignStatus, reason: from getter */
    public final boolean getIsAssignStatus() {
        return this.isAssignStatus;
    }

    public final void setAssignStatus(boolean z) {
        this.isAssignStatus = z;
    }

    public final String getAtsCode() {
        return this.atsCode;
    }

    public final void setAtsCode(String str) {
        this.atsCode = str;
    }
}
