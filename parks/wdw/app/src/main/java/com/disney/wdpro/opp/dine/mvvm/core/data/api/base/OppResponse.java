package com.disney.wdpro.opp.dine.mvvm.core.data.api.base;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.opp.dine.data.services.util.ResponseExtKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "T", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/e0;", "response", "Ljava/lang/Exception;", "Lkotlin/Exception;", "throwable", "<init>", "(Lcom/disney/wdpro/httpclient/e0;Ljava/lang/Exception;)V", "payload", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "setPayload", "(Ljava/lang/Object;)V", "Ljava/io/IOException;", "error", "Ljava/io/IOException;", "getError", "()Ljava/io/IOException;", "setError", "(Ljava/io/IOException;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "httpStatusCode", "I", "getHttpStatusCode", "()I", "setHttpStatusCode", "(I)V", "failureException", "Ljava/lang/Exception;", "getFailureException", "()Ljava/lang/Exception;", "setFailureException", "(Ljava/lang/Exception;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppResponse<T> {
    public static final int $stable = 8;

    @Nullable
    private IOException error;

    @Nullable
    private Exception failureException;
    private int httpStatusCode;

    @Nullable
    private T payload;

    /* JADX WARN: Illegal instructions before constructor call */
    public OppResponse() {
        e0 e0Var = null;
        this(e0Var, e0Var, 3, e0Var);
    }

    @Nullable
    public final IOException getError() {
        return this.error;
    }

    @Nullable
    public final Exception getFailureException() {
        return this.failureException;
    }

    public final int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    @Nullable
    public final T getPayload() {
        return this.payload;
    }

    public final void setError(@Nullable IOException iOException) {
        this.error = iOException;
    }

    public final void setFailureException(@Nullable Exception exc) {
        this.failureException = exc;
    }

    public final void setHttpStatusCode(int i) {
        this.httpStatusCode = i;
    }

    public final void setPayload(@Nullable T t) {
        this.payload = t;
    }

    public OppResponse(@Nullable e0<T> e0Var, @Nullable Exception exc) {
        if (e0Var != null) {
            this.httpStatusCode = e0Var.d();
            if (ResponseExtKt.isSuccessful(e0Var)) {
                this.payload = (T) e0Var.c();
            }
        }
        if (exc != null) {
            if (exc instanceof IOException) {
                this.error = (IOException) exc;
            } else {
                this.failureException = exc;
            }
        }
    }

    public /* synthetic */ OppResponse(e0 e0Var, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : e0Var, (i & 2) != 0 ? null : exc);
    }
}
