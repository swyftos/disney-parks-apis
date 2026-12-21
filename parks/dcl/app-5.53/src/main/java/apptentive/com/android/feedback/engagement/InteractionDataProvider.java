package apptentive.com.android.feedback.engagement;

import apptentive.com.android.feedback.engagement.criteria.Invocation;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: InteractionDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "", "getInteractionData", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "invocations", "", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "getQuestionId", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface InteractionDataProvider {
    InteractionData getInteractionData(Event event);

    InteractionData getInteractionData(List<Invocation> invocations);

    String getQuestionId(List<Invocation> invocations);
}
