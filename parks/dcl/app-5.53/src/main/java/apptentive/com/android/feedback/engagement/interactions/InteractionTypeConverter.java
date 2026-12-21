package apptentive.com.android.feedback.engagement.interactions;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import kotlin.Metadata;

/* JADX INFO: compiled from: InteractionTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "T", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "(Lapptentive/com/android/feedback/engagement/interactions/InteractionData;)Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface InteractionTypeConverter<T extends Interaction> {
    T convert(InteractionData data);
}
