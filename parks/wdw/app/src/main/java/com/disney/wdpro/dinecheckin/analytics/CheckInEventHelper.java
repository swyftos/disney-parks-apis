package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 02\u00020\u0001:\u000512340B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0010J\u001d\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u0010J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0010J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b'\u0010&J\u0015\u0010(\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b(\u0010\u0010J\u0015\u0010)\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b)\u0010\u0010J\u0015\u0010*\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b*\u0010\u0010J\u0015\u0010+\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b+\u0010\u0010J\u0015\u0010,\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b,\u0010\u0010J\u0015\u0010-\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b-\u0010\u0010J\u0015\u0010.\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b.\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00065"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "eventName", "", "attributes", "", "recordCustomEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "checkInWrapper", "recordPartyMixEvent", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;)V", "recordPartyMixChangedEvent", "recordPartyMixNextButtonEvent", "recordAccessibilityState", "recordAccessibilityRequestAction", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInAction;", "action", "recordAccessibilityButtonAction", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInAction;)V", "recordDietaryState", "recordDietaryShowAction", "recordDietaryButtonAction", "recordCelebrationState", "recordCelebrationsButtonAction", "recordSummaryState", "", "phoneIncluded", "recordSummarySubmitAction", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;Z)V", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "questionnaireType", "recordConfirmationState", "(Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;)V", "recordConfirmationDoneButtonAction", "recordTimeToCheckInAction", "recordBannerRefreshAction", "recordSomethingWrongState", "recordSomethingWrongBannerState", "recordCloseButtonAction", "recordCheckInDetailState", "recordCheckInTooFar", "Lcom/disney/wdpro/analytics/o;", "Companion", "CheckInAction", "CheckInState", "CheckInEventWrapper", "CheckInOptionals", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInEventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInEventHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,333:1\n1#2:334\n216#3,2:335\n216#3,2:337\n*S KotlinDebug\n*F\n+ 1 CheckInEventHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper\n*L\n40#1:335,2\n66#1:337,2\n*E\n"})
public final class CheckInEventHelper {

    @NotNull
    public static final String CHECK_IN = "DineCheckIn";

    @NotNull
    public static final String CHECK_IN_ACCESSIBILITY = "CheckInAccessibility";

    @NotNull
    public static final String CHECK_IN_BANNER = "DineCheckInBanner";

    @NotNull
    public static final String CHECK_IN_CELEBRATIONS = "DineCheckInCelebrations";

    @NotNull
    public static final String CHECK_IN_CLOSE = "DineCheckInSomethingWentWrong";

    @NotNull
    public static final String CHECK_IN_CONFIRMATION = "DineCheckInConfirmation";

    @NotNull
    public static final String CHECK_IN_CONFIRMATION_NUMBER = "ConfirmationNumber";

    @NotNull
    public static final String CHECK_IN_DIETARY = "DineCheckInDietary";

    @NotNull
    public static final String CHECK_IN_DINE_ACCESSIBILITY = "DineCheckInAccessibility";

    @NotNull
    public static final String CHECK_IN_DINING = "Dining";

    @NotNull
    public static final String CHECK_IN_EVENT_TYPE = "Mobile_RapidRadish";

    @NotNull
    public static final String CHECK_IN_NEXT = "Next";

    @NotNull
    public static final String CHECK_IN_PARTY_MIX = "DineCheckInPartyMix";

    @NotNull
    public static final String CHECK_IN_REQUEST = "Request";

    @NotNull
    public static final String CHECK_IN_SHOW = "Show";

    @NotNull
    public static final String CHECK_IN_SKIP = "Skip";

    @NotNull
    public static final String CHECK_IN_SUBMIT = "DineCheckInSubmit";

    @NotNull
    public static final String CHECK_IN_SUMMARY = "CheckInSummary";

    @NotNull
    public static final String CHECK_IN_TRACK_ACTION = "trackAction";

    @NotNull
    public static final String CHECK_IN_TRACK_STATE = "trackState";

    @NotNull
    public static final String CHECK_IN_USER_SWID = "UserSWID";

    @NotNull
    public static final String CHECK_IN_WRONG = "DineCheckInError";

