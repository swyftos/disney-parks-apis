package w50;

import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import s9.l;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lw50/d;", "", "<init>", "()V", "c", "d", "b", "a", "Lw50/d$a;", "Lw50/d$b;", "Lw50/d$c;", "Lw50/d$d;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {

    /* JADX INFO: renamed from: w50.d$a, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0004R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u0004R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0004R\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0004R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010\u0004R\u0019\u0010/\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010\u0004¨\u00061"}, d2 = {"Lw50/d$a;", "Lw50/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ly50/a$a;", "state", "Ly50/a$a;", "getState", "()Ly50/a$a;", "isDayOf", "Z", "()Z", "orderIndex", "I", "getOrderIndex", "subOrderIndex", "getSubOrderIndex", "isOnboarded", "Ljava/util/Date;", "selectedDate", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "selectedPark", "Ljava/lang/String;", "getSelectedPark", "facilityName", "getFacilityName", "oneSourceID", "getOneSourceID", "moduleTitle", "getModuleTitle", "mustDo", "getMustDo", "entitlement", "getEntitlement", "parkName", "getParkName", "productContentId", "getProductContentId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BundleBannerTrackingContent extends d {
        private final String entitlement;
        private final String facilityName;
        private final boolean isDayOf;
        private final boolean isOnboarded;
        private final String moduleTitle;
        private final String mustDo;
        private final String oneSourceID;
        private final int orderIndex;
        private final String parkName;
        private final String productContentId;
        private final Date selectedDate;
        private final String selectedPark;
        private final y50.a.EnumC0074a state;
        private final int subOrderIndex;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleBannerTrackingContent)) {
                return false;
            }
            BundleBannerTrackingContent bundleBannerTrackingContent = (BundleBannerTrackingContent) other;
            return this.state == bundleBannerTrackingContent.state && this.isDayOf == bundleBannerTrackingContent.isDayOf && this.orderIndex == bundleBannerTrackingContent.orderIndex && this.subOrderIndex == bundleBannerTrackingContent.subOrderIndex && this.isOnboarded == bundleBannerTrackingContent.isOnboarded && Intrinsics.areEqual(this.selectedDate, bundleBannerTrackingContent.selectedDate) && Intrinsics.areEqual(this.selectedPark, bundleBannerTrackingContent.selectedPark) && Intrinsics.areEqual(this.facilityName, bundleBannerTrackingContent.facilityName) && Intrinsics.areEqual(this.oneSourceID, bundleBannerTrackingContent.oneSourceID) && Intrinsics.areEqual(this.moduleTitle, bundleBannerTrackingContent.moduleTitle) && Intrinsics.areEqual(this.mustDo, bundleBannerTrackingContent.mustDo) && Intrinsics.areEqual(this.entitlement, bundleBannerTrackingContent.entitlement) && Intrinsics.areEqual(this.parkName, bundleBannerTrackingContent.parkName) && Intrinsics.areEqual(this.productContentId, bundleBannerTrackingContent.productContentId);
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.state.hashCode() * 31) + Boolean.hashCode(this.isDayOf)) * 31) + Integer.hashCode(this.orderIndex)) * 31) + Integer.hashCode(this.subOrderIndex)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + this.selectedDate.hashCode()) * 31;
            String str = this.selectedPark;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.facilityName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.oneSourceID;
            int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.moduleTitle.hashCode()) * 31) + this.mustDo.hashCode()) * 31) + this.entitlement.hashCode()) * 31;
            String str4 = this.parkName;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.productContentId;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "BundleBannerTrackingContent(state=" + this.state + ", isDayOf=" + this.isDayOf + ", orderIndex=" + this.orderIndex + ", subOrderIndex=" + this.subOrderIndex + ", isOnboarded=" + this.isOnboarded + ", selectedDate=" + this.selectedDate + ", selectedPark=" + this.selectedPark + ", facilityName=" + this.facilityName + ", oneSourceID=" + this.oneSourceID + ", moduleTitle=" + this.moduleTitle + ", mustDo=" + this.mustDo + ", entitlement=" + this.entitlement + ", parkName=" + this.parkName + ", productContentId=" + this.productContentId + ")";
        }
    }

    /* JADX INFO: renamed from: w50.d$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0011\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0004¨\u0006&"}, d2 = {"Lw50/d$b;", "Lw50/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "orderIndex", "I", "getOrderIndex", "type", "Ljava/lang/String;", "getType", "moduleTitle", "getModuleTitle", "subOrderIndex", "getSubOrderIndex", "oneSourceID", "getOneSourceID", "section", "getSection", "entitlement", "getEntitlement", "Ljava/util/Date;", "selectedDate", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "selectedPark", "getSelectedPark", "productContentId", "getProductContentId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierBannerTrackingContent extends d {
        private final String entitlement;
        private final String moduleTitle;
        private final String oneSourceID;
        private final int orderIndex;
        private final String productContentId;
        private final String section;
        private final Date selectedDate;
        private final String selectedPark;
        private final int subOrderIndex;
        private final String type;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierBannerTrackingContent)) {
                return false;
            }
            PremierBannerTrackingContent premierBannerTrackingContent = (PremierBannerTrackingContent) other;
            return this.orderIndex == premierBannerTrackingContent.orderIndex && Intrinsics.areEqual(this.type, premierBannerTrackingContent.type) && Intrinsics.areEqual(this.moduleTitle, premierBannerTrackingContent.moduleTitle) && this.subOrderIndex == premierBannerTrackingContent.subOrderIndex && Intrinsics.areEqual(this.oneSourceID, premierBannerTrackingContent.oneSourceID) && Intrinsics.areEqual(this.section, premierBannerTrackingContent.section) && Intrinsics.areEqual(this.entitlement, premierBannerTrackingContent.entitlement) && Intrinsics.areEqual(this.selectedDate, premierBannerTrackingContent.selectedDate) && Intrinsics.areEqual(this.selectedPark, premierBannerTrackingContent.selectedPark) && Intrinsics.areEqual(this.productContentId, premierBannerTrackingContent.productContentId);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((Integer.hashCode(this.orderIndex) * 31) + this.type.hashCode()) * 31) + this.moduleTitle.hashCode()) * 31) + Integer.hashCode(this.subOrderIndex)) * 31) + this.oneSourceID.hashCode()) * 31) + this.section.hashCode()) * 31) + this.entitlement.hashCode()) * 31) + this.selectedDate.hashCode()) * 31;
            String str = this.selectedPark;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productContentId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "PremierBannerTrackingContent(orderIndex=" + this.orderIndex + ", type=" + this.type + ", moduleTitle=" + this.moduleTitle + ", subOrderIndex=" + this.subOrderIndex + ", oneSourceID=" + this.oneSourceID + ", section=" + this.section + ", entitlement=" + this.entitlement + ", selectedDate=" + this.selectedDate + ", selectedPark=" + this.selectedPark + ", productContentId=" + this.productContentId + ")";
        }
    }

    /* JADX INFO: renamed from: w50.d$c, reason: from toString */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0007R%\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b(\u0010\u0004R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b*\u0010\u0004R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010\u0004¨\u0006-"}, d2 = {"Lw50/d$c;", "Lw50/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "selectedPark", "Ljava/lang/String;", "getSelectedPark", "Ljava/util/Date;", "selectedDate", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "orderIndex", "I", "getOrderIndex", "subOrderIndex", "getSubOrderIndex", "", "raBullets", "Ljava/util/Map;", "getRaBullets", "()Ljava/util/Map;", "isOnboarded", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Ly40/l;", "vqTypeEnum", "Ly40/l;", "getVqTypeEnum", "()Ly40/l;", "partySizeMakeup", "getPartySizeMakeup", "recommendedActivityType", "getRecommendedActivityType", "productContentId", "getProductContentId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RACardTrackingContent extends d {
        private final Boolean isOnboarded;
        private final int orderIndex;
        private final String partySizeMakeup;
        private final String productContentId;
        private final Map<String, String> raBullets;
        private final String recommendedActivityType;
        private final Date selectedDate;
        private final String selectedPark;
        private final int subOrderIndex;
        private final l vqTypeEnum;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RACardTrackingContent)) {
                return false;
            }
            RACardTrackingContent rACardTrackingContent = (RACardTrackingContent) other;
            return Intrinsics.areEqual(this.selectedPark, rACardTrackingContent.selectedPark) && Intrinsics.areEqual(this.selectedDate, rACardTrackingContent.selectedDate) && this.orderIndex == rACardTrackingContent.orderIndex && this.subOrderIndex == rACardTrackingContent.subOrderIndex && Intrinsics.areEqual(this.raBullets, rACardTrackingContent.raBullets) && Intrinsics.areEqual(this.isOnboarded, rACardTrackingContent.isOnboarded) && this.vqTypeEnum == rACardTrackingContent.vqTypeEnum && Intrinsics.areEqual(this.partySizeMakeup, rACardTrackingContent.partySizeMakeup) && Intrinsics.areEqual(this.recommendedActivityType, rACardTrackingContent.recommendedActivityType) && Intrinsics.areEqual(this.productContentId, rACardTrackingContent.productContentId);
        }

        public int hashCode() {
            int iHashCode = this.selectedPark.hashCode() * 31;
            Date date = this.selectedDate;
            int iHashCode2 = (((((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Integer.hashCode(this.orderIndex)) * 31) + Integer.hashCode(this.subOrderIndex)) * 31;
            Map<String, String> map = this.raBullets;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            Boolean bool = this.isOnboarded;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            l lVar = this.vqTypeEnum;
            int iHashCode5 = (((iHashCode4 + (lVar == null ? 0 : lVar.hashCode())) * 31) + this.partySizeMakeup.hashCode()) * 31;
            String str = this.recommendedActivityType;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productContentId;
            return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "RACardTrackingContent(selectedPark=" + this.selectedPark + ", selectedDate=" + this.selectedDate + ", orderIndex=" + this.orderIndex + ", subOrderIndex=" + this.subOrderIndex + ", raBullets=" + this.raBullets + ", isOnboarded=" + this.isOnboarded + ", vqTypeEnum=" + this.vqTypeEnum + ", partySizeMakeup=" + this.partySizeMakeup + ", recommendedActivityType=" + this.recommendedActivityType + ", productContentId=" + this.productContentId + ")";
        }
    }

    /* JADX INFO: renamed from: w50.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lw50/d$d;", "Lw50/d;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class C0067d extends d {
    }

    private d() {
    }
}
