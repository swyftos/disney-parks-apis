package apptentive.com.android.feedback.enjoyment;

import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnjoymentDialogInteractionFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteractionFactory;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "(Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;)V", "getInteraction", "()Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "get", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnjoymentDialogInteractionProvider implements Provider<EnjoymentDialogInteractionFactory> {
    private final EnjoymentDialogInteraction interaction;

    public EnjoymentDialogInteractionProvider(EnjoymentDialogInteraction interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.interaction = interaction;
    }

    public final EnjoymentDialogInteraction getInteraction() {
        return this.interaction;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.core.Provider
    public EnjoymentDialogInteractionFactory get() {
        return new EnjoymentDialogInteractionFactory() { // from class: apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionProvider.get.1
            @Override // apptentive.com.android.feedback.enjoyment.EnjoymentDialogInteractionFactory
            public EnjoymentDialogInteraction getEnjoymentDialogInteraction() {
                return EnjoymentDialogInteractionProvider.this.getInteraction();
            }
        };
    }
}
