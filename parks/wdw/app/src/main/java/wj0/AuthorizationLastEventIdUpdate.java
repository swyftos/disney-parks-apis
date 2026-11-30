package wj0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wj0.a, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, d2 = {"Lwj0/a;", "", "", "isAuthenticated", "", "lastEventId", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AuthorizationLastEventIdUpdate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isAuthenticated;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String lastEventId;

    public AuthorizationLastEventIdUpdate(boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "lastEventId");
        this.isAuthenticated = z;
        this.lastEventId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLastEventId() {
        return this.lastEventId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsAuthenticated() {
        return this.isAuthenticated;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizationLastEventIdUpdate)) {
            return false;
        }
        AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate = (AuthorizationLastEventIdUpdate) other;
        return this.isAuthenticated == authorizationLastEventIdUpdate.isAuthenticated && Intrinsics.areEqual(this.lastEventId, authorizationLastEventIdUpdate.lastEventId);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isAuthenticated) * 31) + this.lastEventId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuthorizationLastEventIdUpdate(isAuthenticated=" + this.isAuthenticated + ", lastEventId=" + this.lastEventId + ")";
    }
}
