package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Link implements Serializable {
    private static final long serialVersionUID = 1;
    private final String href;

    public Link(String str) {
        this.href = str;
    }

    public String getHref() {
        return this.href;
    }
}
