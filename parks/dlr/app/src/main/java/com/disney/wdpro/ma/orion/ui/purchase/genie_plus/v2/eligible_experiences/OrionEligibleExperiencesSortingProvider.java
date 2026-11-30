package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.model.MAParkExperience;
import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0006j\b\u0012\u0004\u0012\u00020\u0002`\u0007H\u0016J\f\u0010\f\u001a\u00020\n*\u00020\u0002H\u0002R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesSortingProvider;", "Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "<init>", "()V", "getSortingComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "parkSortOrder", "", "", "", "getExcludedTextForSorting", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibleExperiencesSortingProvider implements MASortingProvider<MAFacility> {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Integer> parkSortOrder = MapsKt.mapOf(new Pair[]{TuplesKt.to("80007944", 1), TuplesKt.to("80007838", 2), TuplesKt.to("80007998", 3), TuplesKt.to("80007823", 4), TuplesKt.to("330339", 5), TuplesKt.to("336894", 6)});

    @Inject
    public OrionEligibleExperiencesSortingProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getExcludedTextForSorting(MAFacility mAFacility) {
        Regex regex = new Regex("^(the\\s|\"|a\\s|an\\s)");
        String name = mAFacility.getName();
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return regex.replace(lowerCase, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getSortingComparator$lambda$0(OrionEligibleExperiencesSortingProvider orionEligibleExperiencesSortingProvider, MAFacility mAFacility, MAFacility mAFacility2) {
        Integer num;
        Integer num2;
        int iIntValue = 0;
        int iIntValue2 = (!(mAFacility instanceof MAParkExperience) || (num2 = orionEligibleExperiencesSortingProvider.parkSortOrder.get(CollectionsKt.firstOrNull(StringsKt.split$default(((MAParkExperience) mAFacility).getParkId(), new String[]{";"}, false, 0, 6, (Object) null)))) == null) ? 0 : num2.intValue();
        if ((mAFacility2 instanceof MAParkExperience) && (num = orionEligibleExperiencesSortingProvider.parkSortOrder.get(CollectionsKt.firstOrNull(StringsKt.split$default(((MAParkExperience) mAFacility2).getParkId(), new String[]{";"}, false, 0, 6, (Object) null)))) != null) {
            iIntValue = num.intValue();
        }
        return Intrinsics.compare(iIntValue2, iIntValue);
    }

    @NotNull
    public Comparator<MAFacility> getSortingComparator() {
        final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return OrionEligibleExperiencesSortingProvider.getSortingComparator$lambda$0(this.a, (MAFacility) obj, (MAFacility) obj2);
            }
        };
        return new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesSortingProvider$getSortingComparator$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return ComparisonsKt.compareValues(this.getExcludedTextForSorting((MAFacility) t), this.getExcludedTextForSorting((MAFacility) t2));
            }
        };
    }
}
