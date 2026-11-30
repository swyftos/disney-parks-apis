package com.disney.wdpro.profile_ui.wallet.rest;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/rest/WalletTokenResponse;", "", "<init>", "()V", "jwt", "", "getJwt", "()Ljava/lang/String;", "setJwt", "(Ljava/lang/String;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletTokenResponse {

    @SerializedName("jwt")
    @Nullable
    private String jwt;

    @Nullable
    public final String getJwt() {
        return this.jwt;
    }

    public final void setJwt(@Nullable String str) {
        this.jwt = str;
    }
}
