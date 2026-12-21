package apptentive.com.android.feedback.engagement.interactions;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractionDataConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003HÂ\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J#\u0010\f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/DefaultInteractionDataConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "lookup", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "(Ljava/util/Map;)V", "component1", "convert", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DefaultInteractionDataConverter implements InteractionDataConverter {
    private final Map<String, InteractionTypeConverter<?>> lookup;

    private final Map<String, InteractionTypeConverter<?>> component1() {
        return this.lookup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultInteractionDataConverter copy$default(DefaultInteractionDataConverter defaultInteractionDataConverter, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = defaultInteractionDataConverter.lookup;
        }
        return defaultInteractionDataConverter.copy(map);
    }

    public final DefaultInteractionDataConverter copy(Map<String, ? extends InteractionTypeConverter<?>> lookup) {
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        return new DefaultInteractionDataConverter(lookup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DefaultInteractionDataConverter) && Intrinsics.areEqual(this.lookup, ((DefaultInteractionDataConverter) other).lookup);
    }

    public int hashCode() {
        return this.lookup.hashCode();
    }

    public String toString() {
        return "DefaultInteractionDataConverter(lookup=" + this.lookup + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultInteractionDataConverter(Map<String, ? extends InteractionTypeConverter<?>> map) {
        Intrinsics.checkNotNullParameter(map, "lookup");
        this.lookup = map;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionDataConverter
    public Interaction convert(InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            InteractionTypeConverter<?> interactionTypeConverter = this.lookup.get(data.getType());
            if (interactionTypeConverter != null) {
                return interactionTypeConverter.convert(data);
            }
            return null;
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Failed to convert interaction data", e);
            return null;
        }
    }
}
