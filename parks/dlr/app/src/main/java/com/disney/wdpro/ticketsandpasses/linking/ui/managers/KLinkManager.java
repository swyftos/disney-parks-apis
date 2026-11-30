package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.data.EntitlementInfoDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.ResponseEvent;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0014\u0015J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J,\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H'J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "", "fetchEntitlementInfo", "Lcom/disney/wdpro/ticketsandpasses/linking/data/EntitlementInfoDataEvent;", TicketsAndPassesApiClientImpl.SWID, "", TicketsAndPassesConstants.KEY_ENTITLEMENT_ID, "linkEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkEntitlementDataEvent;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "guestData", "Lcom/disney/wdpro/ticketsandpasses/linking/data/GuestData;", "reassignEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$TicketTransferEvent;", "loggedUserSwid", "selectedGuestXid", "assignedGuestXid", "unlinkEntitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$UnlinkingEvent;", "TicketTransferEvent", "UnlinkingEvent", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public interface KLinkManager {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$TicketTransferEvent;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/ResponseEvent;", "Lcom/disney/wdpro/ticketsandpasses/service/model/TicketTransferResponse;", "<init>", "()V", "transferFailureReason", "Lcom/disney/wdpro/ticketsandpasses/service/model/TicketTransferResponse$TransferFailureReason;", "getTransferFailureReason", "()Lcom/disney/wdpro/ticketsandpasses/service/model/TicketTransferResponse$TransferFailureReason;", "setTransferFailureReason", "(Lcom/disney/wdpro/ticketsandpasses/service/model/TicketTransferResponse$TransferFailureReason;)V", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final class TicketTransferEvent extends ResponseEvent<TicketTransferResponse> {

        @Nullable
        private TicketTransferResponse.TransferFailureReason transferFailureReason;

        @Nullable
        public final TicketTransferResponse.TransferFailureReason getTransferFailureReason() {
            return this.transferFailureReason;
        }

        public final void setTransferFailureReason(@Nullable TicketTransferResponse.TransferFailureReason transferFailureReason) {
            this.transferFailureReason = transferFailureReason;
            setResult(false);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager$UnlinkingEvent;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/ResponseEvent;", "Ljava/lang/Void;", "<init>", "()V", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final class UnlinkingEvent extends ResponseEvent<Void> {
    }

    @NotNull
    EntitlementInfoDataEvent fetchEntitlementInfo(@Nullable String swid, @NotNull String entitlementId);

    @NotNull
    LinkEntitlementDataEvent linkEntitlement(@NotNull LinkingEntitlement entitlement, @NotNull GuestData guestData);

    @UIEvent
    @Nullable
    TicketTransferEvent reassignEntitlement(@NotNull String loggedUserSwid, @NotNull String entitlementId, @NotNull String selectedGuestXid, @Nullable String assignedGuestXid);

    @UIEvent
    @Nullable
    UnlinkingEvent unlinkEntitlement(@Nullable String entitlementId, @Nullable String swid);
}
