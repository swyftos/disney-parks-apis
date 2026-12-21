package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressValidationServiceResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0003\u001a\b\u0018\u00010\u0004R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;", "", "()V", "address", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$ValidatedAddress;", "isValidAddress", "", "()Z", "responseValidationCode", "", "getResponseValidationCode", "()Ljava/lang/String;", "warning", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$Warning;", "getAddress", "Lcom/disney/wdpro/service/model/Address;", "Companion", "ValidatedAddress", "Warning", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AddressValidationServiceResponse {
    public static final String COUNTRY_WARNING = "Address validation for the followingcountry is not supported";
    public static final String LINE1_WARNING_RANGE_INVALID = "W_PRIM_RANGE_INVALID";
    public static final String LINE1_WARNING_RANGE_MISSING = "W_PRIM_RANGE_MISSING";
    public static final String LINE1_WARNING_STREET_NOTFOUND = "W_STREET_NOTFOUND";
    public static final String POSTAL_CODE_WARNING1 = "E_LAST_LINE_BAD";
    public static final String POSTAL_CODE_WARNING2 = "E_INVALID_ZIP";
    private final ValidatedAddress address;
    private final Warning warning;

    /* JADX INFO: compiled from: AddressValidationServiceResponse.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$Warning;", "", "()V", "code", "", "isValidAddress", "", "()Z", "longDescription", "shortDescription", "getShortDescription$profile_services_release", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Warning {
        private final String code;
        private final String longDescription;
        private final String shortDescription;

        /* JADX INFO: renamed from: getShortDescription$profile_services_release, reason: from getter */
        public final String getShortDescription() {
            return this.shortDescription;
        }

        public final boolean isValidAddress() {
            String str;
            String str2;
            String str3 = this.code;
            return str3 == null || str3.length() == 0 || (str = this.shortDescription) == null || str.length() == 0 || (str2 = this.longDescription) == null || str2.length() == 0;
        }
    }

    public final boolean isValidAddress() {
        Warning warning = this.warning;
        if (warning != null) {
            return warning.isValidAddress();
        }
        return true;
    }

    public final Address getAddress() {
        ValidatedAddress validatedAddress = this.address;
        Intrinsics.checkNotNull(validatedAddress);
        return new Address("", validatedAddress.getPostalCode(), this.address.getStateCode(), this.address.getLine1(), this.address.getLine2(), "", "", this.address.getCountryCode(), this.address.getCity());
    }

    public final String getResponseValidationCode() {
        Warning warning = this.warning;
        if (warning != null) {
            return warning.getShortDescription();
        }
        return null;
    }

    /* JADX INFO: compiled from: AddressValidationServiceResponse.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$ValidatedAddress;", "", "(Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "countryCode", "getCountryCode", "setCountryCode", "line1", "getLine1", "setLine1", "line2", "getLine2", "setLine2", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "getPostalCode", "setPostalCode", "stateCode", "getStateCode", "setStateCode", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ValidatedAddress {
        private String city;
        private String countryCode;
        private String line1;
        private String line2;
        private String postalCode;
        private String stateCode;

        public ValidatedAddress() {
        }

        public final String getStateCode() {
            return this.stateCode;
        }

        public final void setStateCode(String str) {
            this.stateCode = str;
        }

        public final String getLine1() {
            return this.line1;
        }

        public final void setLine1(String str) {
            this.line1 = str;
        }

        public final String getLine2() {
            return this.line2;
        }

        public final void setLine2(String str) {
            this.line2 = str;
        }

        public final String getCity() {
            return this.city;
        }

        public final void setCity(String str) {
            this.city = str;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final void setCountryCode(String str) {
            this.countryCode = str;
        }

        public final String getPostalCode() {
            return this.postalCode;
        }

        public final void setPostalCode(String str) {
            this.postalCode = str;
        }
    }
}
