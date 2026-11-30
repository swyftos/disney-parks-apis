package com.disney.hkdlprofile.model;

import com.disney.id.android.core.migration.IdentityMigrationHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlprofile/model/UserCredential;", "", IdentityMigrationHandler.LEGACY_USERNAME_KEY, "", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "getPassword", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserCredential {
    private final String password;
    private final String username;

    public UserCredential(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        Intrinsics.checkNotNullParameter(str2, "password");
        this.username = str;
        this.password = str2;
    }

    public static /* synthetic */ UserCredential copy$default(UserCredential userCredential, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userCredential.username;
        }
        if ((i & 2) != 0) {
            str2 = userCredential.password;
        }
        return userCredential.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public final UserCredential copy(String username, String password) {
        Intrinsics.checkNotNullParameter(username, IdentityMigrationHandler.LEGACY_USERNAME_KEY);
        Intrinsics.checkNotNullParameter(password, "password");
        return new UserCredential(username, password);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCredential)) {
            return false;
        }
        UserCredential userCredential = (UserCredential) other;
        return Intrinsics.areEqual(this.username, userCredential.username) && Intrinsics.areEqual(this.password, userCredential.password);
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (this.username.hashCode() * 31) + this.password.hashCode();
    }

    public String toString() {
        return "UserCredential(username=" + this.username + ", password=" + this.password + ")";
    }
}
