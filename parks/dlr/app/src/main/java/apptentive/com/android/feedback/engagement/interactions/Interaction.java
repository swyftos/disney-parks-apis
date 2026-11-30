package apptentive.com.android.feedback.engagement.interactions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "type", "Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "(Ljava/lang/String;Lapptentive/com/android/feedback/engagement/interactions/InteractionType;)V", "getId", "()Ljava/lang/String;", "getType", "()Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class Interaction {

    @NotNull
    private final String id;

    @NotNull
    private final InteractionType type;

    public Interaction(@NotNull String str, @NotNull InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(interactionType, "type");
        this.id = str;
        this.type = interactionType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final InteractionType getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + "(id=" + this.id + ", type=" + this.type + ')';
    }
}
