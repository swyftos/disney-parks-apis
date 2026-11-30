package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/PaymentFragmentDataWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sessionId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "clientId", "hmac", "authToken", "useLoader", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "nonDinePlanPrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "getClientId", "getHmac", "getAuthToken", "setAuthToken", "getUseLoader", "()Z", "getNonDinePlanPrice", "()I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentFragmentDataWrapper {
    public static final int $stable = 8;

    @NotNull
    private String authToken;

    @NotNull
    private final String clientId;

    @NotNull
    private final String hmac;
    private final int nonDinePlanPrice;

    @NotNull
    private String sessionId;
    private final boolean useLoader;

    public PaymentFragmentDataWrapper(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, int i) {
        Intrinsics.checkNotNullParameter(str, "sessionId");
        Intrinsics.checkNotNullParameter(str2, "clientId");
        Intrinsics.checkNotNullParameter(str3, "hmac");
        Intrinsics.checkNotNullParameter(str4, "authToken");
        this.sessionId = str;
        this.clientId = str2;
        this.hmac = str3;
        this.authToken = str4;
        this.useLoader = z;
        this.nonDinePlanPrice = i;
    }

    @NotNull
    public final String getAuthToken() {
        return this.authToken;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getHmac() {
        return this.hmac;
    }

    public final int getNonDinePlanPrice() {
        return this.nonDinePlanPrice;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean getUseLoader() {
        return this.useLoader;
    }

    public final void setAuthToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authToken = str;
    }

    public final void setSessionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionId = str;
    }

    public /* synthetic */ PaymentFragmentDataWrapper(String str, String str2, String str3, String str4, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? true : z, i);
    }
}
