package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/model/Grant;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.ASSERTION, C4Constants.LogDomain.DEFAULT, "grantType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssertion", "()Ljava/lang/String;", "getGrantType", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Grant {

    @NotNull
    private final String assertion;

    @NotNull
    private final String grantType;

    public Grant(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        Intrinsics.checkNotNullParameter(str2, "grantType");
        this.assertion = str;
        this.grantType = str2;
    }

    public static /* synthetic */ Grant copy$default(Grant grant, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grant.assertion;
        }
        if ((i & 2) != 0) {
            str2 = grant.grantType;
        }
        return grant.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssertion() {
        return this.assertion;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    @NotNull
    public final Grant copy(@NotNull String assertion, @NotNull String grantType) {
        Intrinsics.checkNotNullParameter(assertion, SensitiveDataObfuscator.SharedKeys.ASSERTION);
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        return new Grant(assertion, grantType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Grant)) {
            return false;
        }
        Grant grant = (Grant) other;
        return Intrinsics.areEqual(this.assertion, grant.assertion) && Intrinsics.areEqual(this.grantType, grant.grantType);
    }

    @NotNull
    public final String getAssertion() {
        return this.assertion;
    }

    @NotNull
    public final String getGrantType() {
        return this.grantType;
    }

    public int hashCode() {
        return (this.assertion.hashCode() * 31) + this.grantType.hashCode();
    }

    @NotNull
    public String toString() {
        return "Grant(assertion=" + this.assertion + ", grantType=" + this.grantType + ")";
    }
}
