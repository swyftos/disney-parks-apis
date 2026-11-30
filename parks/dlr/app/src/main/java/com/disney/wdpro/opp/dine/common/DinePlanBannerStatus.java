package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.R;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public enum DinePlanBannerStatus {
    NO_DINE_PLAN(R.drawable.ic_dine_plan_balance_not_accepted, R.string.dine_plan_banner_message_not_accepted),
    ACCEPTED(R.drawable.ic_dine_plan_balance_accepted, R.string.dine_plan_banner_message_accepted),
    DENIED(R.drawable.ic_dine_plan_balance_not_accepted, R.string.dine_plan_banner_message_not_accepted),
    ZERO_BALANCE(R.drawable.ic_dine_plan_balance_alert, R.string.dine_plan_banner_message_zero_balance),
    DOUBLE_ENTITLEMENT(R.drawable.ic_dine_plan_balance_alert, R.string.dine_plan_banner_message_double_entitlements),
    MULTIPLE_RESERVATIONS(R.drawable.ic_dine_plan_balance_alert, R.string.dine_plan_banner_message_multiple_reservations);

    private final int iconRes;
    private final int messageRes;

    DinePlanBannerStatus(int i, int i2) {
        this.iconRes = i;
        this.messageRes = i2;
    }

    public int getIconRes() {
        return this.iconRes;
    }

    public int getMessageRes() {
        return this.messageRes;
    }
}
