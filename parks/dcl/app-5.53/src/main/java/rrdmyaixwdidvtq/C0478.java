package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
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
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕϕΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0013H\u0003J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0019\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/inmobile/sse/utilities/EmulatorDetection;", "", "()V", "emulatorData", "Lcom/inmobile/sse/models/EmulatorData;", "detectBoard", "", "detectBootloader", "detectBrand", "detectCPUInfo", "detectDevice", "detectFileTrace", "detectFingerprint", "detectHardware", "detectManufacturer", "detectModel", "detectNetworkInterface", "detectPackageName", "application", "Landroid/content/Context;", "detectProduct", "detectRadioVersion", "detectSSID", "context", "detectTelephonyInformation", "generateEmulatorDetection", "getEmulatorData", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nEmulatorDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmulatorDetection.kt\ncom/inmobile/sse/utilities/EmulatorDetection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,517:1\n1#2:518\n1#2:521\n230#3,2:519\n1229#4,2:522\n*S KotlinDebug\n*F\n+ 1 EmulatorDetection.kt\ncom/inmobile/sse/utilities/EmulatorDetection\n*L\n476#1:521\n476#1:519,2\n477#1:522,2\n*E\n"})
public final class C0478 {

    /* JADX INFO: renamed from: ф0444ф0444ф0444ф, reason: contains not printable characters */
    public static int f1949044404440444 = 1;

    /* JADX INFO: renamed from: ф0444фф04440444ф, reason: contains not printable characters */
    public static int f1950044404440444 = 2;

    /* JADX INFO: renamed from: ффф0444ф0444ф, reason: contains not printable characters */
    public static int f195104440444 = 56;

    /* JADX INFO: renamed from: фффф04440444ф, reason: contains not printable characters */
    public static int f195204440444;

    /* JADX INFO: renamed from: Ѹ0478Ѹ047804780478Ѹ, reason: contains not printable characters */
    public static final C0478 f19530478047804780478;

