package com.disney.wdpro.park.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.google.gson.JsonObject;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0003;<=B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0015\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0003J«\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006>"}, d2 = {"Lcom/disney/wdpro/park/model/LobOffersResponse;", "Ljava/io/Serializable;", "moduleId", "", "templateType", "analyticsListValue", "imageRef", "backgroundImageRef", "imageType", "moduleName", "Lcom/disney/wdpro/park/model/LobOffersResponse$Title;", "title", "subtitle", "moduleCta", "Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;", "primaryCta", "secondaryCta", "analyticsData", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/park/model/LobOffersResponse$Title;Lcom/disney/wdpro/park/model/LobOffersResponse$Title;Lcom/disney/wdpro/park/model/LobOffersResponse$Title;Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;Ljava/util/Map;)V", "getModuleId", "()Ljava/lang/String;", "getTemplateType", "getAnalyticsListValue", "getImageRef", "getBackgroundImageRef", "getImageType", "getModuleName", "()Lcom/disney/wdpro/park/model/LobOffersResponse$Title;", "getTitle", "getSubtitle", "getModuleCta", "()Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;", "getPrimaryCta", "getSecondaryCta", "getAnalyticsData", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Companion", "Title", "Cta", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LobOffersResponse implements Serializable {
    private static final long serialVersionUID = 6575758373649792L;
    private final Map<String, String> analyticsData;
    private final String analyticsListValue;
    private final String backgroundImageRef;
    private final String imageRef;
    private final String imageType;
    private final Cta moduleCta;
    private final String moduleId;
    private final Title moduleName;
    private final Cta primaryCta;
    private final Cta secondaryCta;
    private final Title subtitle;
    private final String templateType;
    private final Title title;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0003\u001e\u001f B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/model/LobOffersResponse$Cta;", "Ljava/io/Serializable;", "text", "", "accessibleText", "action", "Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Action;", "analytics", "Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Analytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Action;Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Analytics;)V", "getText", "()Ljava/lang/String;", "getAccessibleText", "getAction", "()Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Action;", "getAnalytics", "()Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Analytics;", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Companion", "Action", "Analytics", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Cta implements Serializable {
        private static final long serialVersionUID = 8085949563265951L;
        private final String accessibleText;
        private final Action action;
        private final Analytics analytics;
        private final String text;
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Action;", "Ljava/io/Serializable;", "uri", "", "content", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getUri", "()Ljava/lang/String;", "getContent", "()Lcom/google/gson/JsonObject;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Action implements Serializable {
            private static final long serialVersionUID = 2884047597691280L;
            private final JsonObject content;
            private final String uri;
            public static final int $stable = 8;

            public Action(String str, JsonObject jsonObject) {
                this.uri = str;
                this.content = jsonObject;
            }

            public static /* synthetic */ Action copy$default(Action action, String str, JsonObject jsonObject, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = action.uri;
                }
                if ((i & 2) != 0) {
                    jsonObject = action.content;
                }
                return action.copy(str, jsonObject);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final JsonObject getContent() {
                return this.content;
            }

            public final Action copy(String uri, JsonObject content) {
                return new Action(uri, content);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Action)) {
                    return false;
                }
                Action action = (Action) other;
                return Intrinsics.areEqual(this.uri, action.uri) && Intrinsics.areEqual(this.content, action.content);
            }

            public final JsonObject getContent() {
                return this.content;
            }

            public final String getUri() {
                return this.uri;
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                JsonObject jsonObject = this.content;
                return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
            }

            public String toString() {
                return "Action(uri=" + this.uri + ", content=" + this.content + ")";
            }

            public /* synthetic */ Action(String str, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : jsonObject);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/model/LobOffersResponse$Cta$Analytics;", "Ljava/io/Serializable;", "action", "", "<init>", "(Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Analytics implements Serializable {
            public static final int $stable = 0;
            private static final long serialVersionUID = 5426493402143530L;
            private final String action;

            public Analytics(String str) {
                this.action = str;
            }

            public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = analytics.action;
                }
                return analytics.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAction() {
                return this.action;
            }

            public final Analytics copy(String action) {
                return new Analytics(action);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Analytics) && Intrinsics.areEqual(this.action, ((Analytics) other).action);
            }

            public final String getAction() {
                return this.action;
            }

            public int hashCode() {
                String str = this.action;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Analytics(action=" + this.action + ")";
            }
        }

        public Cta(String str, String str2, Action action, Analytics analytics) {
            this.text = str;
            this.accessibleText = str2;
            this.action = action;
            this.analytics = analytics;
        }

        public static /* synthetic */ Cta copy$default(Cta cta, String str, String str2, Action action, Analytics analytics, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cta.text;
            }
            if ((i & 2) != 0) {
                str2 = cta.accessibleText;
            }
            if ((i & 4) != 0) {
                action = cta.action;
            }
            if ((i & 8) != 0) {
                analytics = cta.analytics;
            }
            return cta.copy(str, str2, action, analytics);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibleText() {
            return this.accessibleText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final Cta copy(String text, String accessibleText, Action action, Analytics analytics) {
            return new Cta(text, accessibleText, action, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cta)) {
                return false;
            }
            Cta cta = (Cta) other;
            return Intrinsics.areEqual(this.text, cta.text) && Intrinsics.areEqual(this.accessibleText, cta.accessibleText) && Intrinsics.areEqual(this.action, cta.action) && Intrinsics.areEqual(this.analytics, cta.analytics);
        }

        public final String getAccessibleText() {
            return this.accessibleText;
        }

        public final Action getAction() {
            return this.action;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibleText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Action action = this.action;
            int iHashCode3 = (iHashCode2 + (action == null ? 0 : action.hashCode())) * 31;
            Analytics analytics = this.analytics;
            return iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
        }

        public String toString() {
            return "Cta(text=" + this.text + ", accessibleText=" + this.accessibleText + ", action=" + this.action + ", analytics=" + this.analytics + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/model/LobOffersResponse$Title;", "Ljava/io/Serializable;", "text", "", "accessibleText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibleText", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Title implements Serializable {
        public static final int $stable = 0;
        private static final long serialVersionUID = 8604265382106683L;
        private final String accessibleText;
        private final String text;

        public Title(String str, String str2) {
            this.text = str;
            this.accessibleText = str2;
        }

        public static /* synthetic */ Title copy$default(Title title, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = title.text;
            }
            if ((i & 2) != 0) {
                str2 = title.accessibleText;
            }
            return title.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibleText() {
            return this.accessibleText;
        }

        public final Title copy(String text, String accessibleText) {
            return new Title(text, accessibleText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.areEqual(this.text, title.text) && Intrinsics.areEqual(this.accessibleText, title.accessibleText);
        }

        public final String getAccessibleText() {
            return this.accessibleText;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibleText;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Title(text=" + this.text + ", accessibleText=" + this.accessibleText + ")";
        }
    }

    public LobOffersResponse(String str, String str2, String str3, String str4, String str5, String str6, Title title, Title title2, Title title3, Cta cta, Cta cta2, Cta cta3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        Intrinsics.checkNotNullParameter(str2, "templateType");
        Intrinsics.checkNotNullParameter(map, "analyticsData");
        this.moduleId = str;
        this.templateType = str2;
        this.analyticsListValue = str3;
        this.imageRef = str4;
        this.backgroundImageRef = str5;
        this.imageType = str6;
        this.moduleName = title;
        this.title = title2;
        this.subtitle = title3;
        this.moduleCta = cta;
        this.primaryCta = cta2;
        this.secondaryCta = cta3;
        this.analyticsData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LobOffersResponse copy$default(LobOffersResponse lobOffersResponse, String str, String str2, String str3, String str4, String str5, String str6, Title title, Title title2, Title title3, Cta cta, Cta cta2, Cta cta3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lobOffersResponse.moduleId;
        }
        return lobOffersResponse.copy(str, (i & 2) != 0 ? lobOffersResponse.templateType : str2, (i & 4) != 0 ? lobOffersResponse.analyticsListValue : str3, (i & 8) != 0 ? lobOffersResponse.imageRef : str4, (i & 16) != 0 ? lobOffersResponse.backgroundImageRef : str5, (i & 32) != 0 ? lobOffersResponse.imageType : str6, (i & 64) != 0 ? lobOffersResponse.moduleName : title, (i & 128) != 0 ? lobOffersResponse.title : title2, (i & 256) != 0 ? lobOffersResponse.subtitle : title3, (i & 512) != 0 ? lobOffersResponse.moduleCta : cta, (i & 1024) != 0 ? lobOffersResponse.primaryCta : cta2, (i & 2048) != 0 ? lobOffersResponse.secondaryCta : cta3, (i & 4096) != 0 ? lobOffersResponse.analyticsData : map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Cta getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Cta getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Cta getSecondaryCta() {
        return this.secondaryCta;
    }

    public final Map<String, String> component13() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTemplateType() {
        return this.templateType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageRef() {
        return this.imageRef;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundImageRef() {
        return this.backgroundImageRef;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageType() {
        return this.imageType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Title getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Title getSubtitle() {
        return this.subtitle;
    }

    public final LobOffersResponse copy(String moduleId, String templateType, String analyticsListValue, String imageRef, String backgroundImageRef, String imageType, Title moduleName, Title title, Title subtitle, Cta moduleCta, Cta primaryCta, Cta secondaryCta, Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        return new LobOffersResponse(moduleId, templateType, analyticsListValue, imageRef, backgroundImageRef, imageType, moduleName, title, subtitle, moduleCta, primaryCta, secondaryCta, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LobOffersResponse)) {
            return false;
        }
        LobOffersResponse lobOffersResponse = (LobOffersResponse) other;
        return Intrinsics.areEqual(this.moduleId, lobOffersResponse.moduleId) && Intrinsics.areEqual(this.templateType, lobOffersResponse.templateType) && Intrinsics.areEqual(this.analyticsListValue, lobOffersResponse.analyticsListValue) && Intrinsics.areEqual(this.imageRef, lobOffersResponse.imageRef) && Intrinsics.areEqual(this.backgroundImageRef, lobOffersResponse.backgroundImageRef) && Intrinsics.areEqual(this.imageType, lobOffersResponse.imageType) && Intrinsics.areEqual(this.moduleName, lobOffersResponse.moduleName) && Intrinsics.areEqual(this.title, lobOffersResponse.title) && Intrinsics.areEqual(this.subtitle, lobOffersResponse.subtitle) && Intrinsics.areEqual(this.moduleCta, lobOffersResponse.moduleCta) && Intrinsics.areEqual(this.primaryCta, lobOffersResponse.primaryCta) && Intrinsics.areEqual(this.secondaryCta, lobOffersResponse.secondaryCta) && Intrinsics.areEqual(this.analyticsData, lobOffersResponse.analyticsData);
    }

    public final Map<String, String> getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final String getBackgroundImageRef() {
        return this.backgroundImageRef;
    }

    public final String getImageRef() {
        return this.imageRef;
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final Cta getModuleCta() {
        return this.moduleCta;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final Title getModuleName() {
        return this.moduleName;
    }

    public final Cta getPrimaryCta() {
        return this.primaryCta;
    }

    public final Cta getSecondaryCta() {
        return this.secondaryCta;
    }

    public final Title getSubtitle() {
        return this.subtitle;
    }

    public final String getTemplateType() {
        return this.templateType;
    }

    public final Title getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.templateType.hashCode()) * 31;
        String str = this.analyticsListValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageRef;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImageRef;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Title title = this.moduleName;
        int iHashCode6 = (iHashCode5 + (title == null ? 0 : title.hashCode())) * 31;
        Title title2 = this.title;
        int iHashCode7 = (iHashCode6 + (title2 == null ? 0 : title2.hashCode())) * 31;
        Title title3 = this.subtitle;
        int iHashCode8 = (iHashCode7 + (title3 == null ? 0 : title3.hashCode())) * 31;
        Cta cta = this.moduleCta;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        Cta cta2 = this.primaryCta;
        int iHashCode10 = (iHashCode9 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        Cta cta3 = this.secondaryCta;
        return ((iHashCode10 + (cta3 != null ? cta3.hashCode() : 0)) * 31) + this.analyticsData.hashCode();
    }

    public String toString() {
        return "LobOffersResponse(moduleId=" + this.moduleId + ", templateType=" + this.templateType + ", analyticsListValue=" + this.analyticsListValue + ", imageRef=" + this.imageRef + ", backgroundImageRef=" + this.backgroundImageRef + ", imageType=" + this.imageType + ", moduleName=" + this.moduleName + ", title=" + this.title + ", subtitle=" + this.subtitle + ", moduleCta=" + this.moduleCta + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", analyticsData=" + this.analyticsData + ")";
    }
}
