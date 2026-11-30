package com.disney.wdpro.sag.common.ext;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.sag.util.FacilityUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import ro.v;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\t*\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\f\"\u0015\u0010\u000e\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facility/model/Facility;", "", "getAncestorSimpleName", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/lang/String;", "getAncestorId", "getAncestorName", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getLocationValidatorCoordinates", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "", "Lro/x;", "toFacilitiesWithAncestors", "(Ljava/util/List;)Ljava/util/List;", "getOneSourceId", "oneSourceId", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/sag/common/ext/FacilityExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1617#2,9:59\n1869#2:68\n1870#2:70\n1626#2:71\n774#2:72\n865#2,2:73\n1#3:69\n*S KotlinDebug\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/sag/common/ext/FacilityExtensionsKt\n*L\n52#1:59,9\n52#1:68\n52#1:70\n52#1:71\n54#1:72\n54#1:73,2\n52#1:69\n*E\n"})
public final class FacilityExtensionsKt {
    @NotNull
    public static final String getAncestorId(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String ancestorThemeParkId = facility.getAncestorThemeParkId();
        if (ancestorThemeParkId != null && ancestorThemeParkId.length() != 0) {
            String ancestorThemeParkId2 = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId2, "getAncestorThemeParkId(...)");
            return ancestorThemeParkId2;
        }
        String ancestorEntertainmentVenueId = facility.getAncestorEntertainmentVenueId();
        if (ancestorEntertainmentVenueId != null && ancestorEntertainmentVenueId.length() != 0) {
            String ancestorEntertainmentVenueId2 = facility.getAncestorEntertainmentVenueId();
            Intrinsics.checkNotNullExpressionValue(ancestorEntertainmentVenueId2, "getAncestorEntertainmentVenueId(...)");
            return ancestorEntertainmentVenueId2;
        }
        String ancestorWaterParkId = facility.getAncestorWaterParkId();
        if (ancestorWaterParkId != null && ancestorWaterParkId.length() != 0) {
            String ancestorWaterParkId2 = facility.getAncestorWaterParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorWaterParkId2, "getAncestorWaterParkId(...)");
            return ancestorWaterParkId2;
        }
        String ancestorResortId = facility.getAncestorResortId();
        if (ancestorResortId == null || ancestorResortId.length() == 0) {
            return "";
        }
        String ancestorResortId2 = facility.getAncestorResortId();
        Intrinsics.checkNotNullExpressionValue(ancestorResortId2, "getAncestorResortId(...)");
        return ancestorResortId2;
    }

    @NotNull
    public static final String getAncestorName(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String ancestorThemePark = facility.getAncestorThemePark();
        if (ancestorThemePark != null && ancestorThemePark.length() != 0) {
            String ancestorThemePark2 = facility.getAncestorThemePark();
            Intrinsics.checkNotNullExpressionValue(ancestorThemePark2, "getAncestorThemePark(...)");
            return ancestorThemePark2;
        }
        String ancestorEntertainmentVenue = facility.getAncestorEntertainmentVenue();
        if (ancestorEntertainmentVenue != null && ancestorEntertainmentVenue.length() != 0) {
            String ancestorEntertainmentVenue2 = facility.getAncestorEntertainmentVenue();
            Intrinsics.checkNotNullExpressionValue(ancestorEntertainmentVenue2, "getAncestorEntertainmentVenue(...)");
            return ancestorEntertainmentVenue2;
        }
        String ancestorWaterPark = facility.getAncestorWaterPark();
        if (ancestorWaterPark != null && ancestorWaterPark.length() != 0) {
            String ancestorWaterPark2 = facility.getAncestorWaterPark();
            Intrinsics.checkNotNullExpressionValue(ancestorWaterPark2, "getAncestorWaterPark(...)");
            return ancestorWaterPark2;
        }
        String ancestorResort = facility.getAncestorResort();
        if (ancestorResort == null || ancestorResort.length() == 0) {
            return "";
        }
        String ancestorResort2 = facility.getAncestorResort();
        Intrinsics.checkNotNullExpressionValue(ancestorResort2, "getAncestorResort(...)");
        return ancestorResort2;
    }

    @NotNull
    public static final String getAncestorSimpleName(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        Regex alphanumeric_characters_regex = ScanAndGoConstants.INSTANCE.getALPHANUMERIC_CHARACTERS_REGEX();
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String upperCase = alphanumeric_characters_regex.replace(name, "").toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @NotNull
    public static final Coordinates getLocationValidatorCoordinates(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        return new Coordinates(facility.getLatitude(), facility.getLongitude());
    }

    @NotNull
    public static final String getOneSourceId(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        FacilityUtils facilityUtils = FacilityUtils.INSTANCE;
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return facilityUtils.getOneSourceId(id);
    }

    @NotNull
    public static final List<Facility> toFacilitiesWithAncestors(@NotNull List<? extends x> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            v vVar = (x) it.next();
            v vVar2 = vVar instanceof v ? vVar : null;
            Facility facilityK = vVar2 != null ? vVar2.k() : null;
            if (facilityK != null) {
                arrayList.add(facilityK);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (getAncestorId((Facility) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toList(arrayList2);
    }
}
