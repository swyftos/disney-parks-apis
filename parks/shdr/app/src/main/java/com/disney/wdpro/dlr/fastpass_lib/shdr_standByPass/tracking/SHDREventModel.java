package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0011\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\u0082\u0001\u0011!\"#$%&'()*+,-./01¨\u00062"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "combinedProperties", "getCombinedProperties", "CreatePartyPageView", "CreatePartyLinkTicketClick", "CreatePartyPartyClick", "ChooseAnExperiencePageView", "ChooseAnExperienceEditGroupClick", "ChooseAnExperienceChangeCategoryClick", "ChooseAnExperienceGetClick", "ChooseAnExperienceGetDpaClick", "ChooseAnExperiencePageDetailClick", "ExperienceDetailPageView", "ExperienceDetailGetClick", "ExperienceDetailGalleryClick", "ReviewAndConfirmPageView", "ReviewAndConfirmBookClick", "ReviewAndConfirmBookSuccess", "ReviewAndConfirmPopupMyPlanClick", "ReviewAndConfirmPopupHomeClick", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceChangeCategoryClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceEditGroupClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceGetClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceGetDpaClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperiencePageDetailClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperiencePageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyLinkTicketClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyPartyClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailGalleryClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailGetClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmBookClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmBookSuccess;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPopupHomeClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPopupMyPlanClick;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDREventModel {
    private final Map<String, String> customProperties;
    private final Map<String, String> defaultProperties;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceChangeCategoryClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseAnExperienceChangeCategoryClick extends SHDREventModel {
        public static final ChooseAnExperienceChangeCategoryClick INSTANCE = new ChooseAnExperienceChangeCategoryClick();

        private ChooseAnExperienceChangeCategoryClick() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT), TuplesKt.to("cta_name", EventValueConstants.SWITCH_GROUP));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "cta_click";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceEditGroupClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseAnExperienceEditGroupClick extends SHDREventModel {
        public static final ChooseAnExperienceEditGroupClick INSTANCE = new ChooseAnExperienceEditGroupClick();

        private ChooseAnExperienceEditGroupClick() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT), TuplesKt.to("cta_name", EventValueConstants.EDIT_PARTY));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "cta_click";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceGetClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "partyNumber", "", "facilityName", "facilityId", "facilityType", "timeSlot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartyNumber", "()Ljava/lang/String;", "getFacilityName", "getFacilityId", "getFacilityType", "getTimeSlot", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChooseAnExperienceGetClick extends SHDREventModel {
        private final String facilityId;
        private final String facilityName;
        private final String facilityType;
        private final String partyNumber;
        private final String timeSlot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChooseAnExperienceGetClick(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            super(null);
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            this.partyNumber = partyNumber;
            this.facilityName = facilityName;
            this.facilityId = facilityId;
            this.facilityType = facilityType;
            this.timeSlot = timeSlot;
        }

        public static /* synthetic */ ChooseAnExperienceGetClick copy$default(ChooseAnExperienceGetClick chooseAnExperienceGetClick, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chooseAnExperienceGetClick.partyNumber;
            }
            if ((i & 2) != 0) {
                str2 = chooseAnExperienceGetClick.facilityName;
            }
            if ((i & 4) != 0) {
                str3 = chooseAnExperienceGetClick.facilityId;
            }
            if ((i & 8) != 0) {
                str4 = chooseAnExperienceGetClick.facilityType;
            }
            if ((i & 16) != 0) {
                str5 = chooseAnExperienceGetClick.timeSlot;
            }
            String str6 = str5;
            String str7 = str3;
            return chooseAnExperienceGetClick.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPartyNumber() {
            return this.partyNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFacilityType() {
            return this.facilityType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public final ChooseAnExperienceGetClick copy(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            return new ChooseAnExperienceGetClick(partyNumber, facilityName, facilityId, facilityType, timeSlot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChooseAnExperienceGetClick)) {
                return false;
            }
            ChooseAnExperienceGetClick chooseAnExperienceGetClick = (ChooseAnExperienceGetClick) other;
            return Intrinsics.areEqual(this.partyNumber, chooseAnExperienceGetClick.partyNumber) && Intrinsics.areEqual(this.facilityName, chooseAnExperienceGetClick.facilityName) && Intrinsics.areEqual(this.facilityId, chooseAnExperienceGetClick.facilityId) && Intrinsics.areEqual(this.facilityType, chooseAnExperienceGetClick.facilityType) && Intrinsics.areEqual(this.timeSlot, chooseAnExperienceGetClick.timeSlot);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("party_number", this.partyNumber), TuplesKt.to("product_name", this.facilityName), TuplesKt.to("facility_id", this.facilityId), TuplesKt.to("entity_type", this.facilityType), TuplesKt.to("time_slot", this.timeSlot));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_SELECTED_PAGE_GET_CLICK;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getFacilityName() {
            return this.facilityName;
        }

        public final String getFacilityType() {
            return this.facilityType;
        }

        public final String getPartyNumber() {
            return this.partyNumber;
        }

        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public int hashCode() {
            return (((((((this.partyNumber.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31) + this.timeSlot.hashCode();
        }

        public String toString() {
            return "ChooseAnExperienceGetClick(partyNumber=" + this.partyNumber + ", facilityName=" + this.facilityName + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", timeSlot=" + this.timeSlot + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperienceGetDpaClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseAnExperienceGetDpaClick extends SHDREventModel {
        public static final ChooseAnExperienceGetDpaClick INSTANCE = new ChooseAnExperienceGetDpaClick();

        private ChooseAnExperienceGetDpaClick() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_GET_DPA_CLICK;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperiencePageDetailClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "facilityType", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityType", "()Ljava/lang/String;", "getFacilityId", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChooseAnExperiencePageDetailClick extends SHDREventModel {
        private final String facilityId;
        private final String facilityType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChooseAnExperiencePageDetailClick(String facilityType, String facilityId) {
            super(null);
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            this.facilityType = facilityType;
            this.facilityId = facilityId;
        }

        public static /* synthetic */ ChooseAnExperiencePageDetailClick copy$default(ChooseAnExperiencePageDetailClick chooseAnExperiencePageDetailClick, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chooseAnExperiencePageDetailClick.facilityType;
            }
            if ((i & 2) != 0) {
                str2 = chooseAnExperiencePageDetailClick.facilityId;
            }
            return chooseAnExperiencePageDetailClick.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityType() {
            return this.facilityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final ChooseAnExperiencePageDetailClick copy(String facilityType, String facilityId) {
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return new ChooseAnExperiencePageDetailClick(facilityType, facilityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChooseAnExperiencePageDetailClick)) {
                return false;
            }
            ChooseAnExperiencePageDetailClick chooseAnExperiencePageDetailClick = (ChooseAnExperiencePageDetailClick) other;
            return Intrinsics.areEqual(this.facilityType, chooseAnExperiencePageDetailClick.facilityType) && Intrinsics.areEqual(this.facilityId, chooseAnExperiencePageDetailClick.facilityId);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("entity_type", this.facilityType), TuplesKt.to("facility_id", this.facilityId));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_SELECT_PAGE_DETAIL_CLICK;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getFacilityType() {
            return this.facilityType;
        }

        public int hashCode() {
            return (this.facilityType.hashCode() * 31) + this.facilityId.hashCode();
        }

        public String toString() {
            return "ChooseAnExperiencePageDetailClick(facilityType=" + this.facilityType + ", facilityId=" + this.facilityId + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ChooseAnExperiencePageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseAnExperiencePageView extends SHDREventModel {
        public static final ChooseAnExperiencePageView INSTANCE = new ChooseAnExperiencePageView();

        private ChooseAnExperiencePageView() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_SELECT));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "page_view";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyLinkTicketClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreatePartyLinkTicketClick extends SHDREventModel {
        public static final CreatePartyLinkTicketClick INSTANCE = new CreatePartyLinkTicketClick();

        private CreatePartyLinkTicketClick() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CREATE_PARTY));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_BINDING_CLICK;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreatePartyPageView extends SHDREventModel {
        public static final CreatePartyPageView INSTANCE = new CreatePartyPageView();

        private CreatePartyPageView() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CREATE_PARTY));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "page_view";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$CreatePartyPartyClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "partyNumber", "", HybridConstant.SBP_FACILITY_ID_LIST, HybridConstant.SBP_FACILITY_NAME_LIST, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartyNumber", "()Ljava/lang/String;", "getFacilityIdList", "getFacilityNameList", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CreatePartyPartyClick extends SHDREventModel {
        private final String facilityIdList;
        private final String facilityNameList;
        private final String partyNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePartyPartyClick(String partyNumber, String facilityIdList, String facilityNameList) {
            super(null);
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
            Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
            this.partyNumber = partyNumber;
            this.facilityIdList = facilityIdList;
            this.facilityNameList = facilityNameList;
        }

        public static /* synthetic */ CreatePartyPartyClick copy$default(CreatePartyPartyClick createPartyPartyClick, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = createPartyPartyClick.partyNumber;
            }
            if ((i & 2) != 0) {
                str2 = createPartyPartyClick.facilityIdList;
            }
            if ((i & 4) != 0) {
                str3 = createPartyPartyClick.facilityNameList;
            }
            return createPartyPartyClick.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPartyNumber() {
            return this.partyNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityIdList() {
            return this.facilityIdList;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityNameList() {
            return this.facilityNameList;
        }

        public final CreatePartyPartyClick copy(String partyNumber, String facilityIdList, String facilityNameList) {
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
            Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
            return new CreatePartyPartyClick(partyNumber, facilityIdList, facilityNameList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreatePartyPartyClick)) {
                return false;
            }
            CreatePartyPartyClick createPartyPartyClick = (CreatePartyPartyClick) other;
            return Intrinsics.areEqual(this.partyNumber, createPartyPartyClick.partyNumber) && Intrinsics.areEqual(this.facilityIdList, createPartyPartyClick.facilityIdList) && Intrinsics.areEqual(this.facilityNameList, createPartyPartyClick.facilityNameList);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("party_number", this.partyNumber), TuplesKt.to(EventKeyConstants.FACILITY_ID_LIST, this.facilityIdList), TuplesKt.to(EventKeyConstants.PRODUCT_NAME_LIST, this.facilityNameList));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CREATE_PARTY));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_CREATE_PARTY_CLICK;
        }

        public final String getFacilityIdList() {
            return this.facilityIdList;
        }

        public final String getFacilityNameList() {
            return this.facilityNameList;
        }

        public final String getPartyNumber() {
            return this.partyNumber;
        }

        public int hashCode() {
            return (((this.partyNumber.hashCode() * 31) + this.facilityIdList.hashCode()) * 31) + this.facilityNameList.hashCode();
        }

        public String toString() {
            return "CreatePartyPartyClick(partyNumber=" + this.partyNumber + ", facilityIdList=" + this.facilityIdList + ", facilityNameList=" + this.facilityNameList + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailGalleryClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEntityType", "()Ljava/lang/String;", "getFacilityId", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExperienceDetailGalleryClick extends SHDREventModel {
        private final String entityType;
        private final String facilityId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceDetailGalleryClick(String entityType, String facilityId) {
            super(null);
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            this.entityType = entityType;
            this.facilityId = facilityId;
        }

        public static /* synthetic */ ExperienceDetailGalleryClick copy$default(ExperienceDetailGalleryClick experienceDetailGalleryClick, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experienceDetailGalleryClick.entityType;
            }
            if ((i & 2) != 0) {
                str2 = experienceDetailGalleryClick.facilityId;
            }
            return experienceDetailGalleryClick.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntityType() {
            return this.entityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final ExperienceDetailGalleryClick copy(String entityType, String facilityId) {
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return new ExperienceDetailGalleryClick(entityType, facilityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceDetailGalleryClick)) {
                return false;
            }
            ExperienceDetailGalleryClick experienceDetailGalleryClick = (ExperienceDetailGalleryClick) other;
            return Intrinsics.areEqual(this.entityType, experienceDetailGalleryClick.entityType) && Intrinsics.areEqual(this.facilityId, experienceDetailGalleryClick.facilityId);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("page_name", "tools/standbypass/detail/" + this.entityType + "/" + this.facilityId), TuplesKt.to("entity_type", this.entityType), TuplesKt.to("facility_id", this.facilityId));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"));
        }

        public final String getEntityType() {
            return this.entityType;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "gallery_click";
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public int hashCode() {
            return (this.entityType.hashCode() * 31) + this.facilityId.hashCode();
        }

        public String toString() {
            return "ExperienceDetailGalleryClick(entityType=" + this.entityType + ", facilityId=" + this.facilityId + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailGetClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "", "facilityId", "partyNumber", "productName", "timeSlot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntityType", "()Ljava/lang/String;", "getFacilityId", "getPartyNumber", "getProductName", "getTimeSlot", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExperienceDetailGetClick extends SHDREventModel {
        private final String entityType;
        private final String facilityId;
        private final String partyNumber;
        private final String productName;
        private final String timeSlot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceDetailGetClick(String entityType, String facilityId, String partyNumber, String productName, String timeSlot) {
            super(null);
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            this.entityType = entityType;
            this.facilityId = facilityId;
            this.partyNumber = partyNumber;
            this.productName = productName;
            this.timeSlot = timeSlot;
        }

        public static /* synthetic */ ExperienceDetailGetClick copy$default(ExperienceDetailGetClick experienceDetailGetClick, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experienceDetailGetClick.entityType;
            }
            if ((i & 2) != 0) {
                str2 = experienceDetailGetClick.facilityId;
            }
            if ((i & 4) != 0) {
                str3 = experienceDetailGetClick.partyNumber;
            }
            if ((i & 8) != 0) {
                str4 = experienceDetailGetClick.productName;
            }
            if ((i & 16) != 0) {
                str5 = experienceDetailGetClick.timeSlot;
            }
            String str6 = str5;
            String str7 = str3;
            return experienceDetailGetClick.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntityType() {
            return this.entityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPartyNumber() {
            return this.partyNumber;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public final ExperienceDetailGetClick copy(String entityType, String facilityId, String partyNumber, String productName, String timeSlot) {
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            return new ExperienceDetailGetClick(entityType, facilityId, partyNumber, productName, timeSlot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceDetailGetClick)) {
                return false;
            }
            ExperienceDetailGetClick experienceDetailGetClick = (ExperienceDetailGetClick) other;
            return Intrinsics.areEqual(this.entityType, experienceDetailGetClick.entityType) && Intrinsics.areEqual(this.facilityId, experienceDetailGetClick.facilityId) && Intrinsics.areEqual(this.partyNumber, experienceDetailGetClick.partyNumber) && Intrinsics.areEqual(this.productName, experienceDetailGetClick.productName) && Intrinsics.areEqual(this.timeSlot, experienceDetailGetClick.timeSlot);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("page_name", "tools/standbypass/detail/" + this.entityType + "/" + this.facilityId), TuplesKt.to("party_number", this.partyNumber), TuplesKt.to("product_name", this.productName), TuplesKt.to("entity_type", this.entityType), TuplesKt.to("facility_id", this.facilityId), TuplesKt.to("time_slot", this.timeSlot));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"));
        }

        public final String getEntityType() {
            return this.entityType;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_DETAIL_PAGE_GET_CLICK;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getPartyNumber() {
            return this.partyNumber;
        }

        public final String getProductName() {
            return this.productName;
        }

        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public int hashCode() {
            return (((((((this.entityType.hashCode() * 31) + this.facilityId.hashCode()) * 31) + this.partyNumber.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.timeSlot.hashCode();
        }

        public String toString() {
            return "ExperienceDetailGetClick(entityType=" + this.entityType + ", facilityId=" + this.facilityId + ", partyNumber=" + this.partyNumber + ", productName=" + this.productName + ", timeSlot=" + this.timeSlot + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ExperienceDetailPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEntityType", "()Ljava/lang/String;", "getFacilityId", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExperienceDetailPageView extends SHDREventModel {
        private final String entityType;
        private final String facilityId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExperienceDetailPageView(String entityType, String facilityId) {
            super(null);
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            this.entityType = entityType;
            this.facilityId = facilityId;
        }

        public static /* synthetic */ ExperienceDetailPageView copy$default(ExperienceDetailPageView experienceDetailPageView, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experienceDetailPageView.entityType;
            }
            if ((i & 2) != 0) {
                str2 = experienceDetailPageView.facilityId;
            }
            return experienceDetailPageView.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntityType() {
            return this.entityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final ExperienceDetailPageView copy(String entityType, String facilityId) {
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return new ExperienceDetailPageView(entityType, facilityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceDetailPageView)) {
                return false;
            }
            ExperienceDetailPageView experienceDetailPageView = (ExperienceDetailPageView) other;
            return Intrinsics.areEqual(this.entityType, experienceDetailPageView.entityType) && Intrinsics.areEqual(this.facilityId, experienceDetailPageView.facilityId);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("page_name", "tools/standbypass/detail/" + this.entityType + "/" + this.facilityId));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"));
        }

        public final String getEntityType() {
            return this.entityType;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "page_view";
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public int hashCode() {
            return (this.entityType.hashCode() * 31) + this.facilityId.hashCode();
        }

        public String toString() {
            return "ExperienceDetailPageView(entityType=" + this.entityType + ", facilityId=" + this.facilityId + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmBookClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "partyNumber", "", "facilityName", "facilityId", "facilityType", "timeSlot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartyNumber", "()Ljava/lang/String;", "getFacilityName", "getFacilityId", "getFacilityType", "getTimeSlot", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReviewAndConfirmBookClick extends SHDREventModel {
        private final String facilityId;
        private final String facilityName;
        private final String facilityType;
        private final String partyNumber;
        private final String timeSlot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewAndConfirmBookClick(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            super(null);
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            this.partyNumber = partyNumber;
            this.facilityName = facilityName;
            this.facilityId = facilityId;
            this.facilityType = facilityType;
            this.timeSlot = timeSlot;
        }

        public static /* synthetic */ ReviewAndConfirmBookClick copy$default(ReviewAndConfirmBookClick reviewAndConfirmBookClick, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewAndConfirmBookClick.partyNumber;
            }
            if ((i & 2) != 0) {
                str2 = reviewAndConfirmBookClick.facilityName;
            }
            if ((i & 4) != 0) {
                str3 = reviewAndConfirmBookClick.facilityId;
            }
            if ((i & 8) != 0) {
                str4 = reviewAndConfirmBookClick.facilityType;
            }
            if ((i & 16) != 0) {
                str5 = reviewAndConfirmBookClick.timeSlot;
            }
            String str6 = str5;
            String str7 = str3;
            return reviewAndConfirmBookClick.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPartyNumber() {
            return this.partyNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFacilityType() {
            return this.facilityType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public final ReviewAndConfirmBookClick copy(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            return new ReviewAndConfirmBookClick(partyNumber, facilityName, facilityId, facilityType, timeSlot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewAndConfirmBookClick)) {
                return false;
            }
            ReviewAndConfirmBookClick reviewAndConfirmBookClick = (ReviewAndConfirmBookClick) other;
            return Intrinsics.areEqual(this.partyNumber, reviewAndConfirmBookClick.partyNumber) && Intrinsics.areEqual(this.facilityName, reviewAndConfirmBookClick.facilityName) && Intrinsics.areEqual(this.facilityId, reviewAndConfirmBookClick.facilityId) && Intrinsics.areEqual(this.facilityType, reviewAndConfirmBookClick.facilityType) && Intrinsics.areEqual(this.timeSlot, reviewAndConfirmBookClick.timeSlot);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("party_number", this.partyNumber), TuplesKt.to("product_name", this.facilityName), TuplesKt.to("facility_id", this.facilityId), TuplesKt.to("entity_type", this.facilityType), TuplesKt.to("time_slot", this.timeSlot));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CONFIRMATION));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_CONFIRM_PAGE_GET_CLICK;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getFacilityName() {
            return this.facilityName;
        }

        public final String getFacilityType() {
            return this.facilityType;
        }

        public final String getPartyNumber() {
            return this.partyNumber;
        }

        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public int hashCode() {
            return (((((((this.partyNumber.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31) + this.timeSlot.hashCode();
        }

        public String toString() {
            return "ReviewAndConfirmBookClick(partyNumber=" + this.partyNumber + ", facilityName=" + this.facilityName + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", timeSlot=" + this.timeSlot + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmBookSuccess;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "partyNumber", "", "facilityName", "facilityId", "facilityType", "timeSlot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartyNumber", "()Ljava/lang/String;", "getFacilityName", "getFacilityId", "getFacilityType", "getTimeSlot", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReviewAndConfirmBookSuccess extends SHDREventModel {
        private final String facilityId;
        private final String facilityName;
        private final String facilityType;
        private final String partyNumber;
        private final String timeSlot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewAndConfirmBookSuccess(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            super(null);
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            this.partyNumber = partyNumber;
            this.facilityName = facilityName;
            this.facilityId = facilityId;
            this.facilityType = facilityType;
            this.timeSlot = timeSlot;
        }

        public static /* synthetic */ ReviewAndConfirmBookSuccess copy$default(ReviewAndConfirmBookSuccess reviewAndConfirmBookSuccess, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewAndConfirmBookSuccess.partyNumber;
            }
            if ((i & 2) != 0) {
                str2 = reviewAndConfirmBookSuccess.facilityName;
            }
            if ((i & 4) != 0) {
                str3 = reviewAndConfirmBookSuccess.facilityId;
            }
            if ((i & 8) != 0) {
                str4 = reviewAndConfirmBookSuccess.facilityType;
            }
            if ((i & 16) != 0) {
                str5 = reviewAndConfirmBookSuccess.timeSlot;
            }
            String str6 = str5;
            String str7 = str3;
            return reviewAndConfirmBookSuccess.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPartyNumber() {
            return this.partyNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFacilityType() {
            return this.facilityType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public final ReviewAndConfirmBookSuccess copy(String partyNumber, String facilityName, String facilityId, String facilityType, String timeSlot) {
            Intrinsics.checkNotNullParameter(partyNumber, "partyNumber");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(facilityType, "facilityType");
            Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
            return new ReviewAndConfirmBookSuccess(partyNumber, facilityName, facilityId, facilityType, timeSlot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewAndConfirmBookSuccess)) {
                return false;
            }
            ReviewAndConfirmBookSuccess reviewAndConfirmBookSuccess = (ReviewAndConfirmBookSuccess) other;
            return Intrinsics.areEqual(this.partyNumber, reviewAndConfirmBookSuccess.partyNumber) && Intrinsics.areEqual(this.facilityName, reviewAndConfirmBookSuccess.facilityName) && Intrinsics.areEqual(this.facilityId, reviewAndConfirmBookSuccess.facilityId) && Intrinsics.areEqual(this.facilityType, reviewAndConfirmBookSuccess.facilityType) && Intrinsics.areEqual(this.timeSlot, reviewAndConfirmBookSuccess.timeSlot);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("party_number", this.partyNumber), TuplesKt.to("product_name", this.facilityName), TuplesKt.to("facility_id", this.facilityId), TuplesKt.to("entity_type", this.facilityType), TuplesKt.to("time_slot", this.timeSlot));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CONFIRMATION));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return EventConstants.STANDBY_PASS_GET_SUCCESS;
        }

        public final String getFacilityId() {
            return this.facilityId;
        }

        public final String getFacilityName() {
            return this.facilityName;
        }

        public final String getFacilityType() {
            return this.facilityType;
        }

        public final String getPartyNumber() {
            return this.partyNumber;
        }

        public final String getTimeSlot() {
            return this.timeSlot;
        }

        public int hashCode() {
            return (((((((this.partyNumber.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.facilityType.hashCode()) * 31) + this.timeSlot.hashCode();
        }

        public String toString() {
            return "ReviewAndConfirmBookSuccess(partyNumber=" + this.partyNumber + ", facilityName=" + this.facilityName + ", facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", timeSlot=" + this.timeSlot + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPageView;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "<init>", "()V", "eventName", "", "getEventName", "()Ljava/lang/String;", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ReviewAndConfirmPageView extends SHDREventModel {
        public static final ReviewAndConfirmPageView INSTANCE = new ReviewAndConfirmPageView();

        private ReviewAndConfirmPageView() {
            super(null);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CONFIRMATION));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "page_view";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPopupHomeClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReviewAndConfirmPopupHomeClick extends SHDREventModel {
        private final String message;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewAndConfirmPopupHomeClick(String title, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
        }

        public static /* synthetic */ ReviewAndConfirmPopupHomeClick copy$default(ReviewAndConfirmPopupHomeClick reviewAndConfirmPopupHomeClick, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewAndConfirmPopupHomeClick.title;
            }
            if ((i & 2) != 0) {
                str2 = reviewAndConfirmPopupHomeClick.message;
            }
            return reviewAndConfirmPopupHomeClick.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ReviewAndConfirmPopupHomeClick copy(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ReviewAndConfirmPopupHomeClick(title, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewAndConfirmPopupHomeClick)) {
                return false;
            }
            ReviewAndConfirmPopupHomeClick reviewAndConfirmPopupHomeClick = (ReviewAndConfirmPopupHomeClick) other;
            return Intrinsics.areEqual(this.title, reviewAndConfirmPopupHomeClick.title) && Intrinsics.areEqual(this.message, reviewAndConfirmPopupHomeClick.message);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("popup_name", this.title), TuplesKt.to("popup_text", this.message));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CONFIRMATION), TuplesKt.to("cta_name", "back_to_homepage"));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "popup_click";
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "ReviewAndConfirmPopupHomeClick(title=" + this.title + ", message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel$ReviewAndConfirmPopupMyPlanClick;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDREventModel;", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "eventName", "getEventName", "defaultProperties", "", "getDefaultProperties", "()Ljava/util/Map;", "customProperties", "getCustomProperties", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ReviewAndConfirmPopupMyPlanClick extends SHDREventModel {
        private final String message;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewAndConfirmPopupMyPlanClick(String title, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
        }

        public static /* synthetic */ ReviewAndConfirmPopupMyPlanClick copy$default(ReviewAndConfirmPopupMyPlanClick reviewAndConfirmPopupMyPlanClick, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewAndConfirmPopupMyPlanClick.title;
            }
            if ((i & 2) != 0) {
                str2 = reviewAndConfirmPopupMyPlanClick.message;
            }
            return reviewAndConfirmPopupMyPlanClick.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ReviewAndConfirmPopupMyPlanClick copy(String title, String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ReviewAndConfirmPopupMyPlanClick(title, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewAndConfirmPopupMyPlanClick)) {
                return false;
            }
            ReviewAndConfirmPopupMyPlanClick reviewAndConfirmPopupMyPlanClick = (ReviewAndConfirmPopupMyPlanClick) other;
            return Intrinsics.areEqual(this.title, reviewAndConfirmPopupMyPlanClick.title) && Intrinsics.areEqual(this.message, reviewAndConfirmPopupMyPlanClick.message);
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getCustomProperties() {
            return MapsKt.mapOf(TuplesKt.to("popup_name", this.title), TuplesKt.to("popup_text", this.message));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        protected Map<String, String> getDefaultProperties() {
            return MapsKt.mapOf(TuplesKt.to("screen_type", "standby_pass"), TuplesKt.to("page_name", EventValueConstants.STANDBY_PASS_CONFIRMATION), TuplesKt.to("cta_name", "back_to_myplan"));
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDREventModel
        public String getEventName() {
            return "popup_click";
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "ReviewAndConfirmPopupMyPlanClick(title=" + this.title + ", message=" + this.message + ")";
        }
    }

    private SHDREventModel() {
        this.defaultProperties = MapsKt.emptyMap();
        this.customProperties = MapsKt.emptyMap();
    }

    public /* synthetic */ SHDREventModel(DefaultConstructorMarker defaultConstructorMarker) {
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
