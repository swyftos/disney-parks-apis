package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.business.AssembleUpsellDecoder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010.\u001a\u00020\fH\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R&\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R&\u0010+\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u0006/"}, d2 = {"Lcom/disney/wdpro/facilityui/model/PremierAccessInfo;", "Ljava/io/Serializable;", "<init>", "()V", "toggleOn", "", "getToggleOn", "()Ljava/lang/Boolean;", "setToggleOn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "icon", "getIcon", "setIcon", "fulllink", "getFulllink", "setFulllink", "subTitle", "getSubTitle", "setSubTitle", "fulllinkTitle", "getFulllinkTitle", "setFulllinkTitle", "displayNumber", "", "getDisplayNumber", "()Ljava/lang/Integer;", "setDisplayNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "fastPassList", "", "Lcom/disney/wdpro/facilityui/model/Premium;", "getFastPassList", "()Ljava/util/List;", "setFastPassList", "(Ljava/util/List;)V", "themeParkList", "getThemeParkList", "setThemeParkList", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PremierAccessInfo implements Serializable {

    @SerializedName("FastPass")
    private List<Premium> fastPassList;

    @SerializedName(AssembleUpsellDecoder.ASSEMBLE_UPSELL_KEY_THEME_PARK)
    private List<Premium> themeParkList;
    private Boolean toggleOn = Boolean.TRUE;
    private String title = "";
    private String icon = "";
    private String fulllink = "";
    private String subTitle = "";
    private String fulllinkTitle = "";
    private Integer displayNumber = 0;

    public final Integer getDisplayNumber() {
        return this.displayNumber;
    }

    public final List<Premium> getFastPassList() {
        return this.fastPassList;
    }

    public final String getFulllink() {
        return this.fulllink;
    }

    public final String getFulllinkTitle() {
        return this.fulllinkTitle;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final List<Premium> getThemeParkList() {
        return this.themeParkList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getToggleOn() {
        return this.toggleOn;
    }

    public final void setDisplayNumber(Integer num) {
        this.displayNumber = num;
    }

    public final void setFastPassList(List<Premium> list) {
        this.fastPassList = list;
    }

    public final void setFulllink(String str) {
        this.fulllink = str;
    }

    public final void setFulllinkTitle(String str) {
        this.fulllinkTitle = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setThemeParkList(List<Premium> list) {
        this.themeParkList = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToggleOn(Boolean bool) {
        this.toggleOn = bool;
    }

    public String toString() {
        List<Premium> list = this.fastPassList;
        List<Premium> list2 = this.themeParkList;
        StringBuilder sb = new StringBuilder();
        sb.append(list);
        sb.append(list2);
        return sb.toString();
    }
}
