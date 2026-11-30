package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "", "system", "", "code", "", CallDialogFragment.MESSAGE_ARGS, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getSystem", "()Ljava/lang/String;", "setSystem", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessage", "setMessage", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SystemError;", "equals", "", "other", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SystemError {
    public static final int $stable = 8;

    @Nullable
    private Integer code;

    @Nullable
    private String message;

    @Nullable
    private String system;

    public SystemError() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SystemError copy$default(SystemError systemError, String str, Integer num, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = systemError.getSystem();
        }
        if ((i & 2) != 0) {
            num = systemError.getCode();
        }
        if ((i & 4) != 0) {
            str2 = systemError.getMessage();
        }
        return systemError.copy(str, num, str2);
    }

    @Nullable
    public final String component1() {
        return getSystem();
    }

    @Nullable
    public final Integer component2() {
        return getCode();
    }

    @Nullable
    public final String component3() {
        return getMessage();
    }

    @NotNull
    public final SystemError copy(@Nullable String system, @Nullable Integer code, @Nullable String message) {
        return new SystemError(system, code, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemError)) {
            return false;
        }
        SystemError systemError = (SystemError) other;
        return Intrinsics.areEqual(getSystem(), systemError.getSystem()) && Intrinsics.areEqual(getCode(), systemError.getCode()) && Intrinsics.areEqual(getMessage(), systemError.getMessage());
    }

    @Nullable
    public Integer getCode() {
        return this.code;
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public String getSystem() {
        return this.system;
    }

    public int hashCode() {
        return ((((getSystem() == null ? 0 : getSystem().hashCode()) * 31) + (getCode() == null ? 0 : getCode().hashCode())) * 31) + (getMessage() != null ? getMessage().hashCode() : 0);
    }

    public void setCode(@Nullable Integer num) {
        this.code = num;
    }

    public void setMessage(@Nullable String str) {
        this.message = str;
    }

    public void setSystem(@Nullable String str) {
        this.system = str;
    }

    @NotNull
    public String toString() {
        return "SystemError(system=" + getSystem() + ", code=" + getCode() + ", message=" + getMessage() + ")";
    }

    public SystemError(@Nullable String str, @Nullable Integer num, @Nullable String str2) {
        this.system = str;
        this.code = num;
        this.message = str2;
    }

    public /* synthetic */ SystemError(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2);
    }
}
