package apptentive.com.android.feedback.rating.interaction;

import android.os.Handler;
import android.os.Looper;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.InternalEvent;
import apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher;
import apptentive.com.android.feedback.rating.reviewmanager.InAppReviewCallback;
import apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager;
import apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManagerFactory;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/rating/interaction/InAppReviewInteractionLauncher;", "Lapptentive/com/android/feedback/platform/AndroidViewInteractionLauncher;", "Lapptentive/com/android/feedback/rating/interaction/InAppReviewInteraction;", "inAppReviewManagerFactory", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManagerFactory;", "(Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManagerFactory;)V", "createReviewManagerWithARetry", "", "engagementContext", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "retry", "", "launchInteraction", "onReviewNotShown", "message", "", "onReviewNotSupported", "onReviewShown", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InAppReviewInteractionLauncher extends AndroidViewInteractionLauncher<InAppReviewInteraction> {

    @NotNull
    private final InAppReviewManagerFactory inAppReviewManagerFactory;

    /* JADX INFO: renamed from: apptentive.com.android.feedback.rating.interaction.InAppReviewInteractionLauncher$createReviewManagerWithARetry$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ EngagementContext $engagementContext;
        final /* synthetic */ InAppReviewInteraction $interaction;
        final /* synthetic */ int $retry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(EngagementContext engagementContext, InAppReviewInteraction inAppReviewInteraction, int i) {
            super(0);
            this.$engagementContext = engagementContext;
            this.$interaction = inAppReviewInteraction;
            this.$retry = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(InAppReviewInteractionLauncher inAppReviewInteractionLauncher, EngagementContext engagementContext, InAppReviewInteraction inAppReviewInteraction, int i) {
            Intrinsics.checkNotNullParameter(inAppReviewInteractionLauncher, "this$0");
            Intrinsics.checkNotNullParameter(engagementContext, "$engagementContext");
            Intrinsics.checkNotNullParameter(inAppReviewInteraction, "$interaction");
            inAppReviewInteractionLauncher.createReviewManagerWithARetry(engagementContext, inAppReviewInteraction, i - 1);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m146invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m146invoke() {
            d.h(g.a.n(), "Could not start InAppReview interaction, retrying in 1 second");
            Handler handler = new Handler(Looper.getMainLooper());
            final InAppReviewInteractionLauncher inAppReviewInteractionLauncher = InAppReviewInteractionLauncher.this;
            final EngagementContext engagementContext = this.$engagementContext;
            final InAppReviewInteraction inAppReviewInteraction = this.$interaction;
            final int i = this.$retry;
            handler.postDelayed(new Runnable() { // from class: apptentive.com.android.feedback.rating.interaction.a
                @Override // java.lang.Runnable
                public final void run() {
                    InAppReviewInteractionLauncher.AnonymousClass2.invoke$lambda$0(inAppReviewInteractionLauncher, engagementContext, inAppReviewInteraction, i);
                }
            }, 1000L);
        }
    }

    public InAppReviewInteractionLauncher(@NotNull InAppReviewManagerFactory inAppReviewManagerFactory) {
        Intrinsics.checkNotNullParameter(inAppReviewManagerFactory, "inAppReviewManagerFactory");
        this.inAppReviewManagerFactory = inAppReviewManagerFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createReviewManagerWithARetry(final EngagementContext engagementContext, final InAppReviewInteraction interaction, int retry) {
        try {
            InAppReviewManager inAppReviewManagerCreateReviewManager = this.inAppReviewManagerFactory.createReviewManager(engagementContext.getAppActivity());
            if (inAppReviewManagerCreateReviewManager.isInAppReviewSupported()) {
                inAppReviewManagerCreateReviewManager.startReviewFlow(new InAppReviewCallback() { // from class: apptentive.com.android.feedback.rating.interaction.InAppReviewInteractionLauncher.createReviewManagerWithARetry.1
                    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewCallback
                    public void onReviewComplete() {
                        InAppReviewInteractionLauncher.this.onReviewShown(engagementContext, interaction);
                    }

                    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewCallback
                    public void onReviewFlowFailed(@NotNull String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        InAppReviewInteractionLauncher.this.onReviewNotShown(engagementContext, interaction, message);
                    }
                });
            } else {
                onReviewNotSupported(engagementContext, interaction);
            }
        } catch (Exception e) {
            if (retry > 0) {
                engagementContext.getExecutors().b().a(new AnonymousClass2(engagementContext, interaction, retry));
            } else {
                d.e(g.a.n(), "Could not start InAppReview interaction after a retry", e);
            }
        }
    }

    private final void onReviewNotSupported(EngagementContext engagementContext, InAppReviewInteraction interaction) {
        EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(InternalEvent.EVENT_NOT_SUPPORTED.getLabelName(), interaction.getType()), interaction.getId(), null, null, null, null, 60, null);
        d.h(g.a.n(), "InAppReview is not supported, no fallback interaction");
    }

    public final void onReviewNotShown(@NotNull EngagementContext engagementContext, @NotNull InAppReviewInteraction interaction, @NotNull String message) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        Intrinsics.checkNotNullParameter(message, "message");
        EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(InternalEvent.EVENT_NOT_SHOWN.getLabelName(), interaction.getType()), interaction.getId(), MapsKt.mapOf(TuplesKt.to("cause", message)), null, null, null, 56, null);
        d.b(g.a.n(), "InAppReview is not shown");
    }

    public final void onReviewShown(@NotNull EngagementContext engagementContext, @NotNull InAppReviewInteraction interaction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(InternalEvent.EVENT_SHOWN.getLabelName(), interaction.getType()), interaction.getId(), null, null, null, null, 60, null);
        d.h(g.a.n(), "InAppReview is shown");
    }

    @Override // apptentive.com.android.feedback.platform.AndroidViewInteractionLauncher, apptentive.com.android.feedback.engagement.interactions.InteractionLauncher
    public void launchInteraction(@NotNull EngagementContext engagementContext, @NotNull InAppReviewInteraction interaction) {
        Intrinsics.checkNotNullParameter(engagementContext, "engagementContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        super.launchInteraction(engagementContext, interaction);
        EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(InternalEvent.EVENT_REQUEST.getLabelName(), interaction.getType()), interaction.getId(), null, null, null, null, 60, null);
        createReviewManagerWithARetry(engagementContext, interaction, 1);
    }
}
