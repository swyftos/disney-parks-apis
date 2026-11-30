package com.disney.wdpro.service.model;

import com.disney.wdpro.sag.data.service.metadata.model.GuestMetadata;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0003\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fR\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;", "", "<init>", "()V", "address", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$ValidatedAddress;", "warning", "Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$Warning;", "isValidAddress", "", "()Z", "getAddress", "Lcom/disney/wdpro/service/model/Address;", "responseValidationCode", "", "getResponseValidationCode", "()Ljava/lang/String;", "Warning", "ValidatedAddress", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressValidationServiceResponse {

    @NotNull
    public static final String COUNTRY_WARNING = "Address validation for the followingcountry is not supported";

    @NotNull
    public static final String LINE1_WARNING_RANGE_INVALID = "W_PRIM_RANGE_INVALID";

    @NotNull
    public static final String LINE1_WARNING_RANGE_MISSING = "W_PRIM_RANGE_MISSING";

    @NotNull
    public static final String LINE1_WARNING_STREET_NOTFOUND = "W_STREET_NOTFOUND";

    @NotNull
    public static final String POSTAL_CODE_WARNING1 = "E_LAST_LINE_BAD";

    @NotNull
    public static final String POSTAL_CODE_WARNING2 = "E_INVALID_ZIP";

    @Nullable
    private final ValidatedAddress address;

    @Nullable
    private final Warning warning;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$ValidatedAddress;", "", "<init>", "(Lcom/disney/wdpro/service/model/AddressValidationServiceResponse;)V", "stateCode", "", "getStateCode", "()Ljava/lang/String;", "setStateCode", "(Ljava/lang/String;)V", APIConstants.UrlParams.LINE1, "getLine1", "setLine1", APIConstants.UrlParams.LINE2, "getLine2", "setLine2", "city", "getCity", "setCity", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getCountryCode", "setCountryCode", GuestMetadata.POSTAL_CODE, "getPostalCode", "setPostalCode", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ValidatedAddress {

        @Nullable
        private String city;

        @Nullable
        private String countryCode;

        @Nullable
        private String line1;

        @Nullable
        private String line2;

        @Nullable
        private String postalCode;

        @Nullable
        private String stateCode;

        public ValidatedAddress() {
        }

        @Nullable
        public final String getCity() {
            return this.city;
        }

        @Nullable
        public final String getCountryCode() {
            return this.countryCode;
        }

        @Nullable
        public final String getLine1() {
            return this.line1;
        }

        @Nullable
        public final String getLine2() {
            return this.line2;
        }

        @Nullable
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        public final String getStateCode() {
            return this.stateCode;
        }

        public final void setCity(@Nullable String str) {
            this.city = str;
        }

        public final void setCountryCode(@Nullable String str) {
            this.countryCode = str;
        }

        public final void setLine1(@Nullable String str) {
            this.line1 = str;
        }

        public final void setLine2(@Nullable String str) {
            this.line2 = str;
        }

        public final void setPostalCode(@Nullable String str) {
            this.postalCode = str;
        }

        public final void setStateCode(@Nullable String str) {
            this.stateCode = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/model/AddressValidationServiceResponse$Warning;", "", "<init>", "()V", "code", "", "longDescription", "shortDescription", "getShortDescription$profile_services_release", "()Ljava/lang/String;", "isValidAddress", "", "()Z", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Warning {

        @Nullable
        private final String code;

        @Nullable
        private final String longDescription;

        @Nullable
        private final String shortDescription;

        @Nullable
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

    @NotNull
    public final Address getAddress() {
        ValidatedAddress validatedAddress = this.address;
        Intrinsics.checkNotNull(validatedAddress);
        return new Address("", validatedAddress.getPostalCode(), this.address.getStateCode(), this.address.getLine1(), this.address.getLine2(), "", "", this.address.getCountryCode(), this.address.getCity());
    }

    @Nullable
    public final String getResponseValidationCode() {
        Warning warning = this.warning;
        if (warning != null) {
            return warning.getShortDescription();
        }
        return null;
    }

    public final boolean isValidAddress() {
        Warning warning = this.warning;
        if (warning != null) {
            return warning.isValidAddress();
        }
        return true;
    }
}
