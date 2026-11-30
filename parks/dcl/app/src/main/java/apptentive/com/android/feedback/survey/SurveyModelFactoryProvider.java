package apptentive.com.android.feedback.survey;

import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.survey.interaction.SurveyInteraction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyModelFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/survey/SurveyModelFactoryProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/feedback/survey/SurveyModelFactory;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "(Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;)V", "getContext", "()Lapptentive/com/android/feedback/engagement/EngagementContext;", "getInteraction", "()Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "get", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyModelFactoryProvider implements Provider<SurveyModelFactory> {
    private final EngagementContext context;
    private final SurveyInteraction interaction;

    public SurveyModelFactoryProvider(EngagementContext context, SurveyInteraction interaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.context = context;
        this.interaction = interaction;
    }

    public final EngagementContext getContext() {
        return this.context;
    }

    public final SurveyInteraction getInteraction() {
        return this.interaction;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.core.Provider
    public SurveyModelFactory get() {
        return new DefaultSurveyModelFactory(this.context, this.interaction);
    }
}
