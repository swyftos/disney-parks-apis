package com.disney.wdpro.popup.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SecondTemplateBean extends UiBean {
    private String bgImg;
    private String bgImgAcc;
    private float bottomPadding;
    private boolean closeAnimation;
    private String deeplink;
    private String iconImage;
    private String iconImgAcc;
    private String imageName;
    private String swid;
    private String text;
    private String title;
    private String action = "URL";
    private String type = "image_link";
    private float animationInterval = 1.0f;
    private String clickEvent = "plan_popup_click";
    private Map<String, String> clickProperties = new HashMap();

    public final String getAction() {
        return this.action;
    }

    public final float getAnimationInterval() {
        return this.animationInterval;
    }

    public final String getBgImg() {
        return this.bgImg;
    }

    public final String getBgImgAcc() {
        return this.bgImgAcc;
    }

    public final float getBottomPadding() {
        return this.bottomPadding;
    }

    public final String getClickEvent() {
        return this.clickEvent;
    }

    public final Map getClickProperties() {
        return this.clickProperties;
    }

    public final boolean getCloseAnimation() {
        return this.closeAnimation;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAnimationInterval(float f) {
        this.animationInterval = f;
    }

    public final void setBgImg(String str) {
        this.bgImg = str;
    }

    public final void setBgImgAcc(String str) {
        this.bgImgAcc = str;
    }

    public final void setBottomPadding(float f) {
        this.bottomPadding = f;
    }

    public final void setClickEvent(String str) {
        this.clickEvent = str;
    }

    public final void setClickProperties(Map map) {
        this.clickProperties = map;
    }

    public final void setCloseAnimation(boolean z) {
        this.closeAnimation = z;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setIconImage(String str) {
        this.iconImage = str;
    }

    public final void setIconImgAcc(String str) {
        this.iconImgAcc = str;
    }

    public final void setImageName(String str) {
        this.imageName = str;
    }

    public final void setSwid(String str) {
        this.swid = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
