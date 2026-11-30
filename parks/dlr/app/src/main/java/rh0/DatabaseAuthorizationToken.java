package rh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rh0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lrh0/a;", "", "", "jwt", "refreshToken", "lastEventId", "", "isAuthenticated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "Z", "()Z", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseAuthorizationToken {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String jwt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String refreshToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String lastEventId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isAuthenticated;

    public DatabaseAuthorizationToken(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "jwt");
        Intrinsics.checkNotNullParameter(str2, "refreshToken");
        Intrinsics.checkNotNullParameter(str3, "lastEventId");
        this.jwt = str;
        this.refreshToken = str2;
        this.lastEventId = str3;
        this.isAuthenticated = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getJwt() {
        return this.jwt;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLastEventId() {
        return this.lastEventId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsAuthenticated() {
        return this.isAuthenticated;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseAuthorizationToken)) {
            return false;
        }
        DatabaseAuthorizationToken databaseAuthorizationToken = (DatabaseAuthorizationToken) other;
        return Intrinsics.areEqual(this.jwt, databaseAuthorizationToken.jwt) && Intrinsics.areEqual(this.refreshToken, databaseAuthorizationToken.refreshToken) && Intrinsics.areEqual(this.lastEventId, databaseAuthorizationToken.lastEventId) && this.isAuthenticated == databaseAuthorizationToken.isAuthenticated;
    }

    public int hashCode() {
        return (((((this.jwt.hashCode() * 31) + this.refreshToken.hashCode()) * 31) + this.lastEventId.hashCode()) * 31) + Boolean.hashCode(this.isAuthenticated);
    }

    @NotNull
    public String toString() {
        return "DatabaseAuthorizationToken(jwt=" + this.jwt + ", refreshToken=" + this.refreshToken + ", lastEventId=" + this.lastEventId + ", isAuthenticated=" + this.isAuthenticated + ")";
    }
}
