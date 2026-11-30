package com.disney.wdpro.dine.util.analytics;

import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.services.checkin.model.PartyMixSelection;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0006\u001a\u0019\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010\"\u001a\u00020\u001f*\u00020\u00132\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010$\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0016\u001a\u0011\u0010%\u001a\u00020\u0002*\u00020\u0002¢\u0006\u0004\b%\u0010\u0006\u001a\u0019\u0010\f\u001a\u00020\u0002*\u00020&2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010'\"\u0014\u0010(\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"", "Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "", "createSList", "(Ljava/util/List;)Ljava/lang/String;", "extractAddOnProductId", "(Ljava/lang/String;)Ljava/lang/String;", "facilityId", "getOneSourceId", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "Lcom/disney/wdpro/commons/x;", "injectedTime", "getTimeDifferenceBetweenStartTimeAndCurrentTime", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "", "timeToCompareInMillis", "currentTime", "getTimeDifference", "(JLcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "createPartyMakeUpFormat", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/lang/String;", "", "adults", "children", "infants", "totalPartySize", "formatPartyMakeUp", "(IIILjava/lang/Integer;)Ljava/lang/String;", "Lkotlin/Function0;", "", "checkInBlock", "walkUpBlock", "invokeCorrectAnalytics", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "calculatePartyMixDelta", "createQrFormat", "Ljava/util/Date;", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "CHECK_IN_QR_FORMAT", "Ljava/lang/String;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsExts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsExts.kt\ncom/disney/wdpro/dine/util/analytics/AnalyticsExtsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1924#2,3:114\n*S KotlinDebug\n*F\n+ 1 AnalyticsExts.kt\ncom/disney/wdpro/dine/util/analytics/AnalyticsExtsKt\n*L\n19#1:114,3\n*E\n"})
public final class AnalyticsExtsKt {

    @NotNull
    public static final String CHECK_IN_QR_FORMAT = "MSC-QR_DiningPodium_";

    @NotNull
    public static final String calculatePartyMixDelta(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        int originalPartySize = checkInSession.getOriginalPartySize();
        int currentPartySize = checkInSession.getCurrentPartySize();
        if (originalPartySize > currentPartySize) {
            return "+" + (originalPartySize - currentPartySize);
        }
        if (originalPartySize >= currentPartySize) {
            return "0";
        }
        return CheckoutConstants.MINUS_SIGN + (currentPartySize - originalPartySize);
    }

    @NotNull
    public static final String createPartyMakeUpFormat(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        PartyMixSelection partyMixSelectionCreatePartyMixSelectionModel = checkInSession.createPartyMixSelectionModel();
        return formatPartyMakeUp$default(partyMixSelectionCreatePartyMixSelectionModel.getAdult(), partyMixSelectionCreatePartyMixSelectionModel.getChild(), partyMixSelectionCreatePartyMixSelectionModel.getInfant(), null, 8, null);
    }

    @NotNull
    public static final String createQrFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return CHECK_IN_QR_FORMAT + StringsKt.replace$default(str, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE, "", false, 4, (Object) null);
    }

    @NotNull
    public static final String createSList(@NotNull List<? extends AddOnGroup> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AddOnGroup addOnGroup = (AddOnGroup) obj;
            if (i > 0) {
                sb.append(",");
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(DineAnalyticsHelper.S_LIST_1_PATTERN, Arrays.copyOf(new Object[]{Integer.valueOf(i2), addOnGroup.getName()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public static final String extractAddOnProductId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (String) StringsKt.split$default(str, new char[]{';'}, false, 0, 6, (Object) null).get(0);
    }

    @NotNull
    public static final String formatPartyMakeUp(int i, int i2, int i3, @Nullable Integer num) {
        return (num != null ? num.intValue() : i + i2 + i3) + DineConstants.COLON_CHAR_STRING + i + "A:" + i2 + "C:" + i3 + "I:0S";
    }

    public static /* synthetic */ String formatPartyMakeUp$default(int i, int i2, int i3, Integer num, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            num = null;
        }
        return formatPartyMakeUp(i, i2, i3, num);
    }

    @NotNull
    public static final String getOneSourceId(@Nullable String str) {
        List listSplit$default;
        String str2 = (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{CheckoutConstants.PRODUCT_STRING_JOINER_SEMI_COLON}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
        return str2 == null ? "" : str2;
    }

    @NotNull
    public static final String getTimeDifference(long j, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "currentTime");
        return String.valueOf(TimeUnit.MILLISECONDS.toMinutes(j - xVar.i().getTimeInMillis()));
    }

    @NotNull
    public static final String getTimeDifferenceBetweenStartTimeAndCurrentTime(@NotNull DiningItem diningItem, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(diningItem, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "injectedTime");
        return getTimeDifference(diningItem.getStartDateTime().getTime(), xVar);
    }

    public static final void invokeCorrectAnalytics(@NotNull CheckInSession checkInSession, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(checkInSession, "<this>");
        Intrinsics.checkNotNullParameter(function0, "checkInBlock");
        Intrinsics.checkNotNullParameter(function1, "walkUpBlock");
        if (checkInSession.getQuestionnaireType() == QuestionnaireType.CHECK_IN) {
            function0.invoke();
        } else {
            function1.invoke();
        }
    }

    public static /* synthetic */ void invokeCorrectAnalytics$default(CheckInSession checkInSession, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: nn.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function1 = new Function0() { // from class: nn.b
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        invokeCorrectAnalytics(checkInSession, function0, function1);
    }

    @NotNull
    public static final String getTimeDifferenceBetweenStartTimeAndCurrentTime(@NotNull Date date, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "injectedTime");
        return getTimeDifference(date.getTime(), xVar);
    }
}
