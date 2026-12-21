package com.allegion.accesssdk.models;

import com.allegion.accesssdk.delegates.AuthenticateDelegate;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/models/AuthenticationContext;", "", "authenticationElements", "Lcom/allegion/accesssdk/models/AuthenticationElements;", "authenticateDelegate", "Ljava/lang/ref/WeakReference;", "Lcom/allegion/accesssdk/delegates/AuthenticateDelegate;", "(Lcom/allegion/accesssdk/models/AuthenticationElements;Ljava/lang/ref/WeakReference;)V", "getAuthenticateDelegate", "()Ljava/lang/ref/WeakReference;", "getAuthenticationElements", "()Lcom/allegion/accesssdk/models/AuthenticationElements;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AuthenticationContext {

    @NotNull
    private final WeakReference<AuthenticateDelegate> authenticateDelegate;

    @NotNull
    private final AuthenticationElements authenticationElements;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticationContext copy$default(AuthenticationContext authenticationContext, AuthenticationElements authenticationElements, WeakReference weakReference, int i, Object obj) {
        if ((i & 1) != 0) {
            authenticationElements = authenticationContext.authenticationElements;
        }
        if ((i & 2) != 0) {
            weakReference = authenticationContext.authenticateDelegate;
        }
        return authenticationContext.copy(authenticationElements, weakReference);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AuthenticationElements getAuthenticationElements() {
        return this.authenticationElements;
    }

    @NotNull
    public final WeakReference<AuthenticateDelegate> component2() {
        return this.authenticateDelegate;
    }

    @NotNull
    public final AuthenticationContext copy(@NotNull AuthenticationElements authenticationElements, @NotNull WeakReference<AuthenticateDelegate> authenticateDelegate) {
        Intrinsics.checkNotNullParameter(authenticationElements, "authenticationElements");
        Intrinsics.checkNotNullParameter(authenticateDelegate, "authenticateDelegate");
        return new AuthenticationContext(authenticationElements, authenticateDelegate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationContext)) {
            return false;
        }
        AuthenticationContext authenticationContext = (AuthenticationContext) other;
        return Intrinsics.areEqual(this.authenticationElements, authenticationContext.authenticationElements) && Intrinsics.areEqual(this.authenticateDelegate, authenticationContext.authenticateDelegate);
    }

    public int hashCode() {
        return (this.authenticationElements.hashCode() * 31) + this.authenticateDelegate.hashCode();
    }

    public AuthenticationContext(@NotNull AuthenticationElements authenticationElements, @NotNull WeakReference<AuthenticateDelegate> weakReference) {
        Intrinsics.checkNotNullParameter(authenticationElements, "authenticationElements");
        Intrinsics.checkNotNullParameter(weakReference, "authenticateDelegate");
        this.authenticationElements = authenticationElements;
        this.authenticateDelegate = weakReference;
    }

    @NotNull
    public final AuthenticationElements getAuthenticationElements() {
        return this.authenticationElements;
    }

    @NotNull
    public final WeakReference<AuthenticateDelegate> getAuthenticateDelegate() {
        return this.authenticateDelegate;
    }

    @NotNull
    public String toString() {
        return "AuthenticationContext: authenticationElements:[" + this.authenticationElements + "]";
    }
}
