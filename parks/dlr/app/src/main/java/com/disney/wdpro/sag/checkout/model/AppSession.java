package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/AppSession;", "", "hmacHash", "", "sessionToken", "appClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHmacHash", "()Ljava/lang/String;", "getSessionToken", "getAppClientId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class AppSession {
    public static final int $stable = 0;

    @NotNull
    private final String appClientId;

    @NotNull
    private final String hmacHash;

    @NotNull
    private final String sessionToken;

    public AppSession(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "hmacHash");
        Intrinsics.checkNotNullParameter(str2, "sessionToken");
        Intrinsics.checkNotNullParameter(str3, "appClientId");
        this.hmacHash = str;
        this.sessionToken = str2;
        this.appClientId = str3;
    }

    public static /* synthetic */ AppSession copy$default(AppSession appSession, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appSession.hmacHash;
        }
        if ((i & 2) != 0) {
            str2 = appSession.sessionToken;
        }
        if ((i & 4) != 0) {
            str3 = appSession.appClientId;
        }
        return appSession.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHmacHash() {
        return this.hmacHash;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final AppSession copy(@NotNull String hmacHash, @NotNull String sessionToken, @NotNull String appClientId) {
        Intrinsics.checkNotNullParameter(hmacHash, "hmacHash");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(appClientId, "appClientId");
        return new AppSession(hmacHash, sessionToken, appClientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSession)) {
            return false;
        }
        AppSession appSession = (AppSession) other;
        return Intrinsics.areEqual(this.hmacHash, appSession.hmacHash) && Intrinsics.areEqual(this.sessionToken, appSession.sessionToken) && Intrinsics.areEqual(this.appClientId, appSession.appClientId);
    }

    @NotNull
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final String getHmacHash() {
        return this.hmacHash;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (((this.hmacHash.hashCode() * 31) + this.sessionToken.hashCode()) * 31) + this.appClientId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppSession(hmacHash=" + this.hmacHash + ", sessionToken=" + this.sessionToken + ", appClientId=" + this.appClientId + ")";
    }
}