    @NotNull
    public static final String WALK_UP_CONFIRMATION = "DineWalkUpConfirmation";

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u0018H\u0002j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInAction;", "", "<init>", "(Ljava/lang/String;I)V", "Too_Far", "PartyMixChanged", "PartyMixNext", "AccessibilityRequest", "AccessibilitySkip", "AccessibilityNext", "DietaryShow", "DietarySkip", "DietaryNext", "CelebrationsSkip", "CelebrationsNext", "Submit", "TimeToCheckIn", "Done", "Refresh", "Close", "QRCode", "Dismiss", "getContextMap", "", "", "", "checkInWrapper", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "getActionCategory", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCheckInEventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInEventHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
    public enum CheckInAction {
        Too_Far,
        PartyMixChanged,
        PartyMixNext,
        AccessibilityRequest,
        AccessibilitySkip,
        AccessibilityNext,
        DietaryShow,
        DietarySkip,
        DietaryNext,
        CelebrationsSkip,
        CelebrationsNext,
        Submit,
        TimeToCheckIn,
        Done,
        Refresh,
        Close,
        QRCode,
        Dismiss;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        private final String getActionCategory() {
            String strName = name();
            switch (strName.hashCode()) {
                case -2038629943:
                    return !strName.equals("PartyMixNext") ? "" : CheckInEventHelper.CHECK_IN_PARTY_MIX;
                case -1807668168:
                    return !strName.equals("Submit") ? "" : CheckInEventHelper.CHECK_IN_SUBMIT;
                case -1544869189:
                    return !strName.equals("Refresh") ? "" : CheckInEventHelper.CHECK_IN_CONFIRMATION;
                case -457725631:
                    return !strName.equals("AccessibilityNext") ? "" : CheckInEventHelper.CHECK_IN_DINE_ACCESSIBILITY;
                case -457571379:
                    return !strName.equals("AccessibilitySkip") ? "" : CheckInEventHelper.CHECK_IN_DINE_ACCESSIBILITY;
                case -334395007:
                    return !strName.equals("AccessibilityRequest") ? "" : CheckInEventHelper.CHECK_IN_DINE_ACCESSIBILITY;
                case 65203672:
                    return !strName.equals("Close") ? "" : CheckInEventHelper.CHECK_IN_CLOSE;
                case 524145004:
                    return !strName.equals("Too_Far") ? "" : "DineCheckIn";
                case 611976935:
                    return !strName.equals("DietaryNext") ? "" : CheckInEventHelper.CHECK_IN_DIETARY;
                case 612128497:
                    return !strName.equals("DietaryShow") ? "" : CheckInEventHelper.CHECK_IN_DIETARY;
                case 612131187:
                    return !strName.equals("DietarySkip") ? "" : CheckInEventHelper.CHECK_IN_DIETARY;
                case 739076476:
                    return !strName.equals("CelebrationsNext") ? "" : CheckInEventHelper.CHECK_IN_CELEBRATIONS;
                case 739230728:
                    return !strName.equals("CelebrationsSkip") ? "" : CheckInEventHelper.CHECK_IN_CELEBRATIONS;
                case 1199864862:
                    return !strName.equals("PartyMixChanged") ? "" : CheckInEventHelper.CHECK_IN_PARTY_MIX;
                case 1908603109:
                    return !strName.equals("TimeToCheckIn") ? "" : CheckInEventHelper.CHECK_IN_CONFIRMATION;
                default:
                    return "";
            }
        }

