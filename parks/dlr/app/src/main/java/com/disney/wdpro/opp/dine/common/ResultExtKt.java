package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.data.services.order.ServerResponseException;
import com.disney.wdpro.opp.dine.service.util.ServiceErrorUtil;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0015\u0010\n\u001a\u00020\u0007*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/Result;", "Lcom/disney/wdpro/httpclient/j0;", "getUnSuccessStatusException", "(Ljava/lang/Object;)Lcom/disney/wdpro/httpclient/j0;", "Lcom/disney/wdpro/opp/dine/data/services/order/ServerResponseException;", "getServerResponseException", "(Ljava/lang/Object;)Lcom/disney/wdpro/opp/dine/data/services/order/ServerResponseException;", OppStringUtils.EMPTY_STRING, "getErrorCodeCategory", "(Lcom/disney/wdpro/opp/dine/data/services/order/ServerResponseException;)I", "errorCodeCategory", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ResultExtKt {
    public static final int getErrorCodeCategory(@NotNull ServerResponseException serverResponseException) {
        Intrinsics.checkNotNullParameter(serverResponseException, "<this>");
        return ServiceErrorUtil.getErrorCodeFromErrorCategory(serverResponseException.getCategories());
    }

    @Nullable
    public static final ServerResponseException getServerResponseException(@NotNull Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            return ThrowableExtKt.toServerResponseException(th);
        }
        return null;
    }

    @Nullable
    public static final j0 getUnSuccessStatusException(@NotNull Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            return ThrowableExtKt.toUnSuccessStatusException(th);
        }
        return null;
    }
}
