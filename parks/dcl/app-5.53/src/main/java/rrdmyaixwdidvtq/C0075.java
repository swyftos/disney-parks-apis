package rrdmyaixwdidvtq;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰννΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0003J\u0011\u0010\u000b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/datacollection/core/PowerManagerLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getLocationPowerSaveMode", "", "powerManager", "Landroid/os/PowerManager;", "getThermalStatus", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPowerManagerLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PowerManagerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/PowerManagerLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,76:1\n31#2:77\n27#3,4:78\n27#3,4:82\n*S KotlinDebug\n*F\n+ 1 PowerManagerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/PowerManagerLogsProvider\n*L\n19#1:77\n21#1:78,4\n35#1:82,4\n*E\n"})
public final class C0075 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: њ045A045A045Aњњ045A, reason: contains not printable characters */
    public static int f143045A045A045A045A = 2;

    /* JADX INFO: renamed from: њ045Aњњ045Aњ045A, reason: contains not printable characters */
    public static int f144045A045A045A = 0;

    /* JADX INFO: renamed from: њњ045A045Aњњ045A, reason: contains not printable characters */
    public static int f145045A045A045A = 1;

    /* JADX INFO: renamed from: њњњ045Aњњ045A, reason: contains not printable characters */
    public static int f146045A045A = 46;

    /* JADX INFO: renamed from: ч0447ч0447ч04470447, reason: contains not printable characters */
    private final Context f1470447044704470447;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0075(Context context) {
        super(C0058.C0059.f6604630463.m1936045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f1470447044704470447 = context;
    }

    @TargetApi(DelegateType.LOTTIE_VIEW)
    /* JADX INFO: renamed from: Х0425ХХ042504250425, reason: contains not printable characters */
    private final String m20230425042504250425(PowerManager powerManager) {
        switch (powerManager.getCurrentThermalStatus()) {
            case 0:
                return "THERMAL_STATUS_NONE";
            case 1:
                return "THERMAL_STATUS_LIGHT";
            case 2:
                return "THERMAL_STATUS_MODERATE";
            case 3:
                return "THERMAL_STATUS_SEVERE";
            case 4:
                return "THERMAL_STATUS_CRITICAL";
            case 5:
                int i = f146045A045A;
                if (((f145045A045A045A + i) * i) % f143045A045A045A045A != f144045A045A045A) {
                    int iM2027045A045A = m2027045A045A();
                    f146045A045A = iM2027045A045A;
                    f144045A045A045A = 65;
                    if (((iM2027045A045A + m2026045A045A045A()) * f146045A045A) % f143045A045A045A045A != f144045A045A045A) {
                        f146045A045A = 15;
                        f144045A045A045A = 40;
                    }
                }
                return "THERMAL_STATUS_EMERGENCY";
            case 6:
                return "THERMAL_STATUS_SHUTDOWN";
            default:
                return "THERMAL_STATUS_NONE";
        }
    }

    @TargetApi(DelegateType.HELP_PRIVACY)
    /* JADX INFO: renamed from: ХХХХ042504250425, reason: contains not printable characters */
    private final String m2024042504250425(PowerManager powerManager) {
        int locationPowerSaveMode = powerManager.getLocationPowerSaveMode();
        if (locationPowerSaveMode == 0) {
            return "LOCATION_MODE_NO_CHANGE";
        }
        if (locationPowerSaveMode == 1) {
            if (((m2027045A045A() + f145045A045A045A) * m2027045A045A()) % f143045A045A045A045A != f144045A045A045A) {
                f146045A045A = m2027045A045A();
                f144045A045A045A = 80;
            }
            return "LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF";
        }
        if (locationPowerSaveMode == 2) {
            return "LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF";
        }
        if (locationPowerSaveMode == 3) {
            return "LOCATION_MODE_FOREGROUND_ONLY";
        }
        if (locationPowerSaveMode != 4) {
            return "LOCATION_MODE_NO_CHANGE";
        }
        int i = f146045A045A;
        if ((i * (f145045A045A045A + i)) % f143045A045A045A045A != 0) {
            f146045A045A = m2027045A045A();
            f144045A045A045A = m2027045A045A();
        }
        return "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF";
    }

    /* JADX INFO: renamed from: њ045Aњ045Aњњ045A, reason: contains not printable characters */
    public static int m2025045A045A045A() {
        return 0;
    }

    /* JADX INFO: renamed from: њњ045Aњ045Aњ045A, reason: contains not printable characters */
    public static int m2026045A045A045A() {
        return 1;
    }

    /* JADX INFO: renamed from: њњњњ045Aњ045A, reason: contains not printable characters */
    public static int m2027045A045A() {
        return 96;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        JsonObject jsonObjectBuild;
        int i = f146045A045A;
        if (((f145045A045A045A + i) * i) % f143045A045A045A045A != m2025045A045A045A()) {
            f146045A045A = 84;
            f145045A045A045A = 82;
            int iM2027045A045A = m2027045A045A();
            if ((iM2027045A045A * (f145045A045A045A + iM2027045A045A)) % f143045A045A045A045A != 0) {
                f146045A045A = m2027045A045A();
                f145045A045A045A = 38;
            }
        }
        PowerManager powerManager = (PowerManager) ContextCompat.getSystemService(this.f1470447044704470447, PowerManager.class);
        if (powerManager != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "thermal_status", m20230425042504250425(powerManager));
            JsonElementBuildersKt.put(jsonObjectBuilder, "location_power_save_mode", m2024042504250425(powerManager));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_power_save_mode", Boxing.boxBoolean(powerManager.isPowerSaveMode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_interactive", Boxing.boxBoolean(powerManager.isInteractive()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "is_device_idle", Boxing.boxBoolean(powerManager.isDeviceIdleMode()));
            jsonObjectBuild = jsonObjectBuilder.build();
        } else {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonNull jsonNull = JsonNull.INSTANCE;
            jsonObjectBuilder2.put("thermal_status", jsonNull);
            jsonObjectBuilder2.put("location_power_save_mode", jsonNull);
            JsonElementBuildersKt.put(jsonObjectBuilder2, "is_power_save_mode", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "is_interactive", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "is_device_idle", Boxing.boxBoolean(false));
            jsonObjectBuild = jsonObjectBuilder2.build();
        }
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuild));
    }
}
