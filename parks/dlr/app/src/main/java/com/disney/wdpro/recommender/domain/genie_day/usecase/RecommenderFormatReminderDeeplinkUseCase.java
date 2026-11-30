package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMinimumGuest;
import com.disney.wdpro.recommender.services.model.StringUtils;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderFormatReminderDeeplinkUseCase;", "", "<init>", "()V", "invoke", "", "deeplink", "genieDay", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "reminderType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderFormatReminderDeeplinkUseCase {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderGeniePlusPurchaseReminderSection.ReminderType.values().length];
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.DAY_OF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.PRE_ARRIVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderFormatReminderDeeplinkUseCase() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invoke$lambda$0$0(RecommenderMinimumGuest recommenderMinimumGuest) {
        Intrinsics.checkNotNullParameter(recommenderMinimumGuest, "guest");
        return recommenderMinimumGuest.getGuestId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final String invoke(@NotNull String deeplink, @NotNull RecommenderGenieDay genieDay, @NotNull RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType) throws NoWhenBranchMatchedException {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(genieDay, "genieDay");
        Intrinsics.checkNotNullParameter(reminderType, "reminderType");
        RecommenderItinerary itinerary = genieDay.getItinerary();
        if (itinerary == null) {
            return null;
        }
        LocalDate genieDayDate = itinerary.getGenieDayDate();
        if (genieDayDate != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            int i = WhenMappings.$EnumSwitchMapping$0[reminderType.ordinal()];
            if (i == 1) {
                genieDayDate = genieDayDate.plusDays(1L);
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String str = genieDayDate.format(dateTimeFormatterOfPattern);
            if (StringsKt.contains$default(deeplink, "[selectionDate]", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(str);
                strReplace$default2 = StringsKt.replace$default(deeplink, "[selectionDate]", str, false, 4, (Object) null);
            } else {
                strReplace$default2 = deeplink;
            }
            if (StringsKt.contains$default(strReplace$default2, "%5BdisplayDate%5D", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(str);
                strReplace$default = StringsKt.replace$default(strReplace$default2, "%5BdisplayDate%5D", str, false, 4, (Object) null);
            } else {
                strReplace$default = strReplace$default2;
            }
        } else {
            strReplace$default = deeplink;
        }
        if (StringsKt.contains$default(strReplace$default, "[guests]", false, 2, (Object) null)) {
            RecommenderGenieDay.OnboardedParty mostRecentOnboardedParty = genieDay.getOnboardedPartyData().getMostRecentOnboardedParty();
            if (mostRecentOnboardedParty == null) {
                return null;
            }
            strReplace$default = StringsKt.replace$default(strReplace$default, "[guests]", CollectionsKt.joinToString$default(mostRecentOnboardedParty.getGuests(), RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.recommender.domain.genie_day.usecase.a
                public final Object invoke(Object obj) {
                    return RecommenderFormatReminderDeeplinkUseCase.invoke$lambda$0$0((RecommenderMinimumGuest) obj);
                }
            }, 30, (Object) null), false, 4, (Object) null);
        }
        return StringsKt.replace$default(strReplace$default, "[showClose]", StringUtils.STRING_TRUE, false, 4, (Object) null);
    }
}
