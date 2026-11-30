package com.disney.wdpro.service.model;

import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import com.disney.wdpro.httpclient.h0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/GuestError;", "Lcom/disney/wdpro/httpclient/h0;", "Ljava/io/Serializable;", "<init>", "()V", "", "code", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "getErrorByCode", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "errorData", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getErrorData", "()Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestError extends h0 implements Serializable {

    @SerializedName("error")
    @Nullable
    private final ServiceError errorData;

    @Nullable
    public final ServiceError.ErrorEntry getErrorByCode(@Nullable String code) {
        ServiceError serviceError = this.errorData;
        if (serviceError != null) {
            return serviceError.getErrorByCode(code);
        }
        return null;
    }

    @Nullable
    public final ServiceError getErrorData() {
        return this.errorData;
    }
}
