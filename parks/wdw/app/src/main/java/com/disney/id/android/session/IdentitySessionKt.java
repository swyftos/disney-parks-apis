package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.ErrorResponsesList;
import com.disney.id.android.core.token.ErrorsResponseVariant;
import com.disney.id.android.core.token.RefreshTokenErrorHelperKt;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.network.Error;
import com.disney.id.android.network.ErrorExtensions;
import com.disney.id.android.network.GraphNetworkError;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.network.OrchestrationResponse;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0080\b¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"shouldLogout", C4Constants.LogDomain.DEFAULT, "T", "data", "(Ljava/lang/Object;)Z", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentitySessionKt {
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T> boolean shouldLogout(T t) {
        ErrorsResponseVariant error;
        List<ErrorResponsesList> errors;
        ErrorResponsesList errorResponsesList;
        String code;
        Error error2;
        ErrorExtensions extensions;
        Error error3;
        ErrorExtensions extensions2;
        String lowerCase = null;
        if (t instanceof NetworkErrorResponse) {
            code = ((NetworkErrorResponse) t).getError();
        } else if (t instanceof GraphNetworkError) {
            List<Error> errors2 = ((GraphNetworkError) t).getErrors();
            if (errors2 == null || (error3 = errors2.get(0)) == null || (extensions2 = error3.getExtensions()) == null) {
                code = null;
            } else {
                code = extensions2.getCode();
            }
        } else if (t instanceof OrchestrationResponse) {
            List<Error> errors3 = ((OrchestrationResponse) t).getErrors();
            if (errors3 == null || (error2 = errors3.get(0)) == null || (extensions = error2.getExtensions()) == null) {
                code = null;
            } else {
                code = extensions.getCode();
            }
        } else if (!(t instanceof RefreshTokenErrorResponseVariant) || (error = ((RefreshTokenErrorResponseVariant) t).getError()) == null || (errors = error.getErrors()) == null || (errorResponsesList = errors.get(0)) == null) {
            code = null;
        } else {
            code = errorResponsesList.getCode();
        }
        Set<String> errors_requiring_logout = RefreshTokenErrorHelperKt.getERRORS_REQUIRING_LOGOUT();
        if (code != null) {
            lowerCase = code.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return CollectionsKt.contains(errors_requiring_logout, lowerCase);
    }
}
