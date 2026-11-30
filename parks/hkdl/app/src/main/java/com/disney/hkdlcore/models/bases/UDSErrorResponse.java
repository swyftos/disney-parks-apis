package com.disney.hkdlcore.models.bases;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.gson.annotations.Expose;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u001c\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0016JH\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\t\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/hkdlcore/models/bases/UDSErrorResponse;", "T", C4Constants.LogDomain.DEFAULT, "httpCode", C4Constants.LogDomain.DEFAULT, "errorCode", C4Constants.LogDomain.DEFAULT, "errorDescription", "conversationId", MethodChannelParams.DATA, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getHttpCode", "()Ljava/lang/Integer;", "setHttpCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/String;", "getErrorDescription", "getConversationId", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/disney/hkdlcore/models/bases/UDSErrorResponse;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UDSErrorResponse<T> {
    public static final int $stable = 8;

    @Expose
    private final String conversationId;

    @Expose
    private final T data;

    @Expose
    private final String errorCode;

    @Expose
    private final String errorDescription;
    private Integer httpCode;

    public UDSErrorResponse(Integer num, String str, String str2, String str3, T t) {
        Intrinsics.checkNotNullParameter(str, "errorCode");
        Intrinsics.checkNotNullParameter(str2, "errorDescription");
        Intrinsics.checkNotNullParameter(str3, "conversationId");
        this.httpCode = num;
        this.errorCode = str;
        this.errorDescription = str2;
        this.conversationId = str3;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UDSErrorResponse copy$default(UDSErrorResponse uDSErrorResponse, Integer num, String str, String str2, String str3, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            num = uDSErrorResponse.httpCode;
        }
        if ((i & 2) != 0) {
            str = uDSErrorResponse.errorCode;
        }
        if ((i & 4) != 0) {
            str2 = uDSErrorResponse.errorDescription;
        }
        if ((i & 8) != 0) {
            str3 = uDSErrorResponse.conversationId;
        }
        if ((i & 16) != 0) {
            obj = uDSErrorResponse.data;
        }
        Object obj3 = obj;
        String str4 = str2;
        return uDSErrorResponse.copy(num, str, str4, str3, obj3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final T component5() {
        return this.data;
    }

    public final UDSErrorResponse<T> copy(Integer httpCode, String errorCode, String errorDescription, String conversationId, T data) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new UDSErrorResponse<>(httpCode, errorCode, errorDescription, conversationId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSErrorResponse)) {
            return false;
        }
        UDSErrorResponse uDSErrorResponse = (UDSErrorResponse) other;
        return Intrinsics.areEqual(this.httpCode, uDSErrorResponse.httpCode) && Intrinsics.areEqual(this.errorCode, uDSErrorResponse.errorCode) && Intrinsics.areEqual(this.errorDescription, uDSErrorResponse.errorDescription) && Intrinsics.areEqual(this.conversationId, uDSErrorResponse.conversationId) && Intrinsics.areEqual(this.data, uDSErrorResponse.data);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final T getData() {
        return this.data;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public int hashCode() {
        Integer num = this.httpCode;
        int iHashCode = (((((((num == null ? 0 : num.hashCode()) * 31) + this.errorCode.hashCode()) * 31) + this.errorDescription.hashCode()) * 31) + this.conversationId.hashCode()) * 31;
        T t = this.data;
        return iHashCode + (t != null ? t.hashCode() : 0);
    }

    public final void setHttpCode(Integer num) {
        this.httpCode = num;
    }

    public String toString() {
        return "UDSErrorResponse(httpCode=" + this.httpCode + ", errorCode=" + this.errorCode + ", errorDescription=" + this.errorDescription + ", conversationId=" + this.conversationId + ", data=" + this.data + ")";
    }

    public /* synthetic */ UDSErrorResponse(Integer num, String str, String str2, String str3, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, str, str2, str3, obj);
    }
}
