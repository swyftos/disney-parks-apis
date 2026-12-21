package apptentive.com.android.feedback.survey.interaction;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.survey.SurveyActivity;
import apptentive.com.android.feedback.survey.SurveyModelFactory;
import apptentive.com.android.feedback.survey.SurveyModelFactoryProvider;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.InteractionUtilsKt;
import apptentive.com.android.ui.ApptentiveViewModelActivity;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SurveyInteractionLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "()V", "launcSurveyWithARetry", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "retryCount", "", "launchInteraction", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteractionLauncher extends AndroidViewInteractionLauncher<SurveyInteraction> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(EngagementContext engagementContext, SurveyInteraction interaction) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        super.launchInteraction(engagementContext, interaction);
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getINTERACTIONS(), "Survey interaction launched with title: " + interaction.getName());
        Log.v(logTags.getINTERACTIONS(), "Survey interaction data: " + interaction);
        InteractionUtilsKt.saveInteractionBackup(interaction);
        DependencyProvider.INSTANCE.getLookup().put(SurveyModelFactory.class, new SurveyModelFactoryProvider(engagementContext, interaction));
        launcSurveyWithARetry(engagementContext, interaction, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launcSurveyWithARetry(final EngagementContext engagementContext, final SurveyInteraction interaction, final int retryCount) {
        engagementContext.getExecutors().getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.interaction.SurveyInteractionLauncher.launcSurveyWithARetry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m173invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m173invoke() {
                try {
                    AppCompatActivity appActivity = engagementContext.getAppActivity();
                    Intent intent = new Intent((Context) appActivity, (Class<?>) SurveyActivity.class);
                    if (appActivity instanceof AppCompatActivity) {
                        intent.putExtra(ApptentiveViewModelActivity.EXTRA_LOCAL_DARK_MODE, appActivity.getDelegate().getLocalNightMode());
                    }
                    intent.addFlags(603979776);
                    appActivity.startActivity(intent);
                } catch (Exception e) {
                    if (retryCount > 0) {
                        engagementContext.getExecutors().getState().execute(new C00051(e, this, engagementContext, interaction, retryCount));
                    } else {
                        Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Survey interaction after a retry", e);
                    }
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.survey.interaction.SurveyInteractionLauncher$launcSurveyWithARetry$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: SurveyInteractionLauncher.kt */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
            static final class C00051 extends Lambda implements Function0<Unit> {
                final /* synthetic */ Exception $e;
                final /* synthetic */ EngagementContext $engagementContext;
                final /* synthetic */ SurveyInteraction $interaction;
                final /* synthetic */ int $retryCount;
                final /* synthetic */ SurveyInteractionLauncher this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00051(Exception exc, SurveyInteractionLauncher surveyInteractionLauncher, EngagementContext engagementContext, SurveyInteraction surveyInteraction, int i) {
                    super(0);
                    this.$e = exc;
                    this.this$0 = surveyInteractionLauncher;
                    this.$engagementContext = engagementContext;
                    this.$interaction = surveyInteraction;
                    this.$retryCount = i;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m175invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m175invoke() {
                    Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Survey interaction retrying in 1 second", this.$e);
                    Handler handler = new Handler(Looper.getMainLooper());
                    final SurveyInteractionLauncher surveyInteractionLauncher = this.this$0;
                    final EngagementContext engagementContext = this.$engagementContext;
                    final SurveyInteraction surveyInteraction = this.$interaction;
                    final int i = this.$retryCount;
                    handler.postDelayed(new Runnable() { // from class: apptentive.com.android.feedback.survey.interaction.SurveyInteractionLauncher$launcSurveyWithARetry$1$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            SurveyInteractionLauncher.AnonymousClass1.C00051.invoke$lambda$0(surveyInteractionLauncher, engagementContext, surveyInteraction, i);
                        }
                    }, 1000L);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(SurveyInteractionLauncher surveyInteractionLauncher, EngagementContext engagementContext, SurveyInteraction surveyInteraction, int i) {
                    Intrinsics.checkNotNullParameter(surveyInteractionLauncher, "this$0");
                    Intrinsics.checkNotNullParameter(engagementContext, "$engagementContext");
                    Intrinsics.checkNotNullParameter(surveyInteraction, "$interaction");
                    surveyInteractionLauncher.launcSurveyWithARetry(engagementContext, surveyInteraction, i - 1);
                }
            }
        });
    }
}
