package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BillingAddress.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001&BC\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tB\u000f\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\u0007\b\u0016¢\u0006\u0002\u0010\rJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0000H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0000H\u0002J\b\u0010%\u001a\u00020\u0003H\u0016R(\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R(\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003@BX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/service/model/BillingAddress;", "Ljava/io/Serializable;", "country", "", "line1", "addressLine2", "city", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "stateOrProvince", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "builder", "Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;", "(Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;)V", "()V", "value", "addressLine1", "getAddressLine1", "()Ljava/lang/String;", "setAddressLine1", "(Ljava/lang/String;)V", "<set-?>", "getAddressLine2", "getCity", "getCountry", "getPostalCode", "state", "getState", "setState", "equals", "", "obj", "", "hashCode", "", "isAddressLinesAndCitySame", "other", "isRegionAndCountrySame", "toString", "BillingAddressBuilder", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BillingAddress implements Serializable {
    private String addressLine2;
    private String city;
    private String country;
    private String line1;
    private String postalCode;
    private String stateOrProvince;

    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: getAddressLine1, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    private final void setAddressLine1(String str) {
        this.line1 = str;
    }

    public final String getAddressLine2() {
        return this.addressLine2;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: getState, reason: from getter */
    public final String getStateOrProvince() {
        return this.stateOrProvince;
    }

    private final void setState(String str) {
        this.stateOrProvince = str;
    }

    @Deprecated(message = "use the builder constructor instead")
    public BillingAddress(String str, String str2, String str3, String str4, String str5, String str6) {
        this.country = str;
        this.line1 = str2;
        this.addressLine2 = str3;
        this.city = str4;
        this.postalCode = str5;
        this.stateOrProvince = str6;
    }

    public BillingAddress(BillingAddressBuilder billingAddressBuilder) {
        Intrinsics.checkNotNullParameter(billingAddressBuilder, "builder");
        this.country = billingAddressBuilder.getCountry();
        this.line1 = billingAddressBuilder.getLine1();
        this.addressLine2 = billingAddressBuilder.getAddressLine2();
        this.city = billingAddressBuilder.getCity();
        this.postalCode = billingAddressBuilder.getPostalCode();
        this.stateOrProvince = billingAddressBuilder.getStateOrProvince();
    }

    public BillingAddress() {
    }

    public String toString() {
        String string = MoreObjects.toStringHelper(this).add("country", this.country).add("line1", this.line1).add("addressLine2", this.addressLine2).add("city", this.city).add(BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, this.postalCode).add("stateOrProvince", this.stateOrProvince).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toStringHelper(this).add…ateOrProvince).toString()");
        return string;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.country, this.line1, this.addressLine2, this.city, this.postalCode, this.stateOrProvince});
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(BillingAddress.class, obj.getClass())) {
            BillingAddress billingAddress = (BillingAddress) obj;
            if (isAddressLinesAndCitySame(billingAddress) && isRegionAndCountrySame(billingAddress)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isAddressLinesAndCitySame(BillingAddress other) {
        return Intrinsics.areEqual(this.line1, other.line1) && Intrinsics.areEqual(this.addressLine2, other.addressLine2) && Intrinsics.areEqual(this.city, other.city);
    }

    private final boolean isRegionAndCountrySame(BillingAddress other) {
        return Intrinsics.areEqual(this.country, other.country) && Intrinsics.areEqual(this.postalCode, other.postalCode) && Intrinsics.areEqual(this.stateOrProvince, other.stateOrProvince);
    }

    /* JADX INFO: compiled from: BillingAddress.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0010\u0010 \u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;", "", "()V", "addressLine2", "", "getAddressLine2$profile_services_release", "()Ljava/lang/String;", "setAddressLine2$profile_services_release", "(Ljava/lang/String;)V", "city", "getCity$profile_services_release", "setCity$profile_services_release", "country", "getCountry$profile_services_release", "setCountry$profile_services_release", "line1", "getLine1$profile_services_release", "setLine1$profile_services_release", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "getPostalCode$profile_services_release", "setPostalCode$profile_services_release", "stateOrProvince", "getStateOrProvince$profile_services_release", "setStateOrProvince$profile_services_release", "build", "Lcom/disney/wdpro/service/model/BillingAddress;", "setAddressLine1", "addressLine1", "setAddressLine2", "setCity", "setCountry", "setPostalCode", "setStateOrProvince", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class BillingAddressBuilder {
        private String addressLine2;
        private String city;
        private String country;
        private String line1;
        private String postalCode;
        private String stateOrProvince;

        /* JADX INFO: renamed from: getCountry$profile_services_release, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        public final void setCountry$profile_services_release(String str) {
            this.country = str;
        }

        /* JADX INFO: renamed from: getLine1$profile_services_release, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        public final void setLine1$profile_services_release(String str) {
            this.line1 = str;
        }

        /* JADX INFO: renamed from: getAddressLine2$profile_services_release, reason: from getter */
        public final String getAddressLine2() {
            return this.addressLine2;
        }

        public final void setAddressLine2$profile_services_release(String str) {
            this.addressLine2 = str;
        }

        /* JADX INFO: renamed from: getCity$profile_services_release, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        public final void setCity$profile_services_release(String str) {
            this.city = str;
        }

        /* JADX INFO: renamed from: getPostalCode$profile_services_release, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        public final void setPostalCode$profile_services_release(String str) {
            this.postalCode = str;
        }

        /* JADX INFO: renamed from: getStateOrProvince$profile_services_release, reason: from getter */
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        public final void setStateOrProvince$profile_services_release(String str) {
            this.stateOrProvince = str;
        }

        public final BillingAddressBuilder setCountry(String country) {
            this.country = country;
            return this;
        }

        public final BillingAddressBuilder setAddressLine1(String addressLine1) {
            this.line1 = addressLine1;
            return this;
        }

        public final BillingAddressBuilder setAddressLine2(String addressLine2) {
            this.addressLine2 = addressLine2;
            return this;
        }

        public final BillingAddressBuilder setCity(String city) {
            this.city = city;
            return this;
        }

        public final BillingAddressBuilder setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public final BillingAddressBuilder setStateOrProvince(String stateOrProvince) {
            this.stateOrProvince = stateOrProvince;
            return this;
        }

        public final BillingAddress build() {
            return new BillingAddress(this);
        }
    }
}
