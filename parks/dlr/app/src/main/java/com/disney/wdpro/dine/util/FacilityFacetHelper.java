package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.manager.i;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.SequencesKt;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;
import ro.j;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b$\u0010\"J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0017J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0017J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010\"J\u0017\u0010(\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b(\u0010\"J\u0017\u0010)\u001a\u00020\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b)\u0010 J\u0017\u0010*\u001a\u00020\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010 J\u0017\u0010+\u001a\u00020\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b+\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010-\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/dine/util/FacilityFacetHelper;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/manager/i;)V", "Lro/x;", "finderItem", "", "Lro/j$a;", "facetCategories", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "filterFacetsByCategory", "(Lro/x;[Lro/j$a;)Ljava/util/List;", "", "separator", "facetCategoryTypes", "buildFacetListString", "(Lro/x;Ljava/lang/String;[Lro/j$a;)Ljava/lang/String;", "getCuisineTypes", "(Lro/x;)Ljava/util/List;", "searchFacetByCategory", "(Lro/x;Lro/j$a;)Lcom/disney/wdpro/facility/model/FacilityFacet;", "searchFacetByFacetId", "text", "getFacilityVerifiedContent", "(Ljava/lang/String;)Ljava/lang/String;", "", "hasPriceRangeFacet", "(Lro/x;)Z", "getAddOnsFacet", "(Lro/x;)Ljava/lang/String;", "getDisplayPriceRange", "getDisplaySymbolPriceRange", "getAnnualDiscountFacets", "getAccessibilityFacets", "getDiningExperienceFacetString", "getCuisineTypesString", "isDineCancelCtaHidden", "isDineModifyCtaHidden", "isDineUpdatePartyCtaHidden", "Lcom/disney/wdpro/facilityui/manager/i;", "noInfoText", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityFacetHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityFacetHelper.kt\ncom/disney/wdpro/dine/util/FacilityFacetHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,193:1\n777#2:194\n873#2:195\n874#2:198\n296#2,2:199\n296#2,2:201\n13225#3,2:196\n*S KotlinDebug\n*F\n+ 1 FacilityFacetHelper.kt\ncom/disney/wdpro/dine/util/FacilityFacetHelper\n*L\n124#1:194\n124#1:195\n124#1:198\n169#1:199,2\n179#1:201,2\n125#1:196,2\n*E\n"})
public final class FacilityFacetHelper {

    @NotNull
    private final i facetCategoryConfig;

    @NotNull
    private final String noInfoText;

    @Inject
    public FacilityFacetHelper(@NotNull Context context, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        this.facetCategoryConfig = iVar;
        String string = context.getString(R.string.dine_no_info_found);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.noInfoText = string;
    }

