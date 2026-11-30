package com.disney.wdpro.apcommerce;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/apcommerce/GlobalResourceConstants;", "", "<init>", "()V", "defaultCalendarPath", "", "AP_RENEWALS_CONNECTED_GUESTS", "DfmConstants", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GlobalResourceConstants {

    @NotNull
    public static final String AP_RENEWALS_CONNECTED_GUESTS = "apRenewalsConnectedGuests";

    @NotNull
    public static final GlobalResourceConstants INSTANCE = new GlobalResourceConstants();

    @NotNull
    public static final String defaultCalendarPath = "default";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/apcommerce/GlobalResourceConstants$DfmConstants;", "", "<init>", "()V", "SPECIAL_EVENTS", "", "TICKET_MODS", "TICKET_SALES", "TICKET_UPGRADES", "AP_SALES", "AP_RENEWALS", "AP_UPGRADES", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DfmConstants {

        @NotNull
        public static final String AP_RENEWALS = "apRenewals";

        @NotNull
        public static final String AP_SALES = "apSales";

        @NotNull
        public static final String AP_UPGRADES = "apUpgrades";

        @NotNull
        public static final DfmConstants INSTANCE = new DfmConstants();

        @NotNull
        public static final String SPECIAL_EVENTS = "specialEvents";

        @NotNull
        public static final String TICKET_MODS = "ticketMods";

        @NotNull
        public static final String TICKET_SALES = "ticketSales";

        @NotNull
        public static final String TICKET_UPGRADES = "ticketUpgrades";

        private DfmConstants() {
        }
    }

    private GlobalResourceConstants() {
    }
}
