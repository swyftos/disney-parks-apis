package com.disney.wdpro.dinecheckin.checkin.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", "", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "message", "", "enableRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getMessage", "Z", "getEnableRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getListener", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowErrorBannerModelWrapper {
    public static final int $stable = 8;
    private final boolean enableRetry;

    @Nullable
    private final ErrorBannerFragment.d listener;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    public ShowErrorBannerModelWrapper(@NotNull String str, @NotNull String str2, boolean z, @Nullable ErrorBannerFragment.d dVar) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "message");
        this.title = str;
        this.message = str2;
        this.enableRetry = z;
        this.listener = dVar;
    }

    public static /* synthetic */ ShowErrorBannerModelWrapper copy$default(ShowErrorBannerModelWrapper showErrorBannerModelWrapper, String str, String str2, boolean z, ErrorBannerFragment.d dVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showErrorBannerModelWrapper.title;
        }
        if ((i & 2) != 0) {
            str2 = showErrorBannerModelWrapper.message;
        }
        if ((i & 4) != 0) {
            z = showErrorBannerModelWrapper.enableRetry;
        }
        if ((i & 8) != 0) {
            dVar = showErrorBannerModelWrapper.listener;
        }
        return showErrorBannerModelWrapper.copy(str, str2, z, dVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnableRetry() {
        return this.enableRetry;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorBannerFragment.d getListener() {
        return this.listener;
    }

    @NotNull
    public final ShowErrorBannerModelWrapper copy(@NotNull String title, @NotNull String message, boolean enableRetry, @Nullable ErrorBannerFragment.d listener) {
        Intrinsics.checkNotNullParameter(title, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(message, "message");
        return new ShowErrorBannerModelWrapper(title, message, enableRetry, listener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowErrorBannerModelWrapper)) {
            return false;
        }
        ShowErrorBannerModelWrapper showErrorBannerModelWrapper = (ShowErrorBannerModelWrapper) other;
        return Intrinsics.areEqual(this.title, showErrorBannerModelWrapper.title) && Intrinsics.areEqual(this.message, showErrorBannerModelWrapper.message) && this.enableRetry == showErrorBannerModelWrapper.enableRetry && Intrinsics.areEqual(this.listener, showErrorBannerModelWrapper.listener);
    }

    public final boolean getEnableRetry() {
        return this.enableRetry;
    }

    @Nullable
    public final ErrorBannerFragment.d getListener() {
        return this.listener;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.enableRetry)) * 31;
        ErrorBannerFragment.d dVar = this.listener;
        return iHashCode + (dVar == null ? 0 : dVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShowErrorBannerModelWrapper(title=" + this.title + ", message=" + this.message + ", enableRetry=" + this.enableRetry + ", listener=" + this.listener + ")";
    }

    public /* synthetic */ ShowErrorBannerModelWrapper(String str, String str2, boolean z, ErrorBannerFragment.d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : dVar);
    }
}
