package com.disney.wdpro.facilityui.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/model/NearbyInfo;", "Ljava/io/Serializable;", "<init>", "()V", "toggleOn", "", "getToggleOn", "()Ljava/lang/Boolean;", "setToggleOn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "facilities", "", "Lcom/disney/wdpro/facilityui/model/NearbyFacility;", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NearbyInfo implements Serializable {
    private List<? extends NearbyFacility> facilities;
    private Boolean toggleOn = Boolean.TRUE;
    private String title = "";

    public final List<NearbyFacility> getFacilities() {
        return this.facilities;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getToggleOn() {
        return this.toggleOn;
    }

    public final void setFacilities(List<? extends NearbyFacility> list) {
        this.facilities = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToggleOn(Boolean bool) {
        this.toggleOn = bool;
    }
}
