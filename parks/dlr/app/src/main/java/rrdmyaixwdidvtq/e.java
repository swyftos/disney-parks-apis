package rrdmyaixwdidvtq;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.PowerManager;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/datacollection/core/PowerManagerLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Landroid/os/PowerManager;", "powerManager", "", "getLocationPowerSaveMode", "(Landroid/os/PowerManager;)Ljava/lang/String;", "getThermalStatus", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPowerManagerLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PowerManagerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/PowerManagerLogsProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,76:1\n31#2:77\n27#3,4:78\n27#3,4:82\n*S KotlinDebug\n*F\n+ 1 PowerManagerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/PowerManagerLogsProvider\n*L\n19#1:77\n21#1:78,4\n35#1:82,4\n*E\n"})
public final class e extends jq0.d<JsonArray> {
    public static int i = 46;
    public static int j = 1;
    public static int k = 2;
    public static int l;

    @NotNull
    private final Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull Context context) {
        super(a.C0013a.a.m(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    @TargetApi(29)
    private final String i(PowerManager powerManager) {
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
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                int i2 = i;
                if (((j + i2) * i2) % k != l) {
                    int iM = m();
                    i = iM;
                    l = 65;
                    if (((iM + l()) * i) % k != l) {
                        i = 15;
                        l = 40;
                    }
                }
                return "THERMAL_STATUS_EMERGENCY";
            case OppOrderState.CANCELLED /* 6 */:
                return "THERMAL_STATUS_SHUTDOWN";
            default:
                return "THERMAL_STATUS_NONE";
        }
    }

    @TargetApi(28)
    private final String j(PowerManager powerManager) {
        int locationPowerSaveMode = powerManager.getLocationPowerSaveMode();
        if (locationPowerSaveMode == 0) {
            return "LOCATION_MODE_NO_CHANGE";
        }
        if (locationPowerSaveMode == 1) {
            if (((m() + j) * m()) % k != l) {
                i = m();
                l = 80;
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
        int i2 = i;
        if ((i2 * (j + i2)) % k != 0) {
            i = m();
            l = m();
        }
        return "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF";
    }

    public static int k() {
        return 0;
    }

    public static int l() {
        return 1;
    }

    public static int m() {
        return 96;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        JsonObject jsonObjectBuild;
        int i2 = i;
        if (((j + i2) * i2) % k != k()) {
            i = 84;
            j = 82;
            int iM = m();
            if ((iM * (j + iM)) % k != 0) {
                i = m();
                j = 38;
            }
        }
        PowerManager powerManager = (PowerManager) androidx.core.content.a.getSystemService(this.h, PowerManager.class);
        if (powerManager != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "thermal_status", i(powerManager));
            JsonElementBuildersKt.put(jsonObjectBuilder, "location_power_save_mode", j(powerManager));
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
