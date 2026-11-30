package com.disney.wdpro.commerce_hybrid_ui.dine.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/config/DineHybridConstants;", "", "<init>", "()V", "FACILITY_ID_KEY", "", "ENTITY_TYPE_KEY", "DINE_HYBRID_ENTRY_POINT", "DINE_HYBRID_WITH_FACILITY_ENTRY_POINT", "DINE_MODS_HYBRID_ENTRY_POINT", "DINE_RES_URL", "DEEP_LINK", "DEEP_LINK_RESERVATION", "DEEP_LINK_PARAMETER_ID", "DEEP_LINK_PARAMETER_PARTY_SIZE", "DEEP_LINK_PARAMETER_DATE", "DEEP_LINK_COMPLETION_DEEP_LINK", "DINE_SEARCH_REQUEST_CODE", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridConstants {

    @NotNull
    public static final String DEEP_LINK = "dining";

    @NotNull
    public static final String DEEP_LINK_COMPLETION_DEEP_LINK = "completionDeepLink";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_DATE = "dateTime";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_ID = "id";

    @NotNull
    public static final String DEEP_LINK_PARAMETER_PARTY_SIZE = "partySize";

    @NotNull
    public static final String DEEP_LINK_RESERVATION = "dining/reservation";

    @NotNull
    public static final String DINE_HYBRID_ENTRY_POINT = "dineHybridEntrypoint";

    @NotNull
    public static final String DINE_HYBRID_WITH_FACILITY_ENTRY_POINT = "dineHybridWithFacilityEntrypoint";

    @NotNull
    public static final String DINE_MODS_HYBRID_ENTRY_POINT = "dineModsHybridEntrypoint";

    @NotNull
    public static final String DINE_RES_URL = "/dine-res";
    public static final int DINE_SEARCH_REQUEST_CODE = 3000;

    @NotNull
    public static final String ENTITY_TYPE_KEY = "entityType";

    @NotNull
    public static final String FACILITY_ID_KEY = "facilityId";

    @NotNull
    public static final DineHybridConstants INSTANCE = new DineHybridConstants();

    private DineHybridConstants() {
    }
}
