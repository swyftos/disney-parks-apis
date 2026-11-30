package com.disney.wdpro.profile_ui.wallet.rest;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR \u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;", "Ljava/io/Serializable;", "<init>", "()V", "walletIdentifier", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "getWalletIdentifier", "()Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "setWalletIdentifier", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;)V", "paymentClientId", "", "getPaymentClientId", "()Ljava/lang/String;", "setPaymentClientId", "(Ljava/lang/String;)V", "walletClientLocale", "getWalletClientLocale", "setWalletClientLocale", "walletApiKey", "getWalletApiKey", "setWalletApiKey", "walletUseHyperion", "", "getWalletUseHyperion", "()Ljava/lang/Boolean;", "setWalletUseHyperion", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "sessionDetails", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "getSessionDetails", "()Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "setSessionDetails", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;)V", "WalletIdentifier", "SessionDetails", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TokenData implements Serializable {

    @SerializedName("payment_client_id")
    @Nullable
    private String paymentClientId;

    @SerializedName("sessionDetails")
    @Nullable
    private SessionDetails sessionDetails;

    @SerializedName("wallet_api_key")
    @Nullable
    private String walletApiKey;

    @SerializedName("wallet_client_locale")
    @Nullable
    private String walletClientLocale;

    @SerializedName("walletIdentifier")
    @Nullable
    private WalletIdentifier walletIdentifier;

    @SerializedName("wallet_use_hyperion")
    @Nullable
    private Boolean walletUseHyperion;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "Ljava/io/Serializable;", "<init>", "()V", "addresses", "", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails$Address;", "getAddresses", "()Ljava/util/List;", "setAddresses", "(Ljava/util/List;)V", "Address", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionDetails implements Serializable {

        @SerializedName("addresses")
        @Nullable
        private List<Address> addresses;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR \u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR \u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails$Address;", "Ljava/io/Serializable;", "<init>", "()V", "line1", "", "getLine1", "()Ljava/lang/String;", "setLine1", "(Ljava/lang/String;)V", "line2", "getLine2", "setLine2", "line3", "getLine3", "setLine3", "city", "getCity", "setCity", "stateProvince", "getStateProvince", "setStateProvince", "postalCode", "getPostalCode", "setPostalCode", "countryCode", "getCountryCode", "setCountryCode", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Address implements Serializable {

            @SerializedName("city")
            @Nullable
            private String city;

            @SerializedName(AnalyticsConstants.ACTION_COUNTRY)
            @Nullable
            private String countryCode;

            @SerializedName("line1")
            @Nullable
            private String line1;

            @SerializedName("line2")
            @Nullable
            private String line2;

            @SerializedName("line3")
            @Nullable
            private String line3;

            @SerializedName("phoneNumber")
            @Nullable
            private String phoneNumber;

            @SerializedName("postalCode")
            @Nullable
            private String postalCode;

            @SerializedName("state")
            @Nullable
            private String stateProvince;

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
            public final String getLine3() {
                return this.line3;
            }

            @Nullable
            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            @Nullable
            public final String getPostalCode() {
                return this.postalCode;
            }

            @Nullable
            public final String getStateProvince() {
                return this.stateProvince;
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

            public final void setLine3(@Nullable String str) {
                this.line3 = str;
            }

            public final void setPhoneNumber(@Nullable String str) {
                this.phoneNumber = str;
            }

            public final void setPostalCode(@Nullable String str) {
                this.postalCode = str;
            }

            public final void setStateProvince(@Nullable String str) {
                this.stateProvince = str;
            }
        }

        @Nullable
        public final List<Address> getAddresses() {
            return this.addresses;
        }

        public final void setAddresses(@Nullable List<Address> list) {
            this.addresses = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "Ljava/io/Serializable;", "<init>", "()V", "idType", "", "getIdType", "()Ljava/lang/String;", "setIdType", "(Ljava/lang/String;)V", "idValue", "getIdValue", "setIdValue", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WalletIdentifier implements Serializable {

        @SerializedName("idType")
        @Nullable
        private String idType;

        @SerializedName("idValue")
        @Nullable
        private String idValue;

        @Nullable
        public final String getIdType() {
            return this.idType;
        }

        @Nullable
        public final String getIdValue() {
            return this.idValue;
        }

        public final void setIdType(@Nullable String str) {
            this.idType = str;
        }

        public final void setIdValue(@Nullable String str) {
            this.idValue = str;
        }
    }

    @Nullable
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @Nullable
    public final SessionDetails getSessionDetails() {
        return this.sessionDetails;
    }

    @Nullable
    public final String getWalletApiKey() {
        return this.walletApiKey;
    }

    @Nullable
    public final String getWalletClientLocale() {
        return this.walletClientLocale;
    }

    @Nullable
    public final WalletIdentifier getWalletIdentifier() {
        return this.walletIdentifier;
    }

    @Nullable
    public final Boolean getWalletUseHyperion() {
        return this.walletUseHyperion;
    }

    public final void setPaymentClientId(@Nullable String str) {
        this.paymentClientId = str;
    }

    public final void setSessionDetails(@Nullable SessionDetails sessionDetails) {
        this.sessionDetails = sessionDetails;
    }

    public final void setWalletApiKey(@Nullable String str) {
        this.walletApiKey = str;
    }

    public final void setWalletClientLocale(@Nullable String str) {
        this.walletClientLocale = str;
    }

    public final void setWalletIdentifier(@Nullable WalletIdentifier walletIdentifier) {
        this.walletIdentifier = walletIdentifier;
    }

    public final void setWalletUseHyperion(@Nullable Boolean bool) {
        this.walletUseHyperion = bool;
    }
}
