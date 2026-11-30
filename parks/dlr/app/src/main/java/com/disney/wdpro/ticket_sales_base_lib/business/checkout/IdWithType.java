package com.disney.wdpro.ticket_sales_base_lib.business.checkout;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class IdWithType implements Serializable {
    private static final long serialVersionUID = 1;
    private final String id;
    private final UserDataContainer.IdType type;

    public IdWithType(UserDataContainer.IdType idType, String str) {
        this.type = idType;
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    public UserDataContainer.IdType getType() {
        return this.type;
    }
}
