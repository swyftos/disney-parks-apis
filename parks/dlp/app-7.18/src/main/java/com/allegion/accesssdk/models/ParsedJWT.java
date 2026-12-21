package com.allegion.accesssdk.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0017\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/models/ParsedJWT;", "", "claims", "", "Lkotlin/UShort;", "", "(Ljava/util/Map;)V", "getClaims", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ParsedJWT {

    @NotNull
    private final Map<UShort, String> claims;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParsedJWT copy$default(ParsedJWT parsedJWT, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = parsedJWT.claims;
        }
        return parsedJWT.copy(map);
    }

    @NotNull
    public final Map<UShort, String> component1() {
        return this.claims;
    }

    @NotNull
    public final ParsedJWT copy(@NotNull Map<UShort, String> claims) {
        Intrinsics.checkNotNullParameter(claims, "claims");
        return new ParsedJWT(claims);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ParsedJWT) && Intrinsics.areEqual(this.claims, ((ParsedJWT) other).claims);
    }

    public int hashCode() {
        return this.claims.hashCode();
    }

    @NotNull
    public String toString() {
        return "ParsedJWT(claims=" + this.claims + ")";
    }

    public ParsedJWT(@NotNull Map<UShort, String> map) {
        Intrinsics.checkNotNullParameter(map, "claims");
        this.claims = map;
    }

    @NotNull
    public final Map<UShort, String> getClaims() {
        return this.claims;
    }
}
