package com.disney.wdpro.ma.das.ui.common.config;

import com.disney.wdpro.ma.das.ui.booking.party_selection.config.DasBookingPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.config.DasPrimarySelectionScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "", "cancelPartyScreenConfig", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "getCancelPartyScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "bookingPartyScreenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "getBookingPartyScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "primarySelectionScreenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "getPrimarySelectionScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface DasFlowConfiguration {
    @NotNull
    DasBookingPartyScreenConfig getBookingPartyScreenConfig();

    @NotNull
    DasCancelPartyScreenConfig getCancelPartyScreenConfig();

    @NotNull
    DasPrimarySelectionScreenConfig getPrimarySelectionScreenConfig();
}
