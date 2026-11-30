package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;", "", "title", "", CallDialogFragment.MESSAGE_ARGS, "type", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainErrorType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInMainError {
    public static final int $stable = 0;

    @Nullable
    private final String message;

    @Nullable
    private final String title;

    @NotNull
    private final CheckInMainErrorType type;

    public CheckInMainError(@Nullable String str, @Nullable String str2, @NotNull CheckInMainErrorType checkInMainErrorType) {
        Intrinsics.checkNotNullParameter(checkInMainErrorType, "type");
        this.title = str;
        this.message = str2;
        this.type = checkInMainErrorType;
    }

    public static /* synthetic */ CheckInMainError copy$default(CheckInMainError checkInMainError, String str, String str2, CheckInMainErrorType checkInMainErrorType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInMainError.title;
        }
        if ((i & 2) != 0) {
            str2 = checkInMainError.message;
        }
        if ((i & 4) != 0) {
            checkInMainErrorType = checkInMainError.type;
        }
        return checkInMainError.copy(str, str2, checkInMainErrorType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CheckInMainErrorType getType() {
        return this.type;
    }

    @NotNull
    public final CheckInMainError copy(@Nullable String title, @Nullable String message, @NotNull CheckInMainErrorType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new CheckInMainError(title, message, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInMainError)) {
            return false;
        }
        CheckInMainError checkInMainError = (CheckInMainError) other;
        return Intrinsics.areEqual(this.title, checkInMainError.title) && Intrinsics.areEqual(this.message, checkInMainError.message) && Intrinsics.areEqual(this.type, checkInMainError.type);
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final CheckInMainErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckInMainError(title=" + this.title + ", message=" + this.message + ", type=" + this.type + ")";
    }

    public /* synthetic */ CheckInMainError(String str, String str2, CheckInMainErrorType checkInMainErrorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, checkInMainErrorType);
    }
}
