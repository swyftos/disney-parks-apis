package apptentive.com.android.feedback;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.engagement.interactions.InteractionLauncher;
import apptentive.com.android.feedback.engagement.interactions.InteractionModule;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.feedback.link.interaction.NavigateToLinkInteraction;
import apptentive.com.android.feedback.link.interaction.NavigateToLinkInteractionLauncher;
import apptentive.com.android.feedback.link.interaction.NavigateToLinkInteractionTypeConverter;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigateToLinkModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/NavigateToLinkModule;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionModule;", "Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction;", "()V", "interactionClass", "Ljava/lang/Class;", "getInteractionClass", "()Ljava/lang/Class;", "provideInteractionLauncher", "Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "provideInteractionTypeConverter", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NavigateToLinkModule implements InteractionModule<NavigateToLinkInteraction> {
    private final Class<NavigateToLinkInteraction> interactionClass = NavigateToLinkInteraction.class;

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionModule
    public Class<NavigateToLinkInteraction> getInteractionClass() {
        return this.interactionClass;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionModule
    public InteractionTypeConverter<NavigateToLinkInteraction> provideInteractionTypeConverter() {
        return new NavigateToLinkInteractionTypeConverter();
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionModule
    public InteractionLauncher<NavigateToLinkInteraction> provideInteractionLauncher() {
        return new NavigateToLinkInteractionLauncher();
    }
}
