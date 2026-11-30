package com.disney.wdpro.commerce_hybrid_ui.park_reservations.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/config/ParkReservationsConstants;", "", "<init>", "()V", "PARK_RESERVATION_DEEP_LINK", "", "ID_PARAMETER", "EXISTING_DLR_PARK_RESERVATION_DEEP_LINK", "EXISTING_WDW_PARK_RESERVATION_DEEP_LINK", "EXISTING_PARK_RESERVATION_DETAILS_URL", "MY_HOTEL_RESERVATION_URL", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkReservationsConstants {

    @NotNull
    public static final String EXISTING_DLR_PARK_RESERVATION_DEEP_LINK = "dlr://web_link?url=dlr%3A%2F%2Fhybridpage%3Ffoundation%3Dtrue%26hideTitle%3Dtrue%26url%3Dhttps%3A%2F%2Fcdn2.parksmedia.wdprapps.disney.com%2Fmedia%2Fstatic%2Fdlr%2Fkbyg%2Fpark-reservations.html";

    @NotNull
    public static final String EXISTING_PARK_RESERVATION_DETAILS_URL = "/entry-reservation/[id]";

    @NotNull
    public static final String EXISTING_WDW_PARK_RESERVATION_DEEP_LINK = "mdx://hybridpage?foundation=true&hideTitle=true&url=https%3A%2F%2Fcdn2.parksmedia.wdprapps.disney.com%2Fmedia%2Fstatic%2Fwdw%2Fkbyg%2Fpark-reservation.html";

    @NotNull
    public static final String ID_PARAMETER = "id";

    @NotNull
    public static final ParkReservationsConstants INSTANCE = new ParkReservationsConstants();

    @NotNull
    public static final String MY_HOTEL_RESERVATION_URL = "/my-hotel-reservation";

    @NotNull
    public static final String PARK_RESERVATION_DEEP_LINK = "park-reservation";

    private ParkReservationsConstants() {
    }
}
