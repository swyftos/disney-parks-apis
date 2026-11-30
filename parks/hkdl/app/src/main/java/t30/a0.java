package t30;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\u001a\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR\u0011\u0010\u001c\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0011\u0010\u001e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0011\u0010\"\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000eR\u0011\u0010$\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000eR\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0011\u0010,\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0011\u0010.\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b-\u0010\u000eR\u0011\u00100\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b/\u0010\u000eR\u0011\u00104\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0011\u00106\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b5\u0010\u000eR\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0013\u0010:\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u0013\u0010<\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u0015R\u0013\u0010>\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u0015R\u0011\u0010B\u001a\u00020?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0011\u0010D\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bC\u0010\u000eR\u0011\u0010F\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bE\u0010\u000e¨\u0006G"}, d2 = {"Lt30/a0;", "", "<init>", "()V", "", "", "financialSettings", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "setFinancialSettings", "(Ljava/util/Map;)V", "", "g", "()Z", "fraudDeviceId", "p", "payOnFulfillment", "q", "phoneNumberRequired", "y", "()Ljava/lang/String;", "walletApiKey", "v", "storedCvvRequired", "x", "storedSvCodeRequired", "w", "storedGcEanRequired", "l", "giftCardBackUpRequired", "c", "cvvRequired", "t", "showCardOnFile", "u", "showWallet", "", "b", "()I", "creditWalletLimit", "r", "rewardsWalletLimit", "m", "giftWalletLimit", "o", "oneClickEligible", "s", "shouldScanGiftCards", "", "a", "()D", "barcodeTimeOut", "e", "dvicEnabled", "n", "mircoBlinkKey", "i", "fraudDeviceIdAppId", "h", "fraudDeviceIdAccountId", "j", "fraudDeviceIdLogUrl", "", "k", "()J", "fraudDeviceIdWaitTime", "z", "isDeviceIDEnabled", "d", "displayCountry", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    private Map<String, ? extends Object> financialSettings = MapsKt.emptyMap();

    private final boolean g() {
        Boolean bool = (Boolean) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final double a() {
        Double d = (Double) this.financialSettings.get("CAMERA_CAP_TIMEOUT");
        if (d != null) {
            return d.doubleValue();
        }
        return 15000.0d;
    }

    public final int b() {
        Double d = (Double) this.financialSettings.get("CC_WALLET_LIMIT");
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean c() {
        Object obj = this.financialSettings.get("visibleFields");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("securityCode") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean d() {
        Boolean bool = (Boolean) this.financialSettings.get("ALWAYS_DISPLAY_COUNTRY");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean e() {
        Object obj = this.financialSettings.get("offeredApms");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("dvic") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Map<String, Object> f() {
        return this.financialSettings;
    }

    public final String h() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_ACCTID");
    }

    public final String i() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_APPID");
    }

    public final String j() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_URL");
    }

    public final long k() {
        Double d = (Double) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_MAX_WAIT");
        return (long) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean l() {
        Boolean bool = (Boolean) this.financialSettings.get("REQUIRE_BACKUP_FOR_GC");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int m() {
        Double d = (Double) this.financialSettings.get("GC_WALLET_LIMIT");
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    public final String n() {
        Object obj = this.financialSettings.get("MICROBLINK_KEY_AND");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final boolean o() {
        Boolean bool = (Boolean) this.financialSettings.get("ONE_CLICK_PAY");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean p() {
        Object obj = this.financialSettings.get("PAY_ON_FULFILLMENT");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean q() {
        Object obj = this.financialSettings.get("visibleFields");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("phone") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final int r() {
        Double d = (Double) this.financialSettings.get("RC_WALLET_LIMIT");
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean s() {
        Boolean bool = (Boolean) this.financialSettings.get("CAMERA_CAP_GIFT");
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean t() {
        Boolean bool = (Boolean) this.financialSettings.get("OFFER_CARD_ON_FILE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean u() {
        Boolean bool = (Boolean) this.financialSettings.get("OFFER_WALLET");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean v() {
        Boolean bool = (Boolean) this.financialSettings.get("STORED_CARD_CVV_REQUIRED");
        return bool != null ? bool.booleanValue() : c();
    }

    public final boolean w() {
        Boolean bool = (Boolean) this.financialSettings.get("STORED_GC_EAN_REQUIRED");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean x() {
        Boolean bool = (Boolean) this.financialSettings.get("STORED_RC_SECURITY_CODE_REQUIRED");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String y() {
        Object obj = this.financialSettings.get("WALLET_API_KEY");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final boolean z() {
        return (!g() || h() == null || j() == null) ? false : true;
    }
}
