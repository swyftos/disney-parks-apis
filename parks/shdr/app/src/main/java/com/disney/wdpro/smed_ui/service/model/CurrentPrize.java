package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b>\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010q\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010r\u001a\u00020X2\b\u0010s\u001a\u0004\u0018\u00010tHÖ\u0003J\t\u0010u\u001a\u00020\u0019HÖ\u0001J\t\u0010v\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001a\u0010$\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001a\u0010'\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010\u0014R\u001a\u0010*\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014R\u001a\u0010-\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010\u0014R\u001a\u00100\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0012\"\u0004\b2\u0010\u0014R\u001a\u00103\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u0010\u0014R\u001a\u00106\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0012\"\u0004\b8\u0010\u0014R\u001a\u00109\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0012\"\u0004\b;\u0010\u0014R\u001a\u0010<\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0012\"\u0004\b>\u0010\u0014R\u001a\u0010?\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0012\"\u0004\bA\u0010\u0014R\u001a\u0010B\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0012\"\u0004\bD\u0010\u0014R\u001a\u0010E\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0012\"\u0004\bG\u0010\u0014R\u001a\u0010H\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0012\"\u0004\bJ\u0010\u0014R\u001a\u0010K\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0012\"\u0004\bM\u0010\u0014R\u001a\u0010N\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0012\"\u0004\bP\u0010\u0014R\u001a\u0010Q\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0012\"\u0004\bS\u0010\u0014R\u001a\u0010T\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0012\"\u0004\bV\u0010\u0014R\u001a\u0010W\u001a\u00020XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0012\"\u0004\b^\u0010\u0014R\u001a\u0010_\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u001b\"\u0004\ba\u0010\u001dR\u001a\u0010b\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0012\"\u0004\bd\u0010\u0014R\u001c\u0010e\u001a\u0004\u0018\u00010fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010k\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\n\"\u0004\bn\u0010\f¨\u0006w"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/CurrentPrize;", "Ljava/io/Serializable;", "partyGuests", "", "Lcom/disney/wdpro/smed_ui/service/model/PartyGuest;", "experiences", "Lcom/disney/wdpro/smed_ui/service/model/Experience;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPartyGuests", "()Ljava/util/List;", "setPartyGuests", "(Ljava/util/List;)V", "getExperiences", "setExperiences", "entitlementType", "", "getEntitlementType", "()Ljava/lang/String;", "setEntitlementType", "(Ljava/lang/String;)V", "reason", "getReason", "setReason", "usesAllowed", "", "getUsesAllowed", "()I", "setUsesAllowed", "(I)V", "startDateTime", "getStartDateTime", "setStartDateTime", "endDateTime", "getEndDateTime", "setEndDateTime", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "getVid", "setVid", "prizeCategory", "getPrizeCategory", "setPrizeCategory", "prizeType", "getPrizeType", "setPrizeType", "downloadUrl", "getDownloadUrl", "setDownloadUrl", "name", "getName", "setName", "icon", "getIcon", "setIcon", "largeImage", "getLargeImage", "setLargeImage", "startDate", "getStartDate", "setStartDate", "endDate", "getEndDate", "setEndDate", "status", "getStatus", "setStatus", "termTitle", "getTermTitle", "setTermTitle", "term", "getTerm", "setTerm", Constant.START_TIME, "getStartTime", "setStartTime", "endTime", "getEndTime", "setEndTime", "prizeCode", "getPrizeCode", "setPrizeCode", "createTime", "getCreateTime", "setCreateTime", "ticketName", "getTicketName", "setTicketName", "isTitle", "", "()Z", "setTitle", "(Z)V", "recordDate", "getRecordDate", "setRecordDate", "partySize", "getPartySize", "setPartySize", "sku", "getSku", "setSku", "qrcodeConfig", "Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "getQrcodeConfig", "()Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "setQrcodeConfig", "(Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;)V", "partyMemberList", "Lcom/disney/wdpro/smed_ui/service/model/PartyMemberBean;", "getPartyMemberList", "setPartyMemberList", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CurrentPrize implements Serializable {
    private String createTime;
    private String downloadUrl;
    private String endDate;
    private String endDateTime;
    private String endTime;
    private String entitlementType;
    private List<Experience> experiences;
    private String icon;
    private boolean isTitle;
    private String largeImage;
    private String name;
    private List<PartyGuest> partyGuests;
    private List<PartyMemberBean> partyMemberList;
    private int partySize;
    private String prizeCategory;
    private String prizeCode;
    private String prizeType;
    private SmedQrcodeConfig qrcodeConfig;
    private String reason;
    private String recordDate;
    private String sku;
    private String startDate;
    private String startDateTime;
    private String startTime;
    private String status;
    private String term;
    private String termTitle;
    private String ticketName;
    private int usesAllowed;
    private String vid;

    public CurrentPrize(List<PartyGuest> partyGuests, List<Experience> experiences) {
        Intrinsics.checkNotNullParameter(partyGuests, "partyGuests");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        this.partyGuests = partyGuests;
        this.experiences = experiences;
        this.entitlementType = "";
        this.reason = "";
        this.startDateTime = "";
        this.endDateTime = "";
        this.vid = "";
        this.prizeCategory = "";
        this.prizeType = "";
        this.downloadUrl = "";
        this.name = "";
        this.icon = "";
        this.largeImage = "";
        this.startDate = "";
        this.endDate = "";
        this.status = "";
        this.termTitle = "";
        this.term = "";
        this.startTime = "";
        this.endTime = "";
        this.prizeCode = "";
        this.createTime = "";
        this.ticketName = "";
        this.recordDate = "";
        this.sku = "";
        this.partyMemberList = CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CurrentPrize copy$default(CurrentPrize currentPrize, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = currentPrize.partyGuests;
        }
        if ((i & 2) != 0) {
            list2 = currentPrize.experiences;
        }
        return currentPrize.copy(list, list2);
    }

    public final List<PartyGuest> component1() {
        return this.partyGuests;
    }

    public final List<Experience> component2() {
        return this.experiences;
    }

    public final CurrentPrize copy(List<PartyGuest> partyGuests, List<Experience> experiences) {
        Intrinsics.checkNotNullParameter(partyGuests, "partyGuests");
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        return new CurrentPrize(partyGuests, experiences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentPrize)) {
            return false;
        }
        CurrentPrize currentPrize = (CurrentPrize) other;
        return Intrinsics.areEqual(this.partyGuests, currentPrize.partyGuests) && Intrinsics.areEqual(this.experiences, currentPrize.experiences);
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getEndDateTime() {
        return this.endDateTime;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getEntitlementType() {
        return this.entitlementType;
    }

    public final List<Experience> getExperiences() {
        return this.experiences;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLargeImage() {
        return this.largeImage;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PartyGuest> getPartyGuests() {
        return this.partyGuests;
    }

    public final List<PartyMemberBean> getPartyMemberList() {
        return this.partyMemberList;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    public final String getPrizeCategory() {
        return this.prizeCategory;
    }

    public final String getPrizeCode() {
        return this.prizeCode;
    }

    public final String getPrizeType() {
        return this.prizeType;
    }

    public final SmedQrcodeConfig getQrcodeConfig() {
        return this.qrcodeConfig;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getRecordDate() {
        return this.recordDate;
    }

    public final String getSku() {
        return this.sku;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTerm() {
        return this.term;
    }

    public final String getTermTitle() {
        return this.termTitle;
    }

    public final String getTicketName() {
        return this.ticketName;
    }

    public final int getUsesAllowed() {
        return this.usesAllowed;
    }

    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        return (this.partyGuests.hashCode() * 31) + this.experiences.hashCode();
    }

    /* JADX INFO: renamed from: isTitle, reason: from getter */
    public final boolean getIsTitle() {
        return this.isTitle;
    }

    public final void setCreateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTime = str;
    }

    public final void setDownloadUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadUrl = str;
    }

    public final void setEndDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDate = str;
    }

    public final void setEndDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDateTime = str;
    }

    public final void setEndTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endTime = str;
    }

    public final void setEntitlementType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementType = str;
    }

    public final void setExperiences(List<Experience> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.experiences = list;
    }

    public final void setIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.icon = str;
    }

    public final void setLargeImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.largeImage = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPartyGuests(List<PartyGuest> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partyGuests = list;
    }

    public final void setPartyMemberList(List<PartyMemberBean> list) {
        this.partyMemberList = list;
    }

    public final void setPartySize(int i) {
        this.partySize = i;
    }

    public final void setPrizeCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeCategory = str;
    }

    public final void setPrizeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeCode = str;
    }

    public final void setPrizeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeType = str;
    }

    public final void setQrcodeConfig(SmedQrcodeConfig smedQrcodeConfig) {
        this.qrcodeConfig = smedQrcodeConfig;
    }

    public final void setReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reason = str;
    }

    public final void setRecordDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordDate = str;
    }

    public final void setSku(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    public final void setStartDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startDate = str;
    }

    public final void setStartDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startDateTime = str;
    }

    public final void setStartTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startTime = str;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setTerm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.term = str;
    }

    public final void setTermTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termTitle = str;
    }

    public final void setTicketName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketName = str;
    }

    public final void setTitle(boolean z) {
        this.isTitle = z;
    }

    public final void setUsesAllowed(int i) {
        this.usesAllowed = i;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public String toString() {
        return "CurrentPrize(partyGuests=" + this.partyGuests + ", experiences=" + this.experiences + ")";
    }
}
