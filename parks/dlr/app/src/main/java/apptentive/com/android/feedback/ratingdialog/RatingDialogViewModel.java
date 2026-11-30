package apptentive.com.android.feedback.ratingdialog;

import ab.e;
import androidx.lifecycle.r1;
import apptentive.com.android.core.l;
import apptentive.com.android.core.n;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001b¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/ratingdialog/RatingDialogViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "name", "", "engageCodePoint", "(Ljava/lang/String;)V", "onRateButton", "onRemindButton", "onDeclineButton", "onCancel", "Lapptentive/com/android/core/n;", "dismissInteraction", "Lapptentive/com/android/core/n;", "getDismissInteraction", "()Lapptentive/com/android/core/n;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteraction;", NotificationUtils.TITLE_DEFAULT, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "rateText", "getRateText", "remindText", "getRemindText", "declineText", "getDeclineText", "Companion", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RatingDialogViewModel extends r1 {

    @NotNull
    public static final String CODE_POINT_CANCEL = "cancel";

    @NotNull
    public static final String CODE_POINT_DECLINE = "decline";

    @NotNull
    public static final String CODE_POINT_DISMISS = "dismiss";

    @NotNull
    public static final String CODE_POINT_RATE = "rate";

    @NotNull
    public static final String CODE_POINT_REMIND = "remind";

    @Nullable
    private final EngagementContext context;

    @Nullable
    private final String declineText;

    @NotNull
    private final n<Unit> dismissInteraction = new n<>();

    @NotNull
    private final RatingDialogInteraction interaction;

    @Nullable
    private final String message;

    @Nullable
    private final String rateText;

    @Nullable
    private final String remindText;

    @Nullable
    private final String title;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public RatingDialogViewModel() throws Exception {
        EngagementContext engagementContext;
        RatingDialogInteraction ratingDialogInteraction;
        try {
            engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        } catch (p e) {
            this.dismissInteraction.postValue(Unit.INSTANCE);
            d.e(g.a.m(), "EngagementContextFactory is not registered, cannot launch RatingDialogViewModel", e);
            engagementContext = null;
        }
        this.context = engagementContext;
        try {
            s sVar = (s) l.a.b().get(RatingDialogInteractionFactory.class);
            if (sVar == null) {
                throw new p("Provider is not registered: " + RatingDialogInteractionFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = sVar.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.ratingdialog.RatingDialogInteractionFactory");
            }
            ratingDialogInteraction = ((RatingDialogInteractionFactory) obj).getRatingDialogInteraction();
            this.interaction = ratingDialogInteraction;
            this.title = ratingDialogInteraction.getTitle();
            this.message = ratingDialogInteraction.getBody();
            this.rateText = ratingDialogInteraction.getRate_text();
            this.remindText = ratingDialogInteraction.getRemind_text();
            this.declineText = ratingDialogInteraction.getDecline_text();
        } catch (Exception unused) {
            d.n(g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = eb.a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), RatingDialogInteraction.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.ratingdialog.RatingDialogInteraction");
                }
                ratingDialogInteraction = (RatingDialogInteraction) objA;
            } catch (Exception e2) {
                d.e(g.a.m(), "Error creating ViewModel. Backup failed.", e2);
                throw e2;
            }
        }
    }

    private final void engageCodePoint(final String name) {
        ab.g executors;
        e eVarB;
        EngagementContext engagementContext = this.context;
        if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
            return;
        }
        eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogViewModel.engageCodePoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m154invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m154invoke() {
                EngagementContext.engage$default(RatingDialogViewModel.this.context, Event.INSTANCE.internal(name, RatingDialogViewModel.this.interaction.getType()), RatingDialogViewModel.this.interaction.getId(), null, null, null, null, 60, null);
            }
        });
    }

    @Nullable
    public final String getDeclineText() {
        return this.declineText;
    }

    @NotNull
    public final n<Unit> getDismissInteraction() {
        return this.dismissInteraction;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getRateText() {
        return this.rateText;
    }

    @Nullable
    public final String getRemindText() {
        return this.remindText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void onCancel() {
        d.h(g.a.m(), "Rating Dialog cancelled");
        engageCodePoint("cancel");
    }

    public final void onDeclineButton() {
        d.h(g.a.m(), "Rating Dialog decline button pressed");
        engageCodePoint(CODE_POINT_DECLINE);
    }

    public final void onRateButton() {
        d.h(g.a.m(), "Rating Dialog rate button pressed");
        engageCodePoint(CODE_POINT_RATE);
    }

    public final void onRemindButton() {
        d.h(g.a.m(), "Rating Dialog remind button pressed");
        engageCodePoint(CODE_POINT_REMIND);
    }
}
