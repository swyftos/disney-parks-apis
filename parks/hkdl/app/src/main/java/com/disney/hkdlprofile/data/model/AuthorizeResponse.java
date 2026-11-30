package com.disney.hkdlprofile.data.model;

import com.disney.id.android.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlprofile/data/model/AuthorizeResponse;", "", Token.ACCESS_TOKEN, "", "<init>", "(Ljava/lang/String;)V", "getAccess_token", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AuthorizeResponse {
    private final String access_token;

    public AuthorizeResponse(String str) {
        Intrinsics.checkNotNullParameter(str, Token.ACCESS_TOKEN);
        this.access_token = str;
    }

    public static /* synthetic */ AuthorizeResponse copy$default(AuthorizeResponse authorizeResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authorizeResponse.access_token;
        }
        return authorizeResponse.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccess_token() {
        return this.access_token;
    }

    public final AuthorizeResponse copy(String access_token) {
        Intrinsics.checkNotNullParameter(access_token, Token.ACCESS_TOKEN);
        return new AuthorizeResponse(access_token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuthorizeResponse) && Intrinsics.areEqual(this.access_token, ((AuthorizeResponse) other).access_token);
    }

    public final String getAccess_token() {
        return this.access_token;
    }

    public int hashCode() {
        return this.access_token.hashCode();
    }

    public String toString() {
        return "AuthorizeResponse(access_token=" + this.access_token + ")";
    }
}
