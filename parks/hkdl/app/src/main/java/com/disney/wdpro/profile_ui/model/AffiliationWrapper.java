package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationWrapper;", "", "affiliation", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "guestProfile", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "<init>", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation;Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;)V", "getAffiliation", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "getGuestProfile", "()Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AffiliationWrapper {
    private final Affiliations.Affiliation affiliation;
    private final ManagedGuestAffiliation.ManagedGuestProfile guestProfile;

    public AffiliationWrapper(Affiliations.Affiliation affiliation, ManagedGuestAffiliation.ManagedGuestProfile managedGuestProfile) {
        Intrinsics.checkNotNullParameter(affiliation, "affiliation");
        Intrinsics.checkNotNullParameter(managedGuestProfile, "guestProfile");
        this.affiliation = affiliation;
        this.guestProfile = managedGuestProfile;
    }

    public final Affiliations.Affiliation getAffiliation() {
        return this.affiliation;
    }

    public final ManagedGuestAffiliation.ManagedGuestProfile getGuestProfile() {
        return this.guestProfile;
    }
}
