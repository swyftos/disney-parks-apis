package com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00060\u0001j\u0002`\u0002HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityCheckerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGuestEligibilityCheckerException extends Exception {
    public static final int $stable = 8;

    @NotNull
    private final Exception exception;

    public OrionGuestEligibilityCheckerException(@NotNull Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        this.exception = exc;
    }

    public static /* synthetic */ OrionGuestEligibilityCheckerException copy$default(OrionGuestEligibilityCheckerException orionGuestEligibilityCheckerException, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = orionGuestEligibilityCheckerException.exception;
        }
        return orionGuestEligibilityCheckerException.copy(exc);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    @NotNull
    public final OrionGuestEligibilityCheckerException copy(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new OrionGuestEligibilityCheckerException(exception);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionGuestEligibilityCheckerException) && Intrinsics.areEqual(this.exception, ((OrionGuestEligibilityCheckerException) other).exception);
    }

    @NotNull
    public final Exception getException() {
        return this.exception;
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "OrionGuestEligibilityCheckerException(exception=" + this.exception + ")";
    }
}
