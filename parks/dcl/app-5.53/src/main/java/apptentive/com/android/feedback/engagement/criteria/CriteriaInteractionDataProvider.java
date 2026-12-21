package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.InteractionDataProvider;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CriteriaInteractionDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u001e\u0010\u0013\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016R\u001e\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/CriteriaInteractionDataProvider;", "Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "interactions", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "invocationProvider", "Lapptentive/com/android/feedback/engagement/criteria/InvocationProvider;", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "usingCustomStoreUrlSkipInAppReviewID", "(Ljava/util/Map;Lapptentive/com/android/feedback/engagement/criteria/InvocationProvider;Lapptentive/com/android/feedback/engagement/criteria/TargetingState;Ljava/lang/String;)V", "getInteractionData", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "invocations", "", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "getInteractionId", "getQuestionId", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CriteriaInteractionDataProvider implements InteractionDataProvider {
    private final Map<String, InteractionData> interactions;
    private final InvocationProvider invocationProvider;
    private final TargetingState state;
    private final String usingCustomStoreUrlSkipInAppReviewID;

    public CriteriaInteractionDataProvider(Map<String, InteractionData> map, InvocationProvider invocationProvider, TargetingState targetingState, String str) {
        Intrinsics.checkNotNullParameter(map, "interactions");
        Intrinsics.checkNotNullParameter(invocationProvider, "invocationProvider");
        Intrinsics.checkNotNullParameter(targetingState, "state");
        this.interactions = map;
        this.invocationProvider = invocationProvider;
        this.state = targetingState;
        this.usingCustomStoreUrlSkipInAppReviewID = str;
    }

    @Override // apptentive.com.android.feedback.engagement.InteractionDataProvider
    public InteractionData getInteractionData(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        List<Invocation> invocations = this.invocationProvider.getInvocations(event);
        if (invocations == null) {
            return null;
        }
        return getInteractionData(invocations);
    }

    @Override // apptentive.com.android.feedback.engagement.InteractionDataProvider
    public InteractionData getInteractionData(List<Invocation> invocations) {
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        String interactionId = getInteractionId(invocations);
        if (interactionId == null) {
            return null;
        }
        return this.interactions.get(interactionId);
    }

    @Override // apptentive.com.android.feedback.engagement.InteractionDataProvider
    public String getQuestionId(List<Invocation> invocations) {
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        return getInteractionId(invocations);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [apptentive.com.android.feedback.engagement.criteria.CriteriaInteractionDataProvider] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    private final String getInteractionId(List<Invocation> invocations) {
        for (Invocation invocation : invocations) {
            try {
                if (!Intrinsics.areEqual(this.usingCustomStoreUrlSkipInAppReviewID, invocation.getInteractionId())) {
                    if (invocation.getCriteria().isMet(this.state, true)) {
                        this = invocation.getInteractionId();
                        return this;
                    }
                    continue;
                } else {
                    Log.d(LogTags.INSTANCE.getINTERACTIONS(), "Alternate app store is being used. Skipping In App Review Interaction evaluation");
                }
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error evaluating criteria for invocation " + invocation, e);
            }
        }
        return null;
    }
}
