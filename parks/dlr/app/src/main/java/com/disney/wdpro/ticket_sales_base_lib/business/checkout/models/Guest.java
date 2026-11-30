package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.google.common.base.s;
import com.google.common.base.y;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class Guest implements Serializable {
    private static final long serialVersionUID = 1;
    private final String guestName;

    public Guest(String str) {
        s.e(!y.b(str), "guestName null or empty");
        this.guestName = str;
    }

    public String getGuestName() {
        return this.guestName;
    }
}
