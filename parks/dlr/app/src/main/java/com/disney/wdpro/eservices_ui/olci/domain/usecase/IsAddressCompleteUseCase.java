package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0086\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsAddressCompleteUseCase;", "", "<init>", "()V", "invoke", "", "country", "", "addressLine1", "zipCode", "city", "state", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IsAddressCompleteUseCase {
    public static final int $stable = 0;

    @Inject
    public IsAddressCompleteUseCase() {
    }

    public final boolean invoke(@NotNull String country, @NotNull String addressLine1, @NotNull String zipCode, @NotNull String city, @NotNull String state) {
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(addressLine1, "addressLine1");
        Intrinsics.checkNotNullParameter(zipCode, "zipCode");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        if (StringsKt.isBlank(country)) {
            return false;
        }
        if (StringsKt.equals(country, Constants.ISO_CODE_CA, true) || StringsKt.equals(country, Constants.ISO_CODE_US, true)) {
            return addressLine1.length() > 0 && zipCode.length() > 0 && city.length() > 0 && state.length() > 0;
        }
        if (StringsKt.equals(country, Constants.ISO_CODE_GB, true)) {
            return addressLine1.length() > 0 && zipCode.length() > 0 && city.length() > 0;
        }
        return addressLine1.length() > 0 && city.length() > 0;
    }
}
