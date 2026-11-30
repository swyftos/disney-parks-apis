package e60;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: e60.d, reason: from toString */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Le60/d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Le60/c;", "notificationInfo", "Le60/c;", "b", "()Le60/c;", "", "errors", "Ljava/util/List;", "a", "()Ljava/util/List;", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class NotificationPreferenceResponseBody {

    @Nullable
    private final List<Object> errors;

    @Nullable
    private final NotificationPreferenceInfoDTO notificationInfo;

    @Nullable
    public final List<Object> a() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final NotificationPreferenceInfoDTO getNotificationInfo() {
        return this.notificationInfo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationPreferenceResponseBody)) {
            return false;
        }
        NotificationPreferenceResponseBody notificationPreferenceResponseBody = (NotificationPreferenceResponseBody) other;
        return Intrinsics.areEqual(this.notificationInfo, notificationPreferenceResponseBody.notificationInfo) && Intrinsics.areEqual(this.errors, notificationPreferenceResponseBody.errors);
    }

    public int hashCode() {
        NotificationPreferenceInfoDTO notificationPreferenceInfoDTO = this.notificationInfo;
        int iHashCode = (notificationPreferenceInfoDTO == null ? 0 : notificationPreferenceInfoDTO.hashCode()) * 31;
        List<Object> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NotificationPreferenceResponseBody(notificationInfo=" + this.notificationInfo + ", errors=" + this.errors + ")";
    }
}
