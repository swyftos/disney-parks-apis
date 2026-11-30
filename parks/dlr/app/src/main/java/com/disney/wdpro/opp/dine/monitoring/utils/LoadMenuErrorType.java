package com.disney.wdpro.opp.dine.monitoring.utils;

import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.pam.MagicAccessFlutterConstants;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "", "errorType", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getErrorType", "()Ljava/lang/String;", "getErrorDescription", "OfferUnavailable", "MaxOrders", "LocationNotServing", "LocationDisabled", "MenuGated", "MenuJwt", "ParsingMenu", "Services", "LocationServicesOff", "PreciseLocationOff", "NotInRange", "Dismiss", OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum LoadMenuErrorType {
    OfferUnavailable("offerUnavailable", "The offer is not available"),
    MaxOrders("maxOrders", "Max orders reached"),
    LocationNotServing("locationNotServing", "The location is not serving at this time. "),
    LocationDisabled("locationDisabled", "Location has been disabled"),
    MenuGated("gatedMenu", "The menu is gated for the guest."),
    MenuJwt("jwtClaim", "Menu error - claims jwt failed error"),
    ParsingMenu("parsingError", "Error parsing the menu data"),
    Services("services", ""),
    LocationServicesOff("locationServicesOff", "Location services are off"),
    PreciseLocationOff("preciseLocationOff", "Precise location is off"),
    NotInRange("notInRange", "Location is not in range"),
    Dismiss(MagicAccessFlutterConstants.METHOD_DISMISS, "Location permission dismiss"),
    Unknown("unknown", "Unknown error");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String errorDescription;

    @NotNull
    private final String errorType;

    LoadMenuErrorType(String str, String str2) {
        this.errorType = str;
        this.errorDescription = str2;
    }

    @NotNull
    public static EnumEntries<LoadMenuErrorType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    public final String getErrorType() {
        return this.errorType;
    }
}
