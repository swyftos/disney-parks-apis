package apptentive.com.android.feedback.ratingdialog;

import androidx.lifecycle.ViewModel;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RatingDialogViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\u0006\u0010\u001a\u001a\u00020\u000bJ\u0006\u0010\u001b\u001a\u00020\u000bJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\b¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/ratingdialog/RatingDialogViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "declineText", "", "getDeclineText", "()Ljava/lang/String;", "dismissInteraction", "Lapptentive/com/android/core/LiveEvent;", "", "getDismissInteraction", "()Lapptentive/com/android/core/LiveEvent;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteraction;", "message", "getMessage", "rateText", "getRateText", "remindText", "getRemindText", "title", "getTitle", "engageCodePoint", "name", "onCancel", "onDeclineButton", "onRateButton", "onRemindButton", "Companion", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RatingDialogViewModel extends ViewModel {
    public static final String CODE_POINT_CANCEL = "cancel";
    public static final String CODE_POINT_DECLINE = "decline";
    public static final String CODE_POINT_DISMISS = "dismiss";
    public static final String CODE_POINT_RATE = "rate";
    public static final String CODE_POINT_REMIND = "remind";
    private final EngagementContext context;
    private final String declineText;
    private final LiveEvent<Unit> dismissInteraction = new LiveEvent<>();
    private final RatingDialogInteraction interaction;
    private final String message;
    private final String rateText;
    private final String remindText;
    private final String title;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public RatingDialogViewModel() throws Exception {
        EngagementContext engagementContext;
        RatingDialogInteraction ratingDialogInteraction;
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            engagementContext = ((EngagementContextFactory) obj).engagementContext();
            this.context = engagementContext;
            try {
                Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(RatingDialogInteractionFactory.class);
                if (provider2 == null) {
                    throw new MissingProviderException("Provider is not registered: " + RatingDialogInteractionFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj2 = provider2.get();
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.ratingdialog.RatingDialogInteractionFactory");
                }
                ratingDialogInteraction = ((RatingDialogInteractionFactory) obj2).getRatingDialogInteraction();
                this.interaction = ratingDialogInteraction;
                this.title = ratingDialogInteraction.getTitle();
                this.message = ratingDialogInteraction.getBody();
                this.rateText = ratingDialogInteraction.getRate_text();
                this.remindText = ratingDialogInteraction.getRemind_text();
                this.declineText = ratingDialogInteraction.getDecline_text();
            } catch (Exception unused) {
                Log.w(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Attempting backup.");
                try {
                    Provider provider3 = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
                    if (provider3 == null) {
                        throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                    }
                    Object obj3 = provider3.get();
                    if (obj3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                    }
                    Object objFromJson = JsonConverter.INSTANCE.fromJson(((AndroidSharedPrefDataStore) obj3).getString("APPTENTIVE", "interaction_backup", ""), RatingDialogInteraction.class);
                    if (objFromJson == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.ratingdialog.RatingDialogInteraction");
                    }
                    ratingDialogInteraction = (RatingDialogInteraction) objFromJson;
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Backup failed.", e);
                    throw e;
                }
            }
        } catch (MissingProviderException e2) {
            this.dismissInteraction.postValue(Unit.INSTANCE);
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "EngagementContextFactory is not registered, cannot launch RatingDialogViewModel", e2);
            engagementContext = null;
        }
    }

    public final LiveEvent<Unit> getDismissInteraction() {
        return this.dismissInteraction;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRateText() {
        return this.rateText;
    }

    public final String getRemindText() {
        return this.remindText;
    }

    public final String getDeclineText() {
        return this.declineText;
    }

    public final void onRateButton() {
        Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Rating Dialog rate button pressed");
        engageCodePoint(CODE_POINT_RATE);
    }

    public final void onRemindButton() {
        Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Rating Dialog remind button pressed");
        engageCodePoint(CODE_POINT_REMIND);
    }

    public final void onDeclineButton() {
        Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Rating Dialog decline button pressed");
        engageCodePoint(CODE_POINT_DECLINE);
    }

    public final void onCancel() {
        Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Rating Dialog cancelled");
        engageCodePoint("cancel");
    }

    private final void engageCodePoint(final String name) {
        Executors executors;
        Executor state;
        EngagementContext engagementContext = this.context;
        if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (state = executors.getState()) == null) {
            return;
        }
        state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.ratingdialog.RatingDialogViewModel.engageCodePoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m158invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m158invoke() {
                EngagementContext.engage$default(RatingDialogViewModel.this.context, Event.INSTANCE.internal(name, RatingDialogViewModel.this.interaction.getType()), RatingDialogViewModel.this.interaction.getId(), null, null, null, null, 60, null);
            }
        });
    }
}
