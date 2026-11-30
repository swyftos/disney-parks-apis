package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Name implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> text = p.a();
    private p<String> html = p.a();

    public String getHtml() {
        p<String> pVar = this.html;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getText() {
        p<String> pVar = this.text;
        return pVar == null ? "" : (String) pVar.g("");
    }
}
