package com.disney.wdpro.profile_ui.wallet.rest;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/WalletConfig;", "", "<init>", "()V", "tokenUrl", "", "getTokenUrl", "()Ljava/lang/String;", "setTokenUrl", "(Ljava/lang/String;)V", "startUrl", "getStartUrl", "setStartUrl", "walletApiKey", "getWalletApiKey", "setWalletApiKey", "walletUseHyperion", "", "getWalletUseHyperion", "()Z", "setWalletUseHyperion", "(Z)V", "paymentClientId", "getPaymentClientId", "setPaymentClientId", "idType", "getIdType", "setIdType", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletConfig {

    @NotNull
    private String tokenUrl = "";

    @NotNull
    private String startUrl = "";

    @NotNull
    private String walletApiKey = "";
    private boolean walletUseHyperion = true;

    @NotNull
    private String paymentClientId = "";

    @NotNull
    private String idType = "";

    @NotNull
    public final String getIdType() {
        return this.idType;
    }

    @NotNull
    public final String getPaymentClientId() {
        return this.paymentClientId;
    }

    @NotNull
    public final String getStartUrl() {
        return this.startUrl;
    }

    @NotNull
    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    @NotNull
    public final String getWalletApiKey() {
        return this.walletApiKey;
    }

    public final boolean getWalletUseHyperion() {
        return this.walletUseHyperion;
    }

    public final void setIdType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idType = str;
    }

    public final void setPaymentClientId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentClientId = str;
    }

    public final void setStartUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startUrl = str;
    }

    public final void setTokenUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tokenUrl = str;
    }

    public final void setWalletApiKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.walletApiKey = str;
    }

    public final void setWalletUseHyperion(boolean z) {
        this.walletUseHyperion = z;
    }
}
