package apptentive.com.android.feedback.enjoyment;

import android.content.Intent;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.InteractionUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnjoymentDialogInteractionLauncher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "()V", "launchInteraction", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnjoymentDialogInteractionLauncher extends AndroidViewInteractionLauncher<EnjoymentDialogInteraction> {
    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(final EngagementContext engagementContext, final EnjoymentDialogInteraction interaction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        super.launchInteraction(engagementContext, interaction);
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getINTERACTIONS(), "Love Dialog interaction launched with title: " + interaction.getTitle());
        Log.v(logTags.getINTERACTIONS(), "Love Dialog interaction data: " + interaction);
        engagementContext.getExecutors().getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionLauncher.launchInteraction.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    InteractionUtilsKt.saveInteractionBackup(interaction);
                    DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
                    dependencyProvider.getLookup().put(EnjoymentDialogInteractionFactory.class, new EnjoymentDialogInteractionProvider(interaction));
                    new EnjoymentDialogFragment().show(EngagementContext.getFragmentManager$default(engagementContext, null, 1, null), EnjoymentDialogInteraction.TAG);
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Love Dialog interaction, launching host activity", e);
                    try {
                        engagementContext.getAppActivity().startActivity(new Intent(engagementContext.getAppActivity(), (Class<?>) EnjoymentDialogSupportFragmentManagerActivity.class));
                    } catch (Exception e2) {
                        Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Could not start Love Dialog interaction using host activity", e2);
                    }
                }
            }
        });
    }
}
