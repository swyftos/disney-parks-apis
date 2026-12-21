package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressValidationResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationResponse;", "", "originalAddress", "Lcom/disney/wdpro/service/model/Address;", "serviceResponse", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;", "(Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;)V", "isValidAddress", "", "()Z", "responseValidationCode", "", "getResponseValidationCode", "()Ljava/lang/String;", "serverAddress", "getServerAddress", "()Lcom/disney/wdpro/service/model/Address;", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AddressValidationResponse {
    private final Address originalAddress;
    private final AddressValidationServiceResponse serviceResponse;

    public AddressValidationResponse(Address address, AddressValidationServiceResponse addressValidationServiceResponse) {
        Intrinsics.checkNotNullParameter(address, "originalAddress");
        Intrinsics.checkNotNullParameter(addressValidationServiceResponse, "serviceResponse");
        this.originalAddress = address;
        this.serviceResponse = addressValidationServiceResponse;
    }

    public final boolean isValidAddress() {
        return this.serviceResponse.isValidAddress();
    }

    public final String getResponseValidationCode() {
        return this.serviceResponse.getResponseValidationCode();
    }

    public final Address getServerAddress() {
        return this.serviceResponse.getAddress();
    }
}
