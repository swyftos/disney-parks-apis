package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.finder.BaymaxTabViewModel;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003JG\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawHistoryData;", "Ljava/io/Serializable;", BaymaxTabViewModel.STATE_CURRENT_TAB, "Lcom/disney/wdpro/smed_ui/service/model/CurrentHistoryData;", "past", "", "Lcom/disney/wdpro/smed_ui/service/model/PastHistoryData;", "qrcodeConfig", "Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "magicPassImportantInformation", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/smed_ui/service/model/HarmonyImportantInformationData;", "<init>", "(Lcom/disney/wdpro/smed_ui/service/model/CurrentHistoryData;Ljava/util/List;Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;Ljava/util/HashMap;)V", "getCurrent", "()Lcom/disney/wdpro/smed_ui/service/model/CurrentHistoryData;", "setCurrent", "(Lcom/disney/wdpro/smed_ui/service/model/CurrentHistoryData;)V", "getPast", "()Ljava/util/List;", "setPast", "(Ljava/util/List;)V", "getQrcodeConfig", "()Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "setQrcodeConfig", "(Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;)V", "getMagicPassImportantInformation", "()Ljava/util/HashMap;", "setMagicPassImportantInformation", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyDrawHistoryData implements Serializable {
    private CurrentHistoryData current;
    private HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation;
    private List<PastHistoryData> past;
    private SmedQrcodeConfig qrcodeConfig;

    public LuckyDrawHistoryData(CurrentHistoryData current, List<PastHistoryData> list, SmedQrcodeConfig smedQrcodeConfig, HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(magicPassImportantInformation, "magicPassImportantInformation");
        this.current = current;
        this.past = list;
        this.qrcodeConfig = smedQrcodeConfig;
        this.magicPassImportantInformation = magicPassImportantInformation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LuckyDrawHistoryData copy$default(LuckyDrawHistoryData luckyDrawHistoryData, CurrentHistoryData currentHistoryData, List list, SmedQrcodeConfig smedQrcodeConfig, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            currentHistoryData = luckyDrawHistoryData.current;
        }
        if ((i & 2) != 0) {
            list = luckyDrawHistoryData.past;
        }
        if ((i & 4) != 0) {
            smedQrcodeConfig = luckyDrawHistoryData.qrcodeConfig;
        }
        if ((i & 8) != 0) {
            map = luckyDrawHistoryData.magicPassImportantInformation;
        }
        return luckyDrawHistoryData.copy(currentHistoryData, list, smedQrcodeConfig, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CurrentHistoryData getCurrent() {
        return this.current;
    }

    public final List<PastHistoryData> component2() {
        return this.past;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SmedQrcodeConfig getQrcodeConfig() {
        return this.qrcodeConfig;
    }

    public final HashMap<String, HarmonyImportantInformationData> component4() {
        return this.magicPassImportantInformation;
    }

    public final LuckyDrawHistoryData copy(CurrentHistoryData current, List<PastHistoryData> past, SmedQrcodeConfig qrcodeConfig, HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(magicPassImportantInformation, "magicPassImportantInformation");
        return new LuckyDrawHistoryData(current, past, qrcodeConfig, magicPassImportantInformation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuckyDrawHistoryData)) {
            return false;
        }
        LuckyDrawHistoryData luckyDrawHistoryData = (LuckyDrawHistoryData) other;
        return Intrinsics.areEqual(this.current, luckyDrawHistoryData.current) && Intrinsics.areEqual(this.past, luckyDrawHistoryData.past) && Intrinsics.areEqual(this.qrcodeConfig, luckyDrawHistoryData.qrcodeConfig) && Intrinsics.areEqual(this.magicPassImportantInformation, luckyDrawHistoryData.magicPassImportantInformation);
    }

    public final CurrentHistoryData getCurrent() {
        return this.current;
    }

    public final HashMap<String, HarmonyImportantInformationData> getMagicPassImportantInformation() {
        return this.magicPassImportantInformation;
    }

    public final List<PastHistoryData> getPast() {
        return this.past;
    }

    public final SmedQrcodeConfig getQrcodeConfig() {
        return this.qrcodeConfig;
    }

    public int hashCode() {
        int iHashCode = this.current.hashCode() * 31;
        List<PastHistoryData> list = this.past;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SmedQrcodeConfig smedQrcodeConfig = this.qrcodeConfig;
        return ((iHashCode2 + (smedQrcodeConfig != null ? smedQrcodeConfig.hashCode() : 0)) * 31) + this.magicPassImportantInformation.hashCode();
    }

    public final void setCurrent(CurrentHistoryData currentHistoryData) {
        Intrinsics.checkNotNullParameter(currentHistoryData, "<set-?>");
        this.current = currentHistoryData;
    }

    public final void setMagicPassImportantInformation(HashMap<String, HarmonyImportantInformationData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.magicPassImportantInformation = map;
    }

    public final void setPast(List<PastHistoryData> list) {
        this.past = list;
    }

    public final void setQrcodeConfig(SmedQrcodeConfig smedQrcodeConfig) {
        this.qrcodeConfig = smedQrcodeConfig;
    }

    public String toString() {
        return "LuckyDrawHistoryData(current=" + this.current + ", past=" + this.past + ", qrcodeConfig=" + this.qrcodeConfig + ", magicPassImportantInformation=" + this.magicPassImportantInformation + ")";
    }
}
