package apptentive.com.android.feedback.survey;

import apptentive.com.android.core.s;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.survey.interaction.SurveyInteraction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/survey/SurveyModelFactoryProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/survey/SurveyModelFactory;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "<init>", "(Lapptentive/com/android/feedback/engagement/EngagementContext;Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;)V", "get", "()Lapptentive/com/android/feedback/survey/SurveyModelFactory;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "getContext", "()Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "getInteraction", "()Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyModelFactoryProvider implements s<SurveyModelFactory> {

    @NotNull
    private final EngagementContext context;

    @NotNull
    private final SurveyInteraction interaction;

    public SurveyModelFactoryProvider(@NotNull EngagementContext engagementContext, @NotNull SurveyInteraction surveyInteraction) {
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        Intrinsics.checkNotNullParameter(surveyInteraction, TextModalViewModel.CODE_POINT_INTERACTION);
        this.context = engagementContext;
        this.interaction = surveyInteraction;
    }

    @NotNull
    public final EngagementContext getContext() {
        return this.context;
    }

    @NotNull
    public final SurveyInteraction getInteraction() {
        return this.interaction;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SurveyModelFactory m163get() {
        return new DefaultSurveyModelFactory(this.context, this.interaction);
    }
}
