package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Je\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyResultData;", "Ljava/io/Serializable;", "recordStatus", "", "prizeCode", "prizeResults", "", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "partyMembers", "", "Lcom/disney/wdpro/smed_ui/service/model/PartyMemberBean;", "qrcodeConfig", "Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "magicPassImportantInformation", "Ljava/util/HashMap;", "Lcom/disney/wdpro/smed_ui/service/model/HarmonyImportantInformationData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;Ljava/util/HashMap;)V", "getRecordStatus", "()Ljava/lang/String;", "setRecordStatus", "(Ljava/lang/String;)V", "getPrizeCode", "setPrizeCode", "getPrizeResults", "()Ljava/util/List;", "setPrizeResults", "(Ljava/util/List;)V", "getPartyMembers", "setPartyMembers", "getQrcodeConfig", "()Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "setQrcodeConfig", "(Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;)V", "getMagicPassImportantInformation", "()Ljava/util/HashMap;", "setMagicPassImportantInformation", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyResultData implements Serializable {
    private HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation;
    private List<PartyMemberBean> partyMembers;
    private String prizeCode;
    private List<LuckyDrawPrizeBean> prizeResults;
    private SmedQrcodeConfig qrcodeConfig;
    private String recordStatus;

    public LuckyResultData(String recordStatus, String prizeCode, List<LuckyDrawPrizeBean> list, List<PartyMemberBean> list2, SmedQrcodeConfig smedQrcodeConfig, HashMap<String, HarmonyImportantInformationData> map) {
        Intrinsics.checkNotNullParameter(recordStatus, "recordStatus");
        Intrinsics.checkNotNullParameter(prizeCode, "prizeCode");
        this.recordStatus = recordStatus;
        this.prizeCode = prizeCode;
        this.prizeResults = list;
        this.partyMembers = list2;
        this.qrcodeConfig = smedQrcodeConfig;
        this.magicPassImportantInformation = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LuckyResultData copy$default(LuckyResultData luckyResultData, String str, String str2, List list, List list2, SmedQrcodeConfig smedQrcodeConfig, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = luckyResultData.recordStatus;
        }
        if ((i & 2) != 0) {
            str2 = luckyResultData.prizeCode;
        }
        if ((i & 4) != 0) {
            list = luckyResultData.prizeResults;
        }
        if ((i & 8) != 0) {
            list2 = luckyResultData.partyMembers;
        }
        if ((i & 16) != 0) {
            smedQrcodeConfig = luckyResultData.qrcodeConfig;
        }
        if ((i & 32) != 0) {
            map = luckyResultData.magicPassImportantInformation;
        }
        SmedQrcodeConfig smedQrcodeConfig2 = smedQrcodeConfig;
        HashMap map2 = map;
        return luckyResultData.copy(str, str2, list, list2, smedQrcodeConfig2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecordStatus() {
        return this.recordStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrizeCode() {
        return this.prizeCode;
    }

    public final List<LuckyDrawPrizeBean> component3() {
        return this.prizeResults;
    }

    public final List<PartyMemberBean> component4() {
        return this.partyMembers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SmedQrcodeConfig getQrcodeConfig() {
        return this.qrcodeConfig;
    }

    public final HashMap<String, HarmonyImportantInformationData> component6() {
        return this.magicPassImportantInformation;
    }

    public final LuckyResultData copy(String recordStatus, String prizeCode, List<LuckyDrawPrizeBean> prizeResults, List<PartyMemberBean> partyMembers, SmedQrcodeConfig qrcodeConfig, HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation) {
        Intrinsics.checkNotNullParameter(recordStatus, "recordStatus");
        Intrinsics.checkNotNullParameter(prizeCode, "prizeCode");
        return new LuckyResultData(recordStatus, prizeCode, prizeResults, partyMembers, qrcodeConfig, magicPassImportantInformation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuckyResultData)) {
            return false;
        }
        LuckyResultData luckyResultData = (LuckyResultData) other;
        return Intrinsics.areEqual(this.recordStatus, luckyResultData.recordStatus) && Intrinsics.areEqual(this.prizeCode, luckyResultData.prizeCode) && Intrinsics.areEqual(this.prizeResults, luckyResultData.prizeResults) && Intrinsics.areEqual(this.partyMembers, luckyResultData.partyMembers) && Intrinsics.areEqual(this.qrcodeConfig, luckyResultData.qrcodeConfig) && Intrinsics.areEqual(this.magicPassImportantInformation, luckyResultData.magicPassImportantInformation);
    }

    public final HashMap<String, HarmonyImportantInformationData> getMagicPassImportantInformation() {
        return this.magicPassImportantInformation;
    }

    public final List<PartyMemberBean> getPartyMembers() {
        return this.partyMembers;
    }

    public final String getPrizeCode() {
        return this.prizeCode;
    }

    public final List<LuckyDrawPrizeBean> getPrizeResults() {
        return this.prizeResults;
    }

    public final SmedQrcodeConfig getQrcodeConfig() {
        return this.qrcodeConfig;
    }

    public final String getRecordStatus() {
        return this.recordStatus;
    }

    public int hashCode() {
        int iHashCode = ((this.recordStatus.hashCode() * 31) + this.prizeCode.hashCode()) * 31;
        List<LuckyDrawPrizeBean> list = this.prizeResults;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PartyMemberBean> list2 = this.partyMembers;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SmedQrcodeConfig smedQrcodeConfig = this.qrcodeConfig;
        int iHashCode4 = (iHashCode3 + (smedQrcodeConfig == null ? 0 : smedQrcodeConfig.hashCode())) * 31;
        HashMap<String, HarmonyImportantInformationData> map = this.magicPassImportantInformation;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final void setMagicPassImportantInformation(HashMap<String, HarmonyImportantInformationData> map) {
        this.magicPassImportantInformation = map;
    }

    public final void setPartyMembers(List<PartyMemberBean> list) {
        this.partyMembers = list;
    }

    public final void setPrizeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeCode = str;
    }

    public final void setPrizeResults(List<LuckyDrawPrizeBean> list) {
        this.prizeResults = list;
    }

    public final void setQrcodeConfig(SmedQrcodeConfig smedQrcodeConfig) {
        this.qrcodeConfig = smedQrcodeConfig;
    }

    public final void setRecordStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordStatus = str;
    }

    public String toString() {
        return "LuckyResultData(recordStatus=" + this.recordStatus + ", prizeCode=" + this.prizeCode + ", prizeResults=" + this.prizeResults + ", partyMembers=" + this.partyMembers + ", qrcodeConfig=" + this.qrcodeConfig + ", magicPassImportantInformation=" + this.magicPassImportantInformation + ")";
    }
}
