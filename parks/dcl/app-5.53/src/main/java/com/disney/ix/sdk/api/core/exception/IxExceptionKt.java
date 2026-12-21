package com.disney.ix.sdk.api.core.exception;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IxException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0001¨\u0006\u0006"}, d2 = {"toIxException", "Lcom/disney/ix/sdk/api/core/exception/IxException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "toResponse", "Lcom/disney/ix/sdk/api/core/exception/IxExceptionResponse;", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IxExceptionKt {
    public static final IxException toIxException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        String message = exc.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        return new IxException(0, message, null, 5, null);
    }

    public static final IxExceptionResponse toResponse(IxException ixException) {
        Intrinsics.checkNotNullParameter(ixException, "<this>");
        return new IxExceptionResponse(ixException.getCode(), ixException.getMessage(), ixException.getDetails());
    }
}
