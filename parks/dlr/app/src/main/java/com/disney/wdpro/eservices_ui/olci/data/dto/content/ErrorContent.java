package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorContent;", "", "genericError", "", "postSaveError", "cancelError", "wrongGuestError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGenericError", "()Ljava/lang/String;", "getPostSaveError", "getCancelError", "getWrongGuestError", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ErrorContent {
    public static final int $stable = 0;

    @NotNull
    private final String cancelError;

    @NotNull
    private final String genericError;

    @NotNull
    private final String postSaveError;

    @NotNull
    private final String wrongGuestError;

    public ErrorContent() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ErrorContent copy$default(ErrorContent errorContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = errorContent.getGenericError();
        }
        if ((i & 2) != 0) {
            str2 = errorContent.getPostSaveError();
        }
        if ((i & 4) != 0) {
            str3 = errorContent.getCancelError();
        }
        if ((i & 8) != 0) {
            str4 = errorContent.getWrongGuestError();
        }
        return errorContent.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return getGenericError();
    }

    @NotNull
    public final String component2() {
        return getPostSaveError();
    }

    @NotNull
    public final String component3() {
        return getCancelError();
    }

    @NotNull
    public final String component4() {
        return getWrongGuestError();
    }

    @NotNull
    public final ErrorContent copy(@NotNull String genericError, @NotNull String postSaveError, @NotNull String cancelError, @NotNull String wrongGuestError) {
        Intrinsics.checkNotNullParameter(genericError, "genericError");
        Intrinsics.checkNotNullParameter(postSaveError, "postSaveError");
        Intrinsics.checkNotNullParameter(cancelError, "cancelError");
        Intrinsics.checkNotNullParameter(wrongGuestError, "wrongGuestError");
        return new ErrorContent(genericError, postSaveError, cancelError, wrongGuestError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorContent)) {
            return false;
        }
        ErrorContent errorContent = (ErrorContent) other;
        return Intrinsics.areEqual(getGenericError(), errorContent.getGenericError()) && Intrinsics.areEqual(getPostSaveError(), errorContent.getPostSaveError()) && Intrinsics.areEqual(getCancelError(), errorContent.getCancelError()) && Intrinsics.areEqual(getWrongGuestError(), errorContent.getWrongGuestError());
    }

    @NotNull
    public String getCancelError() {
        return this.cancelError;
    }

    @NotNull
    public String getGenericError() {
        return this.genericError;
    }

    @NotNull
    public String getPostSaveError() {
        return this.postSaveError;
    }

    @NotNull
    public String getWrongGuestError() {
        return this.wrongGuestError;
    }

    public int hashCode() {
        return (((((getGenericError().hashCode() * 31) + getPostSaveError().hashCode()) * 31) + getCancelError().hashCode()) * 31) + getWrongGuestError().hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorContent(genericError=" + getGenericError() + ", postSaveError=" + getPostSaveError() + ", cancelError=" + getCancelError() + ", wrongGuestError=" + getWrongGuestError() + ")";
    }

    public ErrorContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "genericError");
        Intrinsics.checkNotNullParameter(str2, "postSaveError");
        Intrinsics.checkNotNullParameter(str3, "cancelError");
        Intrinsics.checkNotNullParameter(str4, "wrongGuestError");
        this.genericError = str;
        this.postSaveError = str2;
        this.cancelError = str3;
        this.wrongGuestError = str4;
    }

    public /* synthetic */ ErrorContent(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
