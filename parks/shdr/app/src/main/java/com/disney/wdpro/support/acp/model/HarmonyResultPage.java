package com.disney.wdpro.support.acp.model;

import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyResultPage;", "Ljava/io/Serializable;", "<init>", "()V", "listHeaderImage", "", "getListHeaderImage", "()Ljava/lang/String;", "estageTitle", "getEstageTitle", "voucherPageTitle", "getVoucherPageTitle", "voucherQRcodeGuide", "getVoucherQRcodeGuide", UIProperty.backgroundImage, "getBackgroundImage", "historyBackgroundImage", "getHistoryBackgroundImage", "listHeaderImageThumb", "getListHeaderImageThumb", "backgroundImageThumb", "getBackgroundImageThumb", "termConditionTitle", "getTermConditionTitle", "reasonCodesShowTimeSlot", "", "getReasonCodesShowTimeSlot", "()Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyResultPage implements Serializable {
    private final String listHeaderImage = "";
    private final String estageTitle = "";
    private final String voucherPageTitle = "";
    private final String voucherQRcodeGuide = "";
    private final String backgroundImage = "";

    @SerializedName("historyPageBackgroundImage")
    private final String historyBackgroundImage = "";
    private final String listHeaderImageThumb = "";
    private final String backgroundImageThumb = "";
    private final String termConditionTitle = "";
    private final List<String> reasonCodesShowTimeSlot = CollectionsKt.emptyList();

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getBackgroundImageThumb() {
        return this.backgroundImageThumb;
    }

    public final String getEstageTitle() {
        return this.estageTitle;
    }

    public final String getHistoryBackgroundImage() {
        return this.historyBackgroundImage;
    }

    public final String getListHeaderImage() {
        return this.listHeaderImage;
    }

    public final String getListHeaderImageThumb() {
        return this.listHeaderImageThumb;
    }

    public final List<String> getReasonCodesShowTimeSlot() {
        return this.reasonCodesShowTimeSlot;
    }

    public final String getTermConditionTitle() {
        return this.termConditionTitle;
    }

    public final String getVoucherPageTitle() {
        return this.voucherPageTitle;
    }

    public final String getVoucherQRcodeGuide() {
        return this.voucherQRcodeGuide;
    }
}
