package com.disney.wdpro.dine.mvvm.common.model;

import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.dine.util.Constants;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facilityui.manager.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;
import ro.j;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lro/x;", "", "getAncestorLandOrEmpty", "(Lro/x;)Ljava/lang/String;", "getAncestorParkOrEmpty", "getAncestorLandAndPark", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "getExperienceType", "(Lro/x;Lcom/disney/wdpro/facilityui/manager/i;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/MealPeriod;", "defaultValue", "getPriceRangeSymbolOrDefault", "(Lcom/disney/wdpro/facility/model/MealPeriod;Ljava/lang/String;)Ljava/lang/String;", "getPriceRangeDescriptionOrDefault", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "FinderItemUtils")
@SourceDebugExtension({"SMAP\nFinderExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/FinderItemUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n296#2,2:78\n*S KotlinDebug\n*F\n+ 1 FinderExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/FinderItemUtils\n*L\n51#1:78,2\n*E\n"})
public final class FinderItemUtils {
    @NotNull
    public static final String getAncestorLandAndPark(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (getAncestorParkOrEmpty(xVar).length() <= 0) {
            return getAncestorLandOrEmpty(xVar);
        }
        return getAncestorLandOrEmpty(xVar) + StringUtils.COMMA_SPACE_DELIMITER + getAncestorParkOrEmpty(xVar);
    }

    @NotNull
    public static final String getAncestorLandOrEmpty(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String strIfNullOrEmptyThen = StringExtensionsKt.ifNullOrEmptyThen(xVar.getAncestorLand(), xVar.getAncestorResort());
        return strIfNullOrEmptyThen == null ? "" : strIfNullOrEmptyThen;
    }

    @NotNull
    public static final String getAncestorParkOrEmpty(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String strIfNullOrEmptyThen = StringExtensionsKt.ifNullOrEmptyThen(xVar.getAncestorThemePark(), xVar.getAncestorEntertainmentVenue());
        return strIfNullOrEmptyThen == null ? "" : strIfNullOrEmptyThen;
    }

    @Nullable
    public static final String getExperienceType(@NotNull x xVar, @NotNull i iVar) {
        FacilityFacet facilityFacet;
        Object next;
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        if (d.a(xVar.getFacets())) {
            return null;
        }
        String strI = iVar.i(iVar.e(j.a.DINING_EXP));
        List facets = xVar.getFacets();
        if (facets != null) {
            Iterator it = facets.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(strI != null ? strI.equals(((FacilityFacet) next).getValue()) : false));
            facilityFacet = (FacilityFacet) next;
        } else {
            facilityFacet = null;
        }
        if (facilityFacet != null) {
            return facilityFacet.getValue();
        }
        return null;
    }

    @NotNull
    public static final String getPriceRangeDescriptionOrDefault(@NotNull MealPeriod mealPeriod, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mealPeriod, "<this>");
        Intrinsics.checkNotNullParameter(str, "defaultValue");
        String price = mealPeriod.getPrice();
        if (price == null || price.length() == 0) {
            return str;
        }
        String price2 = mealPeriod.getPrice();
        Intrinsics.checkNotNullExpressionValue(price2, "getPrice(...)");
        return StringsKt.trim((CharSequence) new Regex(Constants.REGEX_DINE_PRICE_RANGE_SYMBOL).replace(price2, "")).toString();
    }

    @NotNull
    public static final String getPriceRangeSymbolOrDefault(@NotNull MealPeriod mealPeriod, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mealPeriod, "<this>");
        Intrinsics.checkNotNullParameter(str, "defaultValue");
        String price = mealPeriod.getPrice();
        if (price == null || price.length() == 0) {
            return str;
        }
        String price2 = mealPeriod.getPrice();
        Intrinsics.checkNotNullExpressionValue(price2, "getPrice(...)");
        return StringsKt.trim((CharSequence) new Regex(Constants.REGEX_SELECT_STRING_BETWEEN_PARENTHESIS).replace(price2, "")).toString();
    }
}
