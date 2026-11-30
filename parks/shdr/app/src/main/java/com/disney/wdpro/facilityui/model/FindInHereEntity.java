package com.disney.wdpro.facilityui.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010#\u001a\u00020\fH\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R \u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010 \u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FindInHereEntity;", "Ljava/io/Serializable;", "<init>", "()V", "toggleOn", "", "getToggleOn", "()Ljava/lang/Boolean;", "setToggleOn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "icon", "getIcon", "setIcon", "fullLink", "getFullLink", "setFullLink", "fullLinkTitle", "getFullLinkTitle", "setFullLinkTitle", "displayNumber", "", "getDisplayNumber", "()I", "setDisplayNumber", "(I)V", "subTitle", "getSubTitle", "setSubTitle", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FindInHereEntity implements Serializable {

    @SerializedName("displayNumber")
    private int displayNumber;

    @SerializedName("fulllink")
    private String fullLink;

    @SerializedName("fulllinkTitle")
    private String fullLinkTitle;

    @SerializedName("icon")
    private String icon;

    @SerializedName("subTitle")
    private String subTitle;

    @SerializedName("title")
    private String title;

    @SerializedName("toggleOn")
    private Boolean toggleOn = Boolean.TRUE;

    public final int getDisplayNumber() {
        return this.displayNumber;
    }

    public final String getFullLink() {
        return this.fullLink;
    }

    public final String getFullLinkTitle() {
        return this.fullLinkTitle;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getToggleOn() {
        return this.toggleOn;
    }

    public final void setDisplayNumber(int i) {
        this.displayNumber = i;
    }

    public final void setFullLink(String str) {
        this.fullLink = str;
    }

    public final void setFullLinkTitle(String str) {
        this.fullLinkTitle = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToggleOn(Boolean bool) {
        this.toggleOn = bool;
    }

    public String toString() {
        return "FindInHereEntity(toggleOn=" + this.toggleOn + ", title=" + this.title + ", icon=" + this.icon + ", fullLink=" + this.fullLink + ", fullLinkTitle=" + this.fullLinkTitle + ", displayNumber=" + this.displayNumber + ", subTitle=" + this.subTitle + ")";
    }
}