    /* JADX INFO: renamed from: ѸѸ0478047804780478Ѹ, reason: contains not printable characters */
    private static EmulatorData f19540478047804780478;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕΰϕϕΰΰ$ϕΰΰϕϕΰΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/EmulatorData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.utilities.EmulatorDetection$getEmulatorData$2", f = "EmulatorDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0479 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EmulatorData>, Object> {

        /* JADX INFO: renamed from: Ѹ04780478047804780478Ѹ, reason: contains not printable characters */
        public int f195504780478047804780478;

        /* JADX INFO: renamed from: ѸѸѸѸѸѸ0478, reason: contains not printable characters */
        public final /* synthetic */ Context f19560478;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0479(Context context, Continuation<? super C0479> continuation) {
            super(2, continuation);
            this.f19560478 = context;
        }

        /* JADX INFO: renamed from: ф04440444044404440444ф, reason: contains not printable characters */
        public static int m397004440444044404440444() {
            return 0;
        }

        /* JADX INFO: renamed from: ф0444ф044404440444ф, reason: contains not printable characters */
        public static int m39710444044404440444() {
            return 1;
        }

        /* JADX INFO: renamed from: фф0444044404440444ф, reason: contains not printable characters */
        public static int m39720444044404440444() {
            return 2;
        }

        /* JADX INFO: renamed from: ффф044404440444ф, reason: contains not printable characters */
        public static int m3973044404440444() {
            return 34;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM3973044404440444 = ((m3973044404440444() + m39710444044404440444()) * m3973044404440444()) % m39720444044404440444();
            m397004440444044404440444();
            return new C0479(this.f19560478, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            if (((m3973044404440444() + m39710444044404440444()) * m3973044404440444()) % m39720444044404440444() != m397004440444044404440444()) {
                int iM3973044404440444 = ((m3973044404440444() + m39710444044404440444()) * m3973044404440444()) % m39720444044404440444();
                m397004440444044404440444();
            }
            return m397404030403((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f195504780478047804780478 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EmulatorData emulatorDataM3948040304030403 = C0478.m3948040304030403();
            int iM3973044404440444 = m3973044404440444();
            int iM39710444044404440444 = (iM3973044404440444 * (m39710444044404440444() + iM3973044404440444)) % m39720444044404440444();
            if (emulatorDataM3948040304030403 == null) {
                C0478.m396104030403(new EmulatorData());
                EmulatorData emulatorDataM3948040304030404 = C0478.m3948040304030403();
                if (emulatorDataM3948040304030404 == null) {
                    int iM3973044404440445 = m3973044404440444();
                    int iM39710444044404440445 = (iM3973044404440445 * (m39710444044404440444() + iM3973044404440445)) % m39720444044404440444();
                } else {
                    emulatorDataM3948040304030404.setEmulatorScore(C0478.m395804030403(C0478.f19530478047804780478, this.f19560478));
                }
            }
            EmulatorData emulatorDataM3948040304030405 = C0478.m3948040304030403();
            Intrinsics.checkNotNull(emulatorDataM3948040304030405);
            return emulatorDataM3948040304030405;
        }

        /* JADX INFO: renamed from: Ѓ0403ЃЃ0403ЃЃ, reason: contains not printable characters */
        public final Object m397404030403(CoroutineScope coroutineScope, Continuation<? super EmulatorData> continuation) {
            int iM3973044404440444 = ((m3973044404440444() + m39710444044404440444()) * m3973044404440444()) % m39720444044404440444();
            m397004440444044404440444();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f195104440444;
        if ((i * (m3968044404440444() + i)) % f1950044404440444 != 0) {
            f195104440444 = m39650444044404440444();
            f195204440444 = 10;
        }
        f19530478047804780478 = new C0478();
        if (((m39650444044404440444() + f1949044404440444) * m39650444044404440444()) % f1950044404440444 != f195204440444) {
            f195104440444 = m39650444044404440444();
            f195204440444 = m39650444044404440444();
        }
    }

    private C0478() {
    }

    /* JADX INFO: renamed from: Ѓ0403040304030403ЃЃ, reason: contains not printable characters */
    private final int m39450403040304030403() {
        String str = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str, "deviceBrand");
        boolean zContains$default = StringsKt.contains$default(str, "chromium", false, 2, (Object) null);
        int i = f195104440444;
        int i2 = f1949044404440444;
        int i3 = i * (i + i2);
        int i4 = f1950044404440444;
        if (i3 % i4 != 0) {
            f195104440444 = 59;
            f195204440444 = 1;
            if ((59 * (i2 + 59)) % i4 != 0) {
                f195104440444 = 86;
                f195204440444 = 7;
            }
        }
        return StringsKt.startsWith$default(str, "generic", false, 2, (Object) null) ? (zContains$default ? 1 : 0) + 1 : zContains$default ? 1 : 0;
    }

    /* JADX INFO: renamed from: Ѓ040304030403Ѓ0403Ѓ, reason: contains not printable characters */
    private final int m39460403040304030403() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            int i = 0;
            while (networkInterfaces.hasMoreElements()) {
                try {
                    String name = networkInterfaces.nextElement().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "intf.name");
                    if (StringsKt.contains$default(name, "eth0", false, 2, (Object) null)) {
                        int i2 = f195104440444;
                        if (((f1949044404440444 + i2) * i2) % f1950044404440444 != f195204440444) {
                            f195104440444 = m39650444044404440444();
                            f195204440444 = 78;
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

    /* JADX INFO: renamed from: Ѓ04030403Ѓ04030403Ѓ, reason: contains not printable characters */
    private final int m39470403040304030403(Context context) {
        int i = f195104440444;
        if ((i * (f1949044404440444 + i)) % f1950044404440444 != 0) {
            f195104440444 = m39650444044404440444();
            f195204440444 = 72;
        }
        int i2 = 0;
        if (MMEUtilities.isPermissionEnabled(context, new String[]{"android.permission.ACCESS_WIFI_STATE"})) {
            try {
                Context applicationContext = context.getApplicationContext();
                Object systemService = applicationContext != null ? applicationContext.getSystemService("wifi") : null;
                WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                if (Intrinsics.areEqual(connectionInfo != null ? connectionInfo.getSSID() : null, "\"BlueStacks\"")) {
                    EmulatorData emulatorData = f19540478047804780478;
                    if (emulatorData == null) {
                        int i3 = f195104440444;
                        if (((f1949044404440444 + i3) * i3) % f1950044404440444 != f195204440444) {
                            f195104440444 = m39650444044404440444();
                            f195204440444 = m39650444044404440444();
                        }
                    } else {
                        emulatorData.setEmulatorType(EmulatorData.EmulatorType.BLUE_STACKS);
                    }
                    i2 = 1;
                }
                if (!Intrinsics.areEqual(connectionInfo != null ? connectionInfo.getSSID() : null, "dream2lte8C85902C224B0000")) {
                    return i2;
                }
                EmulatorData emulatorData2 = f19540478047804780478;
                if (emulatorData2 != null) {
                    emulatorData2.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                }
                return i2 + 1;
            } catch (Exception e) {
                C0458.m3817047F047F047F(e);
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: Ѓ04030403Ѓ0403ЃЃ, reason: contains not printable characters */
    public static final /* synthetic */ EmulatorData m3948040304030403() {
        int i = f195104440444;
        if (((f1949044404440444 + i) * i) % f1950044404440444 != f195204440444) {
            f195104440444 = m39650444044404440444();
            int iM39650444044404440444 = m39650444044404440444();
            f195204440444 = iM39650444044404440444;
            int i2 = f195104440444;
            if (((f1949044404440444 + i2) * i2) % f1950044404440444 != iM39650444044404440444) {
                f195104440444 = m39650444044404440444();
                f195204440444 = 38;
            }
        }
        return f19540478047804780478;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    /* JADX INFO: renamed from: Ѓ04030403ЃЃ0403Ѓ, reason: contains not printable characters */
    private final int m3949040304030403() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "deviceFingerprint");
        if (((m39650444044404440444() + m3968044404440444()) * m39650444044404440444()) % f1950044404440444 != f195204440444) {
            f195104440444 = 62;
            f195204440444 = 68;
            int iM39650444044404440444 = m39650444044404440444();
            if ((iM39650444044404440444 * (m3968044404440444() + iM39650444044404440444)) % f1950044404440444 != 0) {
                f195104440444 = m39650444044404440444();
                f195204440444 = 59;
            }
        }
        ?? StartsWith$default = StringsKt.startsWith$default(str, "generic", false, 2, (Object) null);
        int i = StartsWith$default;
        if (StringsKt.startsWith$default(str, AnalyticsConstants.UNKNOWN_SELFSERVICE_TYPE, false, 2, (Object) null)) {
            i = StartsWith$default + 1;
        }
        return StringsKt.startsWith$default(str, "chromium", false, 2, (Object) null) ? i + 1 : i;
    }

    /* JADX INFO: renamed from: Ѓ0403Ѓ040304030403Ѓ, reason: contains not printable characters */
    private final int m39500403040304030403(Context context) {
        try {
            int iM395904030403 = m395904030403();
            int iM39460403040304030403 = m39460403040304030403();
            int i = f195104440444;
            if ((i * (f1949044404440444 + i)) % f1950044404440444 != 0) {
                f195104440444 = m39650444044404440444();
                f195204440444 = 98;
            }
            int iM3949040304030403 = iM395904030403 + iM39460403040304030403 + m3949040304030403() + m3956040304030403() + m3953040304030403() + m39450403040304030403();
            int iM3951040304030403 = m3951040304030403();
            int i2 = f195104440444;
            if ((i2 * (f1949044404440444 + i2)) % f1950044404440444 != 0) {
                f195104440444 = 2;
                f195204440444 = m39650444044404440444();
            }
            int iM3955040304030403 = iM3949040304030403 + iM3951040304030403 + m3955040304030403() + m395404030403() + m3952040304030403() + m396204030403() + m3960040304030403(context) + m396304030403(context) + m39470403040304030403(context);
            return iM3955040304030403 > 0 ? iM3955040304030403 + m3957040304030403() + m39640403() : iM3955040304030403;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: Ѓ0403Ѓ04030403ЃЃ, reason: contains not printable characters */
    private final int m3951040304030403() {
        String str = Build.BOARD;
        Intrinsics.checkNotNullExpressionValue(str, "BOARD");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iM3968044404440444 = f195104440444 + m3968044404440444();
        int i = f195104440444;
        int i2 = f1950044404440444;
        if ((iM3968044404440444 * i) % i2 != f195204440444) {
            if ((i * (f1949044404440444 + i)) % i2 != 0) {
                f195104440444 = m39650444044404440444();
                f195204440444 = 90;
            }
            f195104440444 = 44;
            f195204440444 = m39650444044404440444();
        }
        if (!StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
            return 0;
        }
        EmulatorData emulatorData = f19540478047804780478;
        if (emulatorData == null) {
            return 1;
        }
        emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        return 1;
    }

    /* JADX INFO: renamed from: Ѓ0403Ѓ0403Ѓ0403Ѓ, reason: contains not printable characters */
    private final int m3952040304030403() {
        int i;
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str, "deviceManufacturer");
        if (StringsKt.contains$default(str, "Genymotion", false, 2, (Object) null)) {
            EmulatorData emulatorData = f19540478047804780478;
            if (emulatorData == null) {
                int i2 = f195104440444;
                int iM3967044404440444 = ((f1949044404440444 + i2) * i2) % m3967044404440444();
                int i3 = f195104440444;
                if ((i3 * (f1949044404440444 + i3)) % f1950044404440444 != 0) {
                    f195104440444 = 1;
                    f195204440444 = 44;
                }
                if (iM3967044404440444 != f195204440444) {
                    f195104440444 = m39650444044404440444();
                    f195204440444 = m39650444044404440444();
                }
            } else {
                emulatorData.setEmulatorType(EmulatorData.EmulatorType.GENYMOTION);
            }
            i = 1;
        } else {
            i = 0;
        }
        return StringsKt.contains$default(str, "chromium", false, 2, (Object) null) ? i + 1 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX INFO: renamed from: Ѓ0403ЃЃ04030403Ѓ, reason: contains not printable characters */
    private final int m3953040304030403() {
        String str = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(str, "deviceProduct");
        ?? Contains$default = StringsKt.contains$default(str, "arc", false, 2, (Object) null);
        int i = Contains$default;
        if (StringsKt.contains$default(str, "sdk", false, 2, (Object) null)) {
            i = Contains$default + 1;
        }
        int iM3968044404440444 = f195104440444 + m3968044404440444();
        int i2 = f195104440444;
        int i3 = f1950044404440444;
        if ((iM3968044404440444 * i2) % i3 != f195204440444) {
            if ((i2 * (f1949044404440444 + i2)) % i3 != 0) {
                f195104440444 = 26;
                f195204440444 = 68;
            }
            f195104440444 = m39650444044404440444();
            f195204440444 = 45;
        }
        int i4 = i;
        if (StringsKt.contains$default(str, "google_sdk", false, 2, (Object) null)) {
            i4 = i + 1;
        }
        int i5 = i4;
        if (StringsKt.contains$default(str, "sdk_x86", false, 2, (Object) null)) {
            i5 = i4 + 1;
        }
        int i6 = i5;
        if (StringsKt.contains$default(str, "vbox86", false, 2, (Object) null)) {
            i6 = i5 + 1;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
            return i6;
        }
        EmulatorData emulatorData = f19540478047804780478;
        if (emulatorData != null) {
            emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        }
        return i6 + 1;
    }

    /* JADX INFO: renamed from: Ѓ0403ЃЃЃ0403Ѓ, reason: contains not printable characters */
    private final int m395404030403() {
        int i = f195104440444;
        if (((f1949044404440444 + i) * i) % m3967044404440444() != f195204440444) {
            f195104440444 = 29;
            f195204440444 = m39650444044404440444();
        }
        String str = Build.DEVICE;
        if (((f195104440444 + m3968044404440444()) * f195104440444) % f1950044404440444 != f195204440444) {
            f195104440444 = m39650444044404440444();
            f195204440444 = m39650444044404440444();
        }
        Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        return StringsKt.startsWith$default(str, "generic", false, 2, (Object) null) ? 1 : 0;
    }

    /* JADX INFO: renamed from: ЃЃ040304030403ЃЃ, reason: contains not printable characters */
    private final int m3955040304030403() {
        String str = Build.BOOTLOADER;
        int i = f195104440444;
        if (((f1949044404440444 + i) * i) % f1950044404440444 != f195204440444) {
            f195104440444 = 46;
            f195204440444 = m39650444044404440444();
        }
        Intrinsics.checkNotNullExpressionValue(str, "BOOTLOADER");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        int i2 = f195104440444;
        if (((f1949044404440444 + i2) * i2) % f1950044404440444 != f195204440444) {
            f195104440444 = 39;
            f195204440444 = 38;
        }
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
            return 0;
        }
        EmulatorData emulatorData = f19540478047804780478;
        if (emulatorData == null) {
            return 1;
        }
        emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX INFO: renamed from: ЃЃ04030403Ѓ0403Ѓ, reason: contains not printable characters */
    private final int m3956040304030403() {
        int i;
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "deviceModel");
        ?? Contains$default = StringsKt.contains$default(str, "google_sdk", false, 2, (Object) null);
        int i2 = Contains$default;
        if (StringsKt.contains$default(str, "Emulator", false, 2, (Object) null)) {
            i2 = Contains$default + 1;
        }
        if (StringsKt.contains$default(str, "Android SDK built for x86", false, 2, (Object) null) || StringsKt.contains$default(str, "sdk_gphone_x86", false, 2, (Object) null)) {
            i = i2;
            EmulatorData emulatorData = f19540478047804780478;
            if (emulatorData != null) {
                emulatorData.setEmulatorType(EmulatorData.EmulatorType.ANDROID_STUDIO);
            }
            i = i2 + 1;
        }
        i = i2;
        boolean zContains$default = StringsKt.contains$default(str, "Chrome", false, 2, (Object) null);
        int i3 = f195104440444;
        if (((f1949044404440444 + i3) * i3) % f1950044404440444 != f195204440444) {
            f195104440444 = m39650444044404440444();
            f195204440444 = m39650444044404440444();
        }
        if (zContains$default) {
            i++;
        }
        Locale locale = Locale.getDefault();
        int i4 = f195104440444;
        if ((i4 * (f1949044404440444 + i4)) % f1950044404440444 != 0) {
            f195104440444 = m39650444044404440444();
            f195204440444 = 53;
        }
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return StringsKt.contains$default(lowerCase, "droid4x", false, 2, (Object) null) ? i + 1 : i;
    }

    /* JADX INFO: renamed from: ЃЃ0403Ѓ04030403Ѓ, reason: contains not printable characters */
    private final int m3957040304030403() {
        int i = f195104440444;
        if ((i * (f1949044404440444 + i)) % f1950044404440444 != 0) {
            f195104440444 = 71;
            f195204440444 = m39650444044404440444();
        }
        if (Build.getRadioVersion() == null) {
            return 1;
        }
        if (Build.getRadioVersion() != null) {
            String radioVersion = Build.getRadioVersion();
            Intrinsics.checkNotNullExpressionValue(radioVersion, "getRadioVersion()");
            if (radioVersion.length() == 0) {
                int i2 = f195104440444;
                if (((f1949044404440444 + i2) * i2) % m3967044404440444() == f195204440444) {
                    return 1;
                }
                f195104440444 = 54;
                f195204440444 = 11;
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ЃЃ0403Ѓ0403ЃЃ, reason: contains not printable characters */
    public static final /* synthetic */ int m395804030403(C0478 c0478, Context context) {
        int i = f195104440444;
        int i2 = f1949044404440444;
        int i3 = (i + i2) * i;
        int i4 = f1950044404440444;
        if ((i * (i2 + i)) % i4 != 0) {
            f195104440444 = 42;
            f195204440444 = 72;
        }
        if (i3 % i4 != 0) {
            f195104440444 = 24;
            f195204440444 = m39650444044404440444();
        }
        return c0478.m39500403040304030403(context);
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
    /* JADX INFO: renamed from: ЃЃ0403ЃЃ0403Ѓ, reason: contains not printable characters */
    private final int m395904030403() {
        ?? Exists;
        Exception e;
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
                    int i2 = f195104440444;
                    if (((f1949044404440444 + i2) * i2) % f1950044404440444 != f195204440444) {
                        f195104440444 = m39650444044404440444();
                        f195204440444 = 43;
                    }
                    Exists = Exists;
                    if (file.exists()) {
                        EmulatorData emulatorData = f19540478047804780478;
                        if (emulatorData != null) {
                            emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                        }
                        Exists++;
                    }
                    i++;
                    int i3 = f195104440444;
                    if ((i3 * (f1949044404440444 + i3)) % m3967044404440444() != 0) {
                        f195104440444 = m39650444044404440444();
                        f195204440444 = 54;
                    }
                }
                return Exists;
            } catch (Exception e2) {
                e = e2;
                C0458.m3817047F047F047F(e);
                return Exists;
            }
        } catch (Exception e3) {
            Exists = 0;
            e = e3;
        }
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* JADX INFO: renamed from: ЃЃЃ040304030403Ѓ, reason: contains not printable characters */
    private final int m3960040304030403(Context context) {
        int i;
        try {
            if (!MMEUtilities.isPermissionEnabled(context, new String[]{"android.permission.READ_PHONE_STATE"})) {
                String[] strArr = {"android.permission.READ_PHONE_NUMBERS"};
                int iM39650444044404440444 = m39650444044404440444();
                if ((iM39650444044404440444 * (f1949044404440444 + iM39650444044404440444)) % f1950044404440444 != 0) {
                    f195104440444 = m39650444044404440444();
                    f195204440444 = 97;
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
                int i2 = f195104440444;
                if (((f1949044404440444 + i2) * i2) % f1950044404440444 != f195204440444) {
                    f195104440444 = m39650444044404440444();
                    f195204440444 = m39650444044404440444();
                }
                i = 1;
            }
            try {
                String voiceMailNumber = telephonyManager.getVoiceMailNumber();
                return (voiceMailNumber == null || !StringsKt.contains$default(voiceMailNumber, "15552175049", false, 2, (Object) null)) ? i : i + 1;
            } catch (Exception unused) {
                return i;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ЃЃЃ04030403ЃЃ, reason: contains not printable characters */
    public static final /* synthetic */ void m396104030403(EmulatorData emulatorData) {
        int i = f195104440444;
        if (((f1949044404440444 + i) * i) % f1950044404440444 != f195204440444) {
            f195104440444 = m39650444044404440444();
            f195204440444 = m39650444044404440444();
        }
        f19540478047804780478 = emulatorData;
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
    /* JADX INFO: renamed from: ЃЃЃ0403Ѓ0403Ѓ, reason: contains not printable characters */
    private final int m396204030403() throws Exception {
        ?? r2 = 0;
        r2 = 0;
        BufferedReader bufferedReader = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("getprop");
                Intrinsics.checkNotNullExpressionValue(processExec, "getRuntime().exec(\"getprop\")");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                if (((m39650444044404440444() + f1949044404440444) * m39650444044404440444()) % m3967044404440444() != m39660444044404440444()) {
                    f195104440444 = m39650444044404440444();
                    f195204440444 = 22;
                }
                try {
                    try {
                        String str = Build.HARDWARE;
                        Intrinsics.checkNotNullExpressionValue(str, "HARDWARE");
                        ?? Contains$default = StringsKt.contains$default(str, "goldfish", false, 2, (Object) null);
                        try {
                            Intrinsics.checkNotNullExpressionValue(str, "HARDWARE");
                            ?? r7 = Contains$default;
                            if (StringsKt.contains$default(str, "vbox86", false, 2, (Object) null)) {
                                r7 = Contains$default + 1;
                            }
                            Intrinsics.checkNotNullExpressionValue(str, "HARDWARE");
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                            String lowerCase = str.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                            Contains$default = r7;
                            if (StringsKt.contains$default(lowerCase, "nox", false, 2, (Object) null)) {
                                EmulatorData emulatorData = f19540478047804780478;
                                if (emulatorData != null) {
                                    emulatorData.setEmulatorType(EmulatorData.EmulatorType.NOX_PLAYER);
                                }
                                int i = r7 + 1;
                                int i2 = f195104440444;
                                Contains$default = i;
                                if (((f1949044404440444 + i2) * i2) % f1950044404440444 != f195204440444) {
                                    f195104440444 = m39650444044404440444();
                                    f195204440444 = 7;
                                    Contains$default = i;
                                }
                            }
                            while (true) {
                                String line = bufferedReader2.readLine();
                                int i3 = f195104440444;
                                if ((i3 * (f1949044404440444 + i3)) % f1950044404440444 != 0) {
                                    f195104440444 = 27;
                                    f195204440444 = 64;
                                }
                                Intrinsics.checkNotNullExpressionValue(line, "it");
                                if (line == null) {
                                    try {
                                        break;
                                    } catch (IOException e) {
                                        C0458.m3817047F047F047F(e);
                                    }
                                } else if (StringsKt.contains$default(line, "qemu.hw.mainkeys", false, 2, (Object) null) || StringsKt.contains$default(line, "net.eth0.dns1", false, 2, (Object) null) || StringsKt.contains$default(line, "init.svc.console", false, 2, (Object) null) || StringsKt.contains$default(line, "ro.radio.use-ppp", false, 2, (Object) null)) {
                                    Contains$default++;
                                } else {
                                    Locale locale2 = Locale.ENGLISH;
                                    Intrinsics.checkNotNullExpressionValue(locale2, "ENGLISH");
                                    String upperCase = line.toUpperCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                                    if (!StringsKt.contains$default(upperCase, "GENYMOTION", false, 2, (Object) null)) {
                                        Intrinsics.checkNotNullExpressionValue(locale2, "ENGLISH");
                                        String upperCase2 = line.toUpperCase(locale2);
                                        Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(locale)");
                                        if (!StringsKt.contains$default(upperCase2, "GENYD", false, 2, (Object) null)) {
                                            if (StringsKt.contains$default(line, "rild.libpath", false, 2, (Object) null)) {
                                                if (StringsKt.contains$default(line, "/system/lib/libreference-ril.so", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            } else if (StringsKt.contains$default(line, "ro.hardware", false, 2, (Object) null)) {
                                                Intrinsics.checkNotNullExpressionValue(locale2, "ENGLISH");
                                                String upperCase3 = line.toUpperCase(locale2);
                                                Intrinsics.checkNotNullExpressionValue(upperCase3, "this as java.lang.String).toUpperCase(locale)");
                                                if (StringsKt.contains$default(upperCase3, "GOLDFISH", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            } else if (StringsKt.contains$default(line, "ro.build.type", false, 2, (Object) null)) {
                                                Contains$default = Contains$default;
                                                if (StringsKt.contains$default(line, "userdebug", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                                if (StringsKt.contains$default(line, "eng", false, 2, (Object) null)) {
                                                    Contains$default++;
                                                }
                                            }
                                        }
                                    }
                                    EmulatorData emulatorData2 = f19540478047804780478;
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
                                } catch (IOException e2) {
                                    C0458.m3817047F047F047F(e2);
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
                            } catch (IOException e3) {
                                C0458.m3817047F047F047F(e3);
                                if (((f195104440444 + f1949044404440444) * f195104440444) % f1950044404440444 != f195204440444) {
                                    f195104440444 = m39650444044404440444();
                                    f195204440444 = 68;
                                }
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                    bufferedReader = bufferedReader2;
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* JADX INFO: renamed from: ЃЃЃЃ04030403Ѓ, reason: contains not printable characters */
    private final int m396304030403(Context context) throws Throwable {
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
        int i = f195104440444;
        int i2 = f1949044404440444;
        int i3 = f1950044404440444;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f195104440444 = 96;
                f195204440444 = m39650444044404440444();
            }
            f195104440444 = 88;
            f195204440444 = m39650444044404440444();
        }
        arrayList.add("com.bluestacks.gamepophome");
        arrayList.add("com.bluestacks.filemanager");
        try {
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0237.m277804720472047204720472("P^Udb]Y$Zggn`jq,Boovh|y", (char) (C0326.m3169041504150415() ^ 1675860158), (char) (C0325.m3165041504150415() ^ (-1960808926)))).getMethod(C0237.m27820472047204720472("daoJZ[bW\\Y@S_QVS_", (char) (C0327.m317104150415() ^ (-125442630)), (char) (C0326.m3169041504150415() ^ 1675860189), (char) (C0328.m31720415041504150415() ^ 326586958)), null).invoke(context, null);
                int i4 = 0;
                for (String str : arrayList) {
                    try {
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                        if (launchIntentForPackage != null) {
                            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, PackageManager.ResolveInfoFlags.of(65536L));
                            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "if (Build.VERSION.SDK_IN…  )\n                    }");
                            if (!listQueryIntentActivities.isEmpty()) {
                                if (StringsKt.contains$default(str, "genymotion", false, 2, (Object) null)) {
                                    emulatorData = f19540478047804780478;
                                    if (emulatorData != null) {
                                        emulatorType = EmulatorData.EmulatorType.GENYMOTION;
                                        emulatorData.setEmulatorType(emulatorType);
                                    }
                                } else if (StringsKt.contains$default(str, "com.vphone.launcher", false, 2, (Object) null) || StringsKt.contains$default(str, "nox", false, 2, (Object) null)) {
                                    emulatorData = f19540478047804780478;
                                    if (emulatorData != null) {
                                        emulatorType = EmulatorData.EmulatorType.NOX_PLAYER;
                                        emulatorData.setEmulatorType(emulatorType);
                                    }
                                } else if (StringsKt.contains$default(str, "bluestacks", false, 2, (Object) null) && (emulatorData = f19540478047804780478) != null) {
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
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ЃЃЃЃЃ0403Ѓ, reason: contains not printable characters */
    private final int m39640403() {
        boolean z;
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            File file = new File("/proc/cpuinfo");
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                if (((f195104440444 + m3968044404440444()) * f195104440444) % m3967044404440444() != m39660444044404440444()) {
                    f195104440444 = 52;
                    f195204440444 = m39650444044404440444();
                }
                try {
                    Iterator it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        String str = (String) it.next();
                        if (StringsKt.contains$default(str, "GenuineIntel", false, 2, (Object) null) || StringsKt.contains$default(str, "AuthenticAMD", false, 2, (Object) null)) {
                            if (((f195104440444 + m3968044404440444()) * f195104440444) % f1950044404440444 != f195204440444) {
                                f195104440444 = 35;
                                f195204440444 = 16;
                            }
                            z = true;
                            break;
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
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
            Result.constructor-impl(Unit.INSTANCE);
            return i;
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
            return 0;
        }
    }

    /* JADX INFO: renamed from: ф044404440444ф0444ф, reason: contains not printable characters */
    public static int m39650444044404440444() {
        return 35;
    }

    /* JADX INFO: renamed from: ф04440444ф04440444ф, reason: contains not printable characters */
    public static int m39660444044404440444() {
        return 0;
    }

    /* JADX INFO: renamed from: фф04440444ф0444ф, reason: contains not printable characters */
    public static int m3967044404440444() {
        return 2;
    }

    /* JADX INFO: renamed from: фф0444ф04440444ф, reason: contains not printable characters */
    public static int m3968044404440444() {
        return 1;
    }

    /* JADX INFO: renamed from: ЃЃ0403040304030403Ѓ, reason: contains not printable characters */
    public final Object m39690403040304030403(Context context, Continuation<? super EmulatorData> continuation) {
        int i = f195104440444;
        if (((f1949044404440444 + i) * i) % f1950044404440444 != f195204440444) {
            f195104440444 = 97;
            f195204440444 = m39650444044404440444();
        }
        C0479 c0479 = new C0479(context, null);
        int i2 = f195104440444;
        if ((i2 * (f1949044404440444 + i2)) % m3967044404440444() != 0) {
            f195104440444 = m39650444044404440444();
            f1949044404440444 = m39650444044404440444();
        }
        return CoroutineScopeKt.coroutineScope(c0479, continuation);
    }
}
