package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConsentTokenErrorClassifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenErrorClassifier;", "", "<init>", "()V", "isRetryable", "", "result", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "analyticsCategory", "", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ConsentTokenErrorClassifier {
    public static final int $stable = 0;
    public static final String CATEGORY_AUTH = "auth";
    public static final String CATEGORY_DECODE = "decode";
    public static final String CATEGORY_GRAPHQL = "graphqlError";
    public static final String CATEGORY_NETWORK = "network";
    private static final int HTTP_INTERNAL_ERROR = 500;

    @Inject
    public ConsentTokenErrorClassifier() {
    }

    public final boolean isRetryable(ConsentTokenResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return (result instanceof ConsentTokenResult.HttpError) && ((ConsentTokenResult.HttpError) result).getStatusCode() == HTTP_INTERNAL_ERROR;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String analyticsCategory(ConsentTokenResult result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof ConsentTokenResult.NetworkError) {
            return CATEGORY_NETWORK;
        }
        if (result instanceof ConsentTokenResult.HttpError) {
            int statusCode = ((ConsentTokenResult.HttpError) result).getStatusCode();
            return (statusCode == 401 || statusCode == 403 || statusCode != HTTP_INTERNAL_ERROR) ? CATEGORY_AUTH : CATEGORY_NETWORK;
        }
        if (result instanceof ConsentTokenResult.InvalidResponseError) {
            return StringsKt.startsWith$default(((ConsentTokenResult.InvalidResponseError) result).getReason(), "GraphQL error:", false, 2, (Object) null) ? CATEGORY_GRAPHQL : CATEGORY_DECODE;
        }
        if (result instanceof ConsentTokenResult.Success) {
            return CATEGORY_NETWORK;
        }
        throw new NoWhenBranchMatchedException();
    }
}
