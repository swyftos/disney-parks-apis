package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u00020\u0007H\u0007J\r\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\u0007J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/data/service/ServiceError;", "", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "isServerError", "", "isTimeout", "isBadRequest", "getStatusCode", "", "()Ljava/lang/Integer;", "isSessionExpired", "isServerDownError", "isNotFound", "isConflict", "isMaxQuantityReachedError", "isAlcoholError", "isTobaccoError", "getTypeIdError", "", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ServiceError {

    @NotNull
    private static final String TYPE_ID_BAD_REQUEST = "BAD_REQUEST";

    @NotNull
    private static final String TYPE_ID_CONTAINS_ALCOHOL = "UNABLE_TO_ADD_ITEM_ALCOHOL";

    @NotNull
    private static final String TYPE_ID_CONTAINS_TOBACCO = "UNABLE_TO_ADD_ITEM_TOBACCO";

    @NotNull
    private static final String TYPE_ID_MAX_QUANTITY_REACHED = "UNABLE_TO_ADD_ITEM_QUANTITY_LIMIT";

    @NotNull
    private final Throwable throwable;
    public static final int $stable = 8;

    public ServiceError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "throwable");
        this.throwable = th;
    }

    private final boolean isConflict() {
        j0 j0Var = this.throwable;
        return (j0Var instanceof j0) && j0Var.getStatusCode() == 409;
    }

    private final boolean isServerError() {
        return this.throwable instanceof j0;
    }

    @Nullable
    public final Integer getStatusCode() {
        j0 j0Var = this.throwable;
        j0 j0Var2 = j0Var instanceof j0 ? j0Var : null;
        if (j0Var2 != null) {
            return Integer.valueOf(j0Var2.getStatusCode());
        }
        return null;
    }

    @Nullable
    public final String getTypeIdError() {
        i0.a aVar;
        i0 error;
        j0 j0Var = this.throwable;
        j0 j0Var2 = j0Var instanceof j0 ? j0Var : null;
        List errors = (j0Var2 == null || (error = j0Var2.getError()) == null) ? null : error.getErrors();
        if (errors == null || (aVar = (i0.a) CollectionsKt.firstOrNull(errors)) == null) {
            return null;
        }
        return aVar.getTypeId();
    }

    public final boolean isAlcoholError() {
        return isConflict() && Intrinsics.areEqual(getTypeIdError(), TYPE_ID_CONTAINS_ALCOHOL);
    }

    public final boolean isBadRequest() {
        j0 j0Var = this.throwable;
        return (j0Var instanceof j0) && j0Var.getStatusCode() == 400;
    }

    public final boolean isMaxQuantityReachedError() {
        return isConflict() && Intrinsics.areEqual(getTypeIdError(), TYPE_ID_MAX_QUANTITY_REACHED);
    }

    public final boolean isNotFound() {
        j0 j0Var = this.throwable;
        return (j0Var instanceof j0) && j0Var.getStatusCode() == 404;
    }

    public final boolean isServerDownError() {
        if (!isServerError()) {
            return false;
        }
        j0 j0Var = this.throwable;
        Intrinsics.checkNotNull(j0Var, "null cannot be cast to non-null type com.disney.wdpro.httpclient.UnSuccessStatusException");
        int statusCode = j0Var.getStatusCode();
        return (statusCode >= 400 && statusCode <= 500) || statusCode == 502 || statusCode == 503;
    }

    public final boolean isSessionExpired() {
        if (isBadRequest()) {
            return Intrinsics.areEqual(getTypeIdError(), TYPE_ID_BAD_REQUEST);
        }
        return false;
    }

    public final boolean isTimeout() {
        return this.throwable instanceof TimeoutException;
    }

    public final boolean isTobaccoError() {
        return isConflict() && Intrinsics.areEqual(getTypeIdError(), TYPE_ID_CONTAINS_TOBACCO);
    }
}
