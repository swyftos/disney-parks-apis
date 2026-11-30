package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0018\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\n\u001a\u00020\u0006*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u0006*\u00020\u000b¨\u0006\r"}, d2 = {"isSummonedState", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "isOfType", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", RecommenderThemerConstants.TYPE, "", "numberOf", "", "", "formatForPrice", "", "toStringRoundOrDecimal", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderItineraryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1985:1\n1788#2,4:1986\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtilsKt\n*L\n1951#1:1986,4\n*E\n"})
public final class RecommenderItineraryUtilsKt {
    @NotNull
    public static final String formatForPrice(float f) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.getDefault());
        numberInstance.setMinimumIntegerDigits(0);
        numberInstance.setMinimumFractionDigits(2);
        String str = numberInstance.format(Float.valueOf(f));
        return str == null ? "???" : str;
    }

    public static final boolean isOfType(@NotNull UIRecommenderItem uIRecommenderItem, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uIRecommenderItem, "<this>");
        Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TYPE);
        return StringsKt.equals(uIRecommenderItem.getEntityType(), str, true);
    }

    public static final boolean isSummonedState(@NotNull ItineraryQueuePosition itineraryQueuePosition) {
        Intrinsics.checkNotNullParameter(itineraryQueuePosition, "<this>");
        if (Intrinsics.areEqual(itineraryQueuePosition.isSummoned(), Boolean.TRUE)) {
            return true;
        }
        Integer boardingGroup = itineraryQueuePosition.getBoardingGroup();
        return boardingGroup != null && boardingGroup.intValue() == 0;
    }

    public static final int numberOf(@NotNull List<? extends UIRecommenderItem> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TYPE);
        List<? extends UIRecommenderItem> list2 = list;
        int i = 0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (isOfType((UIRecommenderItem) it.next(), str) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @NotNull
    public static final String toStringRoundOrDecimal(float f) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.getDefault());
        numberInstance.setMinimumIntegerDigits(0);
        numberInstance.setMinimumFractionDigits(2);
        String str = numberInstance.format(Float.valueOf(f));
        Intrinsics.checkNotNull(str);
        List listSplit$default = StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (Object) null);
        return Intrinsics.areEqual(listSplit$default.size() > 1 ? (String) listSplit$default.get(1) : "00", "00") ? (String) listSplit$default.get(0) : str;
    }
}
