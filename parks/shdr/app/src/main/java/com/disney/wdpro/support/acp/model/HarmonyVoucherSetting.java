package com.disney.wdpro.support.acp.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyVoucherSetting;", "Ljava/io/Serializable;", "<init>", "()V", "resultPageCopy", "", "getResultPageCopy", "()Ljava/lang/String;", "cardTitle", "getCardTitle", "storeFacilityIDs", "", "getStoreFacilityIDs", "()Ljava/util/List;", "cardIcon", "getCardIcon", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyVoucherSetting implements Serializable {
    private final String resultPageCopy = "";
    private final String cardTitle = "";
    private final List<String> storeFacilityIDs = CollectionsKt.emptyList();
    private final String cardIcon = "";

    public final String getCardIcon() {
        return this.cardIcon;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final String getResultPageCopy() {
        return this.resultPageCopy;
    }

    public final List<String> getStoreFacilityIDs() {
        return this.storeFacilityIDs;
    }
}
