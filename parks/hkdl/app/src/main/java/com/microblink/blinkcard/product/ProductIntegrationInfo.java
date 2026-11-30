package com.microblink.blinkcard.product;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Keep;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import java.util.Locale;
import xg0.l4;
import xg0.n0;
import xg0.q3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Keep
public final class ProductIntegrationInfo {
    private static ProductIntegrationInfo instance;
    private final String applicationId;
    private final String deviceName;
    private final String licenseId;
    private final String licensee;
    private final String osVersion;
    private final String packageName;
    private final String platform = "ANDROID";
    private final String product;
    private final String productVersion;
    private final String userId;

    private ProductIntegrationInfo(Context context) {
        this.userId = q3.a(context);
        n0 n0VarB = NativeLibraryInfo.b();
        this.product = l4.a(n0VarB.a);
        this.productVersion = n0VarB.b;
        this.osVersion = Build.VERSION.RELEASE;
        this.deviceName = buildDeviceName();
        this.licenseId = RightsManager.a();
        this.licensee = RightsManager.b();
        this.applicationId = RightsManager.e()[0];
        this.packageName = context.getPackageName();
    }

    private static String buildDeviceName() {
        String str = Build.MANUFACTURER;
        String upperCase = MMEConstants.EMPTY;
        String upperCase2 = str == null ? MMEConstants.EMPTY : str.toUpperCase(Locale.US);
        String str2 = Build.MODEL;
        if (str2 != null) {
            upperCase = str2.toUpperCase(Locale.US);
        }
        return upperCase2 + " - " + upperCase;
    }

    public static final ProductIntegrationInfo getProductIntegrationInfo(Context context) {
        if (instance == null) {
            instance = new ProductIntegrationInfo(context);
        }
        return instance;
    }

    public String getApplicationID() {
        return this.applicationId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getLicenseId() {
        return this.licenseId;
    }

    public String getLicensee() {
        return this.licensee;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPlatform() {
        return "ANDROID";
    }

    public String getProduct() {
        return this.product;
    }

    public String getProductVersion() {
        return this.productVersion;
    }

    public String getUserId() {
        return this.userId;
    }
}
