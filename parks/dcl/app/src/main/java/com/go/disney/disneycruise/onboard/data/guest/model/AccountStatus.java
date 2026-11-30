package com.go.disney.disneycruise.onboard.data.guest.model;

import java.io.Serializable;
import org.jivesoftware.smackx.csi.packet.ClientStateIndication;

/* JADX INFO: loaded from: classes5.dex */
public enum AccountStatus implements Serializable {
    ACTIVE("active"),
    NOT_ACTIVATED("not_activated"),
    DEACTIVATED("deactivated"),
    INACTIVE(ClientStateIndication.Inactive.ELEMENT),
    ERROR("error");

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
