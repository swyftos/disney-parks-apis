package com.disney.wdpro.dinecheckin.walkup;

import android.content.Context;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.manager.i;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.j;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010!J\u001b\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0017J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0017J\u0015\u0010&\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010!J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/manager/i;)V", "Lro/x;", "finderItem", "", "Lro/j$a;", "facetCategories", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "filterFacetsByCategory", "(Lro/x;[Lro/j$a;)Ljava/util/List;", "", "separator", "facetCategoryTypes", "buildFacetListString", "(Lro/x;Ljava/lang/String;[Lro/j$a;)Ljava/lang/String;", "getCuisineTypes", "(Lro/x;)Ljava/util/List;", "searchFacetByCategory", "(Lro/x;Lro/j$a;)Lcom/disney/wdpro/facility/model/FacilityFacet;", "text", "getFacilityVerifiedContent", "(Ljava/lang/String;)Ljava/lang/String;", "", "hasPriceRangeFacet", "(Lro/x;)Z", "getAddOnsFacet", "(Lro/x;)Ljava/lang/String;", "getDisplayPriceRange", "getDisplaySymbolPriceRange", "getAnnualDiscountFacets", "getAccessibilityFacets", "getDiningExperienceFacetString", "getCuisineTypesString", "Lcom/disney/wdpro/facilityui/manager/i;", "noInfoText", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityFacetUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityFacetUtil.kt\ncom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,156:1\n295#2,2:157\n774#2:159\n865#2:160\n866#2:163\n295#2,2:164\n12970#3,2:161\n*S KotlinDebug\n*F\n+ 1 FacilityFacetUtil.kt\ncom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil\n*L\n37#1:157,2\n97#1:159\n97#1:160\n97#1:163\n142#1:164,2\n98#1:161,2\n*E\n"})
public final class FacilityFacetUtil {
    public static final int $stable = 8;

    @NotNull
    private final i facetCategoryConfig;

    @NotNull
    private final String noInfoText;

    @Inject
    public FacilityFacetUtil(@NotNull Context context, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        this.facetCategoryConfig = iVar;
        String string = context.getString(R.string.dine_no_info_found);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.noInfoText = string;
    }

    private final String buildFacetListString(x finderItem, String separator, j.a... facetCategoryTypes) {
        List<FacilityFacet> listFilterFacetsByCategory = filterFacetsByCategory(finderItem, (j.a[]) Arrays.copyOf(facetCategoryTypes, facetCategoryTypes.length));
        return com.disney.wdpro.commons.utils.d.a(listFilterFacetsByCategory) ? "" : CollectionsKt.joinToString$default(listFilterFacetsByCategory, separator, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.dinecheckin.walkup.a
            public final Object invoke(Object obj) {
                return FacilityFacetUtil.buildFacetListString$lambda$0((FacilityFacet) obj);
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
        if (com.disney.wdpro.commons.utils.d.a(finderItem.getFacets())) {
            return CollectionsKt.emptyList();
        }
        final String strJ = this.facetCategoryConfig.j(j.a.CUISINE);
        List facets = finderItem.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(facets), new Function1() { // from class: com.disney.wdpro.dinecheckin.walkup.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FacilityFacetUtil.getCuisineTypes$lambda$0(strJ, (FacilityFacet) obj));
            }
        }), new Function1() { // from class: com.disney.wdpro.dinecheckin.walkup.c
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
        return y.b(text) ? this.noInfoText : text;
    }

    private final FacilityFacet searchFacetByCategory(x finderItem, j.a facetCategoryTypes) {
        String strJ = this.facetCategoryConfig.j(facetCategoryTypes);
        List facets = finderItem.getFacets();
        Object obj = null;
        if (facets == null) {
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

    @NotNull
    public final List<FacilityFacet> getAccessibilityFacets(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return filterFacetsByCategory(finderItem, j.a.ACCESSIBILITY_MOBILITIES, j.a.ACCESSIBILITY_HEARING_VISUAL, j.a.ACCESSIBILITY_PHYSICAL_CON, j.a.ACCESSIBILITY_SERVICE_ANIMALS);
    }

    @Nullable
    public final String getAddOnsFacet(@NotNull x finderItem) {
        Object next;
        String value;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        List facets = finderItem.getFacets();
        if (facets != null) {
            Iterator it = facets.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FacilityFacet) next).getCategory(), "RESERVATION_OFFERINGS"));
            FacilityFacet facilityFacet = (FacilityFacet) next;
            if (facilityFacet != null && (value = facilityFacet.getValue()) != null) {
                return StringsKt.trim(value).toString();
            }
        }
        return null;
    }

    @NotNull
    public final List<FacilityFacet> getAnnualDiscountFacets(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return filterFacetsByCategory(finderItem, j.a.ANNUAL_PASS);
    }

    @NotNull
    public final String getCuisineTypesString(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return getFacilityVerifiedContent(CollectionsKt.joinToString$default(getCuisineTypes(finderItem), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
    }

    @NotNull
    public final String getDiningExperienceFacetString(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return buildFacetListString(finderItem, "\n", j.a.DINING_EXP, j.a.TABLE_SERVICE);
    }

    @NotNull
    public final String getDisplayPriceRange(@NotNull x finderItem) {
        String value;
        String strReplace;
        String string;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FacilityFacet facilityFacetSearchFacetByCategory = searchFacetByCategory(finderItem, j.a.PRICE_RANGE);
        return (facilityFacetSearchFacetByCategory == null || (value = facilityFacetSearchFacetByCategory.getValue()) == null || (strReplace = new Regex(CheckInConstantsKt.REGEX_DINE_PRICE_RANGE_SYMBOL).replace(value, "")) == null || (string = StringsKt.trim(strReplace).toString()) == null) ? "" : string;
    }

    @NotNull
    public final String getDisplaySymbolPriceRange(@NotNull x finderItem) {
        String value;
        String strReplace;
        String string;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FacilityFacet facilityFacetSearchFacetByCategory = searchFacetByCategory(finderItem, j.a.PRICE_RANGE);
        return (facilityFacetSearchFacetByCategory == null || (value = facilityFacetSearchFacetByCategory.getValue()) == null || (strReplace = new Regex(CheckInConstantsKt.REGEX_SELECT_STRING_BETWEEN_PARENTHESIS).replace(value, "")) == null || (string = StringsKt.trim(strReplace).toString()) == null) ? "" : string;
    }

    public final boolean hasPriceRangeFacet(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return searchFacetByCategory(finderItem, j.a.PRICE_RANGE) != null;
    }
}
