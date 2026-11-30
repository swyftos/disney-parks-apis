package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCContext;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/core/oidc/OIDCState;", "state", "<init>", "(Lcom/disney/id/android/core/oidc/OIDCState;Lcom/disney/id/android/core/oidc/OIDCState;)V", "getInput", "()Lcom/disney/id/android/core/oidc/OIDCState;", "getState", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OIDCContext {
    public static final int $stable = 0;

    @NotNull
    private final OIDCState input;

    @NotNull
    private final OIDCState state;

    public OIDCContext(@NotNull OIDCState oIDCState, @NotNull OIDCState oIDCState2) {
        Intrinsics.checkNotNullParameter(oIDCState, "input");
        Intrinsics.checkNotNullParameter(oIDCState2, "state");
        this.input = oIDCState;
        this.state = oIDCState2;
    }

    public static /* synthetic */ OIDCContext copy$default(OIDCContext oIDCContext, OIDCState oIDCState, OIDCState oIDCState2, int i, Object obj) {
        if ((i & 1) != 0) {
            oIDCState = oIDCContext.input;
        }
        if ((i & 2) != 0) {
            oIDCState2 = oIDCContext.state;
        }
        return oIDCContext.copy(oIDCState, oIDCState2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OIDCState getInput() {
        return this.input;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OIDCState getState() {
        return this.state;
    }

    @NotNull
    public final OIDCContext copy(@NotNull OIDCState input, @NotNull OIDCState state) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(state, "state");
        return new OIDCContext(input, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OIDCContext)) {
            return false;
        }
        OIDCContext oIDCContext = (OIDCContext) other;
        return Intrinsics.areEqual(this.input, oIDCContext.input) && Intrinsics.areEqual(this.state, oIDCContext.state);
    }

    @NotNull
    public final OIDCState getInput() {
        return this.input;
    }

    @NotNull
    public final OIDCState getState() {
        return this.state;
    }

    public int hashCode() {
        return (this.input.hashCode() * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "OIDCContext(input=" + this.input + ", state=" + this.state + ")";
    }
}
