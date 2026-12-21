package apptentive.com.android.feedback.engagement.interactions;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import kotlin.Metadata;

/* JADX INFO: compiled from: InteractionModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionModule;", "T", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "", "interactionClass", "Ljava/lang/Class;", "getInteractionClass", "()Ljava/lang/Class;", "provideInteractionLauncher", "Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "provideInteractionTypeConverter", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface InteractionModule<T extends Interaction> {
    Class<T> getInteractionClass();

    InteractionLauncher<T> provideInteractionLauncher();

    InteractionTypeConverter<T> provideInteractionTypeConverter();
}
