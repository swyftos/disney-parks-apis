package com.go.disney.disneycruise.onboard.data.guest.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public enum AccountStatus implements Serializable {
    ACTIVE("active"),
    NOT_ACTIVATED("not_activated"),
    DEACTIVATED("deactivated"),
    INACTIVE("inactive"),
    ERROR(AnalyticsConstants.WEB_FLOW_ERROR);

    private String status;

    AccountStatus(String status) {
        this.status = status;
    }

    public String getAccountStatus() {
        return this.status;
    }

    public static AccountStatus findByStatus(String status) {
        AccountStatus accountStatus = NOT_ACTIVATED;
        for (AccountStatus accountStatus2 : values()) {
            if (accountStatus2.getAccountStatus().equals(status)) {
                return accountStatus2;
            }
        }
        return accountStatus;
    }
}
