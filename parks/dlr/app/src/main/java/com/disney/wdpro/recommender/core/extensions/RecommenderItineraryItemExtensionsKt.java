package com.disney.wdpro.recommender.core.extensions;

import com.disney.wdpro.recommender.services.model.ItineraryItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"onEachLogNullFlexEntitlementIds", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "logAction", "Lkotlin/Function1;", "", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderItineraryItemExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryItemExtensions.kt\ncom/disney/wdpro/recommender/core/extensions/RecommenderItineraryItemExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n2756#2:14\n1#3:15\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryItemExtensions.kt\ncom/disney/wdpro/recommender/core/extensions/RecommenderItineraryItemExtensionsKt\n*L\n8#1:14\n8#1:15\n*E\n"})
public final class RecommenderItineraryItemExtensionsKt {
    @NotNull
    public static final List<ItineraryItem> onEachLogNullFlexEntitlementIds(@NotNull List<ItineraryItem> list, @NotNull Function1<? super ItineraryItem, Unit> function1) {
        String experienceId;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "logAction");
        List<ItineraryItem> list2 = list;
        for (ItineraryItem itineraryItem : list2) {
            if (itineraryItem.getItemType() == ItineraryItem.ItemType.FLEX_EA && ((experienceId = itineraryItem.getExperienceId()) == null || experienceId.length() == 0)) {
                function1.invoke(itineraryItem);
            }
        }
        return list2;
    }
}
