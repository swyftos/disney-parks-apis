package com.disney.wdpro.recommender.core.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\f\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0002¨\u0006\u000f"}, d2 = {"isCategory", "", "", "facet", "Lcom/disney/wdpro/recommender/core/model/FacilityFacetId;", "isCategoryHeight", "isCategoryAnyHeight", "isCategoryVirtualQueue", "isCategoryExpeditedAccess", "isCategoryFlexExpeditedAccessWDW", "isCategoryFlexExpeditedAccessDLR", "isCategoryMobileOrder", "isQuickServiceRestaurant", "isCategoryInterests", "toFacetType", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityFacetId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityFacetId.kt\ncom/disney/wdpro/recommender/core/model/FacilityFacetIdKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,103:1\n1400#2,2:104\n*S KotlinDebug\n*F\n+ 1 FacilityFacetId.kt\ncom/disney/wdpro/recommender/core/model/FacilityFacetIdKt\n*L\n99#1:104,2\n*E\n"})
public final class FacilityFacetIdKt {
    public static final boolean isCategory(@Nullable String str, @NotNull FacilityFacetId facilityFacetId) {
        Intrinsics.checkNotNullParameter(facilityFacetId, "facet");
        return facilityFacetId.isCategory(str);
    }

    public static final boolean isCategoryAnyHeight(@Nullable String str) {
        return FacilityFacetId.AnyHeight.isCategory(str);
    }

    public static final boolean isCategoryExpeditedAccess(@Nullable String str) {
        return FacilityFacetId.ExpeditedAccess.isCategory(str);
    }

    public static final boolean isCategoryFlexExpeditedAccessDLR(@Nullable String str) {
        return FacilityFacetId.FlexExpeditedAccessDLR.isCategory(str);
    }

    public static final boolean isCategoryFlexExpeditedAccessWDW(@Nullable String str) {
        return FacilityFacetId.FlexExpeditedAccessWDW.isCategory(str);
    }

    public static final boolean isCategoryHeight(@Nullable String str) {
        return FacilityFacetId.Height.isCategory(str);
    }

    public static final boolean isCategoryInterests(@Nullable String str) {
        return FacilityFacetId.Interests.isCategory(str);
    }

    public static final boolean isCategoryMobileOrder(@Nullable String str) {
        return FacilityFacetId.MobileOrder.isCategory(str);
    }

    public static final boolean isCategoryVirtualQueue(@Nullable String str) {
        return FacilityFacetId.VirtualQueue.isCategory(str);
    }

    public static final boolean isQuickServiceRestaurant(@Nullable String str) {
        return FacilityFacetId.QuickServiceRestaurant.isCategory(str);
    }

    @Nullable
    public static final FacilityFacetId toFacetType(@Nullable String str) {
        for (FacilityFacetId facilityFacetId : FacilityFacetId.values()) {
            if (facilityFacetId.isCategory(str)) {
                return facilityFacetId;
            }
        }
        return null;
    }
}
