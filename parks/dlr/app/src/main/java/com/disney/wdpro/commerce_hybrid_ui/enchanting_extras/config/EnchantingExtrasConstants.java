package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/config/EnchantingExtrasConstants;", "", "<init>", "()V", "CONFIG_PAGE_ENTRYPOINT", "", "LIST_PAGE_ENTRYPOINT", "PROFILE_PAGE_ENTRYPOINT", "CHECKOUT_LANDING_PAGE_ENTRYPOINT", "GUEST_AUTH_REFRESH_TOKEN_TYPE", "GUEST_AUTH_TOKEN_TYPE", "FACILITY_ID_KEY", "ENTITY_TYPE_KEY", "DETAIL_FLOW_KEY", "CONFIG_DETAIL_FLOW", "STACK_PRESENTATION", "FOUNDATION_PRESENTATION", "BACK_NAVIGATION_IDENTIFIERS_KEY", "ENCHANTING_EXTRAS_COLLECTION", "ENCHANTING_EXTRAS_COLLECTION_NATIVE_LOADER", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnchantingExtrasConstants {

    @NotNull
    public static final String BACK_NAVIGATION_IDENTIFIERS_KEY = "back_navigation_identifiers";

    @NotNull
    public static final String CHECKOUT_LANDING_PAGE_ENTRYPOINT = "checkout-landing-page";

    @NotNull
    public static final String CONFIG_DETAIL_FLOW = "config";

    @NotNull
    public static final String CONFIG_PAGE_ENTRYPOINT = "enchanting-Extras-Config";

    @NotNull
    public static final String DETAIL_FLOW_KEY = "detailFlow";

    @NotNull
    public static final String ENCHANTING_EXTRAS_COLLECTION = "enchanting-extras-collection";

    @NotNull
    public static final String ENCHANTING_EXTRAS_COLLECTION_NATIVE_LOADER = "enchanting-extras-collection/?loader=native";

    @NotNull
    public static final String ENTITY_TYPE_KEY = "entityType";

    @NotNull
    public static final String FACILITY_ID_KEY = "facilityId";

    @NotNull
    public static final String FOUNDATION_PRESENTATION = "foundation";

    @NotNull
    public static final String GUEST_AUTH_REFRESH_TOKEN_TYPE = "com.disney.android.guest.refresh";

    @NotNull
    public static final String GUEST_AUTH_TOKEN_TYPE = "com.disney.android.guest";

    @NotNull
    public static final EnchantingExtrasConstants INSTANCE = new EnchantingExtrasConstants();

    @NotNull
    public static final String LIST_PAGE_ENTRYPOINT = "enchanting-Extras-List";

    @NotNull
    public static final String PROFILE_PAGE_ENTRYPOINT = "enchanting-Extras-profile-page";

    @NotNull
    public static final String STACK_PRESENTATION = "stack";

    private EnchantingExtrasConstants() {
    }
}
