package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\fH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "", "getCastEntitlementEvent", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$ClaimableCastEntitlementEvent;", "lastName", "", "visualId", "getGuestByPernr", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AffiliationsByPernrEvent;", "pernr", "assignCastEntitlement", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AssignCastEntitlementEvent;", "Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "ClaimableCastEntitlementEvent", "AssignCastEntitlementEvent", "AffiliationsByPernrEvent", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CastAsGuestManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AffiliationsByPernrEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/CastAsGuest;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AffiliationsByPernrEvent extends t<CastAsGuest> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$AssignCastEntitlementEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AssignCastEntitlementEvent extends t<Void> {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager$ClaimableCastEntitlementEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/CastAsGuest;", "<init>", "()V", "", "passNotFound", "Z", "getPassNotFound", "()Z", "setPassNotFound", "(Z)V", "isInvalidId", "setInvalidId", "isNameIdMismatch", "setNameIdMismatch", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ClaimableCastEntitlementEvent extends t<CastAsGuest> {
        private boolean isInvalidId;
        private boolean isNameIdMismatch;
        private boolean passNotFound;

        public final boolean getPassNotFound() {
            return this.passNotFound;
        }

        /* JADX INFO: renamed from: isInvalidId, reason: from getter */
        public final boolean getIsInvalidId() {
            return this.isInvalidId;
        }

        /* JADX INFO: renamed from: isNameIdMismatch, reason: from getter */
        public final boolean getIsNameIdMismatch() {
            return this.isNameIdMismatch;
        }

        public final void setInvalidId(boolean z) {
            this.isInvalidId = z;
        }

        public final void setNameIdMismatch(boolean z) {
            this.isNameIdMismatch = z;
        }

        public final void setPassNotFound(boolean z) {
            this.passNotFound = z;
        }
    }

    @UIEvent
    @NotNull
    AssignCastEntitlementEvent assignCastEntitlement(@NotNull AssignCastEntitlement assignCastEntitlement);

    @UIEvent
    @NotNull
    ClaimableCastEntitlementEvent getCastEntitlementEvent(@NotNull String lastName, @NotNull String visualId);

    @UIEvent
    @NotNull
    AffiliationsByPernrEvent getGuestByPernr(@NotNull String pernr);
}
