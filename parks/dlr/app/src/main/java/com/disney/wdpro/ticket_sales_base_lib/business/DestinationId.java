package com.disney.wdpro.ticket_sales_base_lib.business;

import com.google.common.base.s;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DestinationId implements Serializable {
    private static final long serialVersionUID = 1;
    private final String id;

    public DestinationId(String str) {
        s.t(str, "id == null");
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    public String toString() {
        return this.id;
    }
}
