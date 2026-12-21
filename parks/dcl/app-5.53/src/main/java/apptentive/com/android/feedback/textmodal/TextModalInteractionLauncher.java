package apptentive.com.android.feedback.textmodal;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.utils.InteractionUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TextModalInteractionLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "()V", "launchHostActivityWithARetry", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "retryCount", "", "launchInteraction", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalInteractionLauncher extends AndroidViewInteractionLauncher<TextModalInteraction> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(final EngagementContext engagementContext, final TextModalInteraction interaction) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        super.launchInteraction(engagementContext, interaction);
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getINTERACTIONS(), "Note interaction launched with title: " + interaction.getTitle());
        Log.v(logTags.getINTERACTIONS(), "Note interaction data: " + interaction);
        InteractionUtilsKt.saveInteractionBackup(interaction);
        engagementContext.getExecutors().getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalInteractionLauncher.launchInteraction.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m202invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m202invoke() {
                try {
                    DependencyProvider.INSTANCE.getLookup().put(TextModalModelFactory.class, new TextModalInteractionProvider(interaction));
                    FragmentManager fragmentManager$default = EngagementContext.getFragmentManager$default(engagementContext, null, 1, null);
                    Log.v(LogTags.INSTANCE.getINTERACTIONS(), "Fragmentmanager obatained from: " + engagementContext.getAppActivity());
                    if (fragmentManager$default.findFragmentByTag(TextModalInteraction.TAG) != null) {
                        throw new IllegalArgumentException("Note already showing");
                    }
                    new TextModalDialogFragment().show(fragmentManager$default, TextModalInteraction.TAG);
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Note interaction, launching host activity", e);
                    this.launchHostActivityWithARetry(engagementContext, interaction, 1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchHostActivityWithARetry(final EngagementContext engagementContext, final TextModalInteraction interaction, final int retryCount) {
        engagementContext.getExecutors().getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalInteractionLauncher.launchHostActivityWithARetry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m199invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m199invoke() {
                try {
                    engagementContext.getAppActivity().startActivity(new Intent(engagementContext.getAppActivity(), (Class<?>) TextModalSupportFragmentManagerActivity.class));
                } catch (Exception e) {
                    if (retryCount > 0) {
                        engagementContext.getExecutors().getState().execute(new C00061(this, engagementContext, interaction, retryCount));
                    } else {
                        Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Note interaction using host activity after a retry", e);
                    }
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.textmodal.TextModalInteractionLauncher$launchHostActivityWithARetry$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TextModalInteractionLauncher.kt */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
            static final class C00061 extends Lambda implements Function0<Unit> {
                final /* synthetic */ EngagementContext $engagementContext;
                final /* synthetic */ TextModalInteraction $interaction;
                final /* synthetic */ int $retryCount;
                final /* synthetic */ TextModalInteractionLauncher this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00061(TextModalInteractionLauncher textModalInteractionLauncher, EngagementContext engagementContext, TextModalInteraction textModalInteraction, int i) {
                    super(0);
                    this.this$0 = textModalInteractionLauncher;
                    this.$engagementContext = engagementContext;
                    this.$interaction = textModalInteraction;
                    this.$retryCount = i;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m201invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m201invoke() {
                    Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Note interaction using host activity, retrying in 1 second");
                    Handler handler = new Handler(Looper.getMainLooper());
                    final TextModalInteractionLauncher textModalInteractionLauncher = this.this$0;
                    final EngagementContext engagementContext = this.$engagementContext;
                    final TextModalInteraction textModalInteraction = this.$interaction;
                    final int i = this.$retryCount;
                    handler.postDelayed(new Runnable() { // from class: apptentive.com.android.feedback.textmodal.TextModalInteractionLauncher$launchHostActivityWithARetry$1$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            TextModalInteractionLauncher.AnonymousClass1.C00061.invoke$lambda$0(textModalInteractionLauncher, engagementContext, textModalInteraction, i);
                        }
                    }, 1000L);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(TextModalInteractionLauncher textModalInteractionLauncher, EngagementContext engagementContext, TextModalInteraction textModalInteraction, int i) {
                    Intrinsics.checkNotNullParameter(textModalInteractionLauncher, "this$0");
                    Intrinsics.checkNotNullParameter(engagementContext, "$engagementContext");
                    Intrinsics.checkNotNullParameter(textModalInteraction, "$interaction");
                    textModalInteractionLauncher.launchHostActivityWithARetry(engagementContext, textModalInteraction, i - 1);
                }
            }
        });
    }
}
