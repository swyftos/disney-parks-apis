package com.disney.wdpro.ticket_sales_booking_lib.business.calendar;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class Name implements Serializable {
    private static final long serialVersionUID = 1;
    private final String html;
    private final String text;

    public Name(String str, String str2) {
        this.html = str2;
        this.text = str;
    }

    public p<String> getHtml() {
        return p.b(this.html);
    }

    public p<String> getText() {
        return p.b(this.text);
    }
}
