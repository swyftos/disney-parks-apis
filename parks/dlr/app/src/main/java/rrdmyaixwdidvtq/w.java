package rrdmyaixwdidvtq;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import jq0.i1;
import jq0.z0;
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
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "", "calculateDiskSpace", "()J", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,181:1\n31#2:182\n27#3,4:183\n*S KotlinDebug\n*F\n+ 1 DeviceInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/DeviceInfoLogsProvider\n*L\n70#1:182\n73#1:183,4\n*E\n"})
public final class w extends jq0.d<JsonArray> {
    public static int j = 39;
    public static int k = 2;
    public static int l = 0;
    public static int m = 1;

    @NotNull
    private final Context h;

    @NotNull
    private final j i;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.DeviceInfoLogsProvider", f = "DeviceInfoLogsProvider.kt", i = {0, 0}, l = {158}, m = "provide", n = {"builder$iv", "$this$provide_u24lambda_u241"}, s = {"L$0", "L$1"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 48;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return w.this.f(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull Context context, @NotNull j jVar) {
        super(rrdmyaixwdidvtq.a.C0013a.a.n(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(jVar, "dataManager");
        this.h = context;
        this.i = jVar;
    }

    private final long i() {
        long j2;
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            int i = j;
            if (((m + i) * i) % k != l) {
                j = 94;
                l = k();
            }
            j2 = blockCountLong / 1048576;
        } catch (Exception unused) {
            j2 = 0;
        }
        if (((k() + m) * k()) % k != l) {
            j = k();
            l = k();
        }
        return j2;
    }

    public static int j() {
        return 1;
    }

    public static int k() {
        return 74;
    }

