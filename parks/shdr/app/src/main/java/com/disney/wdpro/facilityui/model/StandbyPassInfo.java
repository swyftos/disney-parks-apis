package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.model.DSP;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010#\u001a\u00020\fH\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facilityui/model/StandbyPassInfo;", "Ljava/io/Serializable;", "<init>", "()V", "toggleOn", "", "getToggleOn", "()Ljava/lang/Boolean;", "setToggleOn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "icon", "getIcon", "setIcon", "subTitle", "getSubTitle", "setSubTitle", "disneyStandbyPass", "Lcom/disney/wdpro/facility/model/DSP;", "getDisneyStandbyPass", "()Lcom/disney/wdpro/facility/model/DSP;", "setDisneyStandbyPass", "(Lcom/disney/wdpro/facility/model/DSP;)V", "nextAvailableInventory", "Lcom/disney/wdpro/facilityui/model/Inventory;", "getNextAvailableInventory", "()Lcom/disney/wdpro/facilityui/model/Inventory;", "setNextAvailableInventory", "(Lcom/disney/wdpro/facilityui/model/Inventory;)V", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StandbyPassInfo implements Serializable {

    @SerializedName("DisneyStandbyPass")
    private DSP disneyStandbyPass;

    @SerializedName("NextAvailableInventory")
    private Inventory nextAvailableInventory;
    private Boolean toggleOn = Boolean.TRUE;
    private String title = "";
    private String icon = "";
    private String subTitle = "";

    public final DSP getDisneyStandbyPass() {
        return this.disneyStandbyPass;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Inventory getNextAvailableInventory() {
        return this.nextAvailableInventory;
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

    public final void setDisneyStandbyPass(DSP dsp) {
        this.disneyStandbyPass = dsp;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setNextAvailableInventory(Inventory inventory) {
        this.nextAvailableInventory = inventory;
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
        DSP dsp = this.disneyStandbyPass;
        Inventory inventory = this.nextAvailableInventory;
        StringBuilder sb = new StringBuilder();
        sb.append(dsp);
        sb.append(inventory);
        return sb.toString();
    }
}