    private final String buildFacetListString(x finderItem, String separator, j.a... facetCategoryTypes) {
        List<FacilityFacet> listFilterFacetsByCategory = filterFacetsByCategory(finderItem, (j.a[]) Arrays.copyOf(facetCategoryTypes, facetCategoryTypes.length));
        return com.disney.wdpro.commons.utils.d.a(listFilterFacetsByCategory) ? "" : CollectionsKt.joinToString$default(listFilterFacetsByCategory, separator, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.dine.util.d
            public final Object invoke(Object obj) {
                return FacilityFacetHelper.buildFacetListString$lambda$0((FacilityFacet) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildFacetListString$lambda$0(FacilityFacet facilityFacet) {
        Intrinsics.checkNotNullParameter(facilityFacet, "it");
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    private final List<FacilityFacet> filterFacetsByCategory(x finderItem, j.a... facetCategories) {
        if (com.disney.wdpro.commons.utils.d.a(finderItem.getFacets())) {
            return CollectionsKt.emptyList();
        }
        List facets = finderItem.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : facets) {
            FacilityFacet facilityFacet = (FacilityFacet) obj;
            for (j.a aVar : facetCategories) {
                if (Intrinsics.areEqual(facilityFacet.getCategory(), this.facetCategoryConfig.j(aVar))) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    private final List<String> getCuisineTypes(x finderItem) {
        if (finderItem == null || com.disney.wdpro.commons.utils.d.a(finderItem.getFacets())) {
            return CollectionsKt.emptyList();
        }
        final String strJ = this.facetCategoryConfig.j(j.a.CUISINE);
        List facets = finderItem.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(facets), new Function1() { // from class: com.disney.wdpro.dine.util.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FacilityFacetHelper.getCuisineTypes$lambda$0(strJ, (FacilityFacet) obj));
            }
        }), new Function1() { // from class: com.disney.wdpro.dine.util.f
            public final Object invoke(Object obj) {
                return ((FacilityFacet) obj).getValue();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getCuisineTypes$lambda$0(String str, FacilityFacet facilityFacet) {
        return Intrinsics.areEqual(facilityFacet.getCategory(), str);
    }

    private final String getFacilityVerifiedContent(String text) {
        return y.b(text) ? "" : text;
    }

    private final FacilityFacet searchFacetByCategory(x finderItem, j.a facetCategoryTypes) {
        List facets;
        String strJ = this.facetCategoryConfig.j(facetCategoryTypes);
        Object obj = null;
        if (finderItem == null || (facets = finderItem.getFacets()) == null) {
            return null;
        }
        for (Object obj2 : facets) {
            if (Intrinsics.areEqual(((FacilityFacet) obj2).getCategory(), strJ)) {
                obj = obj2;
                break;
            }
        }
        return (FacilityFacet) obj;
    }

    private final FacilityFacet searchFacetByFacetId(x finderItem, j.a facetCategoryTypes) {
        List facets;
        String strJ = this.facetCategoryConfig.j(facetCategoryTypes);
        Object obj = null;
        if (finderItem == null || (facets = finderItem.getFacets()) == null) {
            return null;
        }
        for (Object obj2 : facets) {
            if (Intrinsics.areEqual(((FacilityFacet) obj2).getFacetId(), strJ)) {
                obj = obj2;
                break;
            }
        }
        return (FacilityFacet) obj;
    }

    @NotNull
    public final List<FacilityFacet> getAccessibilityFacets(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return filterFacetsByCategory(finderItem, j.a.ACCESSIBILITY_MOBILITIES, j.a.ACCESSIBILITY_HEARING_VISUAL, j.a.ACCESSIBILITY_PHYSICAL_CON, j.a.ACCESSIBILITY_SERVICE_ANIMALS);
    }

    @Nullable
    public final String getAddOnsFacet(@NotNull x finderItem) {
        String value;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FacilityFacet facilityFacetSearchFacetByCategory = searchFacetByCategory(finderItem, j.a.RESERVATION_OFFERINGS);
        if (facilityFacetSearchFacetByCategory == null || (value = facilityFacetSearchFacetByCategory.getValue()) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) value).toString();
    }

    @NotNull
    public final List<FacilityFacet> getAnnualDiscountFacets(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return filterFacetsByCategory(finderItem, j.a.ANNUAL_PASS);
    }

    @NotNull
    public final String getCuisineTypesString(@Nullable x finderItem) {
        return getFacilityVerifiedContent(CollectionsKt.joinToString$default(getCuisineTypes(finderItem), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
    }

    @NotNull
    public final String getDiningExperienceFacetString(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return buildFacetListString(finderItem, StringUtils.NEW_LINE, j.a.DINING_EXP, j.a.TABLE_SERVICE);
    }

    @NotNull
    public final String getDisplayPriceRange(@NotNull x finderItem) {
        String value;
        String strReplace;
        String string;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FacilityFacet facilityFacetSearchFacetByCategory = searchFacetByCategory(finderItem, j.a.PRICE_RANGE);
        return (facilityFacetSearchFacetByCategory == null || (value = facilityFacetSearchFacetByCategory.getValue()) == null || (strReplace = new Regex(Constants.REGEX_DINE_PRICE_RANGE_SYMBOL).replace(value, "")) == null || (string = StringsKt.trim((CharSequence) strReplace).toString()) == null) ? "" : string;
    }

    @NotNull
    public final String getDisplaySymbolPriceRange(@NotNull x finderItem) {
        String value;
        String strReplace;
        String string;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FacilityFacet facilityFacetSearchFacetByCategory = searchFacetByCategory(finderItem, j.a.PRICE_RANGE);
        return (facilityFacetSearchFacetByCategory == null || (value = facilityFacetSearchFacetByCategory.getValue()) == null || (strReplace = new Regex(Constants.REGEX_SELECT_STRING_BETWEEN_PARENTHESIS).replace(value, "")) == null || (string = StringsKt.trim((CharSequence) strReplace).toString()) == null) ? "" : string;
    }

    public final boolean hasPriceRangeFacet(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return searchFacetByCategory(finderItem, j.a.PRICE_RANGE) != null;
    }

    public final boolean isDineCancelCtaHidden(@Nullable x finderItem) {
        String value;
        FacilityFacet facilityFacetSearchFacetByFacetId = searchFacetByFacetId(finderItem, j.a.DINE_REMOVE_CANCEL);
        if (facilityFacetSearchFacetByFacetId == null || (value = facilityFacetSearchFacetByFacetId.getValue()) == null) {
            return false;
        }
        return !(value.length() == 0);
    }

    public final boolean isDineModifyCtaHidden(@Nullable x finderItem) {
        String value;
        FacilityFacet facilityFacetSearchFacetByFacetId = searchFacetByFacetId(finderItem, j.a.DINE_REMOVE_MODIFY);
        if (facilityFacetSearchFacetByFacetId == null || (value = facilityFacetSearchFacetByFacetId.getValue()) == null) {
            return false;
        }
        return !(value.length() == 0);
    }

    public final boolean isDineUpdatePartyCtaHidden(@Nullable x finderItem) {
        String value;
        FacilityFacet facilityFacetSearchFacetByFacetId = searchFacetByFacetId(finderItem, j.a.DINE_REMOVE_UPDATE_PARTY);
        if (facilityFacetSearchFacetByFacetId == null || (value = facilityFacetSearchFacetByFacetId.getValue()) == null) {
            return false;
        }
        return !(value.length() == 0);
    }
}
