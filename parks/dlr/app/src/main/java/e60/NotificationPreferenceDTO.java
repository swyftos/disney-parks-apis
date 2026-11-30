package e60;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: e60.b, reason: from toString */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\t\u0010\u001cR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Le60/b;", "", "", "id", ServicesConstants.NAME, "displayName", "displaySummaryText", "description", "", "isDefaultGuestSelected", "isGuestSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "d", "b", "getDisplaySummaryText", "a", "Z", "()Z", "e", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class NotificationPreferenceDTO {

    @NotNull
    private final String description;

    @NotNull
    private final String displayName;

    @NotNull
    private final String displaySummaryText;

    @NotNull
    private final String id;
    private final boolean isDefaultGuestSelected;
    private final boolean isGuestSelected;

    @NotNull
    private final String name;

    public NotificationPreferenceDTO(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str3, "displayName");
        Intrinsics.checkNotNullParameter(str4, "displaySummaryText");
        Intrinsics.checkNotNullParameter(str5, "description");
        this.id = str;
        this.name = str2;
        this.displayName = str3;
        this.displaySummaryText = str4;
        this.description = str5;
        this.isDefaultGuestSelected = z;
        this.isGuestSelected = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsGuestSelected() {
        return this.isGuestSelected;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationPreferenceDTO)) {
            return false;
        }
        NotificationPreferenceDTO notificationPreferenceDTO = (NotificationPreferenceDTO) other;
        return Intrinsics.areEqual(this.id, notificationPreferenceDTO.id) && Intrinsics.areEqual(this.name, notificationPreferenceDTO.name) && Intrinsics.areEqual(this.displayName, notificationPreferenceDTO.displayName) && Intrinsics.areEqual(this.displaySummaryText, notificationPreferenceDTO.displaySummaryText) && Intrinsics.areEqual(this.description, notificationPreferenceDTO.description) && this.isDefaultGuestSelected == notificationPreferenceDTO.isDefaultGuestSelected && this.isGuestSelected == notificationPreferenceDTO.isGuestSelected;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.displaySummaryText.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.isDefaultGuestSelected)) * 31) + Boolean.hashCode(this.isGuestSelected);
    }

    @NotNull
    public String toString() {
        return "NotificationPreferenceDTO(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ", displaySummaryText=" + this.displaySummaryText + ", description=" + this.description + ", isDefaultGuestSelected=" + this.isDefaultGuestSelected + ", isGuestSelected=" + this.isGuestSelected + ")";
    }
}
