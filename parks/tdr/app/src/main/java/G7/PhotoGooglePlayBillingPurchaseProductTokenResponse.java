package G7;

import O7.EnumC0726s;
import O7.EnumC0727t;
import O7.EnumC0728u;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.v, reason: from toString */
/* JADX INFO: compiled from: PhotoGooglePlayBillingPurchaseProductTokenResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015R(\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010&\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010#\"\u0004\b$\u0010%R(\u0010+\u001a\u0004\u0018\u00010'2\b\u0010\u001d\u001a\u0004\u0018\u00010'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"LG7/v;", "", "", "googlePlayBillingPurchaseStateValue", "googlePlayBillingConsumptionStateValue", "googlePlayBillingAcknowledgementStateValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getGooglePlayBillingPurchaseStateValue", "setGooglePlayBillingPurchaseStateValue", "(Ljava/lang/String;)V", "b", "getGooglePlayBillingConsumptionStateValue", "setGooglePlayBillingConsumptionStateValue", "c", "getGooglePlayBillingAcknowledgementStateValue", "setGooglePlayBillingAcknowledgementStateValue", "LO7/u;", "value", "()LO7/u;", "setPurchaseState", "(LO7/u;)V", "purchaseState", "LO7/t;", "()LO7/t;", "setConsumptionState", "(LO7/t;)V", "consumptionState", "LO7/s;", "()LO7/s;", "setAcknowledgementState", "(LO7/s;)V", "acknowledgementState", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoGooglePlayBillingPurchaseProductTokenResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("purchaseState")
    private String googlePlayBillingPurchaseStateValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("consumptionState")
    private String googlePlayBillingConsumptionStateValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("acknowledgementState")
    private String googlePlayBillingAcknowledgementStateValue;

    public PhotoGooglePlayBillingPurchaseProductTokenResponse() {
        this(null, null, null, 7, null);
    }

    public final EnumC0726s a() {
        for (EnumC0726s enumC0726s : EnumC0726s.values()) {
            if (kotlin.jvm.internal.t.a(enumC0726s.getValue(), this.googlePlayBillingAcknowledgementStateValue)) {
                return enumC0726s;
            }
        }
        return null;
    }

    public final EnumC0727t b() {
        for (EnumC0727t enumC0727t : EnumC0727t.values()) {
            if (kotlin.jvm.internal.t.a(enumC0727t.getValue(), this.googlePlayBillingConsumptionStateValue)) {
                return enumC0727t;
            }
        }
        return null;
    }

    public final EnumC0728u c() {
        for (EnumC0728u enumC0728u : EnumC0728u.values()) {
            if (kotlin.jvm.internal.t.a(enumC0728u.getValue(), this.googlePlayBillingPurchaseStateValue)) {
                return enumC0728u;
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
        return kotlin.jvm.internal.t.a(this.googlePlayBillingPurchaseStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingPurchaseStateValue) && kotlin.jvm.internal.t.a(this.googlePlayBillingConsumptionStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingConsumptionStateValue) && kotlin.jvm.internal.t.a(this.googlePlayBillingAcknowledgementStateValue, photoGooglePlayBillingPurchaseProductTokenResponse.googlePlayBillingAcknowledgementStateValue);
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

    public /* synthetic */ PhotoGooglePlayBillingPurchaseProductTokenResponse(String str, String str2, String str3, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
