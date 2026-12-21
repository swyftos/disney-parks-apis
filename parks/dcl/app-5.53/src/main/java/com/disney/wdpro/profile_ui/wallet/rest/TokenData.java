package com.disney.wdpro.profile_ui.wallet.rest;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: TokenData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "walletIdentifier", "Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "getWalletIdentifier", "()Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "setWalletIdentifier", "(Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;)V", "", "paymentClientId", "Ljava/lang/String;", "getPaymentClientId", "()Ljava/lang/String;", "setPaymentClientId", "(Ljava/lang/String;)V", "walletClientLocale", "getWalletClientLocale", "setWalletClientLocale", "walletApiKey", "getWalletApiKey", "setWalletApiKey", "", "walletUseHyperion", "Ljava/lang/Boolean;", "getWalletUseHyperion", "()Ljava/lang/Boolean;", "setWalletUseHyperion", "(Ljava/lang/Boolean;)V", "WalletIdentifier", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TokenData implements Serializable {

    @SerializedName("payment_client_id")
    private String paymentClientId;

    @SerializedName("wallet_api_key")
    private String walletApiKey;

    @SerializedName("wallet_client_locale")
    private String walletClientLocale;

    @SerializedName("walletIdentifier")
    private WalletIdentifier walletIdentifier;

    @SerializedName("wallet_use_hyperion")
    private Boolean walletUseHyperion;

    public final WalletIdentifier getWalletIdentifier() {
        return this.walletIdentifier;
    }

    public final void setWalletIdentifier(WalletIdentifier walletIdentifier) {
        this.walletIdentifier = walletIdentifier;
    }

    public final void setPaymentClientId(String str) {
        this.paymentClientId = str;
    }

    public final void setWalletClientLocale(String str) {
        this.walletClientLocale = str;
    }

    public final void setWalletApiKey(String str) {
        this.walletApiKey = str;
    }

    public final void setWalletUseHyperion(Boolean bool) {
        this.walletUseHyperion = bool;
    }

    /* JADX INFO: compiled from: TokenData.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/TokenData$WalletIdentifier;", "Ljava/io/Serializable;", "<init>", "()V", "", "idType", "Ljava/lang/String;", "getIdType", "()Ljava/lang/String;", "setIdType", "(Ljava/lang/String;)V", "idValue", "getIdValue", "setIdValue", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class WalletIdentifier implements Serializable {

        @SerializedName("idType")
        private String idType;

        @SerializedName("idValue")
        private String idValue;

        public final void setIdType(String str) {
            this.idType = str;
        }

        public final void setIdValue(String str) {
            this.idValue = str;
        }
    }
}
