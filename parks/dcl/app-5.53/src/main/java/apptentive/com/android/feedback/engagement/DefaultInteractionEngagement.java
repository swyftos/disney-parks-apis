package apptentive.com.android.feedback.engagement;

import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionLauncher;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractionEngagement.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0003¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0003HÂ\u0003J+\u0010\t\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0003HÆ\u0001J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R&\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/engagement/DefaultInteractionEngagement;", "Lapptentive/com/android/feedback/engagement/InteractionEngagement;", "lookup", "", "Ljava/lang/Class;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "(Ljava/util/Map;)V", "component1", "copy", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", TextModalViewModel.CODE_POINT_INTERACTION, "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DefaultInteractionEngagement implements InteractionEngagement {
    private final Map<Class<Interaction>, InteractionLauncher<Interaction>> lookup;

    private final Map<Class<Interaction>, InteractionLauncher<Interaction>> component1() {
        return this.lookup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultInteractionEngagement copy$default(DefaultInteractionEngagement defaultInteractionEngagement, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = defaultInteractionEngagement.lookup;
        }
        return defaultInteractionEngagement.copy(map);
    }

    public final DefaultInteractionEngagement copy(Map<Class<Interaction>, ? extends InteractionLauncher<? super Interaction>> lookup) {
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        return new DefaultInteractionEngagement(lookup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DefaultInteractionEngagement) && Intrinsics.areEqual(this.lookup, ((DefaultInteractionEngagement) other).lookup);
    }

    public int hashCode() {
        return this.lookup.hashCode();
    }

    public String toString() {
        return "DefaultInteractionEngagement(lookup=" + this.lookup + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultInteractionEngagement(Map<Class<Interaction>, ? extends InteractionLauncher<? super Interaction>> map) {
        Intrinsics.checkNotNullParameter(map, "lookup");
        this.lookup = map;
    }

    @Override // apptentive.com.android.feedback.engagement.InteractionEngagement
    public EngagementResult engage(EngagementContext context, Interaction interaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        Class<?> cls = interaction.getClass();
        InteractionLauncher<Interaction> interactionLauncher = this.lookup.get(cls);
        try {
            if (interactionLauncher != null) {
                if (!ThrottleUtils.INSTANCE.shouldThrottleInteraction(interaction)) {
                    interactionLauncher.launchInteraction(context, interaction);
                    return new EngagementResult.InteractionShown(interaction.getId());
                }
                return new EngagementResult.InteractionNotShown(interaction.getType().getName() + " throttled.");
            }
            return new EngagementResult.Error("Interaction launcher not found: " + cls.getName());
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getFEEDBACK(), "Cannot show Interaction", e);
            return new EngagementResult.Error("Cannot show Interaction: " + cls.getName());
        }
    }
}
