package com.disney.wdpro.facility.model;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LinkToAccountModule {
    private LinkTabModule camera;
    private ManualLinkTabModule manual_entry;
    private LinkTabModule scan;
    private List<String> tabs;
    private String title;

    public List<String> getTabs() {
        return this.tabs;
    }

    public LinkTabModule getCamera() {
        return this.camera;
    }

    public LinkTabModule getScan() {
        return this.scan;
    }

    public ManualLinkTabModule getManualEntry() {
        return this.manual_entry;
    }

    public String getTitle() {
        return this.title;
    }
}
