package com.go.disney.disneycruise.util;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* JADX INFO: compiled from: ResponseUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0002¨\u0006\u0006"}, d2 = {"isRedirect", "", "Lokhttp3/Response;", "isUnsuccessful", "getRequestBody", "", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ResponseUtilsKt {
    public static final boolean isRedirect(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int iCode = response.code();
        return 300 <= iCode && iCode < 400;
    }

    public static final boolean isUnsuccessful(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return (response.isSuccessful() || isRedirect(response)) ? false : true;
    }

    public static final String getRequestBody(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        RequestBody requestBodyBody = response.request().body();
        if (requestBodyBody == null) {
            return "";
        }
        try {
            Buffer buffer = new Buffer();
            requestBodyBody.writeTo(buffer);
            return buffer.readUtf8();
        } catch (IOException unused) {
            return "";
        }
    }
}
