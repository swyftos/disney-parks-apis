package com.disney.wdpro.recommender.ui.common.reporting;

import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.common.reporting.GenieDayLoggingKt;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toBreadcrumbs", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderMyDayState$Loaded;", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GenieDayLoggingKt {
    public static final void toBreadcrumbs(@NotNull RecommenderMyDayState.Loaded loaded) {
        List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders;
        List<ItineraryItem> items;
        Intrinsics.checkNotNullParameter(loaded, "<this>");
        IItinerary itineraryItems = loaded.getItineraryItems();
        String itineraryDate = itineraryItems != null ? itineraryItems.getItineraryDate() : null;
        IItinerary itineraryItems2 = loaded.getItineraryItems();
        String strJoinToString$default = (itineraryItems2 == null || (items = itineraryItems2.getItems()) == null) ? null : CollectionsKt.joinToString$default(items, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: p50.a
            public final Object invoke(Object obj) {
                return GenieDayLoggingKt.toBreadcrumbs$lambda$0((ItineraryItem) obj);
            }
        }, 31, (Object) null);
        RecommenderGpPurchaseReminderSectionContent reminderCardContent = loaded.getReminderCardContent();
        StringsKt.trimMargin$default("|Itinerary date: " + itineraryDate + "\n        |Itinerary items: " + strJoinToString$default + "\n        |reminder cards: " + ((reminderCardContent == null || (reminders = reminderCardContent.getReminders()) == null) ? null : CollectionsKt.joinToString$default(reminders, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) + "\n    ", (String) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toBreadcrumbs$lambda$0(ItineraryItem itineraryItem) {
        Intrinsics.checkNotNullParameter(itineraryItem, "it");
        return String.valueOf(itineraryItem.getExperienceId());
    }
}
