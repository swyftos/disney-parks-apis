package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneOrAddProductResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "success", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "blockIncreaseStepper", "errorMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorTitle", "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getSuccess", "()Z", "getBlockIncreaseStepper", "getErrorMessage", "()Ljava/lang/String;", "getErrorTitle", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CloneOrAddProductResult {
    public static final int $stable = 8;
    private final boolean blockIncreaseStepper;

    @Nullable
    private final Throwable error;

    @NotNull
    private final String errorMessage;

    @NotNull
    private final String errorTitle;
    private final boolean success;

    public CloneOrAddProductResult(boolean z, boolean z2, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        Intrinsics.checkNotNullParameter(str2, "errorTitle");
        this.success = z;
        this.blockIncreaseStepper = z2;
        this.errorMessage = str;
        this.errorTitle = str2;
        this.error = th;
    }

    public static /* synthetic */ CloneOrAddProductResult copy$default(CloneOrAddProductResult cloneOrAddProductResult, boolean z, boolean z2, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cloneOrAddProductResult.success;
        }
        if ((i & 2) != 0) {
            z2 = cloneOrAddProductResult.blockIncreaseStepper;
        }
        if ((i & 4) != 0) {
            str = cloneOrAddProductResult.errorMessage;
        }
        if ((i & 8) != 0) {
            str2 = cloneOrAddProductResult.errorTitle;
        }
        if ((i & 16) != 0) {
            th = cloneOrAddProductResult.error;
        }
        Throwable th2 = th;
        String str3 = str;
        return cloneOrAddProductResult.copy(z, z2, str3, str2, th2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getBlockIncreaseStepper() {
        return this.blockIncreaseStepper;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final CloneOrAddProductResult copy(boolean success, boolean blockIncreaseStepper, @NotNull String errorMessage, @NotNull String errorTitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        return new CloneOrAddProductResult(success, blockIncreaseStepper, errorMessage, errorTitle, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloneOrAddProductResult)) {
            return false;
        }
        CloneOrAddProductResult cloneOrAddProductResult = (CloneOrAddProductResult) other;
        return this.success == cloneOrAddProductResult.success && this.blockIncreaseStepper == cloneOrAddProductResult.blockIncreaseStepper && Intrinsics.areEqual(this.errorMessage, cloneOrAddProductResult.errorMessage) && Intrinsics.areEqual(this.errorTitle, cloneOrAddProductResult.errorTitle) && Intrinsics.areEqual(this.error, cloneOrAddProductResult.error);
    }

    public final boolean getBlockIncreaseStepper() {
        return this.blockIncreaseStepper;
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.success) * 31) + Boolean.hashCode(this.blockIncreaseStepper)) * 31) + this.errorMessage.hashCode()) * 31) + this.errorTitle.hashCode()) * 31;
        Throwable th = this.error;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @NotNull
    public String toString() {
        return "CloneOrAddProductResult(success=" + this.success + ", blockIncreaseStepper=" + this.blockIncreaseStepper + ", errorMessage=" + this.errorMessage + ", errorTitle=" + this.errorTitle + ", error=" + this.error + ")";
    }

    public /* synthetic */ CloneOrAddProductResult(boolean z, boolean z2, String str, String str2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 8) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 16) != 0 ? null : th);
    }
}
