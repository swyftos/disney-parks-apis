package dy;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dy.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b%\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b&\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b'\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b)\u0010$¨\u0006*"}, d2 = {"Ldy/a;", "", "", "restaurantId", "restaurantName", "", "distanceInMeters", "", "geolocationCoordinates", "", "enableGeolocationValidation", "enableQRCodeBypassForGeolocationValidation", "enablePopupModal", "autoSelectArrivalWindow", "gifLoopCount", "inventoryCheck", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRestaurantId", "getRestaurantName", "Ljava/lang/Integer;", "getDistanceInMeters", "()Ljava/lang/Integer;", "Ljava/util/List;", "getGeolocationCoordinates", "()Ljava/util/List;", "Ljava/lang/Boolean;", "getEnableGeolocationValidation", "()Ljava/lang/Boolean;", "getEnableQRCodeBypassForGeolocationValidation", "getEnablePopupModal", "getAutoSelectArrivalWindow", "getGifLoopCount", "getInventoryCheck", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetFacilitySettingsResponse implements Serializable {
    private final Boolean autoSelectArrivalWindow;
    private final Integer distanceInMeters;
    private final Boolean enableGeolocationValidation;
    private final Boolean enablePopupModal;
    private final Boolean enableQRCodeBypassForGeolocationValidation;
    private final List<Object> geolocationCoordinates;
    private final Integer gifLoopCount;
    private final Boolean inventoryCheck;
    private final String restaurantId;
    private final String restaurantName;

    @JvmOverloads
    public GetFacilitySettingsResponse() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFacilitySettingsResponse)) {
            return false;
        }
        GetFacilitySettingsResponse getFacilitySettingsResponse = (GetFacilitySettingsResponse) other;
        return Intrinsics.areEqual(this.restaurantId, getFacilitySettingsResponse.restaurantId) && Intrinsics.areEqual(this.restaurantName, getFacilitySettingsResponse.restaurantName) && Intrinsics.areEqual(this.distanceInMeters, getFacilitySettingsResponse.distanceInMeters) && Intrinsics.areEqual(this.geolocationCoordinates, getFacilitySettingsResponse.geolocationCoordinates) && Intrinsics.areEqual(this.enableGeolocationValidation, getFacilitySettingsResponse.enableGeolocationValidation) && Intrinsics.areEqual(this.enableQRCodeBypassForGeolocationValidation, getFacilitySettingsResponse.enableQRCodeBypassForGeolocationValidation) && Intrinsics.areEqual(this.enablePopupModal, getFacilitySettingsResponse.enablePopupModal) && Intrinsics.areEqual(this.autoSelectArrivalWindow, getFacilitySettingsResponse.autoSelectArrivalWindow) && Intrinsics.areEqual(this.gifLoopCount, getFacilitySettingsResponse.gifLoopCount) && Intrinsics.areEqual(this.inventoryCheck, getFacilitySettingsResponse.inventoryCheck);
    }

    public int hashCode() {
        int iHashCode = this.restaurantId.hashCode() * 31;
        String str = this.restaurantName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.distanceInMeters;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<Object> list = this.geolocationCoordinates;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.enableGeolocationValidation;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.enableQRCodeBypassForGeolocationValidation;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.enablePopupModal;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.autoSelectArrivalWindow;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num2 = this.gifLoopCount;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool5 = this.inventoryCheck;
        return iHashCode9 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        return "GetFacilitySettingsResponse(restaurantId=" + this.restaurantId + ", restaurantName=" + this.restaurantName + ", distanceInMeters=" + this.distanceInMeters + ", geolocationCoordinates=" + this.geolocationCoordinates + ", enableGeolocationValidation=" + this.enableGeolocationValidation + ", enableQRCodeBypassForGeolocationValidation=" + this.enableQRCodeBypassForGeolocationValidation + ", enablePopupModal=" + this.enablePopupModal + ", autoSelectArrivalWindow=" + this.autoSelectArrivalWindow + ", gifLoopCount=" + this.gifLoopCount + ", inventoryCheck=" + this.inventoryCheck + ")";
    }

    @JvmOverloads
    public GetFacilitySettingsResponse(String str, String str2, Integer num, List<Object> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num2, Boolean bool5) {
        Intrinsics.checkNotNullParameter(str, "restaurantId");
        this.restaurantId = str;
        this.restaurantName = str2;
        this.distanceInMeters = num;
        this.geolocationCoordinates = list;
        this.enableGeolocationValidation = bool;
        this.enableQRCodeBypassForGeolocationValidation = bool2;
        this.enablePopupModal = bool3;
        this.autoSelectArrivalWindow = bool4;
        this.gifLoopCount = num2;
        this.inventoryCheck = bool5;
    }

    public /* synthetic */ GetFacilitySettingsResponse(String str, String str2, Integer num, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num2, Boolean bool5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 0 : num, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? Boolean.FALSE : bool, (i & 32) != 0 ? Boolean.FALSE : bool2, (i & 64) != 0 ? Boolean.FALSE : bool3, (i & 128) != 0 ? Boolean.FALSE : bool4, (i & 256) != 0 ? 0 : num2, (i & 512) != 0 ? Boolean.FALSE : bool5);
    }
}
