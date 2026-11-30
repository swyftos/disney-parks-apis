package com.disney.commerce.hkdlcommercelib.data;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.models.bases.APIResponse;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"parseToCustomError", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/models/bases/APIResponse$Error;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class ApiResponseXKt {
    public static final Throwable parseToCustomError(APIResponse.Error error) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        try {
            AkamaiUDSErrorResponse akamaiUDSErrorResponse = (AkamaiUDSErrorResponse) GsonInstrumentation.fromJson(new Gson(), error.getError().getLocalizedMessage(), AkamaiUDSErrorResponse.class);
            Integer httpCode = akamaiUDSErrorResponse.getHttpCode();
            if (httpCode != null && httpCode.intValue() == 401 && Intrinsics.areEqual(akamaiUDSErrorResponse.getErrorCode(), NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED)) {
                return new SessionExpiredError(error.getError(), null, null, null, 14, null);
            }
            return new GenericError(error.getError(), null, error.getError().getLocalizedMessage(), null, 10, null);
        } catch (Exception unused) {
            return new GenericError(error.getError(), null, error.getError().getLocalizedMessage(), null, 10, null);
        }
    }
}
