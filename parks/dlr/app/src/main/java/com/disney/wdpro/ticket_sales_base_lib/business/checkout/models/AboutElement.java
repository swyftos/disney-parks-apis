package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class AboutElement implements Serializable {
    private static final long serialVersionUID = 1;
    private final String content;
    private final p<String> title;

    public AboutElement(String str, String str2) {
        this.title = p.b(str);
        this.content = str2;
    }

    public String getContent() {
        return this.content;
    }

    public p<String> getTitle() {
        return this.title;
    }
}
