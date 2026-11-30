package com.disney.wdpro.popup.model;

import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FourTemplateBean extends UiBean {
    private Boolean closePopupAfterClickFirstButton;
    private Boolean closePopupAfterClickSecondButton;
    private Boolean closePopupAfterClickThirdButton;
    private String firstButtonDeeplink;
    private String firstButtonId;
    private String firstButtonTitle;
    private String secondButtonDeeplink;
    private String secondButtonId;
    private String secondButtonTitle;
    private String text;
    private String thirdButtonDeeplink;
    private String thirdButtonId;
    private String thirdButtonTitle;
    private String title;
    private Map<String, String> firstButtonClickProperties = new HashMap();
    private Map<String, String> secondButtonClickProperties = new HashMap();
    private Map<String, String> thirdButtonClickProperties = new HashMap();
    private String action = "URL";
    private String type = UIProperty.type_button;

    public final String getAction() {
        return this.action;
    }

    public final Boolean getClosePopupAfterClickFirstButton() {
        return this.closePopupAfterClickFirstButton;
    }

    public final Boolean getClosePopupAfterClickSecondButton() {
        return this.closePopupAfterClickSecondButton;
    }

    public final Boolean getClosePopupAfterClickThirdButton() {
        return this.closePopupAfterClickThirdButton;
    }

    public final Map getFirstButtonClickProperties() {
        return this.firstButtonClickProperties;
    }

    public final String getFirstButtonDeeplink() {
        return this.firstButtonDeeplink;
    }

    public final String getFirstButtonTitle() {
        return this.firstButtonTitle;
    }

    public final Map getSecondButtonClickProperties() {
        return this.secondButtonClickProperties;
    }

    public final String getSecondButtonDeeplink() {
        return this.secondButtonDeeplink;
    }

    public final String getSecondButtonTitle() {
        return this.secondButtonTitle;
    }

    public final String getText() {
        return this.text;
    }

    public final Map getThirdButtonClickProperties() {
        return this.thirdButtonClickProperties;
    }

    public final String getThirdButtonDeeplink() {
        return this.thirdButtonDeeplink;
    }

    public final String getThirdButtonTitle() {
        return this.thirdButtonTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final void setClosePopupAfterClickFirstButton(Boolean bool) {
        this.closePopupAfterClickFirstButton = bool;
    }

    public final void setClosePopupAfterClickSecondButton(Boolean bool) {
        this.closePopupAfterClickSecondButton = bool;
    }

    public final void setClosePopupAfterClickThirdButton(Boolean bool) {
        this.closePopupAfterClickThirdButton = bool;
    }

    public final void setFirstButtonClickProperties(Map map) {
        this.firstButtonClickProperties = map;
    }

    public final void setFirstButtonDeeplink(String str) {
        this.firstButtonDeeplink = str;
    }

    public final void setFirstButtonId(String str) {
        this.firstButtonId = str;
    }

    public final void setFirstButtonTitle(String str) {
        this.firstButtonTitle = str;
    }

    public final void setSecondButtonClickProperties(Map map) {
        this.secondButtonClickProperties = map;
    }

    public final void setSecondButtonDeeplink(String str) {
        this.secondButtonDeeplink = str;
    }

    public final void setSecondButtonId(String str) {
        this.secondButtonId = str;
    }

    public final void setSecondButtonTitle(String str) {
        this.secondButtonTitle = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setThirdButtonClickProperties(Map map) {
        this.thirdButtonClickProperties = map;
    }

    public final void setThirdButtonDeeplink(String str) {
        this.thirdButtonDeeplink = str;
    }

    public final void setThirdButtonId(String str) {
        this.thirdButtonId = str;
    }

    public final void setThirdButtonTitle(String str) {
        this.thirdButtonTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
