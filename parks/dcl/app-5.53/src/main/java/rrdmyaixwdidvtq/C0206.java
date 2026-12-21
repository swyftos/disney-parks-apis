package rrdmyaixwdidvtq;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑμμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\u0011\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "dataManager", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "calculateDiskSpace", "", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDeviceInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,181:1\n31#2:182\n27#3,4:183\n*S KotlinDebug\n*F\n+ 1 DeviceInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider\n*L\n70#1:182\n73#1:183,4\n*E\n"})
public final class C0206 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: Ѻ047A047A047A047A047AѺ, reason: contains not printable characters */
    public static int f748047A047A047A047A047A = 1;

    /* JADX INFO: renamed from: ѺѺ047A047A047A047AѺ, reason: contains not printable characters */
    public static int f749047A047A047A047A = 0;

    /* JADX INFO: renamed from: ѺѺ047AѺ047A047AѺ, reason: contains not printable characters */
    public static int f750047A047A047A = 39;

    /* JADX INFO: renamed from: ѺѺѺ047A047A047AѺ, reason: contains not printable characters */
    public static int f751047A047A047A = 2;

    /* JADX INFO: renamed from: й0439й043904390439й, reason: contains not printable characters */
    private final Context f7520439043904390439;

    /* JADX INFO: renamed from: йй0439043904390439й, reason: contains not printable characters */
    private final C0089 f7530439043904390439;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.μμϑϑμμϑ$μϑϑϑμμϑ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.DeviceInfoLogsProvider", f = "DeviceInfoLogsProvider.kt", i = {0, 0}, l = {158}, m = "provide", n = {"builder$iv", "$this$provide_u24lambda_u241"}, s = {"L$0", "L$1"})
    public static final class C0207 extends ContinuationImpl {

        /* JADX INFO: renamed from: й04390439043904390439й, reason: contains not printable characters */
        public Object f75404390439043904390439;

        /* JADX INFO: renamed from: й04390439ййй0439, reason: contains not printable characters */
        public int f755043904390439;

        /* JADX INFO: renamed from: й0439йййй0439, reason: contains not printable characters */
        public /* synthetic */ Object f75604390439;

        /* JADX INFO: renamed from: йййййй0439, reason: contains not printable characters */
        public Object f7580439;

        public C0207(Continuation<? super C0207> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ѻ047A047AѺѺѺ047A, reason: contains not printable characters */
        public static int m2657047A047A047A() {
            return 1;
        }

        /* JADX INFO: renamed from: Ѻ047AѺѺѺѺ047A, reason: contains not printable characters */
        public static int m2658047A047A() {
            return 48;
        }

        /* JADX INFO: renamed from: ѺѺ047AѺѺѺ047A, reason: contains not printable characters */
        public static int m2659047A047A() {
            return 0;
        }

        /* JADX INFO: renamed from: ѺѺѺ047AѺѺ047A, reason: contains not printable characters */
        public static int m2660047A047A() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            if (((m2658047A047A() + m2657047A047A047A()) * m2658047A047A()) % m2660047A047A() != m2659047A047A()) {
                int iM2658047A047A = m2658047A047A();
                int iM2657047A047A047A = (iM2658047A047A * (m2657047A047A047A() + iM2658047A047A)) % m2660047A047A();
            }
            this.f75604390439 = obj;
            this.f755043904390439 |= Integer.MIN_VALUE;
            return C0206.this.mo19610464046404640464(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0206(Context context, C0089 c0089) {
        super(C0058.C0059.f6604630463.m1937045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        this.f7520439043904390439 = context;
        this.f7530439043904390439 = c0089;
    }

    /* JADX INFO: renamed from: ХХ0425ХХ0425Х, reason: contains not printable characters */
    private final long m265304250425() {
        long j;
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            int i = f750047A047A047A;
            if (((f748047A047A047A047A047A + i) * i) % f751047A047A047A != f749047A047A047A047A) {
                f750047A047A047A = 94;
                f749047A047A047A047A = m2655047A047A047A047A();
            }
            j = blockCountLong / 1048576;
        } catch (Exception unused) {
            j = 0;
        }
        if (((m2655047A047A047A047A() + f748047A047A047A047A047A) * m2655047A047A047A047A()) % f751047A047A047A != f749047A047A047A047A) {
            f750047A047A047A = m2655047A047A047A047A();
            f749047A047A047A047A = m2655047A047A047A047A();
        }
        return j;
    }

    /* JADX INFO: renamed from: Ѻ047A047AѺ047A047AѺ, reason: contains not printable characters */
    public static int m2654047A047A047A047A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѻ047AѺ047A047A047AѺ, reason: contains not printable characters */
    public static int m2655047A047A047A047A() {
        return 74;
    }

    /* JADX INFO: renamed from: ѺѺѺѺѺѺ047A, reason: contains not printable characters */
    public static int m2656047A() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) throws Exception {
        C0207 c0207;
        Object obj;
        JsonObjectBuilder jsonObjectBuilder;
        JsonObjectBuilder jsonObjectBuilder2;
        boolean zIsKeyguardSecure;
        String strM3939047F047F;
        String string;
        if (continuation instanceof C0207) {
            c0207 = (C0207) continuation;
            int i = c0207.f755043904390439;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0207.f755043904390439 = i - Integer.MIN_VALUE;
            } else {
                c0207 = new C0207(continuation);
            }
        } else {
            c0207 = new C0207(continuation);
        }
        Object objM209004230423042304230423 = c0207.f75604390439;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0207.f755043904390439;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM209004230423042304230423);
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0237.m27820472047204720472("IF+6LGQ\u001amw\u0012^]N7m[+s\u001euNS", (char) (C0326.m3169041504150415() ^ 1675860020), (char) (C0328.m31720415041504150415() ^ 326586987), (char) (C0325.m3165041504150415() ^ (-1960808928)))).getMethod(C0237.m277804720472047204720472("}|\ri{~\b~\u0006\u0005m\u0003\u0011\u0005\f\u000b\u0019", (char) (C0325.m3165041504150415() ^ (-1960808789)), (char) (C0327.m317104150415() ^ (-125442642))), null).invoke(this.f7520439043904390439, null);
                try {
                    InetAddress inetAddressM3747047F047F = C0441.m3747047F047F(this.f7520439043904390439);
                    if (inetAddressM3747047F047F == null || (string = inetAddressM3747047F047F.toString()) == null) {
                        strM3939047F047F = null;
                    } else {
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (strSubstring != null) {
                            strM3939047F047F = C0476.m3939047F047F(strSubstring);
                        } else {
                            strM3939047F047F = null;
                        }
                    }
                    objectRef.element = strM3939047F047F;
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.f7520439043904390439.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                    longRef.element = packageInfo.firstInstallTime;
                    longRef2.element = packageInfo.lastUpdateTime;
                    if ((packageInfo.applicationInfo.flags & 1) == 0) {
                        booleanRef.element = packageManager.getInstallSourceInfo(packageInfo.packageName).getInstallingPackageName() == null;
                    }
                } catch (Exception e) {
                    C0458.m3817047F047F047F(e);
                }
                try {
                    Result.Companion companion = Result.Companion;
                    KeyguardManager keyguardManager = (KeyguardManager) ContextCompat.getSystemService(this.f7520439043904390439, KeyguardManager.class);
                    if (keyguardManager != null) {
                        zIsKeyguardSecure = keyguardManager.isKeyguardSecure();
                        int i3 = f750047A047A047A;
                        if (((f748047A047A047A047A047A + i3) * i3) % f751047A047A047A != f749047A047A047A047A) {
                            f750047A047A047A = 45;
                            f749047A047A047A047A = m2655047A047A047A047A();
                        }
                    } else {
                        zIsKeyguardSecure = false;
                    }
                    obj = Result.constructor-impl(Boxing.boxBoolean(zIsKeyguardSecure));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.isFailure-impl(obj)) {
                    obj = boolBoxBoolean;
                }
                String strM2045043B043B043B043B = C0079.m2045043B043B043B043B(((Boolean) obj).booleanValue());
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "os_platform", "Android");
                String str = Build.BOARD;
                Intrinsics.checkNotNullExpressionValue(str, "BOARD");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "board", C0476.m3939047F047F(str));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "bootloader", Build.BOOTLOADER);
                String str2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(str2, "BRAND");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "brand", C0476.m3939047F047F(str2));
                int i4 = f750047A047A047A;
                if (((f748047A047A047A047A047A + i4) * i4) % m2656047A() != f749047A047A047A047A) {
                    f750047A047A047A = 91;
                    f749047A047A047A047A = 32;
                }
                String str3 = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(str3, "RELEASE");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "build_version", C0476.m3939047F047F(str3));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "codename", Build.VERSION.CODENAME);
                String str4 = Build.DEVICE;
                Intrinsics.checkNotNullExpressionValue(str4, "DEVICE");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "device", C0476.m3939047F047F(str4));
                String str5 = Build.DISPLAY;
                Intrinsics.checkNotNullExpressionValue(str5, "DISPLAY");
                JsonElementBuildersKt.put(jsonObjectBuilder3, WebConstants.ALERT_DISPLAY, C0476.m3939047F047F(str5));
                String str6 = Build.FINGERPRINT;
                Intrinsics.checkNotNullExpressionValue(str6, "FINGERPRINT");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "fingerprint", C0476.m3939047F047F(str6));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "hardware", Build.HARDWARE);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "incremental", Build.VERSION.INCREMENTAL);
                String str7 = Build.MANUFACTURER;
                Intrinsics.checkNotNullExpressionValue(str7, "MANUFACTURER");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "manufacturer", C0476.m3939047F047F(str7));
                String str8 = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(str8, "MODEL");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "model", C0476.m3939047F047F(str8));
                String str9 = Build.PRODUCT;
                Intrinsics.checkNotNullExpressionValue(str9, "PRODUCT");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "product", C0476.m3939047F047F(str9));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "sdk_code", String.valueOf(Build.VERSION.SDK_INT));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "tags", Build.TAGS);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time", Boxing.boxLong(Build.TIME));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "type", Build.TYPE);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "user", Build.USER);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "preview_sdk_int", Boxing.boxInt(Build.VERSION.PREVIEW_SDK_INT));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "security_patch", Build.VERSION.SECURITY_PATCH);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "soc_manufacturer", Build.SOC_MANUFACTURER);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "soc_model", Build.SOC_MODEL);
                int i5 = f750047A047A047A;
                if ((i5 * (m2654047A047A047A047A() + i5)) % f751047A047A047A != 0) {
                    f750047A047A047A = m2655047A047A047A047A();
                    f751047A047A047A = 63;
                }
                String str10 = Build.ID;
                Intrinsics.checkNotNullExpressionValue(str10, "ID");
                String strM3939047F047F2 = C0476.m3939047F047F(str10);
                int i6 = f750047A047A047A;
                if ((i6 * (f748047A047A047A047A047A + i6)) % m2656047A() != 0) {
                    f750047A047A047A = 5;
                    f749047A047A047A047A = m2655047A047A047A047A();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "build_id", strM3939047F047F2);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "first_install_time", Boxing.boxLong(longRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "ip", (String) objectRef.element);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "last_update_time", Boxing.boxLong(longRef2.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "lock_screen_enabled", strM2045043B043B043B043B);
                int i7 = f750047A047A047A;
                if (((f748047A047A047A047A047A + i7) * i7) % f751047A047A047A != f749047A047A047A047A) {
                    f750047A047A047A = 95;
                    f749047A047A047A047A = 9;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "parent_app_sideloaded", Boxing.boxBoolean(booleanRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "total_disk_space", String.valueOf(m265304250425()));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "unknown_sources_enabled", String.valueOf(C0441.m3748047F(this.f7520439043904390439)));
                TimeZone timeZone = TimeZone.getDefault();
                boolean zUseDaylightTime = timeZone.useDaylightTime();
                boolean zInDaylightTime = timeZone.inDaylightTime(Calendar.getInstance().getTime());
                int rawOffset = timeZone.getRawOffset() / 60000;
                int dSTSavings = zInDaylightTime ? (timeZone.getDSTSavings() / 60000) + rawOffset : rawOffset;
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_has_dst", Boxing.boxBoolean(zUseDaylightTime));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_in_dst", Boxing.boxBoolean(zInDaylightTime));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_std_offset", Boxing.boxInt(rawOffset));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_offset_minutes", Boxing.boxInt(dSTSavings));
                Object systemService = this.f7520439043904390439.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                JsonElementBuildersKt.put(jsonObjectBuilder3, "accessibility_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(10)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "alarm_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(4)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "is_audio_active", audioManager != null ? Boxing.boxBoolean(audioManager.isMusicActive()) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "music_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(3)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "notification_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(5)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "ring_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(2)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "system_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(1)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "voice_call_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(0)) : null);
                C0089 c0089 = this.f7530439043904390439;
                List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.f80453045304530453.m191204230423());
                c0207.f75404390439043904390439 = jsonObjectBuilder3;
                c0207.f7580439 = jsonObjectBuilder3;
                c0207.f755043904390439 = 1;
                objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0207);
                if (objM209004230423042304230423 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonObjectBuilder = jsonObjectBuilder3;
                jsonObjectBuilder2 = jsonObjectBuilder;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            } catch (Exception e3) {
                throw e3;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jsonObjectBuilder = (JsonObjectBuilder) c0207.f7580439;
            jsonObjectBuilder2 = (JsonObjectBuilder) c0207.f75404390439043904390439;
            int i8 = f750047A047A047A;
            if (((f748047A047A047A047A047A + i8) * i8) % f751047A047A047A != f749047A047A047A047A) {
                f750047A047A047A = m2655047A047A047A047A();
                f749047A047A047A047A = 24;
            }
            ResultKt.throwOnFailure(objM209004230423042304230423);
        }
        List list = (List) ((C0076) objM209004230423042304230423).m2032045404540454(C0058.f80453045304530453.m191204230423());
        JsonElementBuildersKt.put(jsonObjectBuilder, "cell_number", list != null ? (String) CollectionsKt.getOrNull(list, 0) : null);
        JsonElementBuildersKt.put(jsonObjectBuilder, "cell_number_2", list != null ? (String) CollectionsKt.getOrNull(list, 1) : null);
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuilder2.build()));
    }
}
