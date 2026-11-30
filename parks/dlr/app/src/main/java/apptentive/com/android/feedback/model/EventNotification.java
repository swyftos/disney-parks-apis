package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/model/EventNotification;", "", "name", "", "vendor", TextModalViewModel.CODE_POINT_INTERACTION, "interactionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInteraction", "()Ljava/lang/String;", "getInteractionId", "getName", "getVendor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EventNotification {

    @NotNull
    private final String interaction;

    @Nullable
    private final String interactionId;

    @NotNull
    private final String name;

    @NotNull
    private final String vendor;

    public EventNotification(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "vendor");
        Intrinsics.checkNotNullParameter(str3, TextModalViewModel.CODE_POINT_INTERACTION);
        this.name = str;
        this.vendor = str2;
        this.interaction = str3;
        this.interactionId = str4;
    }

    public static /* synthetic */ EventNotification copy$default(EventNotification eventNotification, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventNotification.name;
        }
        if ((i & 2) != 0) {
            str2 = eventNotification.vendor;
        }
        if ((i & 4) != 0) {
            str3 = eventNotification.interaction;
        }
        if ((i & 8) != 0) {
            str4 = eventNotification.interactionId;
        }
        return eventNotification.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInteraction() {
        return this.interaction;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInteractionId() {
        return this.interactionId;
    }

    @NotNull
    public final EventNotification copy(@NotNull String name, @NotNull String vendor, @NotNull String interaction, @Nullable String interactionId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        return new EventNotification(name, vendor, interaction, interactionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventNotification)) {
            return false;
        }
        EventNotification eventNotification = (EventNotification) other;
        return Intrinsics.areEqual(this.name, eventNotification.name) && Intrinsics.areEqual(this.vendor, eventNotification.vendor) && Intrinsics.areEqual(this.interaction, eventNotification.interaction) && Intrinsics.areEqual(this.interactionId, eventNotification.interactionId);
    }

    @NotNull
    public final String getInteraction() {
        return this.interaction;
    }

    @Nullable
    public final String getInteractionId() {
        return this.interactionId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.vendor.hashCode()) * 31) + this.interaction.hashCode()) * 31;
        String str = this.interactionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EventNotification(name=" + this.name + ", vendor=" + this.vendor + ", interaction=" + this.interaction + ", interactionId=" + this.interactionId + ')';
    }
}
