package com.disney.wdpro.paymentsui.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinancialSettingsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0017\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0011\u0010\u001d\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000eR\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u000eR\u0011\u0010%\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b$\u0010\u000eR\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b*\u0010\u000eR\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0013\u00102\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0013\u00104\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010-R\u0011\u00108\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u00109\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b9\u0010\u000eR\u0011\u0010;\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b:\u0010\u000e¨\u0006<"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "", "<init>", "()V", "", "", "financialSettings", "Ljava/util/Map;", "getFinancialSettings", "()Ljava/util/Map;", "setFinancialSettings", "(Ljava/util/Map;)V", "", "getFraudDeviceId", "()Z", "fraudDeviceId", "getPayOnFulfillment", "payOnFulfillment", "getPhoneNumberRequired", "phoneNumberRequired", "getStoredCvvRequired", "storedCvvRequired", "getGiftCardBackUpRequired", "giftCardBackUpRequired", "getCvvRequired", "cvvRequired", "getShowCardOnFile", "showCardOnFile", "getShowWallet", "showWallet", "", "getCreditWalletLimit", "()I", "creditWalletLimit", "getOneClickEligible", "oneClickEligible", "getShouldScanGiftCards", "shouldScanGiftCards", "", "getBarcodeTimeOut", "()D", "barcodeTimeOut", "getDvicEnabled", "dvicEnabled", "getMircoBlinkKey", "()Ljava/lang/String;", "mircoBlinkKey", "getFraudDeviceIdAppId", "fraudDeviceIdAppId", "getFraudDeviceIdAccountId", "fraudDeviceIdAccountId", "getFraudDeviceIdLogUrl", "fraudDeviceIdLogUrl", "", "getFraudDeviceIdWaitTime", "()J", "fraudDeviceIdWaitTime", "isDeviceIDEnabled", "getDisplayCountry", "displayCountry", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FinancialSettingsHelper {
    private Map<String, ? extends Object> financialSettings = MapsKt.emptyMap();

    public final Map<String, Object> getFinancialSettings() {
        return this.financialSettings;
    }

    public final void setFinancialSettings(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.financialSettings = map;
    }

    public final boolean getPayOnFulfillment() {
        Object obj = this.financialSettings.get("PAY_ON_FULFILLMENT");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getPhoneNumberRequired() {
        Object obj = this.financialSettings.get("visibleFields");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("phone") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getStoredCvvRequired() {
        Boolean bool = (Boolean) this.financialSettings.get("STORED_CARD_CVV_REQUIRED");
        return bool != null ? bool.booleanValue() : getCvvRequired();
    }

    public final boolean getGiftCardBackUpRequired() {
        Boolean bool = (Boolean) this.financialSettings.get("REQUIRE_BACKUP_FOR_GC");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getCvvRequired() {
        Object obj = this.financialSettings.get("visibleFields");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("securityCode") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getShowCardOnFile() {
        Boolean bool = (Boolean) this.financialSettings.get("OFFER_CARD_ON_FILE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getShowWallet() {
        Boolean bool = (Boolean) this.financialSettings.get("OFFER_WALLET");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int getCreditWalletLimit() {
        Double d = (Double) this.financialSettings.get("CC_WALLET_LIMIT");
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean getOneClickEligible() {
        Boolean bool = (Boolean) this.financialSettings.get("ONE_CLICK_PAY");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getShouldScanGiftCards() {
        Boolean bool = (Boolean) this.financialSettings.get("CAMERA_CAP_GIFT");
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final double getBarcodeTimeOut() {
        Double d = (Double) this.financialSettings.get("CAMERA_CAP_TIMEOUT");
        if (d != null) {
            return d.doubleValue();
        }
        return 15000.0d;
    }

    public final boolean getDvicEnabled() {
        Object obj = this.financialSettings.get("offeredApms");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("phone") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final String getMircoBlinkKey() {
        Object obj = this.financialSettings.get("MICROBLINK_KEY_AND");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    private final boolean getFraudDeviceId() {
        Boolean bool = (Boolean) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String getFraudDeviceIdAppId() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_APPID");
    }

    public final String getFraudDeviceIdAccountId() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_ACCTID");
    }

    public final String getFraudDeviceIdLogUrl() {
        return (String) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_URL");
    }

    public final long getFraudDeviceIdWaitTime() {
        Double d = (Double) this.financialSettings.get("FRD_DEVICE_INTELLIGENCE_MAX_WAIT");
        return (long) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean isDeviceIDEnabled() {
        return (!getFraudDeviceId() || getFraudDeviceIdAccountId() == null || getFraudDeviceIdLogUrl() == null) ? false : true;
    }

    public final boolean getDisplayCountry() {
        Boolean bool = (Boolean) this.financialSettings.get("ALWAYS_DISPLAY_COUNTRY");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
