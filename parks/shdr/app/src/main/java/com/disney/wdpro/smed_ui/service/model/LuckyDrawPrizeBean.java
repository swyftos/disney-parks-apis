package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J¯\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001aR$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006S"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "Ljava/io/Serializable;", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "", "prizeCategory", "prizeType", "name", "status", Constant.START_TIME, "endTime", "iconUrl", "largeImageUrl", "downloadUrl", "recordDate", "termTitle", "term", "ticketName", "sku", "luckyDrawMagicPrizeDetails", "", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getVid", "()Ljava/lang/String;", "setVid", "(Ljava/lang/String;)V", "getPrizeCategory", "setPrizeCategory", "getPrizeType", "setPrizeType", "getName", "setName", "getStatus", "setStatus", "getStartTime", "setStartTime", "getEndTime", "setEndTime", "getIconUrl", "setIconUrl", "getLargeImageUrl", "setLargeImageUrl", "getDownloadUrl", "setDownloadUrl", "getRecordDate", "setRecordDate", "getTermTitle", "setTermTitle", "getTerm", "setTerm", "getTicketName", "setTicketName", "getSku", "setSku", "getLuckyDrawMagicPrizeDetails", "()Ljava/util/List;", "setLuckyDrawMagicPrizeDetails", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LuckyDrawPrizeBean implements Serializable {
    private String downloadUrl;
    private String endTime;
    private String iconUrl;
    private String largeImageUrl;

    @SerializedName("prizes")
    private List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails;
    private String name;
    private String prizeCategory;
    private String prizeType;
    private String recordDate;
    private String sku;
    private String startTime;
    private String status;
    private String term;
    private String termTitle;
    private String ticketName;
    private String vid;

    public LuckyDrawPrizeBean(String vid, String prizeCategory, String prizeType, String name, String status, String startTime, String endTime, String iconUrl, String largeImageUrl, String downloadUrl, String recordDate, String termTitle, String term, String ticketName, String sku, List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(prizeCategory, "prizeCategory");
        Intrinsics.checkNotNullParameter(prizeType, "prizeType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(largeImageUrl, "largeImageUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(termTitle, "termTitle");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(luckyDrawMagicPrizeDetails, "luckyDrawMagicPrizeDetails");
        this.vid = vid;
        this.prizeCategory = prizeCategory;
        this.prizeType = prizeType;
        this.name = name;
        this.status = status;
        this.startTime = startTime;
        this.endTime = endTime;
        this.iconUrl = iconUrl;
        this.largeImageUrl = largeImageUrl;
        this.downloadUrl = downloadUrl;
        this.recordDate = recordDate;
        this.termTitle = termTitle;
        this.term = term;
        this.ticketName = ticketName;
        this.sku = sku;
        this.luckyDrawMagicPrizeDetails = luckyDrawMagicPrizeDetails;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRecordDate() {
        return this.recordDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTermTitle() {
        return this.termTitle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTerm() {
        return this.term;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    public final List<LuckyDrawMagicPrizeDetail> component16() {
        return this.luckyDrawMagicPrizeDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrizeCategory() {
        return this.prizeCategory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrizeType() {
        return this.prizeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLargeImageUrl() {
        return this.largeImageUrl;
    }

    public final LuckyDrawPrizeBean copy(String vid, String prizeCategory, String prizeType, String name, String status, String startTime, String endTime, String iconUrl, String largeImageUrl, String downloadUrl, String recordDate, String termTitle, String term, String ticketName, String sku, List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(prizeCategory, "prizeCategory");
        Intrinsics.checkNotNullParameter(prizeType, "prizeType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(largeImageUrl, "largeImageUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(recordDate, "recordDate");
        Intrinsics.checkNotNullParameter(termTitle, "termTitle");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(luckyDrawMagicPrizeDetails, "luckyDrawMagicPrizeDetails");
        return new LuckyDrawPrizeBean(vid, prizeCategory, prizeType, name, status, startTime, endTime, iconUrl, largeImageUrl, downloadUrl, recordDate, termTitle, term, ticketName, sku, luckyDrawMagicPrizeDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuckyDrawPrizeBean)) {
            return false;
        }
        LuckyDrawPrizeBean luckyDrawPrizeBean = (LuckyDrawPrizeBean) other;
        return Intrinsics.areEqual(this.vid, luckyDrawPrizeBean.vid) && Intrinsics.areEqual(this.prizeCategory, luckyDrawPrizeBean.prizeCategory) && Intrinsics.areEqual(this.prizeType, luckyDrawPrizeBean.prizeType) && Intrinsics.areEqual(this.name, luckyDrawPrizeBean.name) && Intrinsics.areEqual(this.status, luckyDrawPrizeBean.status) && Intrinsics.areEqual(this.startTime, luckyDrawPrizeBean.startTime) && Intrinsics.areEqual(this.endTime, luckyDrawPrizeBean.endTime) && Intrinsics.areEqual(this.iconUrl, luckyDrawPrizeBean.iconUrl) && Intrinsics.areEqual(this.largeImageUrl, luckyDrawPrizeBean.largeImageUrl) && Intrinsics.areEqual(this.downloadUrl, luckyDrawPrizeBean.downloadUrl) && Intrinsics.areEqual(this.recordDate, luckyDrawPrizeBean.recordDate) && Intrinsics.areEqual(this.termTitle, luckyDrawPrizeBean.termTitle) && Intrinsics.areEqual(this.term, luckyDrawPrizeBean.term) && Intrinsics.areEqual(this.ticketName, luckyDrawPrizeBean.ticketName) && Intrinsics.areEqual(this.sku, luckyDrawPrizeBean.sku) && Intrinsics.areEqual(this.luckyDrawMagicPrizeDetails, luckyDrawPrizeBean.luckyDrawMagicPrizeDetails);
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLargeImageUrl() {
        return this.largeImageUrl;
    }

    public final List<LuckyDrawMagicPrizeDetail> getLuckyDrawMagicPrizeDetails() {
        return this.luckyDrawMagicPrizeDetails;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrizeCategory() {
        return this.prizeCategory;
    }

    public final String getPrizeType() {
        return this.prizeType;
    }

    public final String getRecordDate() {
        return this.recordDate;
    }

    public final String getSku() {
        return this.sku;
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

    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.vid.hashCode() * 31) + this.prizeCategory.hashCode()) * 31) + this.prizeType.hashCode()) * 31) + this.name.hashCode()) * 31) + this.status.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + this.largeImageUrl.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.recordDate.hashCode()) * 31) + this.termTitle.hashCode()) * 31) + this.term.hashCode()) * 31) + this.ticketName.hashCode()) * 31) + this.sku.hashCode()) * 31) + this.luckyDrawMagicPrizeDetails.hashCode();
    }

    public final void setDownloadUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadUrl = str;
    }

    public final void setEndTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endTime = str;
    }

    public final void setIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setLargeImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.largeImageUrl = str;
    }

    public final void setLuckyDrawMagicPrizeDetails(List<LuckyDrawMagicPrizeDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.luckyDrawMagicPrizeDetails = list;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPrizeCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeCategory = str;
    }

    public final void setPrizeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeType = str;
    }

    public final void setRecordDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recordDate = str;
    }

    public final void setSku(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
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

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public String toString() {
        return "LuckyDrawPrizeBean(vid=" + this.vid + ", prizeCategory=" + this.prizeCategory + ", prizeType=" + this.prizeType + ", name=" + this.name + ", status=" + this.status + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", iconUrl=" + this.iconUrl + ", largeImageUrl=" + this.largeImageUrl + ", downloadUrl=" + this.downloadUrl + ", recordDate=" + this.recordDate + ", termTitle=" + this.termTitle + ", term=" + this.term + ", ticketName=" + this.ticketName + ", sku=" + this.sku + ", luckyDrawMagicPrizeDetails=" + this.luckyDrawMagicPrizeDetails + ")";
    }
}
