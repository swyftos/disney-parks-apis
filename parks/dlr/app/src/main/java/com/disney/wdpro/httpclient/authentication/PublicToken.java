package com.disney.wdpro.httpclient.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.httpclient.authentication.l, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/l;", "", "", "value", "", "expired", "<init>", "(Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "J", "a", "()J", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PublicToken {
    private final long expired;

    @NotNull
    private final String value;

    public PublicToken(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.value = str;
        this.expired = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getExpired() {
        return this.expired;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "PublicToken(value=" + this.value + ", expired=" + this.expired + ")";
    }
}
