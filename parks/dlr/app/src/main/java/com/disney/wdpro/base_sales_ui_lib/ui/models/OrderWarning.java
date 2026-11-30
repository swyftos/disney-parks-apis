package com.disney.wdpro.base_sales_ui_lib.ui.models;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class OrderWarning implements Serializable {
    private static final long serialVersionUID = 1;
    private final CharSequence content;
    private final CharSequence screenHeader;
    private final CharSequence title;

    public OrderWarning(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.screenHeader = charSequence;
        this.title = charSequence2;
        this.content = charSequence3;
    }

    public CharSequence getContent() {
        return this.content;
    }

    public CharSequence getScreenHeader() {
        return this.screenHeader;
    }

    public CharSequence getTitle() {
        return this.title;
    }
}
