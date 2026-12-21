package com.disney.messaging.mobile.android.lib.util;

import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.messaging.mobile.android.lib.model.errors.BusinessError;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.InputStreamReader;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ResponseUtils {
    private static final Gson gson = new Gson();

    public static String getNewRecordId(Response<?> response) {
        return response.headers().get("newRecordId");
    }

    public static <T> Response<T> handleHttpError(Response<T> response) {
        int iCode;
        byte[] bArrBytes;
        if (response == null || (iCode = response.code() / 100) == 2 || iCode == 3) {
            return response;
        }
        try {
            ResponseBody responseBodyErrorBody = response.errorBody();
            String str = response.headers().get("Content-Type");
            if (str != null && str.matches("application/.*json.*")) {
                Gson gson2 = gson;
                InputStreamReader inputStreamReader = new InputStreamReader(responseBodyErrorBody.byteStream());
                JsonObject jsonObject = (JsonObject) (gson2 == null ? gson2.fromJson(inputStreamReader, JsonObject.class) : GsonInstrumentation.fromJson(gson2, inputStreamReader, JsonObject.class));
                String asString = jsonObject.has(InAppMessageBase.MESSAGE) ? jsonObject.get(InAppMessageBase.MESSAGE).getAsString() : null;
                if (asString != null) {
                    throw new BusinessError(asString, response.code(), null);
                }
            }
            if (responseBodyErrorBody != null && (bArrBytes = responseBodyErrorBody.bytes()) != null && bArrBytes.length > 0) {
                throw new UmError("Received " + response.code() + " response from server. Body = " + new String(bArrBytes));
            }
        } catch (Exception e) {
            if (e instanceof UmError) {
                throw ((UmError) e);
            }
            LogInstrumentation.d("UMInternalError", "Caught exception while parsing error response", e);
        }
        throw new UmError("The UnifiedMessaging service returned " + response.code() + ": " + response.message() + " for path " + response.raw().request().url().toString());
    }

    public static Response<?> handleGuestWriteError(Response<?> response) throws OutdatedGuestException {
        if (response.code() == 412) {
            throw new OutdatedGuestException(response);
        }
        return handleHttpError(response);
    }

    public static String getEtag(Response<?> response) {
        return response.headers().get("ETag");
    }

    public static void handleException(Exception exc) {
        if (exc == null) {
            return;
        }
        if (exc instanceof UmError) {
            throw ((UmError) exc);
        }
        throw new UmError("Unexpected exception trying to connect to remote server: " + exc.getMessage(), exc);
    }

    public static void handleGuestWriteOperation(int i, GuestWriteOperation guestWriteOperation) {
        if (i < 1) {
            throw new IllegalArgumentException("Attempts must be positive");
        }
        boolean z = false;
        while (true) {
            i--;
            try {
                guestWriteOperation.doWrite(z);
                return;
            } catch (OutdatedGuestException e) {
                if (i == 0) {
                    throw new UmError("Failed to perform guest operation", e);
                }
                z = true;
            }
        }
    }
}
