package apptentive.com.android.feedback.enjoyment;

import apptentive.com.android.core.s;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionFactory;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", TextModalViewModel.CODE_POINT_INTERACTION, "<init>", "(Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;)V", "get", "()Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionFactory;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "getInteraction", "()Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnjoymentDialogInteractionProvider implements s<EnjoymentDialogInteractionFactory> {

    @NotNull
    private final EnjoymentDialogInteraction interaction;

    public EnjoymentDialogInteractionProvider(@NotNull EnjoymentDialogInteraction enjoymentDialogInteraction) {
        Intrinsics.checkNotNullParameter(enjoymentDialogInteraction, TextModalViewModel.CODE_POINT_INTERACTION);
        this.interaction = enjoymentDialogInteraction;
    }

    @NotNull
    public final EnjoymentDialogInteraction getInteraction() {
        return this.interaction;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EnjoymentDialogInteractionFactory m88get() {
        return new EnjoymentDialogInteractionFactory() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionProvider.get.1
            @Override // apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionFactory
            @NotNull
            public EnjoymentDialogInteraction getEnjoymentDialogInteraction() {
                return EnjoymentDialogInteractionProvider.this.getInteraction();
            }
        };
    }
}
