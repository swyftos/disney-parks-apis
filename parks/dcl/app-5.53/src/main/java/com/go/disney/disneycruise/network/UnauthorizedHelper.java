package com.go.disney.disneycruise.network;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnauthorizedHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "", "isUnauthorized", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "(Ljava/lang/Integer;)Z", "shouldForceClean", "", "(Ljava/lang/Integer;)V", "forceClean", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface UnauthorizedHelper {
    void forceClean();

    default boolean isUnauthorized(Integer errorCode) {
        return errorCode != null && 401 == errorCode.intValue();
    }

    default void shouldForceClean(Integer errorCode) {
        if (isUnauthorized(errorCode)) {
            forceClean();
        }
    }
}
