package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u008a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\u0006HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b \u0010\u001cR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b!\u0010\u0017R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\"\u0010\u001c¨\u00064"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/GetFacilitySettingsResponse;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.RESTAURANT_ID, "", "restaurantName", "distanceInMeters", "", "geolocationCoordinates", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/MooGeolocationCoordinates;", "enableGeolocationValidation", "", "enableQRCodeBypassForGeolocationValidation", "enablePopupModal", "autoSelectArrivalWindow", "gifLoopCount", "inventoryCheck", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getRestaurantId", "()Ljava/lang/String;", "getRestaurantName", "getDistanceInMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGeolocationCoordinates", "()Ljava/util/List;", "getEnableGeolocationValidation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnableQRCodeBypassForGeolocationValidation", "getEnablePopupModal", "getAutoSelectArrivalWindow", "getGifLoopCount", "getInventoryCheck", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/GetFacilitySettingsResponse;", "equals", "other", "", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetFacilitySettingsResponse implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final Boolean autoSelectArrivalWindow;

    @Nullable
    private final Integer distanceInMeters;

    @Nullable
    private final Boolean enableGeolocationValidation;

    @Nullable
    private final Boolean enablePopupModal;

    @Nullable
    private final Boolean enableQRCodeBypassForGeolocationValidation;

    @Nullable
    private final List<MooGeolocationCoordinates> geolocationCoordinates;

    @Nullable
    private final Integer gifLoopCount;

    @Nullable
    private final Boolean inventoryCheck;

    @NotNull
    private final String restaurantId;

    @Nullable
    private final String restaurantName;

    @JvmOverloads
    public GetFacilitySettingsResponse() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetFacilitySettingsResponse copy$default(GetFacilitySettingsResponse getFacilitySettingsResponse, String str, String str2, Integer num, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num2, Boolean bool5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getFacilitySettingsResponse.restaurantId;
        }
        if ((i & 2) != 0) {
            str2 = getFacilitySettingsResponse.restaurantName;
        }
        if ((i & 4) != 0) {
            num = getFacilitySettingsResponse.distanceInMeters;
        }
        if ((i & 8) != 0) {
            list = getFacilitySettingsResponse.geolocationCoordinates;
        }
        if ((i & 16) != 0) {
            bool = getFacilitySettingsResponse.enableGeolocationValidation;
        }
        if ((i & 32) != 0) {
            bool2 = getFacilitySettingsResponse.enableQRCodeBypassForGeolocationValidation;
        }
        if ((i & 64) != 0) {
            bool3 = getFacilitySettingsResponse.enablePopupModal;
        }
        if ((i & 128) != 0) {
            bool4 = getFacilitySettingsResponse.autoSelectArrivalWindow;
        }
        if ((i & 256) != 0) {
            num2 = getFacilitySettingsResponse.gifLoopCount;
        }
        if ((i & 512) != 0) {
            bool5 = getFacilitySettingsResponse.inventoryCheck;
        }
        Integer num3 = num2;
        Boolean bool6 = bool5;
        Boolean bool7 = bool3;
        Boolean bool8 = bool4;
        Boolean bool9 = bool;
        Boolean bool10 = bool2;
        return getFacilitySettingsResponse.copy(str, str2, num, list, bool9, bool10, bool7, bool8, num3, bool6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getInventoryCheck() {
        return this.inventoryCheck;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final List<MooGeolocationCoordinates> component4() {
        return this.geolocationCoordinates;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getEnablePopupModal() {
        return this.enablePopupModal;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getAutoSelectArrivalWindow() {
        return this.autoSelectArrivalWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getGifLoopCount() {
        return this.gifLoopCount;
    }

    @NotNull
    public final GetFacilitySettingsResponse copy(@NotNull String restaurantId, @Nullable String restaurantName, @Nullable Integer distanceInMeters, @Nullable List<MooGeolocationCoordinates> geolocationCoordinates, @Nullable Boolean enableGeolocationValidation, @Nullable Boolean enableQRCodeBypassForGeolocationValidation, @Nullable Boolean enablePopupModal, @Nullable Boolean autoSelectArrivalWindow, @Nullable Integer gifLoopCount, @Nullable Boolean inventoryCheck) {
        Intrinsics.checkNotNullParameter(restaurantId, ServicesConstants.RESTAURANT_ID);
        return new GetFacilitySettingsResponse(restaurantId, restaurantName, distanceInMeters, geolocationCoordinates, enableGeolocationValidation, enableQRCodeBypassForGeolocationValidation, enablePopupModal, autoSelectArrivalWindow, gifLoopCount, inventoryCheck);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFacilitySettingsResponse)) {
            return false;
        }
        GetFacilitySettingsResponse getFacilitySettingsResponse = (GetFacilitySettingsResponse) other;
        return Intrinsics.areEqual(this.restaurantId, getFacilitySettingsResponse.restaurantId) && Intrinsics.areEqual(this.restaurantName, getFacilitySettingsResponse.restaurantName) && Intrinsics.areEqual(this.distanceInMeters, getFacilitySettingsResponse.distanceInMeters) && Intrinsics.areEqual(this.geolocationCoordinates, getFacilitySettingsResponse.geolocationCoordinates) && Intrinsics.areEqual(this.enableGeolocationValidation, getFacilitySettingsResponse.enableGeolocationValidation) && Intrinsics.areEqual(this.enableQRCodeBypassForGeolocationValidation, getFacilitySettingsResponse.enableQRCodeBypassForGeolocationValidation) && Intrinsics.areEqual(this.enablePopupModal, getFacilitySettingsResponse.enablePopupModal) && Intrinsics.areEqual(this.autoSelectArrivalWindow, getFacilitySettingsResponse.autoSelectArrivalWindow) && Intrinsics.areEqual(this.gifLoopCount, getFacilitySettingsResponse.gifLoopCount) && Intrinsics.areEqual(this.inventoryCheck, getFacilitySettingsResponse.inventoryCheck);
    }

    @Nullable
    public final Boolean getAutoSelectArrivalWindow() {
        return this.autoSelectArrivalWindow;
    }

    @Nullable
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final Boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    @Nullable
    public final Boolean getEnablePopupModal() {
        return this.enablePopupModal;
    }

    @Nullable
    public final Boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    @Nullable
    public final List<MooGeolocationCoordinates> getGeolocationCoordinates() {
        return this.geolocationCoordinates;
    }

    @Nullable
    public final Integer getGifLoopCount() {
        return this.gifLoopCount;
    }

    @Nullable
    public final Boolean getInventoryCheck() {
        return this.inventoryCheck;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @Nullable
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    public int hashCode() {
        int iHashCode = this.restaurantId.hashCode() * 31;
        String str = this.restaurantName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.distanceInMeters;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<MooGeolocationCoordinates> list = this.geolocationCoordinates;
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

    @NotNull
    public String toString() {
        return "GetFacilitySettingsResponse(restaurantId=" + this.restaurantId + ", restaurantName=" + this.restaurantName + ", distanceInMeters=" + this.distanceInMeters + ", geolocationCoordinates=" + this.geolocationCoordinates + ", enableGeolocationValidation=" + this.enableGeolocationValidation + ", enableQRCodeBypassForGeolocationValidation=" + this.enableQRCodeBypassForGeolocationValidation + ", enablePopupModal=" + this.enablePopupModal + ", autoSelectArrivalWindow=" + this.autoSelectArrivalWindow + ", gifLoopCount=" + this.gifLoopCount + ", inventoryCheck=" + this.inventoryCheck + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str) {
        this(str, null, null, null, null, null, null, null, null, null, 1022, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2) {
        this(str, str2, null, null, null, null, null, null, null, null, 1020, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num) {
        this(str, str2, num, null, null, null, null, null, null, null, 1016, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list) {
        this(str, str2, num, list, null, null, null, null, null, null, OppErrorCodes.MOO_ARRIVAL_WINDOW_NO_INVENTORY_AVAILABLE, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool) {
        this(str, str2, num, list, bool, null, null, null, null, null, 992, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this(str, str2, num, list, bool, bool2, null, null, null, null, 960, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this(str, str2, num, list, bool, bool2, bool3, null, null, null, 896, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
        this(str, str2, num, list, bool, bool2, bool3, bool4, null, null, 768, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Integer num2) {
        this(str, str2, num, list, bool, bool2, bool3, bool4, num2, null, 512, null);
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
    }

    @JvmOverloads
    public GetFacilitySettingsResponse(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable List<MooGeolocationCoordinates> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Integer num2, @Nullable Boolean bool5) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.RESTAURANT_ID);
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
