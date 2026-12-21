package apptentive.com.android.feedback.link.interaction;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigateToLinkInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B!\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "url", "target", "Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target;", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target;)V", "getTarget", "()Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target;", "getUrl", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "Target", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NavigateToLinkInteraction extends Interaction {
    private final Target target;
    private final String url;

    public final String getUrl() {
        return this.url;
    }

    public final Target getTarget() {
        return this.target;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigateToLinkInteraction(String str, String str2, Target target) {
        super(str, InteractionType.INSTANCE.getNavigateToLink());
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(target, "target");
        this.url = str2;
        this.target = target;
    }

    /* JADX INFO: compiled from: NavigateToLinkInteraction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target;", "", "(Ljava/lang/String;I)V", "new", "self", "Companion", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Target {
        f0new,
        self;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: NavigateToLinkInteraction.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target$Companion;", "", "()V", "parse", "Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction$Target;", "value", "", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Target parse(String value) {
                try {
                    return value != null ? Target.valueOf(value) : Target.f0new;
                } catch (Exception unused) {
                    return Target.f0new;
                }
            }
        }
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    public String toString() {
        return NavigateToLinkInteraction.class.getSimpleName() + "(id=" + getId() + ", url=\"" + this.url + "\", target=" + this.target + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToLinkInteraction)) {
            return false;
        }
        NavigateToLinkInteraction navigateToLinkInteraction = (NavigateToLinkInteraction) other;
        return Intrinsics.areEqual(this.url, navigateToLinkInteraction.url) && this.target == navigateToLinkInteraction.target;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.target.hashCode();
    }
}
