package gq0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.inmobile.MMEUtilities;
import com.inmobile.sse.models.EmulatorData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import rrdmyaixwdidvtq.C0119;
import rrdmyaixwdidvtq.C0151;
import rrdmyaixwdidvtq.C0152;
import rrdmyaixwdidvtq.C0153;
import rrdmyaixwdidvtq.C0154;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u001b\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, d2 = {"Lcom/inmobile/sse/utilities/EmulatorDetection;", "", "<init>", "()V", "", "detectBoard", "()I", "detectBootloader", "detectBrand", "detectCPUInfo", "detectDevice", "detectFileTrace", "detectFingerprint", "detectHardware", "detectManufacturer", "detectModel", "detectNetworkInterface", "Landroid/content/Context;", "application", "detectPackageName", "(Landroid/content/Context;)I", "detectProduct", "detectRadioVersion", "context", "detectSSID", "detectTelephonyInformation", "generateEmulatorDetection", "Lcom/inmobile/sse/models/EmulatorData;", "getEmulatorData", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emulatorData", "Lcom/inmobile/sse/models/EmulatorData;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmulatorDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmulatorDetection.kt\ncom/inmobile/sse/utilities/EmulatorDetection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,517:1\n1#2:518\n1#2:521\n230#3,2:519\n1229#4,2:522\n*S KotlinDebug\n*F\n+ 1 EmulatorDetection.kt\ncom/inmobile/sse/utilities/EmulatorDetection\n*L\n476#1:521\n476#1:519,2\n477#1:522,2\n*E\n"})
public final class j1 {
    public static final j1 a;
    private static EmulatorData b = null;
    public static int c = 56;
    public static int d = 1;
    public static int e = 0;
    public static int f = 2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/EmulatorData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/EmulatorData;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.EmulatorDetection$getEmulatorData$2", f = "EmulatorDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super EmulatorData>, Object> {
        public int j;
        public final /* synthetic */ Context k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = context;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 34;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super EmulatorData> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            return new a(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super EmulatorData> continuation) {
            if (((n() + l()) * n()) % m() != k()) {
                int iN = ((n() + l()) * n()) % m();
                k();
            }
            return a(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EmulatorData emulatorDataD = j1.d();
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            if (emulatorDataD == null) {
                j1.r(new EmulatorData());
                EmulatorData emulatorDataD2 = j1.d();
                if (emulatorDataD2 == null) {
                    int iN2 = n();
                    int iL2 = (iN2 * (l() + iN2)) % m();
                } else {
                    emulatorDataD2.setEmulatorScore(j1.o(j1.a, this.k));
                }
            }
            EmulatorData emulatorDataD3 = j1.d();
            Intrinsics.checkNotNull(emulatorDataD3);
            return emulatorDataD3;
        }
    }

    static {
        int i = c;
        if ((i * (y() + i)) % f != 0) {
            c = v();
            e = 10;
        }
        a = new j1();
        if (((v() + d) * v()) % f != e) {
            c = v();
            e = v();
        }
    }

    private j1() {
    }

    private final int a() {
        String deviceBrand = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(deviceBrand, "deviceBrand");
        boolean zContains$default = StringsKt.contains$default((CharSequence) deviceBrand, (CharSequence) "chromium", false, 2, (Object) null);
        int i = c;
        int i2 = d;
        int i3 = i * (i + i2);
        int i4 = f;
        if (i3 % i4 != 0) {
            c = 59;
            e = 1;
            if ((59 * (i2 + 59)) % i4 != 0) {
                c = 86;
                e = 7;
            }
        }
        return StringsKt.startsWith$default(deviceBrand, "generic", false, 2, (Object) null) ? (zContains$default ? 1 : 0) + 1 : zContains$default ? 1 : 0;
    }

    private final int b() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            int i = 0;
            while (networkInterfaces.hasMoreElements()) {
                try {
                    String name = networkInterfaces.nextElement().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "intf.name");
                    if (StringsKt.contains$default((CharSequence) name, (CharSequence) "eth0", false, 2, (Object) null)) {
                        int i2 = c;
                        if (((d + i2) * i2) % f != e) {
                            c = v();
                            e = 78;
                        }
                        i++;
                    }
                } catch (Exception unused) {
                    return i;
                }
            }
            return i;
        } catch (Exception unused2) {
            return 0;
        }
    }

    private final int c(Context context) {
        int i = c;
        if ((i * (d + i)) % f != 0) {
            c = v();
            e = 72;
        }
        int i2 = 0;
        if (MMEUtilities.isPermissionEnabled(context, new String[]{"android.permission.ACCESS_WIFI_STATE"})) {
            try {
                Context applicationContext = context.getApplicationContext();
                Object systemService = applicationContext != null ? applicationContext.getSystemService("wifi") : null;
                WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                if (Intrinsics.areEqual(connectionInfo != null ? connectionInfo.getSSID() : null, "\"BlueStacks\"")) {
                    EmulatorData emulatorData = b;
                    if (emulatorData == null) {
                        int i3 = c;
                        if (((d + i3) * i3) % f != e) {
                            c = v();
                            e = v();
                        }
                    } else {
                        emulatorData.setEmulatorType(EmulatorData.EmulatorType.BLUE_STACKS);
                    }
                    i2 = 1;
                }
                if (!Intrinsics.areEqual(connectionInfo != null ? connectionInfo.getSSID() : null, "dream2lte8C85902C224B0000")) {
                    return i2;
                }
                EmulatorData emulatorData2 = b;
                if (emulatorData2 != null) {
                    emulatorData2.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                }
                return i2 + 1;
            } catch (Exception e2) {
                rrdmyaixwdidvtq.t0.c(e2);
            }
        }
        return i2;
    }

    public static final /* synthetic */ EmulatorData d() {
        int i = c;
        if (((d + i) * i) % f != e) {
            c = v();
            int iV = v();
            e = iV;
            int i2 = c;
            if (((d + i2) * i2) % f != iV) {
                c = v();
                e = 38;
            }
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private final int e() {
        String deviceFingerprint = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(deviceFingerprint, "deviceFingerprint");
        if (((v() + y()) * v()) % f != e) {
            c = 62;
            e = 68;
            int iV = v();
            if ((iV * (y() + iV)) % f != 0) {
                c = v();
                e = 59;
            }
        }
        ?? StartsWith$default = StringsKt.startsWith$default(deviceFingerprint, "generic", false, 2, (Object) null);
        int i = StartsWith$default;
        if (StringsKt.startsWith$default(deviceFingerprint, "unknown", false, 2, (Object) null)) {
            i = StartsWith$default + 1;
        }
        return StringsKt.startsWith$default(deviceFingerprint, "chromium", false, 2, (Object) null) ? i + 1 : i;
    }

    private final int f(Context context) {
        try {
            int iP = p();
            int iB = b();
            int i = c;
            if ((i * (d + i)) % f != 0) {
                c = v();
                e = 98;
            }
            int iE = iP + iB + e() + m() + i() + a();
            int iG = g();
            int i2 = c;
            if ((i2 * (d + i2)) % f != 0) {
                c = 2;
                e = v();
            }
            int iL = iE + iG + l() + j() + h() + s() + q(context) + t(context) + c(context);
            return iL > 0 ? iL + n() + u() : iL;
        } catch (Exception unused) {
            return -1;
        }
    }

    private final int g() {
        String BOARD = Build.BOARD;
        Intrinsics.checkNotNullExpressionValue(BOARD, "BOARD");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = BOARD.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iY = c + y();
        int i = c;
        int i2 = f;
        if ((iY * i) % i2 != e) {
            if ((i * (d + i)) % i2 != 0) {
                c = v();
                e = 90;
            }
            c = 44;
            e = v();
        }
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "nox", false, 2, (Object) null)) {
            return 0;
        }
        EmulatorData emulatorData = b;
        if (emulatorData == null) {
            return 1;
        }
        emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        return 1;
    }

    private final int h() {
        int i;
        String deviceManufacturer = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(deviceManufacturer, "deviceManufacturer");
        if (StringsKt.contains$default((CharSequence) deviceManufacturer, (CharSequence) "Genymotion", false, 2, (Object) null)) {
            EmulatorData emulatorData = b;
            if (emulatorData == null) {
                int i2 = c;
                int iX = ((d + i2) * i2) % x();
                int i3 = c;
                if ((i3 * (d + i3)) % f != 0) {
                    c = 1;
                    e = 44;
                }
                if (iX != e) {
                    c = v();
                    e = v();
                }
            } else {
                emulatorData.setEmulatorType(EmulatorData.EmulatorType.GENYMOTION);
            }
            i = 1;
        } else {
            i = 0;
        }
        return StringsKt.contains$default((CharSequence) deviceManufacturer, (CharSequence) "chromium", false, 2, (Object) null) ? i + 1 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    private final int i() {
        String deviceProduct = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(deviceProduct, "deviceProduct");
        ?? Contains$default = StringsKt.contains$default((CharSequence) deviceProduct, (CharSequence) "arc", false, 2, (Object) null);
        int i = Contains$default;
        if (StringsKt.contains$default((CharSequence) deviceProduct, (CharSequence) "sdk", false, 2, (Object) null)) {
            i = Contains$default + 1;
        }
        int iY = c + y();
        int i2 = c;
        int i3 = f;
        if ((iY * i2) % i3 != e) {
            if ((i2 * (d + i2)) % i3 != 0) {
                c = 26;
                e = 68;
            }
            c = v();
            e = 45;
        }
        int i4 = i;
        if (StringsKt.contains$default((CharSequence) deviceProduct, (CharSequence) "google_sdk", false, 2, (Object) null)) {
            i4 = i + 1;
        }
        int i5 = i4;
        if (StringsKt.contains$default((CharSequence) deviceProduct, (CharSequence) "sdk_x86", false, 2, (Object) null)) {
            i5 = i4 + 1;
        }
        int i6 = i5;
        if (StringsKt.contains$default((CharSequence) deviceProduct, (CharSequence) "vbox86", false, 2, (Object) null)) {
            i6 = i5 + 1;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = deviceProduct.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "nox", false, 2, (Object) null)) {
            return i6;
        }
        EmulatorData emulatorData = b;
        if (emulatorData != null) {
            emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        }
        return i6 + 1;
    }

    private final int j() {
        int i = c;
        if (((d + i) * i) % x() != e) {
            c = 29;
            e = v();
        }
        String DEVICE = Build.DEVICE;
        if (((c + y()) * c) % f != e) {
            c = v();
            e = v();
        }
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        return StringsKt.startsWith$default(DEVICE, "generic", false, 2, (Object) null) ? 1 : 0;
    }

    private final int l() {
        String BOOTLOADER = Build.BOOTLOADER;
        int i = c;
        if (((d + i) * i) % f != e) {
            c = 46;
            e = v();
        }
        Intrinsics.checkNotNullExpressionValue(BOOTLOADER, "BOOTLOADER");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        int i2 = c;
        if (((d + i2) * i2) % f != e) {
            c = 39;
            e = 38;
        }
        String lowerCase = BOOTLOADER.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "nox", false, 2, (Object) null)) {
            return 0;
        }
        EmulatorData emulatorData = b;
        if (emulatorData == null) {
            return 1;
        }
        emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    private final int m() {
        int i;
        String deviceModel = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(deviceModel, "deviceModel");
        ?? Contains$default = StringsKt.contains$default((CharSequence) deviceModel, (CharSequence) "google_sdk", false, 2, (Object) null);
        int i2 = Contains$default;
        if (StringsKt.contains$default((CharSequence) deviceModel, (CharSequence) "Emulator", false, 2, (Object) null)) {
            i2 = Contains$default + 1;
        }
        if (StringsKt.contains$default((CharSequence) deviceModel, (CharSequence) "Android SDK built for x86", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) deviceModel, (CharSequence) "sdk_gphone_x86", false, 2, (Object) null)) {
            i = i2;
            EmulatorData emulatorData = b;
            if (emulatorData != null) {
                emulatorData.setEmulatorType(EmulatorData.EmulatorType.ANDROID_STUDIO);
            }
            i = i2 + 1;
        }
        i = i2;
        boolean zContains$default = StringsKt.contains$default((CharSequence) deviceModel, (CharSequence) "Chrome", false, 2, (Object) null);
        int i3 = c;
        if (((d + i3) * i3) % f != e) {
            c = v();
            e = v();
        }
        if (zContains$default) {
            i++;
        }
        Locale locale = Locale.getDefault();
        int i4 = c;
        if ((i4 * (d + i4)) % f != 0) {
            c = v();
            e = 53;
        }
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = deviceModel.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "droid4x", false, 2, (Object) null) ? i + 1 : i;
    }

    private final int n() {
        int i = c;
        if ((i * (d + i)) % f != 0) {
            c = 71;
            e = v();
        }
        if (Build.getRadioVersion() == null) {
            return 1;
        }
        if (Build.getRadioVersion() != null) {
            String radioVersion = Build.getRadioVersion();
            Intrinsics.checkNotNullExpressionValue(radioVersion, "getRadioVersion()");
            if (radioVersion.length() == 0) {
                int i2 = c;
                if (((d + i2) * i2) % x() == e) {
                    return 1;
                }
                c = 54;
                e = 11;
                return 1;
            }
        }
        return 0;
    }

    public static final /* synthetic */ int o(j1 j1Var, Context context) {
        int i = c;
        int i2 = d;
        int i3 = (i + i2) * i;
        int i4 = f;
        if ((i * (i2 + i)) % i4 != 0) {
            c = 42;
            e = 72;
        }
        if (i3 % i4 != 0) {
            c = 24;
            e = v();
        }
        return j1Var.f(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    private final int p() {
        ?? Exists;
        Exception e2;
        int i = 0;
        try {
            Exists = new File("/sys/qemu_trace").exists();
            try {
                Exists = Exists;
                if (new File("/proc/sys/net/ipv4/tcp_syncookies").exists()) {
                    Exists++;
                }
                String[] strArr = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "storage/emulated/0/Android/data/com.estrongs.android.pop/recomm/setting.download.tmp.tmp"};
                while (i < 4) {
                    File file = new File(strArr[i]);
                    int i2 = c;
                    if (((d + i2) * i2) % f != e) {
                        c = v();
                        e = 43;
                    }
                    Exists = Exists;
                    if (file.exists()) {
                        EmulatorData emulatorData = b;
                        if (emulatorData != null) {
                            emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                        }
                        Exists++;
                    }
                    i++;
                    int i3 = c;
                    if ((i3 * (d + i3)) % x() != 0) {
                        c = v();
                        e = 54;
                    }
                }
                return Exists;
            } catch (Exception e3) {
                e2 = e3;
                rrdmyaixwdidvtq.t0.c(e2);
                return Exists;
            }
        } catch (Exception e4) {
            Exists = 0;
            e2 = e4;
        }
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private final int q(Context context) {
        int i;
        try {
            if (!MMEUtilities.isPermissionEnabled(context, new String[]{"android.permission.READ_PHONE_STATE"})) {
                String[] strArr = {"android.permission.READ_PHONE_NUMBERS"};
                int iV = v();
                if ((iV * (d + iV)) % f != 0) {
                    c = v();
                    e = 97;
                }
                if (!MMEUtilities.isPermissionEnabled(context, strArr)) {
                    return 0;
                }
            }
            Object systemService = context.getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            String line1Number = telephonyManager.getLine1Number();
            if (line1Number == null || !StringsKt.startsWith$default(line1Number, "155552155", false, 2, (Object) null)) {
                i = 0;
            } else {
                int i2 = c;
                if (((d + i2) * i2) % f != e) {
                    c = v();
                    e = v();
                }
                i = 1;
            }
            try {
                String voiceMailNumber = telephonyManager.getVoiceMailNumber();
                return (voiceMailNumber == null || !StringsKt.contains$default((CharSequence) voiceMailNumber, (CharSequence) "15552175049", false, 2, (Object) null)) ? i : i + 1;
            } catch (Exception unused) {
                return i;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static final /* synthetic */ void r(EmulatorData emulatorData) {
        int i = c;
        if (((d + i) * i) % f != e) {
            c = v();
            e = v();
        }
        b = emulatorData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v10, types: [int] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [int] */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    private final int s() throws Exception {
        ?? r2 = 0;
        r2 = 0;
        BufferedReader bufferedReader = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("getprop");
                Intrinsics.checkNotNullExpressionValue(processExec, "getRuntime().exec(\"getprop\")");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                if (((v() + d) * v()) % x() != w()) {
                    c = v();
                    e = 22;
                }
                try {
                    try {
                        String HARDWARE = Build.HARDWARE;
                        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                        ?? Contains$default = StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "goldfish", false, 2, (Object) null);
                        try {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            ?? r7 = Contains$default;
                            if (StringsKt.contains$default((CharSequence) HARDWARE, (CharSequence) "vbox86", false, 2, (Object) null)) {
                                r7 = Contains$default + 1;
                            }
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                            String lowerCase = HARDWARE.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                            Contains$default = r7;
                            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "nox", false, 2, (Object) null)) {
                                EmulatorData emulatorData = b;
                                if (emulatorData != null) {
                                    emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                                }
                                int i = r7 + 1;
                                int i2 = c;
                                Contains$default = i;
                                if (((d + i2) * i2) % f != e) {
                                    c = v();
                                    e = 7;
                                    Contains$default = i;
                                }
                            }
                            while (true) {
                                String it = bufferedReader2.readLine();
                                int i3 = c;
                                if ((i3 * (d + i3)) % f != 0) {
                                    c = 27;
                                    e = 64;
                                }
                                Intrinsics.checkNotNullExpressionValue(it, "it");
                                if (it == null) {
                                    try {
                                        break;
                                    } catch (IOException e2) {
                                        rrdmyaixwdidvtq.t0.c(e2);
                                    }
                                } else if (StringsKt.contains$default((CharSequence) it, (CharSequence) "qemu.hw.mainkeys", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "net.eth0.dns1", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "init.svc.console", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "ro.radio.use-ppp", false, 2, (Object) null)) {
                                    Contains$default++;
                                } else {
                                    Locale ENGLISH = Locale.ENGLISH;
                                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                    String upperCase = it.toUpperCase(ENGLISH);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                                    if (!StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "GENYMOTION", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                        String upperCase2 = it.toUpperCase(ENGLISH);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(locale)");
                                        if (!StringsKt.contains$default((CharSequence) upperCase2, (CharSequence) "GENYD", false, 2, (Object) null)) {
                                            if (StringsKt.contains$default((CharSequence) it, (CharSequence) "rild.libpath", false, 2, (Object) null)) {
                                                if (StringsKt.contains$default((CharSequence) it, (CharSequence) "/system/lib/libreference-ril.so", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) it, (CharSequence) "ro.hardware", false, 2, (Object) null)) {
                                                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                                String upperCase3 = it.toUpperCase(ENGLISH);
                                                Intrinsics.checkNotNullExpressionValue(upperCase3, "this as java.lang.String).toUpperCase(locale)");
                                                if (StringsKt.contains$default((CharSequence) upperCase3, (CharSequence) "GOLDFISH", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) it, (CharSequence) "ro.build.type", false, 2, (Object) null)) {
                                                Contains$default = Contains$default;
                                                if (StringsKt.contains$default((CharSequence) it, (CharSequence) "userdebug", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                                if (StringsKt.contains$default((CharSequence) it, (CharSequence) "eng", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            }
                                        }
                                    }
                                    EmulatorData emulatorData2 = b;
                                    if (emulatorData2 != null) {
                                        emulatorData2.setEmulatorType(EmulatorData.EmulatorType.GENYMOTION);
                                    }
                                    Contains$default++;
                                }
                            }
                            bufferedReader2.close();
                            try {
                                processExec.destroy();
                            } catch (Exception unused) {
                            }
                            return Contains$default;
                        } catch (Exception unused2) {
                            bufferedReader = bufferedReader2;
                            r2 = Contains$default;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e3) {
                                    rrdmyaixwdidvtq.t0.c(e3);
                                }
                            }
                            return r2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                rrdmyaixwdidvtq.t0.c(e4);
                                if (((c + d) * c) % f != e) {
                                    c = v();
                                    e = 68;
                                }
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                    bufferedReader = bufferedReader2;
                }
            } catch (Exception e5) {
                throw e5;
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    private final int t(Context context) throws Throwable {
        EmulatorData emulatorData;
        EmulatorData.EmulatorType emulatorType;
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.vphone.launcher");
        arrayList.add("com.bignox.app");
        arrayList.add("com.bignox.appcenter");
        arrayList.add("com.nox.mopen.app");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bluestacks.home");
        arrayList.add("com.bluestacks.appmart");
        int i = c;
        int i2 = d;
        int i3 = f;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                c = 96;
                e = v();
            }
            c = 88;
            e = v();
        }
        arrayList.add("com.bluestacks.gamepophome");
        arrayList.add("com.bluestacks.filemanager");
        try {
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0119.m177004720472047204720472("P^Udb]Y$Zggn`jq,Boovh|y", (char) (C0152.m1827041504150415() ^ 1675860158), (char) (C0151.m1823041504150415() ^ (-1960808926)))).getMethod(C0119.m17740472047204720472("daoJZ[bW\\Y@S_QVS_", (char) (C0153.m182904150415() ^ (-125442630)), (char) (C0152.m1827041504150415() ^ 1675860189), (char) (C0154.m18300415041504150415() ^ 326586958)), null).invoke(context, null);
                int i4 = 0;
                for (String str : arrayList) {
                    try {
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                        if (launchIntentForPackage != null) {
                            List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(launchIntentForPackage, PackageManager.ResolveInfoFlags.of(65536L)) : packageManager.queryIntentActivities(launchIntentForPackage, 65536);
                            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "if (Build.VERSION.SDK_IN…  )\n                    }");
                            if (!listQueryIntentActivities.isEmpty()) {
                                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "genymotion", false, 2, (Object) null)) {
                                    emulatorData = b;
                                    if (emulatorData != null) {
                                        emulatorType = EmulatorData.EmulatorType.GENYMOTION;
                                        emulatorData.setEmulatorType(emulatorType);
                                    }
                                } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "com.vphone.launcher", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "nox", false, 2, (Object) null)) {
                                    emulatorData = b;
                                    if (emulatorData != null) {
                                        emulatorType = EmulatorData.EmulatorType.NOX_PLAYER;
                                        emulatorData.setEmulatorType(emulatorType);
                                    }
                                } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "bluestacks", false, 2, (Object) null) && (emulatorData = b) != null) {
                                    emulatorType = EmulatorData.EmulatorType.BLUE_STACKS;
                                    emulatorData.setEmulatorType(emulatorType);
                                }
                                i4++;
                            }
                        }
                    } catch (Exception unused) {
                        return i4;
                    }
                }
                return i4;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    private final int u() {
        boolean z;
        int i = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File("/proc/cpuinfo");
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
                if (((c + y()) * c) % x() != w()) {
                    c = 52;
                    e = v();
                }
                try {
                    Iterator<String> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        String next = it.next();
                        if (StringsKt.contains$default((CharSequence) next, (CharSequence) "GenuineIntel", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) next, (CharSequence) "AuthenticAMD", false, 2, (Object) null)) {
                            if (((c + y()) * c) % f != e) {
                                c = 35;
                                e = 16;
                            }
                            z = true;
                            break;
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                    if (z) {
                        i = 1;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            Result.m21constructorimpl(Unit.INSTANCE);
            return i;
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m21constructorimpl(ResultKt.createFailure(th3));
            return 0;
        }
    }

    public static int v() {
        return 35;
    }

    public static int w() {
        return 0;
    }

    public static int x() {
        return 2;
    }

    public static int y() {
        return 1;
    }

    public final Object k(Context context, Continuation<? super EmulatorData> continuation) {
        int i = c;
        if (((d + i) * i) % f != e) {
            c = 97;
            e = v();
        }
        a aVar = new a(context, null);
        int i2 = c;
        if ((i2 * (d + i2)) % x() != 0) {
            c = v();
            d = v();
        }
        return kotlinx.coroutines.q0.g(aVar, continuation);
    }
}
