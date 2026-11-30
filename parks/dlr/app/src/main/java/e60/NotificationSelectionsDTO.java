package e60;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: e60.e, reason: from toString */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Le60/e;", "", "", "notificationId", "", "notificationBooleanValue", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNotificationId", "Z", "getNotificationBooleanValue", "()Z", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class NotificationSelectionsDTO {
    private final boolean notificationBooleanValue;

    @NotNull
    private final String notificationId;

    public NotificationSelectionsDTO(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "notificationId");
        this.notificationId = str;
        this.notificationBooleanValue = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationSelectionsDTO)) {
            return false;
        }
        NotificationSelectionsDTO notificationSelectionsDTO = (NotificationSelectionsDTO) other;
        return Intrinsics.areEqual(this.notificationId, notificationSelectionsDTO.notificationId) && this.notificationBooleanValue == notificationSelectionsDTO.notificationBooleanValue;
    }

    public int hashCode() {
        return (this.notificationId.hashCode() * 31) + Boolean.hashCode(this.notificationBooleanValue);
    }

    @NotNull
    public String toString() {
        return "NotificationSelectionsDTO(notificationId=" + this.notificationId + ", notificationBooleanValue=" + this.notificationBooleanValue + ")";
    }
}
