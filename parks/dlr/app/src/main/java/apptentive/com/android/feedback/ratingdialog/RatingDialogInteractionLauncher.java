package apptentive.com.android.feedback.ratingdialog;

import androidx.fragment.app.FragmentManager;
import apptentive.com.android.core.l;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.InteractionUtilsKt;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteraction;", "()V", "launchInteraction", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RatingDialogInteractionLauncher extends AndroidViewInteractionLauncher<RatingDialogInteraction> {
    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(@NotNull final EngagementContext engagementContext, @NotNull final RatingDialogInteraction interaction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        super.launchInteraction(engagementContext, interaction);
        g gVar = g.a;
        d.h(gVar.m(), "Rating Dialog interaction launched with title: " + interaction.getTitle());
        d.l(gVar.m(), "Rating Dialog interaction data: " + interaction);
        engagementContext.getExecutors().a().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogInteractionLauncher.launchInteraction.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m152invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m152invoke() {
                try {
                    InteractionUtilsKt.saveInteractionBackup(interaction);
                    FragmentManager fragmentManager$default = EngagementContext.getFragmentManager$default(engagementContext, null, 1, null);
                    l lVar = l.a;
                    lVar.b().put(RatingDialogInteractionFactory.class, new RatingDialogInteractionProvider(interaction));
                    new RatingDialogFragment().show(fragmentManager$default, RatingDialogInteraction.TAG);
                } catch (Exception e) {
                    d.e(g.a.m(), "Could not start Rating Dialog interaction", e);
                }
            }
        });
    }
}
