package com.disney.hkdlprofile.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlprofile/data/model/AuthorizeData;", "", "accessToken", "", "profileSessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getProfileSessionToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AuthorizeData {
    private final String accessToken;
    private final String profileSessionToken;

    public AuthorizeData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "profileSessionToken");
        this.accessToken = str;
        this.profileSessionToken = str2;
    }

    public static /* synthetic */ AuthorizeData copy$default(AuthorizeData authorizeData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authorizeData.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = authorizeData.profileSessionToken;
        }
        return authorizeData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProfileSessionToken() {
        return this.profileSessionToken;
    }

    public final AuthorizeData copy(String accessToken, String profileSessionToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(profileSessionToken, "profileSessionToken");
        return new AuthorizeData(accessToken, profileSessionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizeData)) {
            return false;
        }
        AuthorizeData authorizeData = (AuthorizeData) other;
        return Intrinsics.areEqual(this.accessToken, authorizeData.accessToken) && Intrinsics.areEqual(this.profileSessionToken, authorizeData.profileSessionToken);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getProfileSessionToken() {
        return this.profileSessionToken;
    }

    public int hashCode() {
        return (this.accessToken.hashCode() * 31) + this.profileSessionToken.hashCode();
    }

    public String toString() {
        return "AuthorizeData(accessToken=" + this.accessToken + ", profileSessionToken=" + this.profileSessionToken + ")";
    }
}
