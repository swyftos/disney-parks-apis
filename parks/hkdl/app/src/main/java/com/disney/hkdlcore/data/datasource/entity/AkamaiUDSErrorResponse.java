package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.gson.annotations.Expose;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0011\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\t\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "T", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "httpCode", C4Constants.LogDomain.DEFAULT, "errorCode", "errorDescription", "conversationId", MethodChannelParams.DATA, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", C4Constants.LogDomain.DEFAULT, "getErrors", "()Ljava/util/List;", "getErrorMessage", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getHttpCode", "()Ljava/lang/Integer;", "setHttpCode", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getErrorCode", "getErrorDescription", "getConversationId", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AkamaiUDSErrorResponse<T> {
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

    public AkamaiUDSErrorResponse(Integer num, String str, String str2, String str3, T t) {
        Intrinsics.checkNotNullParameter(str, "errorCode");
        Intrinsics.checkNotNullParameter(str2, "errorDescription");
        Intrinsics.checkNotNullParameter(str3, "conversationId");
        this.httpCode = num;
        this.errorCode = str;
        this.errorDescription = str2;
        this.conversationId = str3;
        this.data = t;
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

    public String getErrorMessage() {
        return this.errorDescription;
    }

    public List<Object> getErrors() {
        return new ArrayList();
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final void setHttpCode(Integer num) {
        this.httpCode = num;
    }

    public /* synthetic */ AkamaiUDSErrorResponse(Integer num, String str, String str2, String str3, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, str, str2, str3, obj);
    }
}