    public static int l() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) throws Exception {
        a aVar;
        Object obj;
        JsonObjectBuilder jsonObjectBuilder;
        JsonObjectBuilder jsonObjectBuilder2;
        boolean zIsKeyguardSecure;
        String strK;
        String string;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                PackageManager packageManager = (PackageManager) Class.forName(C0032.m13770472047204720472("IF+6LGQ\u001amw\u0012^]N7m[+s\u001euNS", (char) (C0065.m1430041504150415() ^ 1675860020), (char) (C0067.m14330415041504150415() ^ 326586987), (char) (C0064.m1426041504150415() ^ (-1960808928)))).getMethod(C0032.m137304720472047204720472("}|\ri{~\b~\u0006\u0005m\u0003\u0011\u0005\f\u000b\u0019", (char) (C0064.m1426041504150415() ^ (-1960808789)), (char) (C0066.m143204150415() ^ (-125442642))), null).invoke(this.h, null);
                try {
                    InetAddress inetAddressC = z0.c(this.h);
                    if (inetAddressC == null || (string = inetAddressC.toString()) == null) {
                        strK = null;
                    } else {
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (strSubstring != null) {
                            strK = i1.k(strSubstring);
                        } else {
                            strK = null;
                        }
                    }
                    objectRef.element = strK;
                    int i3 = Build.VERSION.SDK_INT;
                    PackageInfo packageInfo = i3 >= 33 ? packageManager.getPackageInfo(this.h.getPackageName(), PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(this.h.getPackageName(), 0);
                    longRef.element = packageInfo.firstInstallTime;
                    longRef2.element = packageInfo.lastUpdateTime;
                    if ((packageInfo.applicationInfo.flags & 1) == 0) {
                        booleanRef.element = (i3 >= 30 ? packageManager.getInstallSourceInfo(packageInfo.packageName).getInstallingPackageName() : packageManager.getInstallerPackageName(packageInfo.packageName)) == null;
                    }
                } catch (Exception e) {
                    t0.c(e);
                }
                try {
                    Result.Companion companion = Result.Companion;
                    KeyguardManager keyguardManager = (KeyguardManager) androidx.core.content.a.getSystemService(this.h, KeyguardManager.class);
                    if (keyguardManager != null) {
                        zIsKeyguardSecure = keyguardManager.isKeyguardSecure();
                        int i4 = j;
                        if (((m + i4) * i4) % k != l) {
                            j = 45;
                            l = k();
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
                String strC = jq0.h.c(((Boolean) obj).booleanValue());
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "os_platform", "Android");
                String str = Build.BOARD;
                Intrinsics.checkNotNullExpressionValue(str, "BOARD");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "board", i1.k(str));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "bootloader", Build.BOOTLOADER);
                String str2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(str2, "BRAND");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "brand", i1.k(str2));
                int i5 = j;
                if (((m + i5) * i5) % l() != l) {
                    j = 91;
                    l = 32;
                }
                String str3 = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(str3, "RELEASE");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "build_version", i1.k(str3));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "codename", Build.VERSION.CODENAME);
                String str4 = Build.DEVICE;
                Intrinsics.checkNotNullExpressionValue(str4, "DEVICE");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "device", i1.k(str4));
                String str5 = Build.DISPLAY;
                Intrinsics.checkNotNullExpressionValue(str5, "DISPLAY");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "display", i1.k(str5));
                String str6 = Build.FINGERPRINT;
                Intrinsics.checkNotNullExpressionValue(str6, "FINGERPRINT");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "fingerprint", i1.k(str6));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "hardware", Build.HARDWARE);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "incremental", Build.VERSION.INCREMENTAL);
                String str7 = Build.MANUFACTURER;
                Intrinsics.checkNotNullExpressionValue(str7, "MANUFACTURER");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "manufacturer", i1.k(str7));
                String str8 = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(str8, "MODEL");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "model", i1.k(str8));
                String str9 = Build.PRODUCT;
                Intrinsics.checkNotNullExpressionValue(str9, "PRODUCT");
                JsonElementBuildersKt.put(jsonObjectBuilder3, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, i1.k(str9));
                int i6 = Build.VERSION.SDK_INT;
                JsonElementBuildersKt.put(jsonObjectBuilder3, "sdk_code", String.valueOf(i6));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "tags", Build.TAGS);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time", Boxing.boxLong(Build.TIME));
                JsonElementBuildersKt.put(jsonObjectBuilder3, ServicesConstants.TYPE, Build.TYPE);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "user", Build.USER);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "preview_sdk_int", Boxing.boxInt(Build.VERSION.PREVIEW_SDK_INT));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "security_patch", Build.VERSION.SECURITY_PATCH);
                if (i6 >= 31) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "soc_manufacturer", androidx.camera.camera2.internal.compat.quirk.b.a());
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "soc_model", Build.SOC_MODEL);
                    int i7 = j;
                    if ((i7 * (j() + i7)) % k != 0) {
                        j = k();
                        k = 63;
                    }
                } else {
                    JsonNull jsonNull = JsonNull.INSTANCE;
                    jsonObjectBuilder3.put("soc_manufacturer", jsonNull);
                    jsonObjectBuilder3.put("soc_model", jsonNull);
                }
                String str10 = Build.ID;
                Intrinsics.checkNotNullExpressionValue(str10, "ID");
                String strK2 = i1.k(str10);
                int i8 = j;
                if ((i8 * (m + i8)) % l() != 0) {
                    j = 5;
                    l = k();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "build_id", strK2);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "first_install_time", Boxing.boxLong(longRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "ip", (String) objectRef.element);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "last_update_time", Boxing.boxLong(longRef2.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "lock_screen_enabled", strC);
                int i9 = j;
                if (((m + i9) * i9) % k != l) {
                    j = 95;
                    l = 9;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "parent_app_sideloaded", Boxing.boxBoolean(booleanRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "total_disk_space", String.valueOf(i()));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "unknown_sources_enabled", String.valueOf(z0.d(this.h)));
                TimeZone timeZone = TimeZone.getDefault();
                boolean zUseDaylightTime = timeZone.useDaylightTime();
                boolean zInDaylightTime = timeZone.inDaylightTime(Calendar.getInstance().getTime());
                int rawOffset = timeZone.getRawOffset() / 60000;
                int dSTSavings = zInDaylightTime ? (timeZone.getDSTSavings() / 60000) + rawOffset : rawOffset;
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_has_dst", Boxing.boxBoolean(zUseDaylightTime));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_in_dst", Boxing.boxBoolean(zInDaylightTime));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_std_offset", Boxing.boxInt(rawOffset));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time_tz_offset_minutes", Boxing.boxInt(dSTSavings));
                Object systemService = this.h.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                JsonElementBuildersKt.put(jsonObjectBuilder3, "accessibility_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(10)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "alarm_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(4)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "is_audio_active", audioManager != null ? Boxing.boxBoolean(audioManager.isMusicActive()) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "music_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(3)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "notification_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(5)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "ring_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(2)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "system_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(1)) : null);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "voice_call_volume", audioManager != null ? Boxing.boxInt(audioManager.getStreamVolume(0)) : null);
                j jVar = this.i;
                List<? extends jq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.t());
                aVar.o = jsonObjectBuilder3;
                aVar.p = jsonObjectBuilder3;
                aVar.s = 1;
                objA = jVar.a(listListOf, aVar);
                if (objA == coroutine_suspended) {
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
            jsonObjectBuilder = (JsonObjectBuilder) aVar.p;
            jsonObjectBuilder2 = (JsonObjectBuilder) aVar.o;
            int i11 = j;
            if (((m + i11) * i11) % k != l) {
                j = k();
                l = 24;
            }
            ResultKt.throwOnFailure(objA);
        }
        List list = (List) ((f) objA).e(rrdmyaixwdidvtq.a.a.t());
        JsonElementBuildersKt.put(jsonObjectBuilder, "cell_number", list != null ? (String) CollectionsKt.getOrNull(list, 0) : null);
        JsonElementBuildersKt.put(jsonObjectBuilder, "cell_number_2", list != null ? (String) CollectionsKt.getOrNull(list, 1) : null);
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuilder2.build()));
    }
}
