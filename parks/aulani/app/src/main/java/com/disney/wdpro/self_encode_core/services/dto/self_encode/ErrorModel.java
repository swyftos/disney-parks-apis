package com.disney.wdpro.self_encode_core.services.dto.self_encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012,\b\u0002\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J-\u0010\u0015\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tHÆ\u0003JY\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062,\b\u0002\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR5\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "", "eventName", "", "errorMessage", NewRelicUtils.CODE_KEY, "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorCodes;", "errorData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorCodes;Ljava/util/HashMap;)V", "getErrorCode", "()Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorCodes;", "getErrorData", "()Ljava/util/HashMap;", "getErrorMessage", "()Ljava/lang/String;", "getEventName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ErrorModel {
    private final ErrorCodes errorCode;
    private final HashMap<String, Object> errorData;
    private final String errorMessage;
    private final String eventName;

    public ErrorModel() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorModel copy$default(ErrorModel errorModel, String str, String str2, ErrorCodes errorCodes, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorModel.eventName;
        }
        if ((i & 2) != 0) {
            str2 = errorModel.errorMessage;
        }
        if ((i & 4) != 0) {
            errorCodes = errorModel.errorCode;
        }
        if ((i & 8) != 0) {
            map = errorModel.errorData;
        }
        return errorModel.copy(str, str2, errorCodes, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorCodes getErrorCode() {
        return this.errorCode;
    }

    public final HashMap<String, Object> component4() {
        return this.errorData;
    }

    public final ErrorModel copy(String eventName, String errorMessage, ErrorCodes errorCode, HashMap<String, Object> errorData) {
        Intrinsics.checkNotNullParameter(errorCode, NewRelicUtils.CODE_KEY);
        return new ErrorModel(eventName, errorMessage, errorCode, errorData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorModel)) {
            return false;
        }
        ErrorModel errorModel = (ErrorModel) other;
        return Intrinsics.areEqual(this.eventName, errorModel.eventName) && Intrinsics.areEqual(this.errorMessage, errorModel.errorMessage) && this.errorCode == errorModel.errorCode && Intrinsics.areEqual(this.errorData, errorModel.errorData);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.errorCode.hashCode()) * 31;
        HashMap<String, Object> map = this.errorData;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ErrorModel(eventName=" + this.eventName + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ", errorData=" + this.errorData + ")";
    }

    public ErrorModel(String str, String str2, ErrorCodes errorCodes, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(errorCodes, NewRelicUtils.CODE_KEY);
        this.eventName = str;
        this.errorMessage = str2;
        this.errorCode = errorCodes;
        this.errorData = map;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public /* synthetic */ ErrorModel(String str, String str2, ErrorCodes errorCodes, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? ErrorCodes.MEDIA_CONNECTION : errorCodes, (i & 8) != 0 ? null : map);
    }

    public final ErrorCodes getErrorCode() {
        return this.errorCode;
    }

    public final HashMap<String, Object> getErrorData() {
        return this.errorData;
    }
}
