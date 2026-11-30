package com.disney.wdpro.sag.data.service.metadata.ext;

import com.disney.wdpro.sag.data.service.metadata.model.ProfileAddress;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toProfileAddress", "Lcom/disney/wdpro/sag/data/service/metadata/model/ProfileAddress;", "Lcom/disney/wdpro/service/model/Profile;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ProfileServicesExtKt {
    @NotNull
    public static final ProfileAddress toProfileAddress(@Nullable Profile profile) {
        String postalCode;
        String stateOrProvince;
        String line1;
        String line2;
        String line3;
        String country;
        String str;
        String str2;
        String city;
        Address billingAddress = profile != null ? profile.getBillingAddress() : null;
        if (billingAddress == null || (postalCode = billingAddress.getPostalCode()) == null) {
            postalCode = "";
        }
        if (billingAddress == null || (stateOrProvince = billingAddress.getStateOrProvince()) == null) {
            stateOrProvince = "";
        }
        if (billingAddress == null || (line1 = billingAddress.getLine1()) == null) {
            line1 = "";
        }
        if (billingAddress == null || (line2 = billingAddress.getLine2()) == null) {
            line2 = "";
        }
        if (billingAddress == null || (line3 = billingAddress.getLine3()) == null) {
            line3 = "";
        }
        if (billingAddress == null || (country = billingAddress.getCountry()) == null) {
            country = "";
        }
        if (billingAddress == null || (city = billingAddress.getCity()) == null) {
            String str3 = country;
            str = "";
            str2 = str3;
        } else {
            str2 = country;
            str = city;
        }
        return new ProfileAddress(postalCode, stateOrProvince, line1, line2, line3, str2, str);
    }
}
