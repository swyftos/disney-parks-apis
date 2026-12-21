package apptentive.com.android.feedback.engagement;

import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/engagement/Event;", "", AssuranceConstants.AssuranceEventKeys.VENDOR, "", TextModalViewModel.CODE_POINT_INTERACTION, "name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "fullName", "getFullName", "()Ljava/lang/String;", "getInteraction", "getName", "getVendor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Event {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fullName;
    private final String interaction;
    private final String name;
    private final String vendor;

    public static /* synthetic */ Event copy$default(Event event, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = event.vendor;
        }
        if ((i & 2) != 0) {
            str2 = event.interaction;
        }
        if ((i & 4) != 0) {
            str3 = event.name;
        }
        return event.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInteraction() {
        return this.interaction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Event copy(String vendor, String interaction, String name) {
        Intrinsics.checkNotNullParameter(vendor, AssuranceConstants.AssuranceEventKeys.VENDOR);
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        Intrinsics.checkNotNullParameter(name, "name");
        return new Event(vendor, interaction, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.areEqual(this.vendor, event.vendor) && Intrinsics.areEqual(this.interaction, event.interaction) && Intrinsics.areEqual(this.name, event.name);
    }

    public int hashCode() {
        return (((this.vendor.hashCode() * 31) + this.interaction.hashCode()) * 31) + this.name.hashCode();
    }

    public Event(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.AssuranceEventKeys.VENDOR);
        Intrinsics.checkNotNullParameter(str2, TextModalViewModel.CODE_POINT_INTERACTION);
        Intrinsics.checkNotNullParameter(str3, "name");
        this.vendor = str;
        this.interaction = str2;
        this.name = str3;
        StringBuilder sb = new StringBuilder();
        Companion companion = INSTANCE;
        sb.append(companion.escapeCharacters(str));
        sb.append('#');
        sb.append(companion.escapeCharacters(str2));
        sb.append('#');
        sb.append(companion.escapeCharacters(str3));
        this.fullName = sb.toString();
    }

    public final String getInteraction() {
        return this.interaction;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVendor() {
        return this.vendor;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public String toString() {
        return this.fullName;
    }

    /* JADX INFO: compiled from: Event.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/engagement/Event$Companion;", "", "()V", "escapeCharacters", "", "value", "internal", "Lapptentive/com/android/feedback/engagement/Event;", "name", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "local", "parse", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Event local(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Event("local", "app", name);
        }

        public static /* synthetic */ Event internal$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "app";
            }
            return companion.internal(str, str2);
        }

        public final Event internal(String name, String interaction) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
            return new Event("com.apptentive", interaction, name);
        }

        public final Event internal(String name, InteractionType interaction) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
            return internal(name, interaction.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String escapeCharacters(String value) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(value, "%", "%25", false, 4, (Object) null), "#", "%23", false, 4, (Object) null), "/", "%2F", false, 4, (Object) null);
        }

        public final Event parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List listSplit$default = StringsKt.split$default(value, new String[]{"#"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                throw new IllegalArgumentException(("Invalid event name: '" + value + '\'').toString());
            }
            return new Event((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2));
        }
    }
}
