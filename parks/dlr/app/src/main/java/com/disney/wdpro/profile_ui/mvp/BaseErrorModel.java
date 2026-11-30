package com.disney.wdpro.profile_ui.mvp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/mvp/BaseErrorModel;", "", "throwable", "", "title", "", "message", "retry", "", "isCancelable", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getThrowable", "()Ljava/lang/Throwable;", "getTitle", "()Ljava/lang/String;", "getMessage", "()Z", "enableRetry", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BaseErrorModel {
    private final boolean isCancelable;

    @NotNull
    private final String message;
    private final boolean retry;

    @NotNull
    private final Throwable throwable;

    @NotNull
    private final String title;

    public BaseErrorModel(@NotNull Throwable th, @NotNull String str, @NotNull String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(th, "throwable");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        this.throwable = th;
        this.title = str;
        this.message = str2;
        this.retry = z;
        this.isCancelable = z2;
    }

    /* JADX INFO: renamed from: enableRetry, reason: from getter */
    public final boolean getRetry() {
        return this.retry;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isCancelable, reason: from getter */
    public final boolean getIsCancelable() {
        return this.isCancelable;
    }
}
