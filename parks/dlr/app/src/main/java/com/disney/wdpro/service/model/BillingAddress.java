package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.m;
import com.google.common.base.o;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001&BE\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rB\t\b\u0016¢\u0006\u0004\b\t\u0010\u000eJ\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0096\u0002J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0000H\u0002J\u0010\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0000H\u0002R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/service/model/BillingAddress;", "Ljava/io/Serializable;", "country", "", APIConstants.UrlParams.LINE1, "addressLine2", APIConstants.UrlParams.CITY, "postalCode", "stateOrProvince", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "builder", "Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;", "(Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;)V", "()V", Constants.VALUE, "getCountry", "()Ljava/lang/String;", "addressLine1", "getAddressLine1", "setAddressLine1", "(Ljava/lang/String;)V", "getAddressLine2", "getCity", "getPostalCode", "state", "getState", "setState", "toString", "hashCode", "", "equals", "", "obj", "", "isAddressLinesAndCitySame", "other", "isRegionAndCountrySame", "BillingAddressBuilder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BillingAddress implements Serializable {

    @Nullable
    private String addressLine2;

    @Nullable
    private String city;

    @Nullable
    private String country;

    @Nullable
    private String line1;

    @Nullable
    private String postalCode;

    @Nullable
    private String stateOrProvince;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0006\u0010 \u001a\u00020!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\""}, d2 = {"Lcom/disney/wdpro/service/model/BillingAddress$BillingAddressBuilder;", "", "<init>", "()V", "country", "", "getCountry$profile_services_release", "()Ljava/lang/String;", "setCountry$profile_services_release", "(Ljava/lang/String;)V", APIConstants.UrlParams.LINE1, "getLine1$profile_services_release", "setLine1$profile_services_release", "addressLine2", "getAddressLine2$profile_services_release", "setAddressLine2$profile_services_release", APIConstants.UrlParams.CITY, "getCity$profile_services_release", "setCity$profile_services_release", "postalCode", "getPostalCode$profile_services_release", "setPostalCode$profile_services_release", "stateOrProvince", "getStateOrProvince$profile_services_release", "setStateOrProvince$profile_services_release", "setCountry", "setAddressLine1", "addressLine1", "setAddressLine2", "setCity", "setPostalCode", "setStateOrProvince", "build", "Lcom/disney/wdpro/service/model/BillingAddress;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BillingAddressBuilder {

        @Nullable
        private String addressLine2;

        @Nullable
        private String city;

        @Nullable
        private String country;

        @Nullable
        private String line1;

        @Nullable
        private String postalCode;

        @Nullable
        private String stateOrProvince;

        @NotNull
        public final BillingAddress build() {
            return new BillingAddress(this);
        }

        @Nullable
        /* JADX INFO: renamed from: getAddressLine2$profile_services_release, reason: from getter */
        public final String getAddressLine2() {
            return this.addressLine2;
        }

        @Nullable
        /* JADX INFO: renamed from: getCity$profile_services_release, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        @Nullable
        /* JADX INFO: renamed from: getCountry$profile_services_release, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @Nullable
        /* JADX INFO: renamed from: getLine1$profile_services_release, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        @Nullable
        /* JADX INFO: renamed from: getPostalCode$profile_services_release, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        /* JADX INFO: renamed from: getStateOrProvince$profile_services_release, reason: from getter */
        public final String getStateOrProvince() {
            return this.stateOrProvince;
        }

        @NotNull
        public final BillingAddressBuilder setAddressLine1(@Nullable String addressLine1) {
            this.line1 = addressLine1;
            return this;
        }

        @NotNull
        public final BillingAddressBuilder setAddressLine2(@Nullable String addressLine2) {
            this.addressLine2 = addressLine2;
            return this;
        }

        public final void setAddressLine2$profile_services_release(@Nullable String str) {
            this.addressLine2 = str;
        }

        @NotNull
        public final BillingAddressBuilder setCity(@Nullable String city) {
            this.city = city;
            return this;
        }

        public final void setCity$profile_services_release(@Nullable String str) {
            this.city = str;
        }

        @NotNull
        public final BillingAddressBuilder setCountry(@Nullable String country) {
            this.country = country;
            return this;
        }

        public final void setCountry$profile_services_release(@Nullable String str) {
            this.country = str;
        }

        public final void setLine1$profile_services_release(@Nullable String str) {
            this.line1 = str;
        }

        @NotNull
        public final BillingAddressBuilder setPostalCode(@Nullable String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public final void setPostalCode$profile_services_release(@Nullable String str) {
            this.postalCode = str;
        }

        @NotNull
        public final BillingAddressBuilder setStateOrProvince(@Nullable String stateOrProvince) {
            this.stateOrProvince = stateOrProvince;
            return this;
        }

        public final void setStateOrProvince$profile_services_release(@Nullable String str) {
            this.stateOrProvince = str;
        }
    }

    @Deprecated(message = "use the builder constructor instead")
    public BillingAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.country = str;
        this.line1 = str2;
        this.addressLine2 = str3;
        this.city = str4;
        this.postalCode = str5;
        this.stateOrProvince = str6;
    }

    private final boolean isAddressLinesAndCitySame(BillingAddress other) {
        return Intrinsics.areEqual(this.line1, other.line1) && Intrinsics.areEqual(this.addressLine2, other.addressLine2) && Intrinsics.areEqual(this.city, other.city);
    }

    private final boolean isRegionAndCountrySame(BillingAddress other) {
        return Intrinsics.areEqual(this.country, other.country) && Intrinsics.areEqual(this.postalCode, other.postalCode) && Intrinsics.areEqual(this.stateOrProvince, other.stateOrProvince);
    }

    private final void setAddressLine1(String str) {
        this.line1 = str;
    }

    private final void setState(String str) {
        this.stateOrProvince = str;
    }

    public boolean equals(@Nullable Object obj) {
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

    @Nullable
    /* JADX INFO: renamed from: getAddressLine1, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    @Nullable
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final String getStateOrProvince() {
        return this.stateOrProvince;
    }

    public int hashCode() {
        return o.b(new Object[]{this.country, this.line1, this.addressLine2, this.city, this.postalCode, this.stateOrProvince});
    }

    @NotNull
    public String toString() {
        String string = m.c(this).d("country", this.country).d(APIConstants.UrlParams.LINE1, this.line1).d("addressLine2", this.addressLine2).d(APIConstants.UrlParams.CITY, this.city).d("postalCode", this.postalCode).d("stateOrProvince", this.stateOrProvince).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public BillingAddress(@NotNull BillingAddressBuilder billingAddressBuilder) {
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
}
