package com.disney.wdpro.profile_ui.wallet.model;

import com.disney.wdpro.profile_ui.wallet.web.WalletParams;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/model/WebError;", "", "authCookieExpiredMessage", "", "walletTokenExpiredMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAuthCookieExpiredMessage", "()Ljava/lang/String;", "setAuthCookieExpiredMessage", "(Ljava/lang/String;)V", "getWalletTokenExpiredMessage", "setWalletTokenExpiredMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WebError {

    @SerializedName(WalletParams.AUTH_COOKIE_EXPIRED)
    @Expose
    @Nullable
    private String authCookieExpiredMessage;

    @SerializedName(WalletParams.WALLET_TOKEN_EXPIRED)
    @Expose
    @Nullable
    private String walletTokenExpiredMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public WebError() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ WebError copy$default(WebError webError, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webError.authCookieExpiredMessage;
        }
        if ((i & 2) != 0) {
            str2 = webError.walletTokenExpiredMessage;
        }
        return webError.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthCookieExpiredMessage() {
        return this.authCookieExpiredMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWalletTokenExpiredMessage() {
        return this.walletTokenExpiredMessage;
    }

    @NotNull
    public final WebError copy(@Nullable String authCookieExpiredMessage, @Nullable String walletTokenExpiredMessage) {
        return new WebError(authCookieExpiredMessage, walletTokenExpiredMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebError)) {
            return false;
        }
        WebError webError = (WebError) other;
        return Intrinsics.areEqual(this.authCookieExpiredMessage, webError.authCookieExpiredMessage) && Intrinsics.areEqual(this.walletTokenExpiredMessage, webError.walletTokenExpiredMessage);
    }

    @Nullable
    public final String getAuthCookieExpiredMessage() {
        return this.authCookieExpiredMessage;
    }

    @Nullable
    public final String getWalletTokenExpiredMessage() {
        return this.walletTokenExpiredMessage;
    }

    public int hashCode() {
        String str = this.authCookieExpiredMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.walletTokenExpiredMessage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAuthCookieExpiredMessage(@Nullable String str) {
        this.authCookieExpiredMessage = str;
    }

    public final void setWalletTokenExpiredMessage(@Nullable String str) {
        this.walletTokenExpiredMessage = str;
    }

    @NotNull
    public String toString() {
        return "WebError(authCookieExpiredMessage=" + this.authCookieExpiredMessage + ", walletTokenExpiredMessage=" + this.walletTokenExpiredMessage + ")";
    }

    public WebError(@Nullable String str, @Nullable String str2) {
        this.authCookieExpiredMessage = str;
        this.walletTokenExpiredMessage = str2;
    }

    public /* synthetic */ WebError(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
