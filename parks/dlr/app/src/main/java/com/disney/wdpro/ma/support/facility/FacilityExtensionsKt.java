package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0005¨\u0006\u0006"}, d2 = {"getRawHeight", "", "Lcom/disney/wdpro/facility/model/Facility;", "getHeightInInches", "getOneSourceParkId", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "ma-facility_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/ma/support/facility/FacilityExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n774#2:46\n865#2,2:47\n*S KotlinDebug\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/ma/support/facility/FacilityExtensionsKt\n*L\n9#1:46\n9#1:47,2\n*E\n"})
public final class FacilityExtensionsKt {
    @NotNull
    public static final String getHeightInInches(@NotNull Facility facility) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String rawHeight = getRawHeight(facility);
        if (Intrinsics.areEqual(rawHeight, "Any Height") || (iIndexOf$default = StringsKt.indexOf$default(rawHeight, "(", 0, false, 6, (Object) null)) == -1) {
            return rawHeight;
        }
        String strSubstring = rawHeight.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strReplace$default = StringsKt.replace$default(strSubstring, "in", "\"", false, 4, (Object) null);
        String strSubstring2 = rawHeight.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strReplace$default + strSubstring2;
    }

    @Nullable
    public static final String getOneSourceParkId(@NotNull Facility facility) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String ancestorThemeParkId = facility.getAncestorThemeParkId();
        if (ancestorThemeParkId == null || (listSplit$default = StringsKt.split$default(ancestorThemeParkId, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        return (String) CollectionsKt.firstOrNull(listSplit$default);
    }

    @NotNull
    public static final String getRawHeight(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        List facets = facility.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : facets) {
            if (Intrinsics.areEqual(((FacilityFacet) obj).getCategory(), "height")) {
                arrayList.add(obj);
            }
        }
        FacilityFacet facilityFacet = !arrayList.isEmpty() ? (FacilityFacet) arrayList.get(0) : null;
        if (!Intrinsics.areEqual(facilityFacet != null ? facilityFacet.getCategory() : null, "height")) {
            return "";
        }
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @Nullable
    public static final String getOneSourceParkId(@NotNull MAFacility mAFacility) {
        Intrinsics.checkNotNullParameter(mAFacility, "<this>");
        return (String) CollectionsKt.firstOrNull(StringsKt.split$default(mAFacility.getOneSourceId(), new String[]{";"}, false, 0, 6, (Object) null));
    }
}
