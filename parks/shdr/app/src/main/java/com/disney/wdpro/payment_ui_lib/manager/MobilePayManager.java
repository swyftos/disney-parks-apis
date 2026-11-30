package com.disney.wdpro.payment_ui_lib.manager;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.unionpay.UPPayAssistEx;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R4\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001a\u0010\u0011\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010!\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001b¨\u0006$"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/manager/MobilePayManager;", "", "<init>", "()V", "AVAILABLE_MOBILE_PAYS", "", "", "kotlin.jvm.PlatformType", "", "Ljava/util/List;", PaymentConstants.IS_MOBILE_PAY_EXTRA, "", "paymentType", "Lcom/disney/wdpro/base_payment_lib/PaymentType;", "isSupportMobilePay", "context", "Landroid/content/Context;", "mobilePayImage", "", "getMobilePayImage$annotations", "getMobilePayImage", "()I", "mobilePayName", "getMobilePayName$annotations", "getMobilePayName", "mobilePaySeType", "getMobilePaySeType", "()Ljava/lang/String;", "checkMobilePaySEPayInfo", "", ActionFloatingViewItem.a, "Landroid/app/Activity;", "getMobilePayPaymentType", "brand", "getBrand", "getMobilePaySEPayInfo", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MobilePayManager {
    public static final MobilePayManager INSTANCE = new MobilePayManager();
    private static final List<String> AVAILABLE_MOBILE_PAYS = Arrays.asList("HUAWEI", PaymentConstants.BRAND_XIAOMI, "VIVO", "OPPO");

    private MobilePayManager() {
    }

    public static final void checkMobilePaySEPayInfo(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.payment_ui_lib.manager.MobilePayManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MobilePayManager.checkMobilePaySEPayInfo$lambda$0(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkMobilePaySEPayInfo$lambda$0(Activity activity) {
        MobilePayManager mobilePayManager = INSTANCE;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mobilePayManager.getMobilePaySEPayInfo(applicationContext);
    }

    private final String getBrand() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String upperCase = MANUFACTURER.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int getMobilePayImage() {
        String brand = INSTANCE.getBrand();
        switch (brand.hashCode()) {
            case -1706170181:
                if (brand.equals(PaymentConstants.BRAND_XIAOMI)) {
                    return R.drawable.mi_pay;
                }
                return 0;
            case 2432928:
                if (brand.equals("OPPO")) {
                    return R.drawable.oppo_pay;
                }
                return 0;
            case 2634924:
                if (brand.equals("VIVO")) {
                    return R.drawable.vivo_pay;
                }
                return 0;
            case 2141820391:
                if (brand.equals("HUAWEI")) {
                    return R.drawable.huawei_pay;
                }
                return 0;
            default:
                return 0;
        }
    }

    public static /* synthetic */ void getMobilePayImage$annotations() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int getMobilePayName() {
        String brand = INSTANCE.getBrand();
        switch (brand.hashCode()) {
            case -1706170181:
                if (brand.equals(PaymentConstants.BRAND_XIAOMI)) {
                    return R.string.mi_pay;
                }
                return 0;
            case 2432928:
                if (brand.equals("OPPO")) {
                    return R.string.oppo_pay;
                }
                return 0;
            case 2634924:
                if (brand.equals("VIVO")) {
                    return R.string.vivo_pay;
                }
                return 0;
            case 2141820391:
                if (brand.equals("HUAWEI")) {
                    return R.string.huawei_pay;
                }
                return 0;
            default:
                return 0;
        }
    }

    public static /* synthetic */ void getMobilePayName$annotations() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x004a A[RETURN] */
    public static final String getMobilePayPaymentType(PaymentType paymentType) {
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        String strName = paymentType.name();
        switch (INSTANCE.getBrand()) {
            case "XIAOMI":
                return PaymentConstants.XIAOMI_PAYMENT_TYPE;
            case "OPPO":
                return PaymentConstants.OPPO_PAYMENT_TYPE;
            case "VIVO":
                return PaymentConstants.VIVO_PAYMENT_TYPE;
            case "HUAWEI":
                return PaymentConstants.HUAWEI_PAYMENT_TYPE;
            default:
                return strName;
        }
    }

    private final void getMobilePaySEPayInfo(Context context) {
        try {
            UPPayAssistEx.getSEPayInfo(context, new MobilePayQuerySEPayInfoCallback(context));
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    public static final boolean isMobilePay(PaymentType paymentType) {
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        return PaymentType.MOBILE_PAY == paymentType;
    }

    public static final boolean isSupportMobilePay(Context context) {
        return AVAILABLE_MOBILE_PAYS.contains(INSTANCE.getBrand()) && !Intrinsics.areEqual(PaymentConstants.SE_TYPE_UNAVAILABLE, SharedPreferenceUtility.getString(context, PaymentConstants.MOBILE_PAY_SE_TYPE, PaymentConstants.SE_TYPE_UNAVAILABLE));
    }

    public final String getMobilePaySeType() {
        String brand = getBrand();
        switch (brand.hashCode()) {
            case -1706170181:
                return !brand.equals(PaymentConstants.BRAND_XIAOMI) ? PaymentConstants.SE_TYPE_UNAVAILABLE : PaymentConstants.SE_TYPE_XIAOMI;
            case 2432928:
                return !brand.equals("OPPO") ? PaymentConstants.SE_TYPE_UNAVAILABLE : PaymentConstants.SE_TYPE_OPPO;
            case 2634924:
                return !brand.equals("VIVO") ? PaymentConstants.SE_TYPE_UNAVAILABLE : PaymentConstants.SE_TYPE_VIVO;
            case 2141820391:
                return brand.equals("HUAWEI") ? PaymentConstants.SE_TYPE_HUAWEI : PaymentConstants.SE_TYPE_UNAVAILABLE;
            default:
                return PaymentConstants.SE_TYPE_UNAVAILABLE;
        }
    }
}
