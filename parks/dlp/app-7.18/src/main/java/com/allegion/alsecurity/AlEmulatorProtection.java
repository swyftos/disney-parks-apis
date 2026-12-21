package com.allegion.alsecurity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import ch.qos.logback.core.CoreConstants;
import com.allegion.alsecurity.enums.AlEmulatorProperty;
import com.contentsquare.android.error.analysis.crash.CrashDataUploader;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 M2\u00020\u0001:\u0002MNB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ!\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001fJ\u0006\u0010(\u001a\u00020\u001fJ\u0006\u0010)\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020\u001fJ\u0006\u0010+\u001a\u00020\u001fJ\u0006\u0010,\u001a\u00020\u001fJ\u0006\u0010-\u001a\u00020\u001fJ\u0006\u0010.\u001a\u00020\u001fJ\u000e\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u0007J\u0006\u00101\u001a\u00020\u001fJ\u0006\u00102\u001a\u00020\u001fJ\u0006\u00103\u001a\u00020\u001fJ\u0006\u00104\u001a\u00020\u001fJ\u0006\u00105\u001a\u00020\u001fJ\u0006\u00106\u001a\u00020\u001fJ\u0006\u00107\u001a\u00020\u001fJ\u0006\u00108\u001a\u00020\u001fJ\u0006\u00109\u001a\u00020\u001fJ\u0014\u0010:\u001a\u00020\u001f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070<J\u0006\u0010=\u001a\u00020\u001fJ\u0019\u0010>\u001a\u00020\u001f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006¢\u0006\u0002\u0010@J\u0006\u0010A\u001a\u00020\u001fJ\u0010\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DJ\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070FJ\u0018\u0010G\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0007J\u000e\u0010I\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\u000fJ\u0010\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020\u0007H\u0002R\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001c\u0010\tR\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/allegion/alsecurity/AlEmulatorProtection;", "", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "(Landroid/content/Context;)V", "ANDY_FILES", "", "", "getANDY_FILES", "()[Ljava/lang/String;", "[Ljava/lang/String;", "GENY_FILES", "getGENY_FILES", "IP", "MIN_PROPERTIES_THRESHOLD", "", "NOX_FILES", "getNOX_FILES", "PIPES", "getPIPES", "PROPERTIES", "Lcom/allegion/alsecurity/enums/AlEmulatorProperty;", "getPROPERTIES", "()[Lcom/allegion/alsecurity/enums/AlEmulatorProperty;", "[Lcom/allegion/alsecurity/enums/AlEmulatorProperty;", "QEMU_DRIVERS", "getQEMU_DRIVERS", "X86_FILES", "getX86_FILES", "mContext", "checkAdvanced", "", "checkBasic", "checkFiles", "targets", LiveUpdateRequest.TYPE, "([Ljava/lang/String;Ljava/lang/String;)Z", "checkFingerPrintAndGPhoneModel", "checkForAndyAndNOXFiles", "checkForBootLoaderAndBrand", "checkForFingerPrint", "checkForFingerPrintAndModel", "checkForGPhone64Model", "checkForGoogleFingerPrintFormat", "checkForGoogleManufacture", "checkForGoogleSdkAndDroid4X", "checkForHardware", "checkForKnownQemuDriver", "driverData", "checkForManufacture", "checkForManufactureAndHardware", "checkForModel", "checkForMultipleFiles", "checkForNox", "checkForNoxAndBrand", "checkForProduct", "checkForSDKGPhone", "checkIpPropsAndFiles", "checkPackageName", "packageList", "", "checkQEmuDrivers", "checkQEmuProps", "propertiesArray", "([Lcom/allegion/alsecurity/enums/AlEmulatorProperty;)Z", "detect", "", "emulatorDetectorListener", "Lcom/allegion/alsecurity/AlEmulatorProtection$EmulatorDetectorListener;", "getListOfEmulatorPackages", "Ljava/util/ArrayList;", "getProp", "property", "isFoundPropertiesExceedThreshold", "foundProperties", "printLog", "str", "Companion", "EmulatorDetectorListener", "AlSecurity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlEmulatorProtection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlEmulatorProtection.kt\ncom/allegion/alsecurity/AlEmulatorProtection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
public final class AlEmulatorProtection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Context mContext;

    @NotNull
    private final String[] GENY_FILES = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};

    @NotNull
    private final String[] QEMU_DRIVERS = {"goldfish"};

    @NotNull
    private final String[] PIPES = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    @NotNull
    private final String[] X86_FILES = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};

    @NotNull
    private final String[] ANDY_FILES = {"fstab.andy", "ueventd.andy.rc"};

    @NotNull
    private final String[] NOX_FILES = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc"};

    @NotNull
    private final AlEmulatorProperty[] PROPERTIES = {new AlEmulatorProperty("init.svc.qemud", null), new AlEmulatorProperty("init.svc.qemu-props", null), new AlEmulatorProperty("qemu.hw.mainkeys", null), new AlEmulatorProperty("qemu.sf.fake_camera", null), new AlEmulatorProperty("qemu.sf.lcd_density", null), new AlEmulatorProperty("ro.bootloader", "unknown"), new AlEmulatorProperty("ro.bootmode", "unknown"), new AlEmulatorProperty("ro.hardware", "goldfish"), new AlEmulatorProperty("ro.kernel.android.qemud", null), new AlEmulatorProperty("ro.kernel.qemu.gles", null), new AlEmulatorProperty("ro.kernel.qemu", CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION), new AlEmulatorProperty("ro.product.device", "generic"), new AlEmulatorProperty("ro.product.model", "sdk"), new AlEmulatorProperty("ro.product.name", "sdk"), new AlEmulatorProperty("ro.serialno", null)};

    @NotNull
    private final String IP = "10.0.2.15";
    private final int MIN_PROPERTIES_THRESHOLD = 5;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/allegion/alsecurity/AlEmulatorProtection$EmulatorDetectorListener;", "", "onResult", "", "isEmulator", "", "AlSecurity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface EmulatorDetectorListener {
        void onResult(boolean isEmulator);
    }

    public AlEmulatorProtection(@Nullable Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        this.mContext = context;
    }

    @NotNull
    public final String[] getGENY_FILES() {
        return this.GENY_FILES;
    }

    @NotNull
    public final String[] getQEMU_DRIVERS() {
        return this.QEMU_DRIVERS;
    }

    @NotNull
    public final String[] getPIPES() {
        return this.PIPES;
    }

    @NotNull
    public final String[] getX86_FILES() {
        return this.X86_FILES;
    }

    @NotNull
    public final String[] getANDY_FILES() {
        return this.ANDY_FILES;
    }

    @NotNull
    public final String[] getNOX_FILES() {
        return this.NOX_FILES;
    }

    @NotNull
    public final AlEmulatorProperty[] getPROPERTIES() {
        return this.PROPERTIES;
    }

    public final void detect(@Nullable EmulatorDetectorListener emulatorDetectorListener) {
        boolean zDetect = detect();
        printLog("This System is Emulator: " + zDetect);
        if (emulatorDetectorListener != null) {
            emulatorDetectorListener.onResult(zDetect);
        }
    }

    public final boolean detect() {
        boolean zCheckBasic = checkBasic();
        printLog("Check basic " + zCheckBasic);
        if (!zCheckBasic) {
            zCheckBasic = checkAdvanced();
            printLog("Check Advanced " + zCheckBasic);
        }
        if (!zCheckBasic) {
            zCheckBasic = checkPackageName(getListOfEmulatorPackages());
            printLog("Check Package Name " + zCheckBasic);
        }
        if (zCheckBasic) {
            printLog(INSTANCE.getDeviceInfo());
        }
        return zCheckBasic;
    }

    public final boolean checkForFingerPrintAndModel() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (!StringsKt.startsWith$default(str, "google/sdk_gphone_", false, 2, (Object) null)) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        return StringsKt.endsWith$default(str, ":user/release-keys", false, 2, (Object) null) && checkForSDKGPhone();
    }

    public final boolean checkForSDKGPhone() {
        String str = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(str, "PRODUCT");
        if (!StringsKt.startsWith$default(str, "sdk_gphone_", false, 2, (Object) null)) {
            return false;
        }
        String str2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        return StringsKt.startsWith$default(str2, "sdk_gphone_", false, 2, (Object) null);
    }

    public final boolean checkForGoogleFingerPrintFormat() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (!StringsKt.startsWith$default(str, "google/sdk_gphone64_", false, 2, (Object) null)) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (!StringsKt.endsWith$default(str, ":userdebug/dev-keys", false, 2, (Object) null)) {
            Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
            if (!StringsKt.endsWith$default(str, ":user/release-keys", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkForGPhone64Model() {
        String str = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(str, "PRODUCT");
        if (!StringsKt.startsWith$default(str, "sdk_gphone64_", false, 2, (Object) null)) {
            return false;
        }
        String str2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        return StringsKt.startsWith$default(str2, "sdk_gphone64_", false, 2, (Object) null);
    }

    public final boolean checkForGoogleManufacture() {
        return Intrinsics.areEqual(Build.MANUFACTURER, "Google") && Intrinsics.areEqual(Build.BRAND, "google");
    }

    public final boolean checkBasic() {
        return (checkForGoogleManufacture() && checkFingerPrintAndGPhoneModel()) || checkForBootLoaderAndBrand();
    }

    public final boolean checkFingerPrintAndGPhoneModel() {
        return checkForFingerPrintAndModel() || (checkForGoogleFingerPrintFormat() && checkForGPhone64Model());
    }

    public final boolean checkForHardware() {
        String str = Build.HARDWARE;
        if (!Intrinsics.areEqual(str, "goldfish") && !Intrinsics.areEqual(str, "vbox86") && !checkForProduct()) {
            String str2 = Build.BOARD;
            Intrinsics.checkNotNullExpressionValue(str2, "BOARD");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkForProduct() {
        String str = Build.PRODUCT;
        return Intrinsics.areEqual(str, "sdk") || Intrinsics.areEqual(str, "google_sdk") || Intrinsics.areEqual(str, "sdk_x86") || Intrinsics.areEqual(str, "vbox86p");
    }

    public final boolean checkForBootLoaderAndBrand() {
        return checkForFingerPrint() || checkForManufactureAndHardware() || checkForNoxAndBrand();
    }

    public final boolean checkForManufactureAndHardware() {
        return checkForManufacture() || checkForHardware();
    }

    public final boolean checkForFingerPrint() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (!StringsKt.startsWith$default(str, "generic", false, 2, (Object) null)) {
            Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
            if (!StringsKt.startsWith$default(str, "unknown", false, 2, (Object) null) && !checkForModel()) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkForNoxAndBrand() {
        if (!checkForNox()) {
            String str = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(str, "BRAND");
            if (!StringsKt.startsWith$default(str, "generic", false, 2, (Object) null)) {
                return false;
            }
            String str2 = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(str2, "DEVICE");
            if (!StringsKt.startsWith$default(str2, "generic", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkForNox() {
        String str = Build.BOOTLOADER;
        Intrinsics.checkNotNullExpressionValue(str, "BOOTLOADER");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
            String str2 = Build.HARDWARE;
            Intrinsics.checkNotNullExpressionValue(str2, "HARDWARE");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = str2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default(lowerCase2, "nox", false, 2, (Object) null)) {
                String str3 = Build.PRODUCT;
                Intrinsics.checkNotNullExpressionValue(str3, "PRODUCT");
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String lowerCase3 = str3.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (!StringsKt.contains$default(lowerCase3, "nox", false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean checkForManufacture() {
        if (Intrinsics.areEqual("QC_Reference_Phone", Build.BOARD) && !StringsKt.equals("Xiaomi", Build.MANUFACTURER, true)) {
            return true;
        }
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str, "MANUFACTURER");
        if (StringsKt.contains$default(str, "Genymotion", false, 2, (Object) null)) {
            return true;
        }
        String str2 = Build.HOST;
        Intrinsics.checkNotNullExpressionValue(str2, "HOST");
        return StringsKt.startsWith$default(str2, "Build", false, 2, (Object) null);
    }

    public final boolean checkForModel() {
        if (!checkForGoogleSdkAndDroid4X()) {
            String str = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str, "MODEL");
            if (!StringsKt.contains$default(str, "Emulator", false, 2, (Object) null)) {
                Intrinsics.checkNotNullExpressionValue(str, "MODEL");
                if (!StringsKt.contains$default(str, "Android SDK built for x86", false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean checkForGoogleSdkAndDroid4X() {
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        if (!StringsKt.contains$default(str, "google_sdk", false, 2, (Object) null)) {
            Intrinsics.checkNotNullExpressionValue(str, "MODEL");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt.contains$default(lowerCase, "droid4x", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkAdvanced() {
        return checkForMultipleFiles() || checkQEmuDrivers() || checkIpPropsAndFiles();
    }

    public final boolean checkIpPropsAndFiles() {
        return checkQEmuProps(this.PROPERTIES) && checkFiles(this.X86_FILES, "X86");
    }

    public final boolean checkForMultipleFiles() {
        return checkFiles(this.GENY_FILES, "Geny") || checkForAndyAndNOXFiles() || checkFiles(this.PIPES, "Pipes");
    }

    public final boolean checkForAndyAndNOXFiles() {
        return checkFiles(this.ANDY_FILES, "Andy") || checkFiles(this.NOX_FILES, "Nox");
    }

    public final boolean checkPackageName(@NotNull List<String> packageList) {
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        if (packageList.isEmpty()) {
            return false;
        }
        PackageManager packageManager = this.mContext.getPackageManager();
        Iterator<String> it = packageList.iterator();
        while (it.hasNext()) {
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(it.next());
            if (launchIntentForPackage != null && !CollectionsKt.listOf(packageManager.queryIntentActivities(launchIntentForPackage, 65536)).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean checkQEmuDrivers() {
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        boolean zCheckForKnownQemuDriver = false;
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[1024];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                zCheckForKnownQemuDriver = checkForKnownQemuDriver(new String(bArr, Charsets.UTF_8));
                if (zCheckForKnownQemuDriver) {
                    break;
                }
            }
        }
        return zCheckForKnownQemuDriver;
    }

    public final boolean checkForKnownQemuDriver(@NotNull String driverData) {
        Intrinsics.checkNotNullParameter(driverData, "driverData");
        for (String str : this.QEMU_DRIVERS) {
            if (StringsKt.contains$default(driverData, str, false, 2, (Object) null)) {
                printLog("Check QEmuDrivers is detected");
                return true;
            }
        }
        return false;
    }

    public final boolean checkFiles(@NotNull String[] targets, @NotNull String type) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        for (String str : targets) {
            if (new File(str).exists()) {
                printLog("Check " + type + " is detected");
                return true;
            }
        }
        return false;
    }

    public final boolean checkQEmuProps(@NotNull AlEmulatorProperty[] propertiesArray) {
        Intrinsics.checkNotNullParameter(propertiesArray, "propertiesArray");
        int i = 0;
        for (AlEmulatorProperty alEmulatorProperty : propertiesArray) {
            String name = alEmulatorProperty.getName();
            String seekValue = alEmulatorProperty.getSeekValue();
            String prop = getProp(this.mContext, name);
            if (seekValue == null && prop != null) {
                i++;
            }
            if (seekValue != null) {
                Intrinsics.checkNotNull(prop);
                if (StringsKt.contains$default(prop, seekValue, false, 2, (Object) null)) {
                    i++;
                }
            }
        }
        return isFoundPropertiesExceedThreshold(i);
    }

    public final boolean isFoundPropertiesExceedThreshold(int foundProperties) {
        if (foundProperties < this.MIN_PROPERTIES_THRESHOLD) {
            return false;
        }
        printLog("Check QEmuProps is detected");
        return true;
    }

    @NotNull
    public final ArrayList<String> getListOfEmulatorPackages() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bignox.app");
        return arrayList;
    }

    @Nullable
    public final String getProp(@NotNull Context context, @NotNull String property) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(property, "property");
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            Object objInvoke = clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, Arrays.copyOf(new Object[]{property}, 1));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void printLog(String str) {
        Timber.e("%s%s", new Object[]{"Emulator detection ", str});
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/alsecurity/AlEmulatorProtection$Companion;", "", "()V", "deviceInfo", "", "getDeviceInfo", "()Ljava/lang/String;", "AlSecurity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getDeviceInfo() {
            return StringsKt.trimIndent("\n                   Build.PRODUCT: " + Build.PRODUCT + "\n                   Build.MANUFACTURER: " + Build.MANUFACTURER + "\n                   Build.BRAND: " + Build.BRAND + "\n                   Build.DEVICE: " + Build.DEVICE + "\n                   Build.MODEL: " + Build.MODEL + "\n                   Build.HARDWARE: " + Build.HARDWARE + "\n                   Build.FINGERPRINT: " + Build.FINGERPRINT + "\n                   ");
        }
    }
}
