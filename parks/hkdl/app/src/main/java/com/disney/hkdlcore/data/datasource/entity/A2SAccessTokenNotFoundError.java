package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/A2SAccessTokenNotFoundError;", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "error", C4Constants.LogDomain.DEFAULT, "errorResponse", "Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "errorMessage", C4Constants.LogDomain.DEFAULT, "errorCode", "<init>", "(Ljava/lang/Throwable;Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/Throwable;", "getErrorResponse", "()Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "getErrorMessage", "()Ljava/lang/String;", "getErrorCode", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class A2SAccessTokenNotFoundError extends CustomError {
    public static final int $stable = 8;
    private final Throwable error;
    private final String errorCode;
    private final String errorMessage;
    private final AkamaiUDSErrorResponse<?> errorResponse;

    public A2SAccessTokenNotFoundError() {
        this(null, null, null, null, 15, null);
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public Throwable getError() {
        return this.error;
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public String getErrorCode() {
        return this.errorCode;
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public AkamaiUDSErrorResponse<?> getErrorResponse() {
        return this.errorResponse;
    }

    public A2SAccessTokenNotFoundError(Throwable th, AkamaiUDSErrorResponse<?> akamaiUDSErrorResponse, String str, String str2) {
        super(th, akamaiUDSErrorResponse, str, null, 8, null);
        this.error = th;
        this.errorResponse = akamaiUDSErrorResponse;
        this.errorMessage = str;
        this.errorCode = str2;
    }

    public /* synthetic */ A2SAccessTokenNotFoundError(Throwable th, AkamaiUDSErrorResponse akamaiUDSErrorResponse, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? null : akamaiUDSErrorResponse, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }
}
