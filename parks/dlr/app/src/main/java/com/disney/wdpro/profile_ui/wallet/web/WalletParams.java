package com.disney.wdpro.profile_ui.wallet.web;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/web/WalletParams;", "", "<init>", "()V", "AUTH_COOKIE_EXPIRED", "", "WALLET_TOKEN_EXPIRED", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletParams {

    @NotNull
    public static final String AUTH_COOKIE_EXPIRED = "auth_cookie_expired";

    @NotNull
    public static final WalletParams INSTANCE = new WalletParams();

    @NotNull
    public static final String WALLET_TOKEN_EXPIRED = "wallet_token_expired";

    private WalletParams() {
    }
}
