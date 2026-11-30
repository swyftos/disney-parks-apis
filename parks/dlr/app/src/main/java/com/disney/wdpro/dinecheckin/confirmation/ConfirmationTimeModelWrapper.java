package com.disney.wdpro.dinecheckin.confirmation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;", "", "visible", "", "time", "", "timeSubtitle", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getVisible", "()Z", "getTime", "()Ljava/lang/String;", "setTime", "(Ljava/lang/String;)V", "getTimeSubtitle", "setTimeSubtitle", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfirmationTimeModelWrapper {
    public static final int $stable = 8;

    @NotNull
    private String time;

    @NotNull
    private String timeSubtitle;
    private final boolean visible;

    public ConfirmationTimeModelWrapper(boolean z, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "time");
        Intrinsics.checkNotNullParameter(str2, "timeSubtitle");
        this.visible = z;
        this.time = str;
        this.timeSubtitle = str2;
    }

    public static /* synthetic */ ConfirmationTimeModelWrapper copy$default(ConfirmationTimeModelWrapper confirmationTimeModelWrapper, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = confirmationTimeModelWrapper.visible;
        }
        if ((i & 2) != 0) {
            str = confirmationTimeModelWrapper.time;
        }
        if ((i & 4) != 0) {
            str2 = confirmationTimeModelWrapper.timeSubtitle;
        }
        return confirmationTimeModelWrapper.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimeSubtitle() {
        return this.timeSubtitle;
    }

    @NotNull
    public final ConfirmationTimeModelWrapper copy(boolean visible, @NotNull String time, @NotNull String timeSubtitle) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(timeSubtitle, "timeSubtitle");
        return new ConfirmationTimeModelWrapper(visible, time, timeSubtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmationTimeModelWrapper)) {
            return false;
        }
        ConfirmationTimeModelWrapper confirmationTimeModelWrapper = (ConfirmationTimeModelWrapper) other;
        return this.visible == confirmationTimeModelWrapper.visible && Intrinsics.areEqual(this.time, confirmationTimeModelWrapper.time) && Intrinsics.areEqual(this.timeSubtitle, confirmationTimeModelWrapper.timeSubtitle);
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final String getTimeSubtitle() {
        return this.timeSubtitle;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.visible) * 31) + this.time.hashCode()) * 31) + this.timeSubtitle.hashCode();
    }

    public final void setTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.time = str;
    }

    public final void setTimeSubtitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeSubtitle = str;
    }

    @NotNull
    public String toString() {
        return "ConfirmationTimeModelWrapper(visible=" + this.visible + ", time=" + this.time + ", timeSubtitle=" + this.timeSubtitle + ")";
    }

    public /* synthetic */ ConfirmationTimeModelWrapper(boolean z, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }
}
