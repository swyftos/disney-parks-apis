package com.disney.wdpro.tangram.manager;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/tangram/manager/TangramEventModel;", "", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "combinedProperties", "getCombinedProperties", "SecondFlowPageData", "SecondFlowRefreshStatusData", "SecondFlowModuleClickData", "Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowModuleClickData;", "Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowPageData;", "Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowRefreshStatusData;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TangramEventModel {
    private final Map<String, String> customProperties;
    private final Map<String, String> defaultProperties;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowModuleClickData;", "Lcom/disney/wdpro/tangram/manager/TangramEventModel;", "screenType", "", "pageName", "moduleName", "todayFirstValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenType", "()Ljava/lang/String;", "getPageName", "getModuleName", "getTodayFirstValue", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SecondFlowModuleClickData extends TangramEventModel {
        private final String moduleName;
        private final String pageName;
        private final String screenType;
        private final String todayFirstValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondFlowModuleClickData(String screenType, String pageName, String moduleName, String todayFirstValue) {
            super(null);
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(todayFirstValue, "todayFirstValue");
            this.screenType = screenType;
            this.pageName = pageName;
            this.moduleName = moduleName;
            this.todayFirstValue = todayFirstValue;
        }

        public static /* synthetic */ SecondFlowModuleClickData copy$default(SecondFlowModuleClickData secondFlowModuleClickData, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = secondFlowModuleClickData.screenType;
            }
            if ((i & 2) != 0) {
                str2 = secondFlowModuleClickData.pageName;
            }
            if ((i & 4) != 0) {
                str3 = secondFlowModuleClickData.moduleName;
            }
            if ((i & 8) != 0) {
                str4 = secondFlowModuleClickData.todayFirstValue;
            }
            return secondFlowModuleClickData.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenType() {
            return this.screenType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModuleName() {
            return this.moduleName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTodayFirstValue() {
            return this.todayFirstValue;
        }

        public final SecondFlowModuleClickData copy(String screenType, String pageName, String moduleName, String todayFirstValue) {
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(todayFirstValue, "todayFirstValue");
            return new SecondFlowModuleClickData(screenType, pageName, moduleName, todayFirstValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondFlowModuleClickData)) {
                return false;
            }
            SecondFlowModuleClickData secondFlowModuleClickData = (SecondFlowModuleClickData) other;
            return Intrinsics.areEqual(this.screenType, secondFlowModuleClickData.screenType) && Intrinsics.areEqual(this.pageName, secondFlowModuleClickData.pageName) && Intrinsics.areEqual(this.moduleName, secondFlowModuleClickData.moduleName) && Intrinsics.areEqual(this.todayFirstValue, secondFlowModuleClickData.todayFirstValue);
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to(TangramTrackConstants.KEY_IS_TODAY_FIRST, this.todayFirstValue));
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", this.screenType), TuplesKt.to("page_name", this.pageName), TuplesKt.to(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, this.moduleName));
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        public String getEventName() {
            return "module_click";
        }

        public final String getModuleName() {
            return this.moduleName;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final String getScreenType() {
            return this.screenType;
        }

        public final String getTodayFirstValue() {
            return this.todayFirstValue;
        }

        public int hashCode() {
            return (((((this.screenType.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.moduleName.hashCode()) * 31) + this.todayFirstValue.hashCode();
        }

        public String toString() {
            return "SecondFlowModuleClickData(screenType=" + this.screenType + ", pageName=" + this.pageName + ", moduleName=" + this.moduleName + ", todayFirstValue=" + this.todayFirstValue + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowPageData;", "Lcom/disney/wdpro/tangram/manager/TangramEventModel;", "screenType", "", "pageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScreenType", "()Ljava/lang/String;", "getPageName", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SecondFlowPageData extends TangramEventModel {
        private final String pageName;
        private final String screenType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondFlowPageData(String screenType, String pageName) {
            super(null);
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.screenType = screenType;
            this.pageName = pageName;
        }

        public static /* synthetic */ SecondFlowPageData copy$default(SecondFlowPageData secondFlowPageData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = secondFlowPageData.screenType;
            }
            if ((i & 2) != 0) {
                str2 = secondFlowPageData.pageName;
            }
            return secondFlowPageData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenType() {
            return this.screenType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public final SecondFlowPageData copy(String screenType, String pageName) {
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return new SecondFlowPageData(screenType, pageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondFlowPageData)) {
                return false;
            }
            SecondFlowPageData secondFlowPageData = (SecondFlowPageData) other;
            return Intrinsics.areEqual(this.screenType, secondFlowPageData.screenType) && Intrinsics.areEqual(this.pageName, secondFlowPageData.pageName);
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", this.screenType), TuplesKt.to("page_name", this.pageName));
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        public String getEventName() {
            return "page_view";
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final String getScreenType() {
            return this.screenType;
        }

        public int hashCode() {
            return (this.screenType.hashCode() * 31) + this.pageName.hashCode();
        }

        public String toString() {
            return "SecondFlowPageData(screenType=" + this.screenType + ", pageName=" + this.pageName + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram/manager/TangramEventModel$SecondFlowRefreshStatusData;", "Lcom/disney/wdpro/tangram/manager/TangramEventModel;", "screenType", "", "pageName", "moduleName", "todayFirstValue", "refreshedValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenType", "()Ljava/lang/String;", "getPageName", "getModuleName", "getTodayFirstValue", "getRefreshedValue", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SecondFlowRefreshStatusData extends TangramEventModel {
        private final String moduleName;
        private final String pageName;
        private final String refreshedValue;
        private final String screenType;
        private final String todayFirstValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondFlowRefreshStatusData(String screenType, String pageName, String moduleName, String todayFirstValue, String refreshedValue) {
            super(null);
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(todayFirstValue, "todayFirstValue");
            Intrinsics.checkNotNullParameter(refreshedValue, "refreshedValue");
            this.screenType = screenType;
            this.pageName = pageName;
            this.moduleName = moduleName;
            this.todayFirstValue = todayFirstValue;
            this.refreshedValue = refreshedValue;
        }

        public static /* synthetic */ SecondFlowRefreshStatusData copy$default(SecondFlowRefreshStatusData secondFlowRefreshStatusData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = secondFlowRefreshStatusData.screenType;
            }
            if ((i & 2) != 0) {
                str2 = secondFlowRefreshStatusData.pageName;
            }
            if ((i & 4) != 0) {
                str3 = secondFlowRefreshStatusData.moduleName;
            }
            if ((i & 8) != 0) {
                str4 = secondFlowRefreshStatusData.todayFirstValue;
            }
            if ((i & 16) != 0) {
                str5 = secondFlowRefreshStatusData.refreshedValue;
            }
            String str6 = str5;
            String str7 = str3;
            return secondFlowRefreshStatusData.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenType() {
            return this.screenType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModuleName() {
            return this.moduleName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTodayFirstValue() {
            return this.todayFirstValue;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRefreshedValue() {
            return this.refreshedValue;
        }

        public final SecondFlowRefreshStatusData copy(String screenType, String pageName, String moduleName, String todayFirstValue, String refreshedValue) {
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(todayFirstValue, "todayFirstValue");
            Intrinsics.checkNotNullParameter(refreshedValue, "refreshedValue");
            return new SecondFlowRefreshStatusData(screenType, pageName, moduleName, todayFirstValue, refreshedValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondFlowRefreshStatusData)) {
                return false;
            }
            SecondFlowRefreshStatusData secondFlowRefreshStatusData = (SecondFlowRefreshStatusData) other;
            return Intrinsics.areEqual(this.screenType, secondFlowRefreshStatusData.screenType) && Intrinsics.areEqual(this.pageName, secondFlowRefreshStatusData.pageName) && Intrinsics.areEqual(this.moduleName, secondFlowRefreshStatusData.moduleName) && Intrinsics.areEqual(this.todayFirstValue, secondFlowRefreshStatusData.todayFirstValue) && Intrinsics.areEqual(this.refreshedValue, secondFlowRefreshStatusData.refreshedValue);
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to(TangramTrackConstants.KEY_IS_TODAY_FIRST, this.todayFirstValue), TuplesKt.to(TangramTrackConstants.KEY_REFRESH_PECENTAGE, this.refreshedValue));
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", this.screenType), TuplesKt.to("page_name", this.pageName), TuplesKt.to(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, this.moduleName));
        }

        @Override // com.disney.wdpro.tangram.manager.TangramEventModel
        public String getEventName() {
            return "module_view";
        }

        public final String getModuleName() {
            return this.moduleName;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final String getRefreshedValue() {
            return this.refreshedValue;
        }

        public final String getScreenType() {
            return this.screenType;
        }

        public final String getTodayFirstValue() {
            return this.todayFirstValue;
        }

        public int hashCode() {
            return (((((((this.screenType.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.moduleName.hashCode()) * 31) + this.todayFirstValue.hashCode()) * 31) + this.refreshedValue.hashCode();
        }

        public String toString() {
            return "SecondFlowRefreshStatusData(screenType=" + this.screenType + ", pageName=" + this.pageName + ", moduleName=" + this.moduleName + ", todayFirstValue=" + this.todayFirstValue + ", refreshedValue=" + this.refreshedValue + ")";
        }
    }

    private TangramEventModel() {
        this.defaultProperties = MapsKt.emptyMap();
        this.customProperties = MapsKt.emptyMap();
    }

    public /* synthetic */ TangramEventModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Map<String, String> getCombinedProperties() {
        return MapsKt.plus(getDefaultProperties(), getCustomProperties());
    }

    protected Map<String, String> getCustomProperties() {
        return this.customProperties;
    }

    protected Map<String, String> getDefaultProperties() {
        return this.defaultProperties;
    }

    public abstract String getEventName();
}
