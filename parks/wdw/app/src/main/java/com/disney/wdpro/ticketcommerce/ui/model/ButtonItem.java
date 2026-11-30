package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class ButtonItem implements g {
    private boolean enable;
    private String text;
    private int viewType;
    private boolean visible;

    public ButtonItem(int i) {
        this(i, null);
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setVisible(boolean z) {
        this.visible = z;
    }

    public ButtonItem(int i, String str) {
        this.viewType = i;
        this.visible = true;
        this.enable = true;
        this.text = str;
    }

    public ButtonItem(int i, String str, boolean z) {
        this.viewType = i;
        this.visible = true;
        this.enable = z;
        this.text = str;
    }
}
