package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR\u0011\u0010\u001a\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0011\u0010\u001c\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0011\u0010\u001e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000eR\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000eR\u0011\u0010\"\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000eR\u0011\u0010$\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b%\u0010\u000eR\u0011\u0010&\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b'\u0010\u000eR\u0011\u0010(\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b)\u0010\u000eR\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0011\u00100\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0011\u00102\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000eR\u0011\u00104\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b5\u0010\u000eR\u0011\u00106\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000eR\u0011\u0010<\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b=\u0010\u0013R\u0014\u0010>\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u000eR\u0013\u0010@\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bA\u0010\u0013R\u0013\u0010B\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bC\u0010\u0013R\u0013\u0010D\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\bE\u0010\u0013R\u0011\u0010F\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bJ\u0010\u000eR\u0011\u0010K\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bL\u0010\u000e¨\u0006M"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "", "<init>", "()V", "financialSettings", "", "", "getFinancialSettings", "()Ljava/util/Map;", "setFinancialSettings", "(Ljava/util/Map;)V", "payOnFulfillment", "", "getPayOnFulfillment", "()Z", "phoneNumberRequired", "getPhoneNumberRequired", "walletApiKey", "getWalletApiKey", "()Ljava/lang/String;", "sessionType", "getSessionType", "requireRewardsSecurityCode", "getRequireRewardsSecurityCode", "giftCardEanRequired", "getGiftCardEanRequired", "storedCvvRequired", "getStoredCvvRequired", "storedSvCodeRequired", "getStoredSvCodeRequired", "storedGcEanRequired", "getStoredGcEanRequired", "giftCardBackUpRequired", "getGiftCardBackUpRequired", "cvvRequired", "getCvvRequired", "showCardOnFile", "getShowCardOnFile", "showWallet", "getShowWallet", "closeSessionOnSuccess", "getCloseSessionOnSuccess", "creditWalletLimit", "", "getCreditWalletLimit", "()I", "rewardsWalletLimit", "getRewardsWalletLimit", "giftWalletLimit", "getGiftWalletLimit", "oneClickEligible", "getOneClickEligible", "shouldScanGiftCards", "getShouldScanGiftCards", "barcodeTimeOut", "", "getBarcodeTimeOut", "()D", "dvicEnabled", "getDvicEnabled", "mircoBlinkKey", "getMircoBlinkKey", "fraudDeviceId", "getFraudDeviceId", "fraudDeviceIdAppId", "getFraudDeviceIdAppId", "fraudDeviceIdAccountId", "getFraudDeviceIdAccountId", "fraudDeviceIdLogUrl", "getFraudDeviceIdLogUrl", "fraudDeviceIdWaitTime", "", "getFraudDeviceIdWaitTime", "()J", "isDeviceIDEnabled", "displayCountry", "getDisplayCountry", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FinancialSettingsHelper {

    @NotNull
    private Map<String, ? extends Object> financialSettings = MapsKt.emptyMap();

    private final boolean getFraudDeviceId() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.FRD_DEVICE_INTELLIGENCE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final double getBarcodeTimeOut() {
        Double d = (Double) this.financialSettings.get(FinancialSettingsHelperKt.CAMERA_CAP_TIMEOUT);
        if (d != null) {
            return d.doubleValue();
        }
        return 15000.0d;
    }

    public final boolean getCloseSessionOnSuccess() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.CLOSE_SESSION_ON_SUCCESS);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final int getCreditWalletLimit() {
        Double d = (Double) this.financialSettings.get(FinancialSettingsHelperKt.CC_WALLET_LIMIT);
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean getCvvRequired() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.VISIBLE_FIELDS);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("securityCode") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getDisplayCountry() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.ALWAYS_DISPLAY_COUNTRY);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getDvicEnabled() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.OFFER_APMS);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(FinancialSettingsHelperKt.DVIC) : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @NotNull
    public final Map<String, Object> getFinancialSettings() {
        return this.financialSettings;
    }

    @Nullable
    public final String getFraudDeviceIdAccountId() {
        return (String) this.financialSettings.get(FinancialSettingsHelperKt.FRD_DEVICE_INTELLIGENCE_ACCTID);
    }

    @Nullable
    public final String getFraudDeviceIdAppId() {
        return (String) this.financialSettings.get(FinancialSettingsHelperKt.FRD_DEVICE_INTELLIGENCE_APPID);
    }

    @Nullable
    public final String getFraudDeviceIdLogUrl() {
        return (String) this.financialSettings.get(FinancialSettingsHelperKt.FRD_DEVICE_INTELLIGENCE_URL);
    }

    public final long getFraudDeviceIdWaitTime() {
        Double d = (Double) this.financialSettings.get(FinancialSettingsHelperKt.FRD_DEVICE_INTELLIGENCE_MAX_WAIT);
        return (long) (d != null ? d.doubleValue() : 0.0d);
    }

    public final boolean getGiftCardBackUpRequired() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.REQUIRE_BACKUP_FOR_GC);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getGiftCardEanRequired() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.REQUIRE_GIFT_CARD_EAN);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final int getGiftWalletLimit() {
        Double d = (Double) this.financialSettings.get(FinancialSettingsHelperKt.GC_WALLET_LIMIT);
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    @NotNull
    public final String getMircoBlinkKey() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.MICRO_BLINK_KEY);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final boolean getOneClickEligible() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.ONE_CLICK_PAY);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getPayOnFulfillment() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.PAY_ON_FULFILLMENT);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getPhoneNumberRequired() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.VISIBLE_FIELDS);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(FinancialSettingsHelperKt.PHONE) : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getRequireRewardsSecurityCode() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.REQUIRE_REWARDS_CARD_SECURITY_CODE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final int getRewardsWalletLimit() {
        Double d = (Double) this.financialSettings.get(FinancialSettingsHelperKt.RC_WALLET_LIMIT);
        return (int) (d != null ? d.doubleValue() : 0.0d);
    }

    @NotNull
    public final String getSessionType() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.SESS_TYP);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final boolean getShouldScanGiftCards() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.CAMERA_CAP_GIFT);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getShowCardOnFile() {
        Boolean bool = (Boolean) this.financialSettings.get(PaymentsConstants.SHOW_CARD_ON_FILE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getShowWallet() {
        Boolean bool = (Boolean) this.financialSettings.get(PaymentsConstants.SHOW_WALLET);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getStoredCvvRequired() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.STORED_CARD_CVV_REQUIRED);
        return bool != null ? bool.booleanValue() : getCvvRequired();
    }

    public final boolean getStoredGcEanRequired() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.STORED_GC_EAN_REQUIRED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getStoredSvCodeRequired() {
        Boolean bool = (Boolean) this.financialSettings.get(FinancialSettingsHelperKt.STORED_SV_CODE_REQUIRED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getWalletApiKey() {
        Object obj = this.financialSettings.get(FinancialSettingsHelperKt.WALLET_API_KEY);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final boolean isDeviceIDEnabled() {
        return (!getFraudDeviceId() || getFraudDeviceIdAccountId() == null || getFraudDeviceIdLogUrl() == null) ? false : true;
    }

    public final void setFinancialSettings(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.financialSettings = map;
    }
}
