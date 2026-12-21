package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.ServerError;
import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuestError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/GuestError;", "Lcom/disney/wdpro/httpclient/ServerError;", "Ljava/io/Serializable;", "()V", "errorData", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getErrorData", "()Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getErrorByCode", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "code", "", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GuestError extends ServerError implements Serializable {

    @SerializedName("error")
    private final ServiceError errorData;

    public final ServiceError getErrorData() {
        return this.errorData;
    }

    public final ServiceError.ErrorEntry getErrorByCode(String code) {
        ServiceError serviceError = this.errorData;
        if (serviceError != null) {
            return serviceError.getErrorByCode(code);
        }
        return null;
    }
}
