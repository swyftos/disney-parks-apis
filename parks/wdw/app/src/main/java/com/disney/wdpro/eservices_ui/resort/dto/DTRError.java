package com.disney.wdpro.eservices_ui.resort.dto;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/DTRError;", "Ljava/io/Serializable;", "title", "", CallDialogFragment.MESSAGE_ARGS, "action", "actionContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getAction", "getActionContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DTRError implements Serializable {

    @Nullable
    private final String action;

    @Nullable
    private final String actionContentDescription;

    @Nullable
    private final String message;

    @Nullable
    private final String title;

    public DTRError() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DTRError copy$default(DTRError dTRError, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = dTRError.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = dTRError.getMessage();
        }
        if ((i & 4) != 0) {
            str3 = dTRError.getAction();
        }
        if ((i & 8) != 0) {
            str4 = dTRError.getActionContentDescription();
        }
        return dTRError.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final String component2() {
        return getMessage();
    }

    @Nullable
    public final String component3() {
        return getAction();
    }

    @Nullable
    public final String component4() {
        return getActionContentDescription();
    }

    @NotNull
    public final DTRError copy(@Nullable String title, @Nullable String message, @Nullable String action, @Nullable String actionContentDescription) {
        return new DTRError(title, message, action, actionContentDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DTRError)) {
            return false;
        }
        DTRError dTRError = (DTRError) other;
        return Intrinsics.areEqual(getTitle(), dTRError.getTitle()) && Intrinsics.areEqual(getMessage(), dTRError.getMessage()) && Intrinsics.areEqual(getAction(), dTRError.getAction()) && Intrinsics.areEqual(getActionContentDescription(), dTRError.getActionContentDescription());
    }

    @Nullable
    public String getAction() {
        return this.action;
    }

    @Nullable
    public String getActionContentDescription() {
        return this.actionContentDescription;
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getMessage() == null ? 0 : getMessage().hashCode())) * 31) + (getAction() == null ? 0 : getAction().hashCode())) * 31) + (getActionContentDescription() != null ? getActionContentDescription().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DTRError(title=" + getTitle() + ", message=" + getMessage() + ", action=" + getAction() + ", actionContentDescription=" + getActionContentDescription() + ")";
    }

    public DTRError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.title = str;
        this.message = str2;
        this.action = str3;
        this.actionContentDescription = str4;
    }

    public /* synthetic */ DTRError(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
