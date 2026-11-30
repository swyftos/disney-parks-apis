package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"getRawHeight", "", "Lcom/disney/wdpro/facility/model/Facility;", "getHeightInInches", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/FacilityExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n774#2:37\n865#2,2:38\n*S KotlinDebug\n*F\n+ 1 FacilityExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/FacilityExtensionsKt\n*L\n14#1:37\n14#1:38,2\n*E\n"})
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

    @NotNull
    public static final String getRawHeight(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        List facets = facility.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : facets) {
            if (Intrinsics.areEqual(((FacilityFacet) obj).getCategory(), OTUXParamsKeys.OT_UX_HEIGHT)) {
                arrayList.add(obj);
            }
        }
        FacilityFacet facilityFacet = !arrayList.isEmpty() ? (FacilityFacet) arrayList.get(0) : null;
        if (!Intrinsics.areEqual(facilityFacet != null ? facilityFacet.getCategory() : null, OTUXParamsKeys.OT_UX_HEIGHT)) {
            return "";
        }
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
}
