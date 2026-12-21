package D7;

import L7.EnumC1458s;
import L7.EnumC1459t;
import L7.EnumC1460u;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.v, reason: from toString */
/* JADX INFO: compiled from: PhotoGooglePlayBillingPurchaseProductTokenResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015R(\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010&\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010#\"\u0004\b$\u0010%R(\u0010+\u001a\u0004\u0018\u00010'2\b\u0010\u001d\u001a\u0004\u0018\u00010'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"LD7/v;", "", "", "googlePlayBillingPurchaseStateValue", "googlePlayBillingConsumptionStateValue", "googlePlayBillingAcknowledgementStateValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getGooglePlayBillingPurchaseStateValue", "setGooglePlayBillingPurchaseStateValue", "(Ljava/lang/String;)V", "b", "getGooglePlayBillingConsumptionStateValue", "setGooglePlayBillingConsumptionStateValue", "c", "getGooglePlayBillingAcknowledgementStateValue", "setGooglePlayBillingAcknowledgementStateValue", "LL7/u;", "value", "()LL7/u;", "setPurchaseState", "(LL7/u;)V", "purchaseState", "LL7/t;", "()LL7/t;", "setConsumptionState", "(LL7/t;)V", "consumptionState", "LL7/s;", "()LL7/s;", "setAcknowledgementState", "(LL7/s;)V", "acknowledgementState", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoGooglePlayBillingPurchaseProductTokenResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("purchaseState")
    private String googlePlayBillingPurchaseStateValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("consumptionState")
    private String googlePlayBillingConsumptionStateValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("acknowledgementState")
    private String googlePlayBillingAcknowledgementStateValue;

    public PhotoGooglePlayBillingPurchaseProductTokenResponse() {
        this(null, null, null, 7, null);
    }

    public final EnumC1458s a() {
        for (EnumC1458s enumC1458s : EnumC1458s.values()) {
            if (C4448t.a(enumC1458s.getValue(), this.googlePlayBillingAcknowledgementStateValue)) {
                return enumC1458s;
            }
        }
        return null;
    }

    public final EnumC1459t b() {
        for (EnumC1459t enumC1459t : EnumC1459t.values()) {
            if (C4448t.a(enumC1459t.getValue(), this.googlePlayBillingConsumptionStateValue)) {
                return enumC1459t;
            }
        }
        return null;
    }

    public final EnumC1460u c() {
        for (EnumC1460u enumC1460u : EnumC1460u.values()) {
            if (C4448t.a(enumC1460u.getValue(), this.googlePlayBillingPurchaseStateValue)) {
                return enumC1460u;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGooglePlayBillingPurchaseProductTokenResponse)) {
            return false;
        }
        PhotoGooglePlayBillingPurchaseProductTokenResponse photoGooglePlayBillingPurchaseProductTokenResponse = (PhotoGooglePlayBillingPurchaseProductTokenResponse) other;
        return C4448t.a(this.googlePlayBillingPurchaseStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingPurchaseStateValue) && C4448t.a(this.googlePlayBillingConsumptionStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingConsumptionStateValue) && C4448t.a(this.googlePlayBillingAcknowledgementStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingAcknowledgementStateValue);
    }

    public int hashCode() {
        String str = this.googlePlayBillingPurchaseStateValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.googlePlayBillingConsumptionStateValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.googlePlayBillingAcknowledgementStateValue;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PhotoGooglePlayBillingPurchaseProductTokenResponse(googlePlayBillingPurchaseStateValue=" + this.googlePlayBillingPurchaseStateValue + ", googlePlayBillingConsumptionStateValue=" + this.googlePlayBillingConsumptionStateValue + ", googlePlayBillingAcknowledgementStateValue=" + this.googlePlayBillingAcknowledgementStateValue + ")";
    }

    public PhotoGooglePlayBillingPurchaseProductTokenResponse(String str, String str2, String str3) {
        this.googlePlayBillingPurchaseStateValue = str;
        this.googlePlayBillingConsumptionStateValue = str2;
        this.googlePlayBillingAcknowledgementStateValue = str3;
    }

    public /* synthetic */ PhotoGooglePlayBillingPurchaseProductTokenResponse(String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
