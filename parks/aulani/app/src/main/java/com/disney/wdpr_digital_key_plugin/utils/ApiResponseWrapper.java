package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiResponseWrapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/ApiResponseWrapper;", "", "body", "", "statusCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getBody", "()Ljava/lang/String;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpr_digital_key_plugin/utils/ApiResponseWrapper;", "equals", "", "other", "hashCode", "toString", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ApiResponseWrapper {
    private final String body;
    private final Integer statusCode;

    public static /* synthetic */ ApiResponseWrapper copy$default(ApiResponseWrapper apiResponseWrapper, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apiResponseWrapper.body;
        }
        if ((i & 2) != 0) {
            num = apiResponseWrapper.statusCode;
        }
        return apiResponseWrapper.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final ApiResponseWrapper copy(String body, Integer statusCode) {
        return new ApiResponseWrapper(body, statusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiResponseWrapper)) {
            return false;
        }
        ApiResponseWrapper apiResponseWrapper = (ApiResponseWrapper) other;
        return Intrinsics.areEqual(this.body, apiResponseWrapper.body) && Intrinsics.areEqual(this.statusCode, apiResponseWrapper.statusCode);
    }

    public int hashCode() {
        String str = this.body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.statusCode;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ApiResponseWrapper(body=" + this.body + ", statusCode=" + this.statusCode + ")";
    }

    public ApiResponseWrapper(String str, Integer num) {
        this.body = str;
        this.statusCode = num;
    }

    public final String getBody() {
        return this.body;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }
}
