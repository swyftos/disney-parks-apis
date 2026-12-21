package com.disney.wdpro.httpclient.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserDataStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/PublicToken;", "", "value", "", "expired", "", "(Ljava/lang/String;J)V", "getExpired", "()J", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "oauth-http-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PublicToken {
    private final long expired;
    private final String value;

    public static /* synthetic */ PublicToken copy$default(PublicToken publicToken, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = publicToken.value;
        }
        if ((i & 2) != 0) {
            j = publicToken.expired;
        }
        return publicToken.copy(str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpired() {
        return this.expired;
    }

    public final PublicToken copy(String value, long expired) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new PublicToken(value, expired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicToken)) {
            return false;
        }
        PublicToken publicToken = (PublicToken) other;
        return Intrinsics.areEqual(this.value, publicToken.value) && this.expired == publicToken.expired;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + Long.hashCode(this.expired);
    }

    public String toString() {
        return "PublicToken(value=" + this.value + ", expired=" + this.expired + ")";
    }

    public PublicToken(String value, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.expired = j;
    }

    public final long getExpired() {
        return this.expired;
    }

    public final String getValue() {
        return this.value;
    }
}
