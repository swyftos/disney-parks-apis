package u60;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u60.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lu60/f;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "errors", "Ljava/util/List;", "a", "()Ljava/util/List;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NotificationSelectionsResponseBody {
    private final List<Object> errors;

    public final List<Object> a() {
        return this.errors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof NotificationSelectionsResponseBody) {
            return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.errors, ((NotificationSelectionsResponseBody) other).errors);
        }
        return false;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        return "NotificationSelectionsResponseBody(notificationGuestSelection=" + ((Object) null) + ", errors=" + this.errors + ")";
    }
}
