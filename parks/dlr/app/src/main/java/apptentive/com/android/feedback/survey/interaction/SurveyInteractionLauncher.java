package apptentive.com.android.feedback.survey.interaction;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import apptentive.com.android.core.l;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.survey.SurveyActivity;
import apptentive.com.android.feedback.survey.SurveyModelFactory;
import apptentive.com.android.feedback.survey.SurveyModelFactoryProvider;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.InteractionUtilsKt;
import apptentive.com.android.ui.h;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/survey/interaction/SurveyInteraction;", "()V", "launcSurveyWithARetry", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "retryCount", "", "launchInteraction", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyInteractionLauncher extends AndroidViewInteractionLauncher<SurveyInteraction> {
    /* JADX INFO: Access modifiers changed from: private */
    public final void launcSurveyWithARetry(final EngagementContext engagementContext, final SurveyInteraction interaction, final int retryCount) {
        engagementContext.getExecutors().a().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.survey.interaction.SurveyInteractionLauncher.launcSurveyWithARetry.1

            /* JADX INFO: renamed from: apptentive.com.android.feedback.survey.interaction.SurveyInteractionLauncher$launcSurveyWithARetry$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
            static final class C00081 extends Lambda implements Function0<Unit> {
                final /* synthetic */ Exception $e;
                final /* synthetic */ EngagementContext $engagementContext;
                final /* synthetic */ SurveyInteraction $interaction;
                final /* synthetic */ int $retryCount;
                final /* synthetic */ SurveyInteractionLauncher this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00081(Exception exc, SurveyInteractionLauncher surveyInteractionLauncher, EngagementContext engagementContext, SurveyInteraction surveyInteraction, int i) {
                    super(0);
                    this.$e = exc;
                    this.this$0 = surveyInteractionLauncher;
                    this.$engagementContext = engagementContext;
                    this.$interaction = surveyInteraction;
                    this.$retryCount = i;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(SurveyInteractionLauncher surveyInteractionLauncher, EngagementContext engagementContext, SurveyInteraction surveyInteraction, int i) {
                    Intrinsics.checkNotNullParameter(surveyInteractionLauncher, "this$0");
                    Intrinsics.checkNotNullParameter(engagementContext, "$engagementContext");
                    Intrinsics.checkNotNullParameter(surveyInteraction, "$interaction");
                    surveyInteractionLauncher.launcSurveyWithARetry(engagementContext, surveyInteraction, i - 1);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m165invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m165invoke() {
                    d.e(g.a.m(), "Could not start Survey interaction retrying in 1 second", this.$e);
                    Handler handler = new Handler(Looper.getMainLooper());
                    final SurveyInteractionLauncher surveyInteractionLauncher = this.this$0;
                    final EngagementContext engagementContext = this.$engagementContext;
                    final SurveyInteraction surveyInteraction = this.$interaction;
                    final int i = this.$retryCount;
                    handler.postDelayed(new Runnable() { // from class: apptentive.com.android.feedback.survey.interaction.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            SurveyInteractionLauncher.AnonymousClass1.C00081.invoke$lambda$0(surveyInteractionLauncher, engagementContext, surveyInteraction, i);
                        }
                    }, 1000L);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m164invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m164invoke() {
                try {
                    androidx.appcompat.app.d appActivity = engagementContext.getAppActivity();
                    Intent intent = new Intent((Context) appActivity, (Class<?>) SurveyActivity.class);
                    if (appActivity instanceof androidx.appcompat.app.d) {
                        intent.putExtra(h.EXTRA_LOCAL_DARK_MODE, appActivity.getDelegate().t());
                    }
                    intent.addFlags(603979776);
                    appActivity.startActivity(intent);
                } catch (Exception e) {
                    if (retryCount > 0) {
                        engagementContext.getExecutors().b().a(new C00081(e, this, engagementContext, interaction, retryCount));
                    } else {
                        d.e(g.a.m(), "Could not start Survey interaction after a retry", e);
                    }
                }
            }
        });
    }

    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(@NotNull EngagementContext engagementContext, @NotNull SurveyInteraction interaction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        super.launchInteraction(engagementContext, interaction);
        g gVar = g.a;
        d.h(gVar.m(), "Survey interaction launched with title: " + interaction.getName());
        d.l(gVar.m(), "Survey interaction data: " + interaction);
        InteractionUtilsKt.saveInteractionBackup(interaction);
        l.a.b().put(SurveyModelFactory.class, new SurveyModelFactoryProvider(engagementContext, interaction));
        launcSurveyWithARetry(engagementContext, interaction, 1);
    }
}
