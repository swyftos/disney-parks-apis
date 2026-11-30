package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003JQ\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "Ljava/io/Serializable;", "requestPartyId", "", "prizeCode", "prizeResults", "", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "partyMembers", "Lcom/disney/wdpro/smed_ui/service/model/PartyMemberBean;", "createTime", "isTitle", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getRequestPartyId", "()Ljava/lang/String;", "setRequestPartyId", "(Ljava/lang/String;)V", "getPrizeCode", "setPrizeCode", "getPrizeResults", "()Ljava/util/List;", "setPrizeResults", "(Ljava/util/List;)V", "getPartyMembers", "setPartyMembers", "getCreateTime", "setCreateTime", "()Z", "setTitle", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrizeAndPartyData implements Serializable {
    private String createTime;
    private boolean isTitle;
    private List<PartyMemberBean> partyMembers;
    private String prizeCode;
    private List<LuckyDrawPrizeBean> prizeResults;
    private String requestPartyId;

    public PrizeAndPartyData(String requestPartyId, String prizeCode, List<LuckyDrawPrizeBean> prizeResults, List<PartyMemberBean> partyMembers, String createTime, boolean z) {
        Intrinsics.checkNotNullParameter(requestPartyId, "requestPartyId");
        Intrinsics.checkNotNullParameter(prizeCode, "prizeCode");
        Intrinsics.checkNotNullParameter(prizeResults, "prizeResults");
        Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        this.requestPartyId = requestPartyId;
        this.prizeCode = prizeCode;
        this.prizeResults = prizeResults;
        this.partyMembers = partyMembers;
        this.createTime = createTime;
        this.isTitle = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrizeAndPartyData copy$default(PrizeAndPartyData prizeAndPartyData, String str, String str2, List list, List list2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = prizeAndPartyData.requestPartyId;
        }
        if ((i & 2) != 0) {
            str2 = prizeAndPartyData.prizeCode;
        }
        if ((i & 4) != 0) {
            list = prizeAndPartyData.prizeResults;
        }
        if ((i & 8) != 0) {
            list2 = prizeAndPartyData.partyMembers;
        }
        if ((i & 16) != 0) {
            str3 = prizeAndPartyData.createTime;
        }
        if ((i & 32) != 0) {
            z = prizeAndPartyData.isTitle;
        }
        String str4 = str3;
        boolean z2 = z;
        return prizeAndPartyData.copy(str, str2, list, list2, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestPartyId() {
        return this.requestPartyId;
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
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsTitle() {
        return this.isTitle;
    }

    public final PrizeAndPartyData copy(String requestPartyId, String prizeCode, List<LuckyDrawPrizeBean> prizeResults, List<PartyMemberBean> partyMembers, String createTime, boolean isTitle) {
        Intrinsics.checkNotNullParameter(requestPartyId, "requestPartyId");
        Intrinsics.checkNotNullParameter(prizeCode, "prizeCode");
        Intrinsics.checkNotNullParameter(prizeResults, "prizeResults");
        Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        return new PrizeAndPartyData(requestPartyId, prizeCode, prizeResults, partyMembers, createTime, isTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrizeAndPartyData)) {
            return false;
        }
        PrizeAndPartyData prizeAndPartyData = (PrizeAndPartyData) other;
        return Intrinsics.areEqual(this.requestPartyId, prizeAndPartyData.requestPartyId) && Intrinsics.areEqual(this.prizeCode, prizeAndPartyData.prizeCode) && Intrinsics.areEqual(this.prizeResults, prizeAndPartyData.prizeResults) && Intrinsics.areEqual(this.partyMembers, prizeAndPartyData.partyMembers) && Intrinsics.areEqual(this.createTime, prizeAndPartyData.createTime) && this.isTitle == prizeAndPartyData.isTitle;
    }

    public final String getCreateTime() {
        return this.createTime;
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

    public final String getRequestPartyId() {
        return this.requestPartyId;
    }

    public int hashCode() {
        return (((((((((this.requestPartyId.hashCode() * 31) + this.prizeCode.hashCode()) * 31) + this.prizeResults.hashCode()) * 31) + this.partyMembers.hashCode()) * 31) + this.createTime.hashCode()) * 31) + Boolean.hashCode(this.isTitle);
    }

    public final boolean isTitle() {
        return this.isTitle;
    }

    public final void setCreateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTime = str;
    }

    public final void setPartyMembers(List<PartyMemberBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partyMembers = list;
    }

    public final void setPrizeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeCode = str;
    }

    public final void setPrizeResults(List<LuckyDrawPrizeBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prizeResults = list;
    }

    public final void setRequestPartyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPartyId = str;
    }

    public final void setTitle(boolean z) {
        this.isTitle = z;
    }

    public String toString() {
        return "PrizeAndPartyData(requestPartyId=" + this.requestPartyId + ", prizeCode=" + this.prizeCode + ", prizeResults=" + this.prizeResults + ", partyMembers=" + this.partyMembers + ", createTime=" + this.createTime + ", isTitle=" + this.isTitle + ")";
    }
}