        @NotNull
        public static EnumEntries<CheckInAction> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final Map<String, Object> getContextMap(@NotNull CheckInEventWrapper checkInWrapper) {
            Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(EventConstantsKt.CHECK_IN_TRACK_TYPE, CheckInEventHelper.CHECK_IN_TRACK_ACTION);
            linkedHashMap.put("store", "Dining");
            linkedHashMap.put("page.detailname", checkInWrapper.getFacilityName());
            linkedHashMap.put("onesourceid", checkInWrapper.getOneSourceId());
            linkedHashMap.put(EventConstantsKt.CHECK_IN_CONVERSATION, checkInWrapper.getConversationId());
            linkedHashMap.put("link.category", getActionCategory());
            CheckInOptionals optionals = checkInWrapper.getOptionals();
            if (optionals != null) {
                String confirmationNumber = optionals.getConfirmationNumber();
                if (confirmationNumber != null) {
                    linkedHashMap.put(CheckInEventHelper.CHECK_IN_CONFIRMATION_NUMBER, confirmationNumber);
                }
                String userSWID = optionals.getUserSWID();
                if (userSWID != null) {
                    linkedHashMap.put(CheckInEventHelper.CHECK_IN_USER_SWID, userSWID);
                }
            }
            return linkedHashMap;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0017\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00104J\u0010\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÎ\u0001\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\bHÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001aR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0018\"\u0004\b?\u0010\u001a¨\u0006T"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;", "", EventConstantsKt.CHECK_IN_PARTY_MIX_DELTA, "", "checkInStatus", "checkInEnabled", "", EventConstantsKt.CHECK_IN_ADULTS, "", EventConstantsKt.CHECK_IN_CHILDREN, EventConstantsKt.CHECK_IN_INFANTS, CheckInSession.SEATING_OPTIONS_SECTION_ID, "", CheckInSession.ACCESSIBILITY_SECTION_ID, EventConstantsKt.CHECK_IN_ALLERGIES, "totalTime", "", "phoneIncluded", EventConstantsKt.CHECK_IN_CELEBRATION, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "userSWID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartyMixDelta", "()Ljava/lang/String;", "setPartyMixDelta", "(Ljava/lang/String;)V", "getCheckInStatus", "setCheckInStatus", "getCheckInEnabled", "()Ljava/lang/Boolean;", "setCheckInEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAdults", "()Ljava/lang/Integer;", "setAdults", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getChildren", "setChildren", "getInfants", "setInfants", "getSeatingOptions", "()Ljava/util/Map;", "setSeatingOptions", "(Ljava/util/Map;)V", "getAccessibilityOptions", "setAccessibilityOptions", "getAllergies", "setAllergies", "getTotalTime", "()Ljava/lang/Double;", "setTotalTime", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getPhoneIncluded", "setPhoneIncluded", "getCelebrations", "setCelebrations", "getConfirmationNumber", "setConfirmationNumber", "getUserSWID", "setUserSWID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;", "equals", "other", "hashCode", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInOptionals {
        public static final int $stable = 8;

        @Nullable
        private Map<String, String> accessibilityOptions;

        @Nullable
        private Integer adults;

        @Nullable
        private String allergies;

        @Nullable
        private String celebrations;

        @Nullable
        private Boolean checkInEnabled;

        @Nullable
        private String checkInStatus;

        @Nullable
        private Integer children;

        @Nullable
        private String confirmationNumber;

        @Nullable
        private Integer infants;

        @Nullable
        private String partyMixDelta;

        @Nullable
        private Boolean phoneIncluded;

        @Nullable
        private Map<String, String> seatingOptions;

        @Nullable
        private Double totalTime;

        @Nullable
        private String userSWID;

        public CheckInOptionals() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPartyMixDelta() {
            return this.partyMixDelta;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Double getTotalTime() {
            return this.totalTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Boolean getPhoneIncluded() {
            return this.phoneIncluded;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getCelebrations() {
            return this.celebrations;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getUserSWID() {
            return this.userSWID;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCheckInStatus() {
            return this.checkInStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getCheckInEnabled() {
            return this.checkInEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getAdults() {
            return this.adults;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getChildren() {
            return this.children;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getInfants() {
            return this.infants;
        }

        @Nullable
        public final Map<String, String> component7() {
            return this.seatingOptions;
        }

        @Nullable
        public final Map<String, String> component8() {
            return this.accessibilityOptions;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getAllergies() {
            return this.allergies;
        }

        @NotNull
        public final CheckInOptionals copy(@Nullable String partyMixDelta, @Nullable String checkInStatus, @Nullable Boolean checkInEnabled, @Nullable Integer adults, @Nullable Integer children, @Nullable Integer infants, @Nullable Map<String, String> seatingOptions, @Nullable Map<String, String> accessibilityOptions, @Nullable String allergies, @Nullable Double totalTime, @Nullable Boolean phoneIncluded, @Nullable String celebrations, @Nullable String confirmationNumber, @Nullable String userSWID) {
            return new CheckInOptionals(partyMixDelta, checkInStatus, checkInEnabled, adults, children, infants, seatingOptions, accessibilityOptions, allergies, totalTime, phoneIncluded, celebrations, confirmationNumber, userSWID);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInOptionals)) {
                return false;
            }
            CheckInOptionals checkInOptionals = (CheckInOptionals) other;
            return Intrinsics.areEqual(this.partyMixDelta, checkInOptionals.partyMixDelta) && Intrinsics.areEqual(this.checkInStatus, checkInOptionals.checkInStatus) && Intrinsics.areEqual(this.checkInEnabled, checkInOptionals.checkInEnabled) && Intrinsics.areEqual(this.adults, checkInOptionals.adults) && Intrinsics.areEqual(this.children, checkInOptionals.children) && Intrinsics.areEqual(this.infants, checkInOptionals.infants) && Intrinsics.areEqual(this.seatingOptions, checkInOptionals.seatingOptions) && Intrinsics.areEqual(this.accessibilityOptions, checkInOptionals.accessibilityOptions) && Intrinsics.areEqual(this.allergies, checkInOptionals.allergies) && Intrinsics.areEqual(this.totalTime, checkInOptionals.totalTime) && Intrinsics.areEqual(this.phoneIncluded, checkInOptionals.phoneIncluded) && Intrinsics.areEqual(this.celebrations, checkInOptionals.celebrations) && Intrinsics.areEqual(this.confirmationNumber, checkInOptionals.confirmationNumber) && Intrinsics.areEqual(this.userSWID, checkInOptionals.userSWID);
        }

        @Nullable
        public final Map<String, String> getAccessibilityOptions() {
            return this.accessibilityOptions;
        }

        @Nullable
        public final Integer getAdults() {
            return this.adults;
        }

        @Nullable
        public final String getAllergies() {
            return this.allergies;
        }

        @Nullable
        public final String getCelebrations() {
            return this.celebrations;
        }

        @Nullable
        public final Boolean getCheckInEnabled() {
            return this.checkInEnabled;
        }

        @Nullable
        public final String getCheckInStatus() {
            return this.checkInStatus;
        }

        @Nullable
        public final Integer getChildren() {
            return this.children;
        }

        @Nullable
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @Nullable
        public final Integer getInfants() {
            return this.infants;
        }

        @Nullable
        public final String getPartyMixDelta() {
            return this.partyMixDelta;
        }

        @Nullable
        public final Boolean getPhoneIncluded() {
            return this.phoneIncluded;
        }

        @Nullable
        public final Map<String, String> getSeatingOptions() {
            return this.seatingOptions;
        }

        @Nullable
        public final Double getTotalTime() {
            return this.totalTime;
        }

        @Nullable
        public final String getUserSWID() {
            return this.userSWID;
        }

        public int hashCode() {
            String str = this.partyMixDelta;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.checkInStatus;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.checkInEnabled;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num = this.adults;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.children;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.infants;
            int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Map<String, String> map = this.seatingOptions;
            int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, String> map2 = this.accessibilityOptions;
            int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
            String str3 = this.allergies;
            int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.totalTime;
            int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
            Boolean bool2 = this.phoneIncluded;
            int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str4 = this.celebrations;
            int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.confirmationNumber;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.userSWID;
            return iHashCode13 + (str6 != null ? str6.hashCode() : 0);
        }

        public final void setAccessibilityOptions(@Nullable Map<String, String> map) {
            this.accessibilityOptions = map;
        }

        public final void setAdults(@Nullable Integer num) {
            this.adults = num;
        }

        public final void setAllergies(@Nullable String str) {
            this.allergies = str;
        }

        public final void setCelebrations(@Nullable String str) {
            this.celebrations = str;
        }

        public final void setCheckInEnabled(@Nullable Boolean bool) {
            this.checkInEnabled = bool;
        }

        public final void setCheckInStatus(@Nullable String str) {
            this.checkInStatus = str;
        }

        public final void setChildren(@Nullable Integer num) {
            this.children = num;
        }

        public final void setConfirmationNumber(@Nullable String str) {
            this.confirmationNumber = str;
        }

        public final void setInfants(@Nullable Integer num) {
            this.infants = num;
        }

        public final void setPartyMixDelta(@Nullable String str) {
            this.partyMixDelta = str;
        }

        public final void setPhoneIncluded(@Nullable Boolean bool) {
            this.phoneIncluded = bool;
        }

        public final void setSeatingOptions(@Nullable Map<String, String> map) {
            this.seatingOptions = map;
        }

        public final void setTotalTime(@Nullable Double d) {
            this.totalTime = d;
        }

        public final void setUserSWID(@Nullable String str) {
            this.userSWID = str;
        }

        @NotNull
        public String toString() {
            return "CheckInOptionals(partyMixDelta=" + this.partyMixDelta + ", checkInStatus=" + this.checkInStatus + ", checkInEnabled=" + this.checkInEnabled + ", adults=" + this.adults + ", children=" + this.children + ", infants=" + this.infants + ", seatingOptions=" + this.seatingOptions + ", accessibilityOptions=" + this.accessibilityOptions + ", allergies=" + this.allergies + ", totalTime=" + this.totalTime + ", phoneIncluded=" + this.phoneIncluded + ", celebrations=" + this.celebrations + ", confirmationNumber=" + this.confirmationNumber + ", userSWID=" + this.userSWID + ")";
        }

        public CheckInOptionals(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable String str3, @Nullable Double d, @Nullable Boolean bool2, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.partyMixDelta = str;
            this.checkInStatus = str2;
            this.checkInEnabled = bool;
            this.adults = num;
            this.children = num2;
            this.infants = num3;
            this.seatingOptions = map;
            this.accessibilityOptions = map2;
            this.allergies = str3;
            this.totalTime = d;
            this.phoneIncluded = bool2;
            this.celebrations = str4;
            this.confirmationNumber = str5;
            this.userSWID = str6;
        }

        public /* synthetic */ CheckInOptionals(String str, String str2, Boolean bool, Integer num, Integer num2, Integer num3, Map map, Map map2, String str3, Double d, Boolean bool2, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : map, (i & 128) != 0 ? null : map2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : d, (i & 1024) != 0 ? null : bool2, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : str6);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInState;", "", "reference", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getReference", "()Ljava/lang/String;", "DetailView", "PartyMixView", "AccessibilityView", "DietaryView", "CelebrationsView", "SummaryView", "ConfirmationView", "SomethingWrongView", "SomethingWrongBanner", "getContextMap", "", "", "checkInWrapper", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "getStateCategory", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCheckInEventHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInEventHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
    public enum CheckInState {
        DetailView("tools/dining/reservations/detailView"),
        PartyMixView("tools/dining/reservation/checkin/partymix"),
        AccessibilityView("tools/dining/reservation/checkin/accessibility"),
        DietaryView("tools/dining/reservation/checkin/dietary"),
        CelebrationsView("tools/dining/reservation/checkin/celebrations"),
        SummaryView("tools/dining/checkinsummary"),
        ConfirmationView("tools/dining/reservation/checkin/confirmation"),
        SomethingWrongView("tools/dining/reservation/checkin/somethingwentwrong"),
        SomethingWrongBanner("tools/dining/reservation/checkin/somethingwentwrong");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String reference;

        CheckInState(String str) {
            this.reference = str;
        }

        @NotNull
        public static EnumEntries<CheckInState> getEntries() {
            return $ENTRIES;
        }

        private final String getStateCategory() {
            String strName = name();
            switch (strName.hashCode()) {
                case -2038388357:
                    return !strName.equals("PartyMixView") ? "" : CheckInEventHelper.CHECK_IN_PARTY_MIX;
                case -920959361:
                    return !strName.equals("SomethingWrongBanner") ? "" : CheckInEventHelper.CHECK_IN_BANNER;
                case -457484045:
                    return !strName.equals("AccessibilityView") ? "" : CheckInEventHelper.CHECK_IN_ACCESSIBILITY;
                case 475052875:
                    return !strName.equals("SummaryView") ? "" : CheckInEventHelper.CHECK_IN_SUMMARY;
                case 612218521:
                    return !strName.equals("DietaryView") ? "" : CheckInEventHelper.CHECK_IN_DIETARY;
                case 739318062:
                    return !strName.equals("CelebrationsView") ? "" : CheckInEventHelper.CHECK_IN_CELEBRATIONS;
                case 871152312:
                    return !strName.equals("SomethingWrongView") ? "" : CheckInEventHelper.CHECK_IN_WRONG;
                case 957223606:
                    return !strName.equals("DetailView") ? "" : "DineCheckIn";
                default:
                    return "";
            }
        }

        @NotNull
        public final Map<String, Object> getContextMap(@NotNull CheckInEventWrapper checkInWrapper) {
            Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(EventConstantsKt.CHECK_IN_TRACK_TYPE, CheckInEventHelper.CHECK_IN_TRACK_STATE);
            linkedHashMap.put("store", "Dining");
            linkedHashMap.put("page.detailname", checkInWrapper.getFacilityName());
            linkedHashMap.put("onesourceid", checkInWrapper.getOneSourceId());
            linkedHashMap.put(EventConstantsKt.CHECK_IN_CONVERSATION, checkInWrapper.getConversationId());
            linkedHashMap.put("link.category", getStateCategory());
            CheckInOptionals optionals = checkInWrapper.getOptionals();
            if (optionals != null) {
                String confirmationNumber = optionals.getConfirmationNumber();
                if (confirmationNumber != null) {
                    linkedHashMap.put(CheckInEventHelper.CHECK_IN_CONFIRMATION_NUMBER, confirmationNumber);
                }
                String userSWID = optionals.getUserSWID();
                if (userSWID != null) {
                    linkedHashMap.put(CheckInEventHelper.CHECK_IN_USER_SWID, userSWID);
                }
            }
            return linkedHashMap;
        }

        @NotNull
        public final String getReference() {
            return this.reference;
        }
    }

    @Inject
    public CheckInEventHelper(@NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    private final void recordCustomEvent(String eventName, Map<String, Object> attributes) {
        this.crashHelper.recordCustomEvent(CHECK_IN_EVENT_TYPE, eventName, attributes);
    }

    public static /* synthetic */ void recordSummarySubmitAction$default(CheckInEventHelper checkInEventHelper, CheckInEventWrapper checkInEventWrapper, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        checkInEventHelper.recordSummarySubmitAction(checkInEventWrapper, z);
    }

    public final void recordAccessibilityButtonAction(@NotNull CheckInEventWrapper checkInWrapper, @NotNull CheckInAction action) {
        Map<String, String> accessibilityOptions;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, Object> contextMap = action.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (accessibilityOptions = optionals.getAccessibilityOptions()) != null) {
            for (Map.Entry<String, String> entry : accessibilityOptions.entrySet()) {
                contextMap.put(entry.getKey(), entry.getValue());
            }
        }
        recordCustomEvent(action == CheckInAction.AccessibilityNext ? CHECK_IN_NEXT : CHECK_IN_SKIP, contextMap);
    }

    public final void recordAccessibilityRequestAction(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        recordCustomEvent(CHECK_IN_REQUEST, CheckInAction.AccessibilityRequest.getContextMap(checkInWrapper));
    }

    public final void recordAccessibilityState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.AccessibilityView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordBannerRefreshAction(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        recordCustomEvent("Refresh", CheckInAction.Refresh.getContextMap(checkInWrapper));
    }

    public final void recordCelebrationState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.CelebrationsView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordCelebrationsButtonAction(@NotNull CheckInEventWrapper checkInWrapper, @NotNull CheckInAction action) {
        String celebrations;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, Object> contextMap = action.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (celebrations = optionals.getCelebrations()) != null) {
            contextMap.put(EventConstantsKt.CHECK_IN_CELEBRATION, celebrations);
        }
        recordCustomEvent(action == CheckInAction.CelebrationsNext ? CHECK_IN_NEXT : CHECK_IN_SKIP, contextMap);
    }

    public final void recordCheckInDetailState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.DetailView;
        Map<String, Object> contextMap = checkInState.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null) {
            Boolean checkInEnabled = optionals.getCheckInEnabled();
            if (checkInEnabled != null) {
                contextMap.put(EventConstantsKt.CHECK_IN_ENABLED, checkInEnabled);
            }
            String checkInStatus = optionals.getCheckInStatus();
            if (checkInStatus != null) {
                contextMap.put(EventConstantsKt.CHECK_IN_STATUS, checkInStatus);
            }
        }
        recordCustomEvent(checkInState.getReference(), contextMap);
    }

    public final void recordCheckInTooFar(@NotNull CheckInEventWrapper checkInWrapper) {
        String checkInStatus;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.Too_Far.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (checkInStatus = optionals.getCheckInStatus()) != null) {
            contextMap.put(EventConstantsKt.CHECK_IN_STATUS, checkInStatus);
        }
        recordCustomEvent("Too_Far", contextMap);
    }

    public final void recordCloseButtonAction(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        recordCustomEvent("Close", CheckInAction.Close.getContextMap(checkInWrapper));
    }

    public final void recordConfirmationDoneButtonAction(@NotNull QuestionnaireType questionnaireType, @NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.Done.getContextMap(checkInWrapper);
        contextMap.put("link.category", questionnaireType == QuestionnaireType.WALK_UP ? WALK_UP_CONFIRMATION : CHECK_IN_CONFIRMATION);
        recordCustomEvent("Done", contextMap);
    }

    public final void recordConfirmationState(@NotNull QuestionnaireType questionnaireType, @NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.ConfirmationView;
        Map<String, Object> contextMap = checkInState.getContextMap(checkInWrapper);
        contextMap.put("link.category", questionnaireType == QuestionnaireType.WALK_UP ? WALK_UP_CONFIRMATION : CHECK_IN_CONFIRMATION);
        recordCustomEvent(checkInState.getReference(), contextMap);
    }

    public final void recordDietaryButtonAction(@NotNull CheckInEventWrapper checkInWrapper, @NotNull CheckInAction action) {
        String allergies;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, Object> contextMap = action.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (allergies = optionals.getAllergies()) != null) {
            contextMap.put(EventConstantsKt.CHECK_IN_ALLERGIES, allergies);
        }
        recordCustomEvent(action == CheckInAction.DietaryNext ? CHECK_IN_NEXT : CHECK_IN_SKIP, contextMap);
    }

    public final void recordDietaryShowAction(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        recordCustomEvent(CHECK_IN_SHOW, CheckInAction.DietaryShow.getContextMap(checkInWrapper));
    }

    public final void recordDietaryState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.DietaryView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordPartyMixChangedEvent(@NotNull CheckInEventWrapper checkInWrapper) {
        String partyMixDelta;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.PartyMixChanged.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (partyMixDelta = optionals.getPartyMixDelta()) != null) {
            contextMap.put(EventConstantsKt.CHECK_IN_PARTY_MIX_DELTA, partyMixDelta);
        }
        recordCustomEvent("PartyMixChanged", contextMap);
    }

    public final void recordPartyMixEvent(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.PartyMixView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordPartyMixNextButtonEvent(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.PartyMixNext.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null) {
            Integer adults = optionals.getAdults();
            if (adults != null) {
                contextMap.put(EventConstantsKt.CHECK_IN_ADULTS, Integer.valueOf(adults.intValue()));
            }
            Integer children = optionals.getChildren();
            if (children != null) {
                contextMap.put(EventConstantsKt.CHECK_IN_CHILDREN, Integer.valueOf(children.intValue()));
            }
            Integer infants = optionals.getInfants();
            if (infants != null) {
                contextMap.put(EventConstantsKt.CHECK_IN_INFANTS, Integer.valueOf(infants.intValue()));
            }
            Map<String, String> seatingOptions = optionals.getSeatingOptions();
            if (seatingOptions != null) {
                for (Map.Entry<String, String> entry : seatingOptions.entrySet()) {
                    contextMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        recordCustomEvent(CHECK_IN_NEXT, contextMap);
    }

    public final void recordSomethingWrongBannerState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.SomethingWrongBanner;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordSomethingWrongState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.SomethingWrongView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordSummaryState(@NotNull CheckInEventWrapper checkInWrapper) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        CheckInState checkInState = CheckInState.SummaryView;
        recordCustomEvent(checkInState.getReference(), checkInState.getContextMap(checkInWrapper));
    }

    public final void recordSummarySubmitAction(@NotNull CheckInEventWrapper checkInWrapper, boolean phoneIncluded) {
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.Submit.getContextMap(checkInWrapper);
        contextMap.put(EventConstantsKt.CHECK_IN_PHONE_INCLUDED, Boolean.valueOf(phoneIncluded));
        recordCustomEvent("Submit", contextMap);
    }

    public final void recordTimeToCheckInAction(@NotNull CheckInEventWrapper checkInWrapper) {
        Double totalTime;
        Intrinsics.checkNotNullParameter(checkInWrapper, "checkInWrapper");
        Map<String, Object> contextMap = CheckInAction.TimeToCheckIn.getContextMap(checkInWrapper);
        CheckInOptionals optionals = checkInWrapper.getOptionals();
        if (optionals != null && (totalTime = optionals.getTotalTime()) != null) {
            contextMap.put(EventConstantsKt.CHECK_IN_TOTAL_TIME, Double.valueOf(totalTime.doubleValue()));
        }
        recordCustomEvent("TimeToCheckIn", contextMap);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "", "facilityName", "", EventConstantsKt.CHECK_IN_CONVERSATION, "oneSourceId", "optionals", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;)V", "getFacilityName", "()Ljava/lang/String;", "getConversationId", "getOneSourceId", "getOptionals", "()Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;", "setOptionals", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInOptionals;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInEventWrapper {
        public static final int $stable = 8;

        @NotNull
        private final String conversationId;

        @NotNull
        private final String facilityName;

        @NotNull
        private final String oneSourceId;

        @Nullable
        private CheckInOptionals optionals;

        public CheckInEventWrapper(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable CheckInOptionals checkInOptionals) {
            Intrinsics.checkNotNullParameter(str, "facilityName");
            Intrinsics.checkNotNullParameter(str2, EventConstantsKt.CHECK_IN_CONVERSATION);
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            this.facilityName = str;
            this.conversationId = str2;
            this.oneSourceId = str3;
            this.optionals = checkInOptionals;
        }

        public static /* synthetic */ CheckInEventWrapper copy$default(CheckInEventWrapper checkInEventWrapper, String str, String str2, String str3, CheckInOptionals checkInOptionals, int i, Object obj) {
            if ((i & 1) != 0) {
                str = checkInEventWrapper.facilityName;
            }
            if ((i & 2) != 0) {
                str2 = checkInEventWrapper.conversationId;
            }
            if ((i & 4) != 0) {
                str3 = checkInEventWrapper.oneSourceId;
            }
            if ((i & 8) != 0) {
                checkInOptionals = checkInEventWrapper.optionals;
            }
            return checkInEventWrapper.copy(str, str2, str3, checkInOptionals);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CheckInOptionals getOptionals() {
            return this.optionals;
        }

        @NotNull
        public final CheckInEventWrapper copy(@NotNull String facilityName, @NotNull String conversationId, @NotNull String oneSourceId, @Nullable CheckInOptionals optionals) {
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(conversationId, EventConstantsKt.CHECK_IN_CONVERSATION);
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            return new CheckInEventWrapper(facilityName, conversationId, oneSourceId, optionals);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInEventWrapper)) {
                return false;
            }
            CheckInEventWrapper checkInEventWrapper = (CheckInEventWrapper) other;
            return Intrinsics.areEqual(this.facilityName, checkInEventWrapper.facilityName) && Intrinsics.areEqual(this.conversationId, checkInEventWrapper.conversationId) && Intrinsics.areEqual(this.oneSourceId, checkInEventWrapper.oneSourceId) && Intrinsics.areEqual(this.optionals, checkInEventWrapper.optionals);
        }

        @NotNull
        public final String getConversationId() {
            return this.conversationId;
        }

        @NotNull
        public final String getFacilityName() {
            return this.facilityName;
        }

        @NotNull
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        public final CheckInOptionals getOptionals() {
            return this.optionals;
        }

        public int hashCode() {
            int iHashCode = ((((this.facilityName.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31;
            CheckInOptionals checkInOptionals = this.optionals;
            return iHashCode + (checkInOptionals == null ? 0 : checkInOptionals.hashCode());
        }

        public final void setOptionals(@Nullable CheckInOptionals checkInOptionals) {
            this.optionals = checkInOptionals;
        }

        @NotNull
        public String toString() {
            return "CheckInEventWrapper(facilityName=" + this.facilityName + ", conversationId=" + this.conversationId + ", oneSourceId=" + this.oneSourceId + ", optionals=" + this.optionals + ")";
        }

        public /* synthetic */ CheckInEventWrapper(String str, String str2, String str3, CheckInOptionals checkInOptionals, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? null : checkInOptionals);
        }
    }
}
