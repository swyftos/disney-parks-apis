package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.services.checkin.model.PartyMixSelection;
import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.Arrays;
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

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\n\u001a\u00020\u0007*\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u0002*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0002*\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010!\u001a\u00020\u0002*\u00020\u0002¢\u0006\u0004\b!\u0010\u001a\"\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"", "Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "", "createSList", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lkotlin/Function0;", "", "checkInBlock", "walkUpBlock", "invokeCorrectAnalytics", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "Lcom/disney/wdpro/commons/x;", "injectedTime", "getTimeDifferenceBetweenStartTimeAndCurrentTime", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "", "timeToCompareInMillis", "currentTime", "getTimeDifference", "(JLcom/disney/wdpro/commons/x;)Ljava/lang/String;", "checkInSession", "createPartyMakeUpFormat", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/lang/String;", "extractAddOnProductId", "(Ljava/lang/String;)Ljava/lang/String;", "", EventConstantsKt.CHECK_IN_ADULTS, EventConstantsKt.CHECK_IN_CHILDREN, EventConstantsKt.CHECK_IN_INFANTS, "formatPartyMakeUp", "(III)Ljava/lang/String;", "createQrFormat", "CHECK_IN_QR_FORMAT", "Ljava/lang/String;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsExt.kt\ncom/disney/wdpro/dinecheckin/ext/AnalyticsExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1878#2,3:90\n*S KotlinDebug\n*F\n+ 1 AnalyticsExt.kt\ncom/disney/wdpro/dinecheckin/ext/AnalyticsExtKt\n*L\n20#1:90,3\n*E\n"})
public final class AnalyticsExtKt {

    @NotNull
    public static final String CHECK_IN_QR_FORMAT = "MSC-QR_DiningPodium_";

    @NotNull
    public static final String createPartyMakeUpFormat(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        PartyMixSelection partyMixSelectionCreatePartyMixSelectionModel = checkInSession.createPartyMixSelectionModel();
        return formatPartyMakeUp(partyMixSelectionCreatePartyMixSelectionModel.getAdult(), partyMixSelectionCreatePartyMixSelectionModel.getChild(), partyMixSelectionCreatePartyMixSelectionModel.getInfant());
    }

    @NotNull
    public static final String createQrFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return CHECK_IN_QR_FORMAT + StringsKt.replace$default(str, " ", "", false, 4, (Object) null);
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
                sb.append(", ");
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(CheckInConstantsKt.S_LIST_2_PATTERN, Arrays.copyOf(new Object[]{Integer.valueOf(i2), addOnGroup.getName()}, 2));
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
    public static final String formatPartyMakeUp(int i, int i2, int i3) {
        return (i + i2 + i3) + ":" + i + "A:" + i2 + "C:" + i3 + "I:0S";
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
            function0 = new Function0() { // from class: com.disney.wdpro.dinecheckin.ext.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.dinecheckin.ext.b
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        invokeCorrectAnalytics(checkInSession, function0, function1);
    }
}
