package com.disney.wdpro.sag.util;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/util/FacilityUtils;", "", "<init>", "()V", "THEME_PARK", "", "ENTERTAINMENT", "RESORT", "WATER_PARK", "MAGIC_KINGDOM_ID", "ANIMAL_KINGDOM_ID", "HOLLYWOOD_STUDIO_ID", "EPCOT_ID", "DISNEYLAND_PARK", "CALIFORNIA_ADVENTURE", "getOneSourceId", "facilityId", "getPropertyOrderPriority", "", "facilityType", "getParkOrderPriority", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FacilityUtils {
    public static final int $stable = 0;

    @NotNull
    private static final String ANIMAL_KINGDOM_ID = "80007823";

    @NotNull
    private static final String CALIFORNIA_ADVENTURE = "336894";

    @NotNull
    private static final String DISNEYLAND_PARK = "330339";

    @NotNull
    private static final String ENTERTAINMENT = "Entertainment-Venue";

    @NotNull
    private static final String EPCOT_ID = "80007838";

    @NotNull
    private static final String HOLLYWOOD_STUDIO_ID = "80007998";

    @NotNull
    public static final FacilityUtils INSTANCE = new FacilityUtils();

    @NotNull
    private static final String MAGIC_KINGDOM_ID = "80007944";

    @NotNull
    private static final String RESORT = "resort";

    @NotNull
    private static final String THEME_PARK = "theme-park";

    @NotNull
    private static final String WATER_PARK = "water-park";

    private FacilityUtils() {
    }

    private final int getParkOrderPriority(String facilityType) {
        if (StringsKt.contains$default(facilityType, MAGIC_KINGDOM_ID, false, 2, (Object) null)) {
            return 10;
        }
        if (StringsKt.contains$default(facilityType, EPCOT_ID, false, 2, (Object) null)) {
            return 9;
        }
        if (StringsKt.contains$default(facilityType, HOLLYWOOD_STUDIO_ID, false, 2, (Object) null)) {
            return 8;
        }
        if (StringsKt.contains$default(facilityType, ANIMAL_KINGDOM_ID, false, 2, (Object) null)) {
            return 7;
        }
        if (StringsKt.contains$default(facilityType, DISNEYLAND_PARK, false, 2, (Object) null)) {
            return 6;
        }
        return StringsKt.contains$default(facilityType, CALIFORNIA_ADVENTURE, false, 2, (Object) null) ? 5 : 4;
    }

    @NotNull
    public final String getOneSourceId(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null);
        return !listSplit$default.isEmpty() ? (String) listSplit$default.get(0) : facilityId;
    }

    public final int getPropertyOrderPriority(@NotNull String facilityType) {
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        if (StringsKt.contains$default(facilityType, THEME_PARK, false, 2, (Object) null)) {
            return getParkOrderPriority(facilityType);
        }
        if (StringsKt.contains$default(facilityType, ENTERTAINMENT, false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.contains$default(facilityType, WATER_PARK, false, 2, (Object) null)) {
            return 2;
        }
        return StringsKt.contains$default(facilityType, RESORT, false, 2, (Object) null) ? 1 : 0;
    }
}
