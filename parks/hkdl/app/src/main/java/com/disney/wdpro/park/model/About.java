package com.disney.wdpro.park.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001DBµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0016HÆ\u0003J·\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006E"}, d2 = {"Lcom/disney/wdpro/park/model/About;", "Ljava/io/Serializable;", "header", "Lcom/disney/wdpro/facility/model/TextProperties;", "privacyAndLegal", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal;", "icon", "", "appName", "versionLabel", "buildLabel", "copyright", "note", "feedback", "links", "", "Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "blockoutLink", "feedbackCta", "contactUs", "Lcom/disney/wdpro/park/model/ContactUs;", "analytics", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "<init>", "(Lcom/disney/wdpro/facility/model/TextProperties;Lcom/disney/wdpro/park/model/About$PrivacyAndLegal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;Lcom/disney/wdpro/park/model/ContactUs;Lcom/disney/wdpro/facility/model/DynamicAnalytics;)V", "getHeader", "()Lcom/disney/wdpro/facility/model/TextProperties;", "getPrivacyAndLegal", "()Lcom/disney/wdpro/park/model/About$PrivacyAndLegal;", "getIcon", "()Ljava/lang/String;", "getAppName", "getVersionLabel", "getBuildLabel", "getCopyright", "getNote", "getFeedback", "getLinks", "()Ljava/util/List;", "getBlockoutLink", "()Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "getFeedbackCta", "getContactUs", "()Lcom/disney/wdpro/park/model/ContactUs;", "getAnalytics", "()Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "PrivacyAndLegal", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class About implements Serializable {
    public static final int $stable = 8;
    private final DynamicAnalytics analytics;
    private final String appName;
    private final LinkToAccountRowItem blockoutLink;
    private final String buildLabel;
    private final ContactUs contactUs;
    private final String copyright;
    private final String feedback;
    private final LinkToAccountRowItem feedbackCta;
    private final TextProperties header;
    private final String icon;
    private final List<LinkToAccountRowItem> links;
    private final String note;
    private final PrivacyAndLegal privacyAndLegal;
    private final String versionLabel;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/model/About$PrivacyAndLegal;", "", "title", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;", "items", "", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;", "<init>", "(Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;", "getItems", "()Ljava/util/List;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "Title", "Item", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PrivacyAndLegal {
        public static final int $stable = 8;
        private final List<Item> items;
        private final Title title;

        @JsonIgnoreProperties(ignoreUnknown = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB7\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;", "Ljava/io/Serializable;", "id", "", "title", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;", "url", "analytics", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item$Analytics;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;Ljava/lang/String;Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item$Analytics;)V", "getId", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;", "getUrl", "getAnalytics", "()Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item$Analytics;", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Analytics", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Item implements Serializable {
            public static final int $stable = 8;
            private final Analytics analytics;
            private final String id;
            private final Title title;
            private final String url;

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item$Analytics;", "Ljava/io/Serializable;", "action", "", "data", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getAction", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Analytics implements Serializable {
                public static final int $stable = 8;
                private final String action;
                private final Map<String, String> data;

                /* JADX WARN: Multi-variable type inference failed */
                public Analytics() {
                    this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, Map map, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = analytics.action;
                    }
                    if ((i & 2) != 0) {
                        map = analytics.data;
                    }
                    return analytics.copy(str, map);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAction() {
                    return this.action;
                }

                public final Map<String, String> component2() {
                    return this.data;
                }

                public final Analytics copy(@JsonProperty("action") String action, @JsonProperty("data") Map<String, String> data) {
                    return new Analytics(action, data);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Analytics)) {
                        return false;
                    }
                    Analytics analytics = (Analytics) other;
                    return Intrinsics.areEqual(this.action, analytics.action) && Intrinsics.areEqual(this.data, analytics.data);
                }

                public final String getAction() {
                    return this.action;
                }

                public final Map<String, String> getData() {
                    return this.data;
                }

                public int hashCode() {
                    String str = this.action;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    Map<String, String> map = this.data;
                    return iHashCode + (map != null ? map.hashCode() : 0);
                }

                public String toString() {
                    return "Analytics(action=" + this.action + ", data=" + this.data + ")";
                }

                public Analytics(@JsonProperty("action") String str, @JsonProperty("data") Map<String, String> map) {
                    this.action = str;
                    this.data = map;
                }

                public /* synthetic */ Analytics(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map);
                }
            }

            public Item() {
                this(null, null, null, null, 15, null);
            }

            public static /* synthetic */ Item copy$default(Item item, String str, Title title, String str2, Analytics analytics, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = item.id;
                }
                if ((i & 2) != 0) {
                    title = item.title;
                }
                if ((i & 4) != 0) {
                    str2 = item.url;
                }
                if ((i & 8) != 0) {
                    analytics = item.analytics;
                }
                return item.copy(str, title, str2, analytics);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Title getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Analytics getAnalytics() {
                return this.analytics;
            }

            public final Item copy(@JsonProperty("id") String id, @JsonProperty("title") Title title, @JsonProperty("url") String url, @JsonProperty("analytics") Analytics analytics) {
                return new Item(id, title, url, analytics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item)) {
                    return false;
                }
                Item item = (Item) other;
                return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.url, item.url) && Intrinsics.areEqual(this.analytics, item.analytics);
            }

            public final Analytics getAnalytics() {
                return this.analytics;
            }

            public final String getId() {
                return this.id;
            }

            public final Title getTitle() {
                return this.title;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Title title = this.title;
                int iHashCode2 = (iHashCode + (title == null ? 0 : title.hashCode())) * 31;
                String str2 = this.url;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Analytics analytics = this.analytics;
                return iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
            }

            public String toString() {
                return "Item(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", analytics=" + this.analytics + ")";
            }

            public Item(@JsonProperty("id") String str, @JsonProperty("title") Title title, @JsonProperty("url") String str2, @JsonProperty("analytics") Analytics analytics) {
                this.id = str;
                this.title = title;
                this.url = str2;
                this.analytics = analytics;
            }

            public /* synthetic */ Item(String str, Title title, String str2, Analytics analytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : title, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : analytics);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Title;", "", "text", "", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibility", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Title {
            public static final int $stable = 0;
            private final String accessibility;
            private final String text;

            /* JADX WARN: Illegal instructions before constructor call */
            public Title() {
                String str = null;
                this(str, str, 3, str);
            }

            public static /* synthetic */ Title copy$default(Title title, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = title.text;
                }
                if ((i & 2) != 0) {
                    str2 = title.accessibility;
                }
                return title.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessibility() {
                return this.accessibility;
            }

            public final Title copy(String text, String accessibility) {
                return new Title(text, accessibility);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Title)) {
                    return false;
                }
                Title title = (Title) other;
                return Intrinsics.areEqual(this.text, title.text) && Intrinsics.areEqual(this.accessibility, title.accessibility);
            }

            public final String getAccessibility() {
                return this.accessibility;
            }

            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                String str = this.text;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.accessibility;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Title(text=" + this.text + ", accessibility=" + this.accessibility + ")";
            }

            public Title(String str, String str2) {
                this.text = str;
                this.accessibility = str2;
            }

            public /* synthetic */ Title(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PrivacyAndLegal() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrivacyAndLegal copy$default(PrivacyAndLegal privacyAndLegal, Title title, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                title = privacyAndLegal.title;
            }
            if ((i & 2) != 0) {
                list = privacyAndLegal.items;
            }
            return privacyAndLegal.copy(title, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public final List<Item> component2() {
            return this.items;
        }

        public final PrivacyAndLegal copy(Title title, List<Item> items) {
            return new PrivacyAndLegal(title, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrivacyAndLegal)) {
                return false;
            }
            PrivacyAndLegal privacyAndLegal = (PrivacyAndLegal) other;
            return Intrinsics.areEqual(this.title, privacyAndLegal.title) && Intrinsics.areEqual(this.items, privacyAndLegal.items);
        }

        public final List<Item> getItems() {
            return this.items;
        }

        public final Title getTitle() {
            return this.title;
        }

        public int hashCode() {
            Title title = this.title;
            int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
            List<Item> list = this.items;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "PrivacyAndLegal(title=" + this.title + ", items=" + this.items + ")";
        }

        public PrivacyAndLegal(Title title, List<Item> list) {
            this.title = title;
            this.items = list;
        }

        public /* synthetic */ PrivacyAndLegal(Title title, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : title, (i & 2) != 0 ? null : list);
        }
    }

    public About() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextProperties getHeader() {
        return this.header;
    }

    public final List<LinkToAccountRowItem> component10() {
        return this.links;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LinkToAccountRowItem getBlockoutLink() {
        return this.blockoutLink;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LinkToAccountRowItem getFeedbackCta() {
        return this.feedbackCta;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ContactUs getContactUs() {
        return this.contactUs;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PrivacyAndLegal getPrivacyAndLegal() {
        return this.privacyAndLegal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersionLabel() {
        return this.versionLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBuildLabel() {
        return this.buildLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCopyright() {
        return this.copyright;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFeedback() {
        return this.feedback;
    }

    public final About copy(TextProperties header, PrivacyAndLegal privacyAndLegal, String icon, String appName, String versionLabel, String buildLabel, String copyright, String note, String feedback, List<? extends LinkToAccountRowItem> links, LinkToAccountRowItem blockoutLink, LinkToAccountRowItem feedbackCta, ContactUs contactUs, DynamicAnalytics analytics) {
        return new About(header, privacyAndLegal, icon, appName, versionLabel, buildLabel, copyright, note, feedback, links, blockoutLink, feedbackCta, contactUs, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof About)) {
            return false;
        }
        About about = (About) other;
        return Intrinsics.areEqual(this.header, about.header) && Intrinsics.areEqual(this.privacyAndLegal, about.privacyAndLegal) && Intrinsics.areEqual(this.icon, about.icon) && Intrinsics.areEqual(this.appName, about.appName) && Intrinsics.areEqual(this.versionLabel, about.versionLabel) && Intrinsics.areEqual(this.buildLabel, about.buildLabel) && Intrinsics.areEqual(this.copyright, about.copyright) && Intrinsics.areEqual(this.note, about.note) && Intrinsics.areEqual(this.feedback, about.feedback) && Intrinsics.areEqual(this.links, about.links) && Intrinsics.areEqual(this.blockoutLink, about.blockoutLink) && Intrinsics.areEqual(this.feedbackCta, about.feedbackCta) && Intrinsics.areEqual(this.contactUs, about.contactUs) && Intrinsics.areEqual(this.analytics, about.analytics);
    }

    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final LinkToAccountRowItem getBlockoutLink() {
        return this.blockoutLink;
    }

    public final String getBuildLabel() {
        return this.buildLabel;
    }

    public final ContactUs getContactUs() {
        return this.contactUs;
    }

    public final String getCopyright() {
        return this.copyright;
    }

    public final String getFeedback() {
        return this.feedback;
    }

    public final LinkToAccountRowItem getFeedbackCta() {
        return this.feedbackCta;
    }

    public final TextProperties getHeader() {
        return this.header;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List<LinkToAccountRowItem> getLinks() {
        return this.links;
    }

    public final String getNote() {
        return this.note;
    }

    public final PrivacyAndLegal getPrivacyAndLegal() {
        return this.privacyAndLegal;
    }

    public final String getVersionLabel() {
        return this.versionLabel;
    }

    public int hashCode() {
        TextProperties textProperties = this.header;
        int iHashCode = (textProperties == null ? 0 : textProperties.hashCode()) * 31;
        PrivacyAndLegal privacyAndLegal = this.privacyAndLegal;
        int iHashCode2 = (iHashCode + (privacyAndLegal == null ? 0 : privacyAndLegal.hashCode())) * 31;
        String str = this.icon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.versionLabel;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buildLabel;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.copyright;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.note;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.feedback;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<LinkToAccountRowItem> list = this.links;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        LinkToAccountRowItem linkToAccountRowItem = this.blockoutLink;
        int iHashCode11 = (iHashCode10 + (linkToAccountRowItem == null ? 0 : linkToAccountRowItem.hashCode())) * 31;
        LinkToAccountRowItem linkToAccountRowItem2 = this.feedbackCta;
        int iHashCode12 = (iHashCode11 + (linkToAccountRowItem2 == null ? 0 : linkToAccountRowItem2.hashCode())) * 31;
        ContactUs contactUs = this.contactUs;
        int iHashCode13 = (iHashCode12 + (contactUs == null ? 0 : contactUs.hashCode())) * 31;
        DynamicAnalytics dynamicAnalytics = this.analytics;
        return iHashCode13 + (dynamicAnalytics != null ? dynamicAnalytics.hashCode() : 0);
    }

    public String toString() {
        return "About(header=" + this.header + ", privacyAndLegal=" + this.privacyAndLegal + ", icon=" + this.icon + ", appName=" + this.appName + ", versionLabel=" + this.versionLabel + ", buildLabel=" + this.buildLabel + ", copyright=" + this.copyright + ", note=" + this.note + ", feedback=" + this.feedback + ", links=" + this.links + ", blockoutLink=" + this.blockoutLink + ", feedbackCta=" + this.feedbackCta + ", contactUs=" + this.contactUs + ", analytics=" + this.analytics + ")";
    }

    public About(TextProperties textProperties, PrivacyAndLegal privacyAndLegal, String str, String str2, String str3, String str4, String str5, String str6, String str7, List<? extends LinkToAccountRowItem> list, LinkToAccountRowItem linkToAccountRowItem, LinkToAccountRowItem linkToAccountRowItem2, ContactUs contactUs, DynamicAnalytics dynamicAnalytics) {
        this.header = textProperties;
        this.privacyAndLegal = privacyAndLegal;
        this.icon = str;
        this.appName = str2;
        this.versionLabel = str3;
        this.buildLabel = str4;
        this.copyright = str5;
        this.note = str6;
        this.feedback = str7;
        this.links = list;
        this.blockoutLink = linkToAccountRowItem;
        this.feedbackCta = linkToAccountRowItem2;
        this.contactUs = contactUs;
        this.analytics = dynamicAnalytics;
    }

    public /* synthetic */ About(TextProperties textProperties, PrivacyAndLegal privacyAndLegal, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, LinkToAccountRowItem linkToAccountRowItem, LinkToAccountRowItem linkToAccountRowItem2, ContactUs contactUs, DynamicAnalytics dynamicAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : textProperties, (i & 2) != 0 ? null : privacyAndLegal, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : list, (i & 1024) != 0 ? null : linkToAccountRowItem, (i & 2048) != 0 ? null : linkToAccountRowItem2, (i & 4096) != 0 ? null : contactUs, (i & 8192) != 0 ? null : dynamicAnalytics);
    }
}
