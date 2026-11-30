package com.disney.wdpro.popup.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseBean {
    private int displayDelayTime;
    private String failReason;
    private String id;
    private float imageRatio;
    private float maskLayerAlpha;
    private String planId;
    private String showCloseButton;
    private String template;
    private String isSuccess = "yes";
    private String channelCategory = "app_popup";
    private String viewEvent = "plan_popup_display";
    private Map<String, String> viewProperties = new HashMap();
    private String closeEvent = "plan_popup_close";
    private Map<String, String> closeProperties = new HashMap();

    public final String getChannelCategory() {
        return this.channelCategory;
    }

    public final String getCloseEvent() {
        return this.closeEvent;
    }

    public final Map getCloseProperties() {
        return this.closeProperties;
    }

    public final int getDisplayDelayTime() {
        return this.displayDelayTime;
    }

    public final String getFailReason() {
        return this.failReason;
    }

    public final String getId() {
        return this.id;
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final float getMaskLayerAlpha() {
        return this.maskLayerAlpha;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getShowCloseButton() {
        return this.showCloseButton;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final String getViewEvent() {
        return this.viewEvent;
    }

    public final Map getViewProperties() {
        return this.viewProperties;
    }

    public final String isSuccess() {
        return this.isSuccess;
    }

    public final void setCloseEvent(String str) {
        this.closeEvent = str;
    }

    public final void setCloseProperties(Map map) {
        this.closeProperties = map;
    }

    public final void setDisplayDelayTime(int i) {
        this.displayDelayTime = i;
    }

    public final void setFailReason(String str) {
        this.failReason = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImageRatio(float f) {
        this.imageRatio = f;
    }

    public final void setMaskLayerAlpha(float f) {
        this.maskLayerAlpha = f;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setShowCloseButton(String str) {
        this.showCloseButton = str;
    }

    public final void setSuccess(String str) {
        this.isSuccess = str;
    }

    public final void setTemplate(String str) {
        this.template = str;
    }

    public final void setViewEvent(String str) {
        this.viewEvent = str;
    }

    public final void setViewProperties(Map map) {
        this.viewProperties = map;
    }
}
