package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.data.services.order.ServerResponseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/j0;", "toUnSuccessStatusException", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/httpclient/j0;", "Lcom/disney/wdpro/opp/dine/data/services/order/ServerResponseException;", "toServerResponseException", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/opp/dine/data/services/order/ServerResponseException;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ThrowableExtKt {
    @Nullable
    public static final ServerResponseException toServerResponseException(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof ServerResponseException) {
            return (ServerResponseException) th;
        }
        return null;
    }

    @Nullable
    public static final j0 toUnSuccessStatusException(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof j0) {
            return (j0) th;
        }
        return null;
    }
}
