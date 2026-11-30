package com.disney.hkdlprofile.login.apimodels;

import com.disney.id.android.core.migration.IdentityMigrationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlprofile/login/apimodels/LoginAssertionRequest;", "", IdentityMigrationHandler.LEGACY_USERNAME_KEY, "", "<init>", "(Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoginAssertionRequest {
    private final String username;

    public LoginAssertionRequest(String str) {
        Intrinsics.checkNotNullParameter(str, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        this.username = str;
    }

    public static /* synthetic */ LoginAssertionRequest copy$default(LoginAssertionRequest loginAssertionRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginAssertionRequest.username;
        }
        return loginAssertionRequest.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final LoginAssertionRequest copy(String username) {
        Intrinsics.checkNotNullParameter(username, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        return new LoginAssertionRequest(username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoginAssertionRequest) && Intrinsics.areEqual(this.username, ((LoginAssertionRequest) other).username);
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.username.hashCode();
    }

    public String toString() {
        return "LoginAssertionRequest(username=" + this.username + ")";
    }
}
