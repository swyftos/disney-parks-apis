package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: JWTResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0018\u00010\u0004R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/JWTResponse;", "Ljava/io/Serializable;", "()V", Guest.DATA, "Lcom/disney/wdpro/service/model/JWTResponse$DataResponse;", "error", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "value", "", "getValue", "()Ljava/lang/String;", "DataResponse", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class JWTResponse implements Serializable {
    private final DataResponse data;
    private final ServiceError error;

    /* JADX INFO: compiled from: JWTResponse.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/model/JWTResponse$DataResponse;", "", "(Lcom/disney/wdpro/service/model/JWTResponse;)V", "jwt", "", "getJwt", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private final class DataResponse {
        private final String jwt;

        public DataResponse() {
        }

        public final String getJwt() {
            return this.jwt;
        }
    }

    public final String getValue() {
        DataResponse dataResponse = this.data;
        if (dataResponse != null) {
            return dataResponse.getJwt();
        }
        return null;
    }
}
