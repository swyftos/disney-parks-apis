package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", C4Constants.LogDomain.DEFAULT, "error", "errorResponse", "Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "errorMessage", C4Constants.LogDomain.DEFAULT, "errorCode", "<init>", "(Ljava/lang/Throwable;Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/Throwable;", "getErrorResponse", "()Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "getErrorMessage", "()Ljava/lang/String;", "getErrorCode", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class CustomError extends Throwable {
    public static final int $stable = 8;
    private final Throwable error;
    private final String errorCode;
    private final String errorMessage;
    private final AkamaiUDSErrorResponse<?> errorResponse;

    public CustomError() {
        this(null, null, null, null, 15, null);
    }

    public Throwable getError() {
        return this.error;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public AkamaiUDSErrorResponse<?> getErrorResponse() {
        return this.errorResponse;
    }

    public /* synthetic */ CustomError(Throwable th, AkamaiUDSErrorResponse akamaiUDSErrorResponse, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? null : akamaiUDSErrorResponse, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public CustomError(Throwable th, AkamaiUDSErrorResponse<?> akamaiUDSErrorResponse, String str, String str2) {
        super(th != null ? th.getMessage() : null, th);
        this.error = th;
        this.errorResponse = akamaiUDSErrorResponse;
        this.errorMessage = str;
        this.errorCode = str2;
    }
}
