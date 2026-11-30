package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.business.AssembleUpsellDecoder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/model/OldPromotion;", "Ljava/io/Serializable;", "<init>", "()V", "fastPassList", "", "Lcom/disney/wdpro/facilityui/model/Premium;", "getFastPassList", "()Ljava/util/List;", "setFastPassList", "(Ljava/util/List;)V", "themeParkList", "getThemeParkList", "setThemeParkList", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OldPromotion implements Serializable {

    @SerializedName("FastPass")
    private List<Premium> fastPassList;

    @SerializedName(AssembleUpsellDecoder.ASSEMBLE_UPSELL_KEY_THEME_PARK)
    private List<Premium> themeParkList;

    public final List<Premium> getFastPassList() {
        return this.fastPassList;
    }

    public final List<Premium> getThemeParkList() {
        return this.themeParkList;
    }

    public final void setFastPassList(List<Premium> list) {
        this.fastPassList = list;
    }

    public final void setThemeParkList(List<Premium> list) {
        this.themeParkList = list;
    }
}
