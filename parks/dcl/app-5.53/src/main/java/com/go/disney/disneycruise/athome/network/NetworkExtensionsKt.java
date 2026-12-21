package com.go.disney.disneycruise.athome.network;

import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"getHttpClientErrorCode", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "dcl-athome_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class NetworkExtensionsKt {
    public static final String getHttpClientErrorCode(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        if (exc instanceof UnSuccessStatusException) {
            return String.valueOf(((UnSuccessStatusException) exc).getStatusCode());
        }
        return "";
    }
}
