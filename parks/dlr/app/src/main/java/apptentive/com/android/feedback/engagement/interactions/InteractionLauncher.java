package apptentive.com.android.feedback.engagement.interactions;

import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u00022\u00020\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "T", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "", "launchInteraction", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "(Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/engagement/interactions/Interaction;)V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface InteractionLauncher<T extends Interaction> {
    void launchInteraction(@NotNull EngagementContext engagementContext, @NotNull T interaction);
}
