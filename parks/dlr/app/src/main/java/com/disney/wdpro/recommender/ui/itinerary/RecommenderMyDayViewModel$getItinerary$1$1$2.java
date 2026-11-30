package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class RecommenderMyDayViewModel$getItinerary$1$1$2 extends FunctionReferenceImpl implements Function2<RecommenderGeniePlusPurchaseReminderSection.ReminderType, String, Unit> {
    RecommenderMyDayViewModel$getItinerary$1$1$2(Object obj) {
        super(2, obj, RecommenderMyDayViewModel.class, "onGpReminderCardTapped", "onGpReminderCardTapped(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((RecommenderGeniePlusPurchaseReminderSection.ReminderType) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType, String str) {
        Intrinsics.checkNotNullParameter(reminderType, "p0");
        Intrinsics.checkNotNullParameter(str, "p1");
        ((RecommenderMyDayViewModel) ((CallableReference) this).receiver).onGpReminderCardTapped(reminderType, str);
    }
}
