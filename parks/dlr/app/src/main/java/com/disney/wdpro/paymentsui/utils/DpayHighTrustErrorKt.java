package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.dash.couchbase.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\r\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/httpclient/j0;", "", "isForbiddenHighTrust", "(Lcom/disney/wdpro/httpclient/j0;)Z", "", "throwable", "throwableMessagesIncludeHighTrust", "(Ljava/lang/Throwable;)Z", "", "text", "containsHighTrustMarker", "(Ljava/lang/String;)Z", "body", "paymentSheetErrorsIncludeHighTrust", "Lcom/google/gson/JsonElement;", h.JSON_EXTENSION, "(Lcom/google/gson/JsonElement;)Z", DpayHighTrustErrorKt.FORBIDDEN_HIGH_TRUST, "Ljava/lang/String;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DpayHighTrustErrorKt {

    @NotNull
    public static final String FORBIDDEN_HIGH_TRUST = "FORBIDDEN_HIGH_TRUST";

    private static final boolean containsHighTrustMarker(String str) {
        return str != null && StringsKt.contains$default(str, FORBIDDEN_HIGH_TRUST, false, 2, (Object) null);
    }

    public static final boolean isForbiddenHighTrust(@NotNull j0 j0Var) {
        String errorMessage;
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        if (j0Var.getStatusCode() != 403) {
            return false;
        }
        if (containsHighTrustMarker(j0Var.getMessage()) || containsHighTrustMarker(j0Var.getStatusMessage()) || throwableMessagesIncludeHighTrust(j0Var)) {
            return true;
        }
        i0 error = j0Var.getError();
        if (error != null && (errorMessage = error.getErrorMessage()) != null && (containsHighTrustMarker(errorMessage) || paymentSheetErrorsIncludeHighTrust(errorMessage))) {
            return true;
        }
        Object serviceError = j0Var.getServiceError();
        if (serviceError != null) {
            if (serviceError instanceof JsonElement) {
                if (paymentSheetErrorsIncludeHighTrust((JsonElement) serviceError)) {
                    return true;
                }
            } else if (serviceError instanceof String) {
                String str = (String) serviceError;
                if (containsHighTrustMarker(str) || paymentSheetErrorsIncludeHighTrust(str)) {
                    return true;
                }
            } else {
                String string = serviceError.toString();
                if (containsHighTrustMarker(string) || paymentSheetErrorsIncludeHighTrust(string)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean paymentSheetErrorsIncludeHighTrust(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "body");
        String string = StringsKt.trim(str).toString();
        if (string.length() == 0 || string.charAt(0) != '{') {
            return false;
        }
        try {
            JsonElement string2 = JsonParser.parseString(string);
            Intrinsics.checkNotNullExpressionValue(string2, "parseString(...)");
            return paymentSheetErrorsIncludeHighTrust(string2);
        } catch (Exception unused) {
            return false;
        }
    }

    private static final boolean throwableMessagesIncludeHighTrust(Throwable th) {
        while (th != null) {
            if (containsHighTrustMarker(th.getMessage())) {
                return true;
            }
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            if (paymentSheetErrorsIncludeHighTrust(message)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static final boolean paymentSheetErrorsIncludeHighTrust(@NotNull JsonElement jsonElement) {
        JsonArray asJsonArray;
        Intrinsics.checkNotNullParameter(jsonElement, h.JSON_EXTENSION);
        if (!jsonElement.isJsonObject() || (asJsonArray = jsonElement.getAsJsonObject().getAsJsonArray("errors")) == null) {
            return false;
        }
        Iterator it = asJsonArray.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JsonElement jsonElement2 = (JsonElement) it.next();
            if (jsonElement2.isJsonPrimitive() && Intrinsics.areEqual(jsonElement2.getAsString(), FORBIDDEN_HIGH_TRUST)) {
                return true;
            }
        }
        return false;
    }
}
