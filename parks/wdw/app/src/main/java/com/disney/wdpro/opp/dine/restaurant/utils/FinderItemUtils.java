package com.disney.wdpro.opp.dine.restaurant.utils;

import com.disney.wdpro.facilityui.adapters.d;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.b0;
import com.google.common.collect.g2;
import gp.x;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes15.dex */
public final class FinderItemUtils {
    private static final String FINDER_LIST_SORTER_REGEX = "[^\\p{L}\\p{N}\\s]+|^(The|A|An)\\b";
    private static final String REGEX_IN_COMBINING_DIACRITICAL_MARKS = "[\\p{InCombiningDiacriticalMarks}]";
    public static final k<x, String> FINDER_ITEM_STRING_FUNCTION = new k() { // from class: com.disney.wdpro.opp.dine.restaurant.utils.a
        public final Object apply(Object obj) {
            return FinderItemUtils.getFinderItemString((x) obj);
        }
    };
    public static final t<x> FILTER_FINDER_WITH_NO_ANCESTOR_ID = new t() { // from class: com.disney.wdpro.opp.dine.restaurant.utils.b
        public final boolean apply(Object obj) {
            return FinderItemUtils.a((x) obj);
        }
    };

    private FinderItemUtils() {
    }

    public static /* synthetic */ boolean a(x xVar) {
        return !y.b(getFinderItemString(xVar));
    }

    public static String getFacilityIdWithoutEntityType(x xVar) {
        return xVar == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : com.disney.wdpro.fnb.commons.util.y.e(xVar.getId());
    }

    public static String getFinderItemAncestorName(x xVar) {
        String ancestorWaterPark;
        if (!y.b(xVar.getAncestorThemeParkId())) {
            ancestorWaterPark = xVar.getAncestorThemePark();
        } else if (!y.b(xVar.getAncestorResortId())) {
            ancestorWaterPark = xVar.getAncestorResort();
        } else if (y.b(xVar.getAncestorEntertainmentVenueId())) {
            ancestorWaterPark = !y.b(xVar.getAncestorWaterParkId()) ? xVar.getAncestorWaterPark() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        } else {
            ancestorWaterPark = xVar.getAncestorEntertainmentVenue();
        }
        return y.e(ancestorWaterPark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getFinderItemString(x xVar) {
        if (!y.b(xVar.getAncestorThemeParkId())) {
            return xVar.getAncestorThemeParkId();
        }
        if (y.b(xVar.getAncestorEntertainmentVenueId())) {
            return !y.b(xVar.getAncestorWaterParkId()) ? xVar.getAncestorWaterParkId() : xVar.getAncestorResortId();
        }
        return xVar.getAncestorEntertainmentVenueId();
    }

    public static List<x> sort(List<x> list) {
        return (list == null || list.size() == 0) ? new ArrayList() : g2.from(new Comparator<x>() { // from class: com.disney.wdpro.opp.dine.restaurant.utils.FinderItemUtils.1
            private Pattern pattern = Pattern.compile("[^\\p{L}\\p{N}\\s]+|^(The|A|An)\\b", 2);
            private Pattern accentsPattern = Pattern.compile(FinderItemUtils.REGEX_IN_COMBINING_DIACRITICAL_MARKS, 2);

            private String getCompareValue(String str, x xVar) {
                String ancestorFacilityName = xVar.getAncestorFacilityName();
                String ancestorEntertainmentVenue = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                if (ancestorFacilityName != null) {
                    if ((xVar.getAncestorFacilityName() + xVar.getAncestorThemePark()) != null) {
                        if ((xVar.getAncestorThemePark() + xVar.getAncestorEntertainmentVenue()) != null) {
                            ancestorEntertainmentVenue = xVar.getAncestorEntertainmentVenue();
                        }
                    }
                }
                return (String) d.c(new String[]{str, ancestorEntertainmentVenue});
            }

            private String removeAccents(String str) {
                return str != null ? this.accentsPattern.matcher(Normalizer.normalize(str, Normalizer.Form.NFD)).replaceAll(FetchHomeLocationsUseCaseImpl.EMPTY_STRING) : str;
            }

            @Override // java.util.Comparator
            public int compare(x xVar, x xVar2) {
                String strTrim = this.pattern.matcher(xVar.getName()).replaceAll(FetchHomeLocationsUseCaseImpl.EMPTY_STRING).toLowerCase().trim();
                String strTrim2 = this.pattern.matcher(xVar2.getName()).replaceAll(FetchHomeLocationsUseCaseImpl.EMPTY_STRING).toLowerCase().trim();
                String strRemoveAccents = removeAccents(strTrim);
                String strRemoveAccents2 = removeAccents(strTrim2);
                return b0.k().g(strRemoveAccents, strRemoveAccents2, g2.natural().nullsLast()).g(getCompareValue(strRemoveAccents, xVar), getCompareValue(strRemoveAccents2, xVar2), g2.natural()).j();
            }
        }).sortedCopy(list);
    }
}
