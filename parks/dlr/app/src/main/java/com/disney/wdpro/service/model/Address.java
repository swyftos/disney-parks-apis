package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.o;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Date;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0002*+B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003Bc\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0002\u0010\u0011J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\u0000R$\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\"\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\"\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\"\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\"\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006,"}, d2 = {"Lcom/disney/wdpro/service/model/Address;", "Ljava/io/Serializable;", "<init>", "()V", "addressId", "", "postalCode", "stateOrProvince", APIConstants.UrlParams.LINE1, APIConstants.UrlParams.LINE2, "line3", "type", "country", APIConstants.UrlParams.CITY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "builder", "Lcom/disney/wdpro/service/model/Address$AddressBuilder;", "(Lcom/disney/wdpro/service/model/Address$AddressBuilder;)V", Constants.VALUE, "id", "getId", "()Ljava/lang/String;", "getPostalCode", "getStateOrProvince", "getLine1", "getLine2", "getLine3", "getType", "getCountry", "getCity", "Ljava/util/Date;", "dateLastModified", "getDateLastModified", "()Ljava/util/Date;", "equals", "", "obj", "", "hashCode", "", "compareOnlyFields", "otherAddress", "AddressBuilder", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Address implements Serializable {

    @NotNull
    public static final String BILLING_TYPE = "BILLING";

    @NotNull
    public static final String SHIPPING_TYPE = "SHIPPING";

    @Nullable
    private String city;

    @Nullable
    private String country;

    @Nullable
    private Date dateLastModified;

    @SerializedName("addressGuid")
    @Nullable
    private String id;

    @Nullable
    private String line1;

    @Nullable
    private String line2;

    @Nullable
    private String line3;

    @Nullable
    private String postalCode;

    @SerializedName("stateProvince")
    @Nullable
    private String stateOrProvince;

    @Nullable
    private String type;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010+\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010,\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\bJ\u0010\u0010-\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u0010\u0010.\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\bJ\u0010\u0010/\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\bJ\u0010\u00100\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\bJ\u0010\u00101\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\bJ\u0010\u00102\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\bJ\u0010\u00103\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\bJ\u0010\u00104\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010&J\u0006\u00105\u001a\u00020\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u001c\u0010\"\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00066"}, d2 = {"Lcom/disney/wdpro/service/model/Address$AddressBuilder;", "", "<init>", "()V", APIConstants.JsonKeys.ADDRESS, "Lcom/disney/wdpro/service/model/Address;", "(Lcom/disney/wdpro/service/model/Address;)V", "addressId", "", "getAddressId$profile_services_release", "()Ljava/lang/String;", "setAddressId$profile_services_release", "(Ljava/lang/String;)V", "postalCode", "getPostalCode$profile_services_release", "setPostalCode$profile_services_release", "stateOrProvince", "getStateOrProvince$profile_services_release", "setStateOrProvince$profile_services_release", APIConstants.UrlParams.LINE1, "getLine1$profile_services_release", "setLine1$profile_services_release", APIConstants.UrlParams.LINE2, "getLine2$profile_services_release", "setLine2$profile_services_release", "line3", "getLine3$profile_services_release", "setLine3$profile_services_release", "type", "getType$profile_services_release", "setType$profile_services_release", "country", "getCountry$profile_services_release", "setCountry$profile_services_release", APIConstants.UrlParams.CITY, "getCity$profile_services_release", "setCity$profile_services_release", "dateLastModified", "Ljava/util/Date;", "getDateLastModified$profile_services_release", "()Ljava/util/Date;", "setDateLastModified$profile_services_release", "(Ljava/util/Date;)V", "setAddressId", "setPostalCode", "setStateOrProvince", "setLine1", "setLine2", "setLine3", "setType", "setCountry", "setCity", "setDateLastModified", "build", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AddressBuilder {

        @Nullable
        private String addressId;

        @Nullable
        private String city;

        @Nullable
        private String country;

        @Nullable
        private Date dateLastModified;

        @Nullable
        private String line1;

        @Nullable
        private String line2;

        @Nullable
        private String line3;

        @Nullable
        private String postalCode;

        @Nullable
        private String stateOrProvince;

        @Nullable
        private String type;

        public AddressBuilder() {
        }

        @NotNull
        public final Address build() {
            return new Address(this);
        }

        @Nullable
        /* JADX INFO: renamed from: getAddressId$profile_services_release, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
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
        /* JADX INFO: renamed from: getDateLastModified$profile_services_release, reason: from getter */
        public final Date getDateLastModified() {
            return this.dateLastModified;
        }

        @Nullable
        /* JADX INFO: renamed from: getLine1$profile_services_release, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        @Nullable
        /* JADX INFO: renamed from: getLine2$profile_services_release, reason: from getter */
        public final String getLine2() {
            return this.line2;
        }

        @Nullable
        /* JADX INFO: renamed from: getLine3$profile_services_release, reason: from getter */
        public final String getLine3() {
            return this.line3;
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

        @Nullable
        /* JADX INFO: renamed from: getType$profile_services_release, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final AddressBuilder setAddressId(@Nullable String addressId) {
            this.addressId = addressId;
            return this;
        }

        public final void setAddressId$profile_services_release(@Nullable String str) {
            this.addressId = str;
        }

        @NotNull
        public final AddressBuilder setCity(@Nullable String city) {
            this.city = city;
            return this;
        }

        public final void setCity$profile_services_release(@Nullable String str) {
            this.city = str;
        }

        @NotNull
        public final AddressBuilder setCountry(@Nullable String country) {
            this.country = country;
            return this;
        }

        public final void setCountry$profile_services_release(@Nullable String str) {
            this.country = str;
        }

        @NotNull
        public final AddressBuilder setDateLastModified(@Nullable Date dateLastModified) {
            this.dateLastModified = dateLastModified;
            return this;
        }

        public final void setDateLastModified$profile_services_release(@Nullable Date date) {
            this.dateLastModified = date;
        }

        @NotNull
        public final AddressBuilder setLine1(@Nullable String line1) {
            this.line1 = line1;
            return this;
        }

        public final void setLine1$profile_services_release(@Nullable String str) {
            this.line1 = str;
        }

        @NotNull
        public final AddressBuilder setLine2(@Nullable String line2) {
            this.line2 = line2;
            return this;
        }

        public final void setLine2$profile_services_release(@Nullable String str) {
            this.line2 = str;
        }

        @NotNull
        public final AddressBuilder setLine3(@Nullable String line3) {
            this.line3 = line3;
            return this;
        }

        public final void setLine3$profile_services_release(@Nullable String str) {
            this.line3 = str;
        }

        @NotNull
        public final AddressBuilder setPostalCode(@Nullable String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public final void setPostalCode$profile_services_release(@Nullable String str) {
            this.postalCode = str;
        }

        @NotNull
        public final AddressBuilder setStateOrProvince(@Nullable String stateOrProvince) {
            this.stateOrProvince = stateOrProvince;
            return this;
        }

        public final void setStateOrProvince$profile_services_release(@Nullable String str) {
            this.stateOrProvince = str;
        }

        @NotNull
        public final AddressBuilder setType(@Nullable String type) {
            this.type = type;
            return this;
        }

        public final void setType$profile_services_release(@Nullable String str) {
            this.type = str;
        }

        public AddressBuilder(@NotNull Address address) {
            Intrinsics.checkNotNullParameter(address, APIConstants.JsonKeys.ADDRESS);
            this.addressId = address.getId();
            this.postalCode = address.getPostalCode();
            this.stateOrProvince = address.getStateOrProvince();
            this.line1 = address.getLine1();
            this.line2 = address.getLine2();
            this.line3 = address.getLine3();
            this.country = address.getCountry();
            this.city = address.getCity();
            this.type = address.getType();
            this.dateLastModified = address.getDateLastModified();
        }
    }

    public Address() {
    }

    public final boolean compareOnlyFields(@Nullable Address otherAddress) {
        return otherAddress != null && Intrinsics.areEqual(this.postalCode, otherAddress.postalCode) && Intrinsics.areEqual(this.stateOrProvince, otherAddress.stateOrProvince) && Intrinsics.areEqual(this.line1, otherAddress.line1) && Intrinsics.areEqual(this.line2, otherAddress.line2) && Intrinsics.areEqual(this.line3, otherAddress.line3) && Intrinsics.areEqual(this.country, otherAddress.country) && Intrinsics.areEqual(this.city, otherAddress.city);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(Address.class, obj.getClass())) {
            Address address = (Address) obj;
            if (compareOnlyFields(address) && Intrinsics.areEqual(this.type, address.type)) {
                return true;
            }
        }
        return false;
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
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @Nullable
    public final String getId() {
        return this.id;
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
    public final String getLine3() {
        return this.line3;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public final String getStateOrProvince() {
        return this.stateOrProvince;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.postalCode;
        String str2 = this.stateOrProvince;
        String str3 = this.type;
        return o.b(new Object[]{str, str2, str3, this.line1, this.line2, this.line3, str3, this.country, this.city});
    }

    @Deprecated(message = "use the builder constructor instead")
    public Address(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.id = str;
        this.postalCode = str2;
        if (str3 != null && str3.length() != 0) {
            this.stateOrProvince = str3;
        }
        this.line1 = str4;
        if (str5 != null && str5.length() != 0) {
            this.line2 = str5;
        }
        if (str6 != null && str6.length() != 0) {
            this.line3 = str6;
        }
        this.type = str7;
        this.country = str8;
        this.city = str9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Address(@NotNull AddressBuilder addressBuilder) {
        this(addressBuilder.getAddressId(), addressBuilder.getPostalCode(), addressBuilder.getStateOrProvince(), addressBuilder.getLine1(), addressBuilder.getLine2(), addressBuilder.getLine3(), addressBuilder.getType(), addressBuilder.getCountry(), addressBuilder.getCity());
        Intrinsics.checkNotNullParameter(addressBuilder, "builder");
        this.dateLastModified = addressBuilder.getDateLastModified();
    }
}
