package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModifyPaymentViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/ModifyPaymentSuccess;", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/ModifyPaymentViewState;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "formOnly", "hMacVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;ZLjava/lang/String;)V", "getSessionToken", "()Ljava/lang/String;", "getPaymentClient", "getAuthToken", "getHmac", "getUseLoader", "()Z", "getDisplayAsNested", "getDisplayStyle", "()Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "getFormOnly", "getHMacVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ModifyPaymentSuccess extends ModifyPaymentViewState {
    private final String authToken;
    private final boolean displayAsNested;
    private final PaymentDisplayType displayStyle;
    private final boolean formOnly;
    private final String hMacVersion;
    private final String hmac;
    private final String paymentClient;
    private final String sessionToken;
    private final boolean useLoader;

    public static /* synthetic */ ModifyPaymentSuccess copy$default(ModifyPaymentSuccess modifyPaymentSuccess, String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, boolean z3, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modifyPaymentSuccess.sessionToken;
        }
        if ((i & 2) != 0) {
            str2 = modifyPaymentSuccess.paymentClient;
        }
        if ((i & 4) != 0) {
            str3 = modifyPaymentSuccess.authToken;
        }
        if ((i & 8) != 0) {
            str4 = modifyPaymentSuccess.hmac;
        }
        if ((i & 16) != 0) {
            z = modifyPaymentSuccess.useLoader;
        }
        if ((i & 32) != 0) {
            z2 = modifyPaymentSuccess.displayAsNested;
        }
        if ((i & 64) != 0) {
            paymentDisplayType = modifyPaymentSuccess.displayStyle;
        }
        if ((i & 128) != 0) {
            z3 = modifyPaymentSuccess.formOnly;
        }
        if ((i & 256) != 0) {
            str5 = modifyPaymentSuccess.hMacVersion;
        }
        boolean z4 = z3;
        String str6 = str5;
        boolean z5 = z2;
        PaymentDisplayType paymentDisplayType2 = paymentDisplayType;
        boolean z6 = z;
        String str7 = str3;
        return modifyPaymentSuccess.copy(str, str2, str7, str4, z6, z5, paymentDisplayType2, z4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentClient() {
        return this.paymentClient;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHmac() {
        return this.hmac;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUseLoader() {
        return this.useLoader;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDisplayAsNested() {
        return this.displayAsNested;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PaymentDisplayType getDisplayStyle() {
        return this.displayStyle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFormOnly() {
        return this.formOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHMacVersion() {
        return this.hMacVersion;
    }

    public final ModifyPaymentSuccess copy(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, PaymentDisplayType displayStyle, boolean formOnly, String hMacVersion) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
        Intrinsics.checkNotNullParameter(hMacVersion, "hMacVersion");
        return new ModifyPaymentSuccess(sessionToken, paymentClient, authToken, hmac, useLoader, displayAsNested, displayStyle, formOnly, hMacVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifyPaymentSuccess)) {
            return false;
        }
        ModifyPaymentSuccess modifyPaymentSuccess = (ModifyPaymentSuccess) other;
        return Intrinsics.areEqual(this.sessionToken, modifyPaymentSuccess.sessionToken) && Intrinsics.areEqual(this.paymentClient, modifyPaymentSuccess.paymentClient) && Intrinsics.areEqual(this.authToken, modifyPaymentSuccess.authToken) && Intrinsics.areEqual(this.hmac, modifyPaymentSuccess.hmac) && this.useLoader == modifyPaymentSuccess.useLoader && this.displayAsNested == modifyPaymentSuccess.displayAsNested && this.displayStyle == modifyPaymentSuccess.displayStyle && this.formOnly == modifyPaymentSuccess.formOnly && Intrinsics.areEqual(this.hMacVersion, modifyPaymentSuccess.hMacVersion);
    }

    public int hashCode() {
        return (((((((((((((((this.sessionToken.hashCode() * 31) + this.paymentClient.hashCode()) * 31) + this.authToken.hashCode()) * 31) + this.hmac.hashCode()) * 31) + Boolean.hashCode(this.useLoader)) * 31) + Boolean.hashCode(this.displayAsNested)) * 31) + this.displayStyle.hashCode()) * 31) + Boolean.hashCode(this.formOnly)) * 31) + this.hMacVersion.hashCode();
    }

    public String toString() {
        return "ModifyPaymentSuccess(sessionToken=" + this.sessionToken + ", paymentClient=" + this.paymentClient + ", authToken=" + this.authToken + ", hmac=" + this.hmac + ", useLoader=" + this.useLoader + ", displayAsNested=" + this.displayAsNested + ", displayStyle=" + this.displayStyle + ", formOnly=" + this.formOnly + ", hMacVersion=" + this.hMacVersion + ")";
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final String getPaymentClient() {
        return this.paymentClient;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getHmac() {
        return this.hmac;
    }

    public final boolean getUseLoader() {
        return this.useLoader;
    }

    public final boolean getDisplayAsNested() {
        return this.displayAsNested;
    }

    public /* synthetic */ ModifyPaymentSuccess(String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, boolean z3, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? PaymentDisplayType.HYPERION : paymentDisplayType, (i & 128) != 0 ? true : z3, (i & 256) != 0 ? "1" : str5);
    }

    public final PaymentDisplayType getDisplayStyle() {
        return this.displayStyle;
    }

    public final boolean getFormOnly() {
        return this.formOnly;
    }

    public final String getHMacVersion() {
        return this.hMacVersion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifyPaymentSuccess(String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, boolean z3, String str5) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "sessionToken");
        Intrinsics.checkNotNullParameter(str2, "paymentClient");
        Intrinsics.checkNotNullParameter(str3, "authToken");
        Intrinsics.checkNotNullParameter(str4, "hmac");
        Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
        Intrinsics.checkNotNullParameter(str5, "hMacVersion");
        this.sessionToken = str;
        this.paymentClient = str2;
        this.authToken = str3;
        this.hmac = str4;
        this.useLoader = z;
        this.displayAsNested = z2;
        this.displayStyle = paymentDisplayType;
        this.formOnly = z3;
        this.hMacVersion = str5;
    }
}
