package com.disney.wdpro.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationResponse;", "", "originalAddress", "Lcom/disney/wdpro/service/model/Address;", "serviceResponse", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;", "<init>", "(Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;)V", "isValidAddress", "", "()Z", "responseValidationCode", "", "getResponseValidationCode", "()Ljava/lang/String;", "serverAddress", "getServerAddress", "()Lcom/disney/wdpro/service/model/Address;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressValidationResponse {

    @NotNull
    private final Address originalAddress;

    @NotNull
    private final AddressValidationServiceResponse serviceResponse;

    public AddressValidationResponse(@NotNull Address address, @NotNull AddressValidationServiceResponse addressValidationServiceResponse) {
        Intrinsics.checkNotNullParameter(address, "originalAddress");
        Intrinsics.checkNotNullParameter(addressValidationServiceResponse, "serviceResponse");
        this.originalAddress = address;
        this.serviceResponse = addressValidationServiceResponse;
    }

    @Nullable
    public final String getResponseValidationCode() {
        return this.serviceResponse.getResponseValidationCode();
    }

    @NotNull
    public final Address getServerAddress() {
        return this.serviceResponse.getAddress();
    }

    public final boolean isValidAddress() {
        return this.serviceResponse.isValidAddress();
    }
}
