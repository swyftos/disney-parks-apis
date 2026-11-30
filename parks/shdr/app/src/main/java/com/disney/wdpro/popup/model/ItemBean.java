package com.disney.wdpro.popup.model;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ItemBean {
    private Map<String, String> clickProperties;
    private String deepLink;
    private String id;
    private String image;
    private String imageAcc;
    private Map<String, String> viewProperties;
    private String action = "URL";
    private String type = "image_link";
    private String viewEvent = "plan_popup_display";
    private String clickEvent = "plan_popup_click";

    public final String getAction() {
        return this.action;
    }

    public final String getClickEvent() {
        return this.clickEvent;
    }

    public final Map getClickProperties() {
        return this.clickProperties;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImageAcc() {
        return this.imageAcc;
    }

    public final String getType() {
        return this.type;
    }

    public final Map getViewProperties() {
        return this.viewProperties;
    }

    public final boolean isEmpty() {
        String str = this.image;
        return str == null || str.length() == 0;
    }

    public final void setClickEvent(String str) {
        this.clickEvent = str;
    }

    public final void setClickProperties(Map map) {
        this.clickProperties = map;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setImageAcc(String str) {
        this.imageAcc = str;
    }

    public final void setViewEvent(String str) {
        this.viewEvent = str;
    }

    public final void setViewProperties(Map map) {
        this.viewProperties = map;
    }
}
