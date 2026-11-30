package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.ext;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.g0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowError;
import com.disney.wdpro.opp.dine.service.util.ServiceErrorUtil;
import com.disney.wdpro.opp.dine.util.ThrowableExtKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\n\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u000b"}, d2 = {"isMissingAvailableOffers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "(Ljava/lang/Object;)Z", "getErrorCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "(Ljava/lang/Object;)Ljava/lang/Integer;", "isArrivalWindowNoInventoryAvailable", "isUpdateArrivalWindowFailedOnlyAtVN", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ChangeArrivalWindowResultExtensionsKt {
    @Nullable
    public static final Integer getErrorCode(@NotNull Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        i0 unSuccessStatusException = th != null ? ThrowableExtKt.toUnSuccessStatusException(th) : null;
        if (!((unSuccessStatusException != null ? unSuccessStatusException.getServiceError() : null) instanceof g0)) {
            return null;
        }
        Object serviceError = unSuccessStatusException.getServiceError();
        Intrinsics.checkNotNull(serviceError, "null cannot be cast to non-null type com.disney.wdpro.httpclient.ServerAuthError");
        return (Integer) ServiceErrorUtil.getErrorCodeFromMooErrors(((g0) serviceError).getErrors()).a;
    }

    public static final boolean isArrivalWindowNoInventoryAvailable(@NotNull Object obj) {
        Integer errorCode = getErrorCode(obj);
        return errorCode != null && 1008 == errorCode.intValue();
    }

    public static final boolean isMissingAvailableOffers(@NotNull Object obj) {
        String code;
        Throwable th = Result.exceptionOrNull-impl(obj);
        Integer numValueOf = null;
        i0 unSuccessStatusException = th != null ? ThrowableExtKt.toUnSuccessStatusException(th) : null;
        if (!((unSuccessStatusException != null ? unSuccessStatusException.getServiceError() : null) instanceof ArrivalWindowError)) {
            return false;
        }
        ArrivalWindowError.Error error = ((ArrivalWindowError) unSuccessStatusException.getServiceError()).getError();
        if (error != null && (code = error.getCode()) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(code));
        }
        if (numValueOf != null && 20006 == numValueOf.intValue()) {
            return true;
        }
        return numValueOf != null && 20007 == numValueOf.intValue();
    }

    public static final boolean isUpdateArrivalWindowFailedOnlyAtVN(@NotNull Object obj) {
        Integer errorCode = getErrorCode(obj);
        return errorCode != null && 1009 == errorCode.intValue();
    }
}
