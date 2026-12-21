package com.disney.wdpro.profile_ui.wallet.rest;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: WalletConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\"\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\"\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "", "<init>", "()V", "", "tokenUrl", "Ljava/lang/String;", "getTokenUrl", "()Ljava/lang/String;", "setTokenUrl", "(Ljava/lang/String;)V", "startUrl", "getStartUrl", "setStartUrl", "walletApiKey", "getWalletApiKey", "setWalletApiKey", "", "walletUseHyperion", "Z", "getWalletUseHyperion", "()Z", "setWalletUseHyperion", "(Z)V", "paymentClientId", "getPaymentClientId", "setPaymentClientId", "locale", "getLocale", "setLocale", "idType", "getIdType", "setIdType", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WalletConfig {
    private String tokenUrl = "";
    private String startUrl = "";
    private String walletApiKey = "";
    private boolean walletUseHyperion = true;
    private String paymentClientId = "";
    private String locale = "";
    private String idType = "";

    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    public final String getStartUrl() {
        return this.startUrl;
    }

    public final String getWalletApiKey() {
        return this.walletApiKey;
    }

    public final boolean getWalletUseHyperion() {
        return this.walletUseHyperion;
    }

    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getIdType() {
        return this.idType;
    }
}
