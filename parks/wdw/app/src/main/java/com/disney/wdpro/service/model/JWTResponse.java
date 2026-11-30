package com.disney.wdpro.service.model;

import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/JWTResponse;", "Ljava/io/Serializable;", "<init>", "()V", "data", "Lcom/disney/wdpro/service/model/JWTResponse$DataResponse;", "error", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "value", "", "getValue", "()Ljava/lang/String;", "DataResponse", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JWTResponse implements Serializable {

    @Nullable
    private final DataResponse data;

    @Nullable
    private final ServiceError error;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/JWTResponse$DataResponse;", "", "<init>", "(Lcom/disney/wdpro/service/model/JWTResponse;)V", "jwt", "", "getJwt", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class DataResponse {

        @Nullable
        private final String jwt;

        public DataResponse() {
        }

        @Nullable
        public final String getJwt() {
            return this.jwt;
        }
    }

    @Nullable
    public final String getValue() {
        DataResponse dataResponse = this.data;
        if (dataResponse != null) {
            return dataResponse.getJwt();
        }
        return null;
    }
}
