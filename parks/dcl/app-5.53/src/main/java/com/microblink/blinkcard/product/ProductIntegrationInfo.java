package com.microblink.blinkcard.product;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Keep;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.secured.IIllIIlllI;
import com.microblink.blinkcard.secured.lIllIIIIIl;
import com.microblink.blinkcard.secured.llIIlIlIlI;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
        this.userId = lIllIIIIIl.llIIlIlIIl(context);
        IIllIIlllI iIllIIlllIIllIIIllII = NativeLibraryInfo.IllIIIllII();
        this.product = llIIlIlIlI.llIIlIlIIl(iIllIIlllIIllIIIllII.llIIlIlIIl);
        this.productVersion = iIllIIlllIIllIIIllII.IlIllIlIIl;
        this.osVersion = Build.VERSION.RELEASE;
        this.deviceName = buildDeviceName();
        this.licenseId = RightsManager.IlIllIlIIl();
        this.licensee = RightsManager.IllIIIllII();
        this.applicationId = RightsManager.llIIlIlIIl()[0];
        this.packageName = context.getPackageName();
    }

    private static String buildDeviceName() {
        String str = Build.MANUFACTURER;
        String upperCase = str == null ? "" : str.toUpperCase(Locale.US);
        String str2 = Build.MODEL;
        return upperCase + " - " + (str2 != null ? str2.toUpperCase(Locale.US) : "");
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
