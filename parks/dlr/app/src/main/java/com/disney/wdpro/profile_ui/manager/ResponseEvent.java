package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.ExceptionAwareEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000f\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\b\u0010\fJ\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\r\u001a\u0004\u0018\u00018\u00002\b\u0010\u0013\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R(\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "T", "Lcom/disney/wdpro/midichlorian/ExceptionAwareEvent;", "<init>", "()V", "", "success", "", "setResult", "(Z)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "payload", "(Ljava/lang/Object;)V", "", "exception", "setException", "(Ljava/lang/Throwable;)V", "value", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "isSuccess", "Z", "()Z", "throwable", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResponseEvent<T> implements ExceptionAwareEvent {
    private boolean isSuccess;

    @Nullable
    private T payload;

    @Nullable
    private Throwable throwable;

    @Nullable
    public final T getPayload() {
        return this.payload;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public void setException(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.isSuccess = false;
        this.throwable = exception;
    }

    public final void setResult(boolean success) {
        this.isSuccess = success;
    }

    public final void setResult(@NotNull f0<T> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.payload = (T) response.c();
        this.isSuccess = true;
    }

    public final void setResult(T payload) {
        this.payload = payload;
        this.isSuccess = true;
    }
}
