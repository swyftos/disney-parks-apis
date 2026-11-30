package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiExceptionWrapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/ApiExceptionWrapper;", "", "apiResponse", "Lcom/disney/wdpr_digital_key_plugin/utils/ApiResponseWrapper;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Lcom/disney/wdpr_digital_key_plugin/utils/ApiResponseWrapper;Ljava/lang/String;)V", "getApiResponse", "()Lcom/disney/wdpr_digital_key_plugin/utils/ApiResponseWrapper;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ApiExceptionWrapper {
    private final ApiResponseWrapper apiResponse;
    private final String message;

    public static /* synthetic */ ApiExceptionWrapper copy$default(ApiExceptionWrapper apiExceptionWrapper, ApiResponseWrapper apiResponseWrapper, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            apiResponseWrapper = apiExceptionWrapper.apiResponse;
        }
        if ((i & 2) != 0) {
            str = apiExceptionWrapper.message;
        }
        return apiExceptionWrapper.copy(apiResponseWrapper, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiResponseWrapper getApiResponse() {
        return this.apiResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final ApiExceptionWrapper copy(ApiResponseWrapper apiResponse, String message) {
        Intrinsics.checkNotNullParameter(apiResponse, "apiResponse");
        return new ApiExceptionWrapper(apiResponse, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiExceptionWrapper)) {
            return false;
        }
        ApiExceptionWrapper apiExceptionWrapper = (ApiExceptionWrapper) other;
        return Intrinsics.areEqual(this.apiResponse, apiExceptionWrapper.apiResponse) && Intrinsics.areEqual(this.message, apiExceptionWrapper.message);
    }

    public int hashCode() {
        int iHashCode = this.apiResponse.hashCode() * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ApiExceptionWrapper(apiResponse=" + this.apiResponse + ", message=" + this.message + ")";
    }

    public ApiExceptionWrapper(ApiResponseWrapper apiResponseWrapper, String str) {
        Intrinsics.checkNotNullParameter(apiResponseWrapper, "apiResponse");
        this.apiResponse = apiResponseWrapper;
        this.message = str;
    }

    public final ApiResponseWrapper getApiResponse() {
        return this.apiResponse;
    }

    public final String getMessage() {
        return this.message;
    }
}
