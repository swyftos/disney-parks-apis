package apptentive.com.android.feedback.enjoyment;

import androidx.lifecycle.r1;
import apptentive.com.android.core.l;
import apptentive.com.android.core.n;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.core.w;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "name", "", "engageCodePoint", "(Ljava/lang/String;)V", "onYesButton", "onNoButton", "onDismiss", "onCancel", "Lapptentive/com/android/core/n;", "dismissInteraction", "Lapptentive/com/android/core/n;", "getDismissInteraction", "()Lapptentive/com/android/core/n;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", NotificationUtils.TITLE_DEFAULT, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "yesText", "getYesText", "noText", "getNoText", "Lcb/a;", "sharedPrefDataStore", "Lcb/a;", "getSharedPrefDataStore", "()Lcb/a;", "Companion", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnjoymentDialogViewModel extends r1 {

    @NotNull
    public static final String CODE_POINT_CANCEL = "cancel";

    @NotNull
    public static final String CODE_POINT_DISMISS = "dismiss";

    @NotNull
    public static final String CODE_POINT_NO = "no";

    @NotNull
    public static final String CODE_POINT_YES = "yes";

    @Nullable
    private final EngagementContext context;

    @NotNull
    private final n<Unit> dismissInteraction = new n<>();

    @NotNull
    private final EnjoymentDialogInteraction interaction;

    @NotNull
    private final String noText;

    @NotNull
    private final cb.a sharedPrefDataStore;

    @NotNull
    private final String title;

    @NotNull
    private final String yesText;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public EnjoymentDialogViewModel() throws Exception {
        EngagementContext engagementContext;
        EnjoymentDialogInteraction enjoymentDialogInteraction;
        try {
            engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        } catch (p e) {
            this.dismissInteraction.postValue(Unit.INSTANCE);
            fb.d.e(fb.g.a.m(), "EngagementContextFactory is not registered, cannot launch EnjoymentDialogViewModel", e);
            engagementContext = null;
        }
        this.context = engagementContext;
        try {
            s sVar = (s) l.a.b().get(EnjoymentDialogInteractionFactory.class);
            if (sVar == null) {
                throw new p("Provider is not registered: " + EnjoymentDialogInteractionFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = sVar.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionFactory");
            }
            enjoymentDialogInteraction = ((EnjoymentDialogInteractionFactory) obj).getEnjoymentDialogInteraction();
            this.interaction = enjoymentDialogInteraction;
            this.title = enjoymentDialogInteraction.getTitle();
            this.yesText = enjoymentDialogInteraction.getYesText();
            this.noText = enjoymentDialogInteraction.getNoText();
            s sVar2 = (s) l.a.b().get(cb.a.class);
            if (sVar2 == null) {
                throw new p("Provider is not registered: " + cb.a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj2 = sVar2.get();
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            this.sharedPrefDataStore = (cb.a) obj2;
        } catch (Exception unused) {
            fb.d.n(fb.g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = eb.a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), EnjoymentDialogInteraction.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteraction");
                }
                enjoymentDialogInteraction = (EnjoymentDialogInteraction) objA;
            } catch (Exception e2) {
                fb.d.e(fb.g.a.m(), "Error creating ViewModel. Backup failed.", e2);
                throw e2;
            }
        }
    }

    private final void engageCodePoint(final String name) {
        ab.g executors;
        ab.e eVarB;
        if (Intrinsics.areEqual(name, CODE_POINT_NO) || Intrinsics.areEqual(name, CODE_POINT_YES)) {
            this.sharedPrefDataStore.i("com.apptentive.sdk.coreinfo", "fan_signal_update_time", String.valueOf(w.c()));
        }
        EngagementContext engagementContext = this.context;
        if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
            return;
        }
        eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogViewModel.engageCodePoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m89invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m89invoke() {
                EngagementContext.engage$default(EnjoymentDialogViewModel.this.context, Event.INSTANCE.internal(name, EnjoymentDialogViewModel.this.interaction.getType()), EnjoymentDialogViewModel.this.interaction.getId(), null, null, null, null, 60, null);
            }
        });
    }

    @NotNull
    public final n<Unit> getDismissInteraction() {
        return this.dismissInteraction;
    }

    @NotNull
    public final String getNoText() {
        return this.noText;
    }

    @NotNull
    public final cb.a getSharedPrefDataStore() {
        return this.sharedPrefDataStore;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getYesText() {
        return this.yesText;
    }

    public final void onCancel() {
        fb.d.h(fb.g.a.m(), "Love Dialog cancelled");
        engageCodePoint("cancel");
    }

    public final void onDismiss() {
        fb.d.h(fb.g.a.m(), "Love Dialog dismissed");
        engageCodePoint("dismiss");
    }

    public final void onNoButton() {
        fb.d.h(fb.g.a.m(), "Love Dialog negative button pressed");
        engageCodePoint(CODE_POINT_NO);
    }

    public final void onYesButton() {
        fb.d.h(fb.g.a.m(), "Love Dialog positive button pressed");
        engageCodePoint(CODE_POINT_YES);
    }
}
