package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/PaymentProfileError;", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "error", C4Constants.LogDomain.DEFAULT, "errorResponse", "Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "errorMessage", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Throwable;Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;Ljava/lang/String;)V", "getError", "()Ljava/lang/Throwable;", "getErrorResponse", "()Lcom/disney/hkdlcore/data/datasource/entity/AkamaiUDSErrorResponse;", "getErrorMessage", "()Ljava/lang/String;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class PaymentProfileError extends CustomError {
    public static final int $stable = 8;
    private final Throwable error;
    private final String errorMessage;
    private final AkamaiUDSErrorResponse<?> errorResponse;

    public PaymentProfileError() {
        this(null, null, null, 7, null);
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public Throwable getError() {
        return this.error;
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // com.disney.hkdlcore.data.datasource.entity.CustomError
    public AkamaiUDSErrorResponse<?> getErrorResponse() {
        return this.errorResponse;
    }

    public PaymentProfileError(Throwable th, AkamaiUDSErrorResponse<?> akamaiUDSErrorResponse, String str) {
        super(th, akamaiUDSErrorResponse, str, null, 8, null);
        this.error = th;
        this.errorResponse = akamaiUDSErrorResponse;
        this.errorMessage = str;
    }

    public /* synthetic */ PaymentProfileError(Throwable th, AkamaiUDSErrorResponse akamaiUDSErrorResponse, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? null : akamaiUDSErrorResponse, (i & 4) != 0 ? null : str);
    }
}
