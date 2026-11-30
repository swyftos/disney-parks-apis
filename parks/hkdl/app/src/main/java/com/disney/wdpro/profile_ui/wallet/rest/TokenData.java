package com.disney.wdpro.profile_ui.wallet.rest;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR \u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;", "Ljava/io/Serializable;", "<init>", "()V", "walletIdentifier", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "getWalletIdentifier", "()Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "setWalletIdentifier", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;)V", "paymentClientId", "", "getPaymentClientId", "()Ljava/lang/String;", "setPaymentClientId", "(Ljava/lang/String;)V", "walletClientLocale", "getWalletClientLocale", "setWalletClientLocale", "walletApiKey", "getWalletApiKey", "setWalletApiKey", "walletUseHyperion", "", "getWalletUseHyperion", "()Ljava/lang/Boolean;", "setWalletUseHyperion", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "sessionDetails", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "getSessionDetails", "()Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "setSessionDetails", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;)V", "WalletIdentifier", "SessionDetails", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TokenData implements Serializable {

    @SerializedName("payment_client_id")
    private String paymentClientId;

    @SerializedName("sessionDetails")
    private SessionDetails sessionDetails;

    @SerializedName("wallet_api_key")
    private String walletApiKey;

    @SerializedName("wallet_client_locale")
    private String walletClientLocale;

    @SerializedName("walletIdentifier")
    private WalletIdentifier walletIdentifier;

    @SerializedName("wallet_use_hyperion")
    private Boolean walletUseHyperion;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails;", "Ljava/io/Serializable;", "<init>", "()V", APIConstants.JsonKeys.ADDRESSES, "", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails$Address;", "getAddresses", "()Ljava/util/List;", "setAddresses", "(Ljava/util/List;)V", "Address", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionDetails implements Serializable {

        @SerializedName(APIConstants.JsonKeys.ADDRESSES)
        private List<Address> addresses;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR \u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR \u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$SessionDetails$Address;", "Ljava/io/Serializable;", "<init>", "()V", APIConstants.UrlParams.LINE1, "", "getLine1", "()Ljava/lang/String;", "setLine1", "(Ljava/lang/String;)V", APIConstants.UrlParams.LINE2, "getLine2", "setLine2", "line3", "getLine3", "setLine3", APIConstants.UrlParams.CITY, "getCity", "setCity", "stateProvince", "getStateProvince", "setStateProvince", "postalCode", "getPostalCode", "setPostalCode", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getCountryCode", "setCountryCode", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Address implements Serializable {

            @SerializedName(APIConstants.UrlParams.CITY)
            private String city;

            @SerializedName(AnalyticsConstants.ACTION_COUNTRY)
            private String countryCode;

            @SerializedName(APIConstants.UrlParams.LINE1)
            private String line1;

            @SerializedName(APIConstants.UrlParams.LINE2)
            private String line2;

            @SerializedName("line3")
            private String line3;

            @SerializedName("phoneNumber")
            private String phoneNumber;

            @SerializedName("postalCode")
            private String postalCode;

            @SerializedName("state")
            private String stateProvince;

            public final String getCity() {
                return this.city;
            }

            public final String getCountryCode() {
                return this.countryCode;
            }

            public final String getLine1() {
                return this.line1;
            }

            public final String getLine2() {
                return this.line2;
            }

            public final String getLine3() {
                return this.line3;
            }

            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            public final String getPostalCode() {
                return this.postalCode;
            }

            public final String getStateProvince() {
                return this.stateProvince;
            }

            public final void setCity(String str) {
                this.city = str;
            }

            public final void setCountryCode(String str) {
                this.countryCode = str;
            }

            public final void setLine1(String str) {
                this.line1 = str;
            }

            public final void setLine2(String str) {
                this.line2 = str;
            }

            public final void setLine3(String str) {
                this.line3 = str;
            }

            public final void setPhoneNumber(String str) {
                this.phoneNumber = str;
            }

            public final void setPostalCode(String str) {
                this.postalCode = str;
            }

            public final void setStateProvince(String str) {
                this.stateProvince = str;
            }
        }

        public final List<Address> getAddresses() {
            return this.addresses;
        }

        public final void setAddresses(List<Address> list) {
            this.addresses = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "Ljava/io/Serializable;", "<init>", "()V", "idType", "", "getIdType", "()Ljava/lang/String;", "setIdType", "(Ljava/lang/String;)V", "idValue", "getIdValue", "setIdValue", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WalletIdentifier implements Serializable {

        @SerializedName("idType")
        private String idType;

        @SerializedName("idValue")
        private String idValue;

        public final String getIdType() {
            return this.idType;
        }

        public final String getIdValue() {
            return this.idValue;
        }

        public final void setIdType(String str) {
            this.idType = str;
        }

        public final void setIdValue(String str) {
            this.idValue = str;
        }
    }

    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    public final SessionDetails getSessionDetails() {
        return this.sessionDetails;
    }

    public final String getWalletApiKey() {
        return this.walletApiKey;
    }

    public final String getWalletClientLocale() {
        return this.walletClientLocale;
    }

    public final WalletIdentifier getWalletIdentifier() {
        return this.walletIdentifier;
    }

    public final Boolean getWalletUseHyperion() {
        return this.walletUseHyperion;
    }

    public final void setPaymentClientId(String str) {
        this.paymentClientId = str;
    }

    public final void setSessionDetails(SessionDetails sessionDetails) {
        this.sessionDetails = sessionDetails;
    }

    public final void setWalletApiKey(String str) {
        this.walletApiKey = str;
    }

    public final void setWalletClientLocale(String str) {
        this.walletClientLocale = str;
    }

    public final void setWalletIdentifier(WalletIdentifier walletIdentifier) {
        this.walletIdentifier = walletIdentifier;
    }

    public final void setWalletUseHyperion(Boolean bool) {
        this.walletUseHyperion = bool;
    }
}
