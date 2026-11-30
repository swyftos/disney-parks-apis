package com.disney.wdpro.ticketcommerce.util;

import android.content.res.Resources;
import com.disney.wdpro.ticketcommerce.R;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceAccessibilityUtils {
    private TicketCommerceAccessibilityUtils() {
    }

    public static String getAddOptionItemPricePerAgeGroupForAccessibility(Resources resources, int i, String str, String str2) {
        return resources.getQuantityString(R.plurals.accessibility_add_option_item_price_per_agegroup, i, Integer.valueOf(i), str, str2).replace(resources.getString(R.string.accessibility_item_hyphen), resources.getString(R.string.accessibility_item_through_copy));
    }

    public static String getAgeGroupForAccessibility(Resources resources, String str) {
        return str.replace(resources.getString(R.string.accessibility_item_hyphen), resources.getString(R.string.accessibility_item_to_copy));
    }

    public static String getAgeGroupForAccessibilityWithSlash(Resources resources, String str) {
        return str.replace(resources.getString(R.string.accessibility_item_hyphen), resources.getString(R.string.accessibility_item_to_copy)).replace(resources.getString(R.string.accessibility_item_slash), resources.getString(R.string.accessibility_item_per));
    }

    public static String getTotalPriceTextForDifferentPriceAccessibility(Resources resources, String str, String str2) {
        return resources.getString(R.string.accessibility_upgrade_item_total_price_different_ticket_value, str, str2);
    }

    public static String getTotalPriceTextForSamePriceAccessibility(Resources resources, String str, String str2) {
        return resources.getString(R.string.accessibility_upgrade_item_total_price_same_ticket_value, str, str2);
    }

    public static String getUpgradeItemPircePerAgeGroupForAccessibility(Resources resources, int i, String str, String str2, String str3) {
        return resources.getQuantityString(R.plurals.accessibility_upgrade_item_price_per_agegroup, i, Integer.valueOf(i), str, str2, str3).replace(resources.getString(R.string.accessibility_item_hyphen), resources.getString(R.string.accessibility_item_through_copy));
    }

    public static String getUpgradeItemPriceForAccessibility(Resources resources, String str) {
        return str.replace(resources.getString(R.string.accessibility_item_plus_sign), resources.getString(R.string.accessibility_empty_string));
    }

    public static String getUpgradeItemPricePerTicketForAccessibility(Resources resources, String str, String str2) {
        return resources.getString(R.string.accessibility_upgrade_item_price_per_ticket, str, str2);
    }
}
