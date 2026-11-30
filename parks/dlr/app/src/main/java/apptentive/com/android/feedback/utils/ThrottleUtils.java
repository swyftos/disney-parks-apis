package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.p;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.message.MessageCenterInteractionKt;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import cb.a;
import fb.d;
import fb.g;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0017H\u0002J\u0006\u0010#\u001a\u00020\u001eJ\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lapptentive/com/android/feedback/utils/ThrottleUtils;", "", "()V", "CONVERSATION_TYPE", "", "ROSTER_TYPE", "engagedInteractions", "", "", "getEngagedInteractions$apptentive_feedback_release", "()Ljava/util/Map;", "exemptedEvents", "", "getExemptedEvents$apptentive_feedback_release", "()Ljava/util/Set;", "setExemptedEvents$apptentive_feedback_release", "(Ljava/util/Set;)V", "interactionCountLimit", "getInteractionCountLimit$apptentive_feedback_release", "()I", "setInteractionCountLimit$apptentive_feedback_release", "(I)V", "ratingThrottleLength", "", "getRatingThrottleLength$apptentive_feedback_release", "()Ljava/lang/Long;", "setRatingThrottleLength$apptentive_feedback_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "logThrottle", "", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "throttleLength", "interactionLastThrottledLength", "resetEngagedEvents", "shouldThrottleInteraction", "", "eventName", "shouldThrottleReset", "fileType", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ThrottleUtils {

    @NotNull
    public static final String CONVERSATION_TYPE = "Conversation";

    @NotNull
    public static final String ROSTER_TYPE = "Roster";

    @Nullable
    private static Long ratingThrottleLength;

    @NotNull
    public static final ThrottleUtils INSTANCE = new ThrottleUtils();

    @NotNull
    private static Set<String> exemptedEvents = SetsKt.setOf(new String[]{MessageCenterInteractionKt.EVENT_MESSAGE_CENTER, "message_center_fallback", "rating_dialog_event", "app_review_event", "EnjoymentDialog#no", "EnjoymentDialog#yes"});
    private static int interactionCountLimit = 1;

    @NotNull
    private static final Map<String, Integer> engagedInteractions = new LinkedHashMap();

    private ThrottleUtils() {
    }

    private final void logThrottle(Interaction interaction, long throttleLength, long interactionLastThrottledLength) {
        String name = interaction.getType().getName();
        String id2 = interaction.getId();
        d.n(g.a.m(), name + " with id " + id2 + " throttled. Throttle length is " + throttleLength + "ms. Can be shown again in " + (throttleLength - interactionLastThrottledLength) + "ms.");
    }

    @NotNull
    public final Map<String, Integer> getEngagedInteractions$apptentive_feedback_release() {
        return engagedInteractions;
    }

    @NotNull
    public final Set<String> getExemptedEvents$apptentive_feedback_release() {
        return exemptedEvents;
    }

    public final int getInteractionCountLimit$apptentive_feedback_release() {
        return interactionCountLimit;
    }

    @Nullable
    public final Long getRatingThrottleLength$apptentive_feedback_release() {
        return ratingThrottleLength;
    }

    public final void resetEngagedEvents() {
        engagedInteractions.clear();
    }

    public final void setExemptedEvents$apptentive_feedback_release(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        exemptedEvents = set;
    }

    public final void setInteractionCountLimit$apptentive_feedback_release(int i) {
        interactionCountLimit = i;
    }

    public final void setRatingThrottleLength$apptentive_feedback_release(@Nullable Long l) {
        ratingThrottleLength = l;
    }

    public final boolean shouldThrottleInteraction(@NotNull String eventName, @NotNull Interaction interaction) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        InteractionType type = interaction.getType();
        InteractionType.Companion companion = InteractionType.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getInitiator())) {
            return false;
        }
        if (interactionCountLimit <= 0) {
            return true;
        }
        if (Intrinsics.areEqual(interaction.getType(), companion.getRatingDialog()) || Intrinsics.areEqual(interaction.getType(), companion.getGoogleInAppReview())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
            long jF = jCurrentTimeMillis - apptentiveKitSDKState.getSharedPrefDataStore().f("com.apptentive.sdk.throttle", interaction.getType().getName(), 0L);
            Long l = ratingThrottleLength;
            if (l != null) {
                long jLongValue = l.longValue();
                if (jF < jLongValue) {
                    INSTANCE.logThrottle(interaction, jLongValue, jF);
                    return true;
                }
                apptentiveKitSDKState.getSharedPrefDataStore().c("com.apptentive.sdk.throttle", interaction.getType().getName(), jCurrentTimeMillis);
            }
            return false;
        }
        if (exemptedEvents.contains(eventName)) {
            return false;
        }
        Map<String, Integer> map = engagedInteractions;
        if (!map.containsKey(interaction.getId())) {
            map.put(interaction.getId(), 1);
            return false;
        }
        Integer num = map.get(interaction.getId());
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue < interactionCountLimit) {
            map.put(interaction.getId(), Integer.valueOf(iIntValue + 1));
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final boolean shouldThrottleReset(@NotNull String fileType) throws p {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        String strC = Intrinsics.areEqual(fileType, CONVERSATION_TYPE) ? a.C0013a.c(sharedPrefDataStore, "com.apptentive.sdk.throttle", "conversation_reset_throttle", null, 4, null) : a.C0013a.c(sharedPrefDataStore, "com.apptentive.sdk.throttle", "roster_reset_throttle", null, 4, null);
        if (strC.length() != 0 && Intrinsics.areEqual(strC, Constants.SDK_VERSION)) {
            d.b(g.a.c(), fileType + " reset throttled");
            return true;
        }
        d.b(g.a.c(), fileType + " reset NOT throttled");
        sharedPrefDataStore.i("com.apptentive.sdk.throttle", "conversation_reset_throttle", Constants.SDK_VERSION);
        return false;
    }
}
