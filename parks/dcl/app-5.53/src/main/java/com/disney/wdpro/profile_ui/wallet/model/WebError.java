package com.disney.wdpro.profile_ui.wallet.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0013R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/model/WebError;", "", "", "authCookieExpiredMessage", "walletTokenExpiredMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAuthCookieExpiredMessage", "setAuthCookieExpiredMessage", "(Ljava/lang/String;)V", "getWalletTokenExpiredMessage", "setWalletTokenExpiredMessage", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class WebError {

    @SerializedName("auth_cookie_expired")
    @Expose
    private String authCookieExpiredMessage;

    @SerializedName("wallet_token_expired")
    @Expose
    private String walletTokenExpiredMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public WebError() {
        String str = null;
        this(str, str, 3, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebError)) {
            return false;
        }
        WebError webError = (WebError) other;
        return Intrinsics.areEqual(this.authCookieExpiredMessage, webError.authCookieExpiredMessage) && Intrinsics.areEqual(this.walletTokenExpiredMessage, webError.walletTokenExpiredMessage);
    }

    public int hashCode() {
        String str = this.authCookieExpiredMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.walletTokenExpiredMessage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WebError(authCookieExpiredMessage=" + this.authCookieExpiredMessage + ", walletTokenExpiredMessage=" + this.walletTokenExpiredMessage + ")";
    }

    public WebError(String str, String str2) {
        this.authCookieExpiredMessage = str;
        this.walletTokenExpiredMessage = str2;
    }

    public /* synthetic */ WebError(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getAuthCookieExpiredMessage() {
        return this.authCookieExpiredMessage;
    }

    public final String getWalletTokenExpiredMessage() {
        return this.walletTokenExpiredMessage;
    }
}
