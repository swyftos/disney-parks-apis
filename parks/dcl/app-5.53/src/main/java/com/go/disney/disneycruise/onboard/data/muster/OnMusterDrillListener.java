package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import okhttp3.Headers;

/* JADX INFO: compiled from: OnMusterDrillListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J#\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\u0004H&J\u001c\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/muster/OnMusterDrillListener;", "T", "", "onSuccess", "", "response", "headers", "Lokhttp3/Headers;", "(Ljava/lang/Object;Lokhttp3/Headers;)V", "onNoContent", "onUnauthorized", "onFailed", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "url", "onInternalServerError", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface OnMusterDrillListener<T> {
    void onFailed(String errorCode, String url);

    void onInternalServerError();

    void onNoContent();

    void onSuccess(T response, Headers headers);

    void onUnauthorized();

    static /* synthetic */ void onSuccess$default(OnMusterDrillListener onMusterDrillListener, Object obj, Headers headers, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }
        if ((i & 2) != 0) {
            headers = null;
        }
        onMusterDrillListener.onSuccess(obj, headers);
    }

    static /* synthetic */ void onFailed$default(OnMusterDrillListener onMusterDrillListener, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailed");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        onMusterDrillListener.onFailed(str, str2);
    }
}
