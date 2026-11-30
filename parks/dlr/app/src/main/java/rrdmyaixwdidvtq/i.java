package rrdmyaixwdidvtq;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "resolver", "Landroid/content/ContentResolver;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemSettingsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemSettingsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,127:1\n27#2,4:128\n*S KotlinDebug\n*F\n+ 1 SystemSettingsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider\n*L\n19#1:128,4\n*E\n"})
public final class i extends jq0.d<JsonArray> {
    public static int i = 90;
    public static int j = 1;
    public static int k = 0;
    public static int l = 2;
    private final ContentResolver h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Context context) {
        super(a.C0013a.a.f(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context.getContentResolver();
    }

    public static int i() {
        return 2;
    }

    public static int j() {
        return 4;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        int i2 = i;
        if (((j + i2) * i2) % i() != k) {
            i = 44;
            k = 16;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        ContentResolver contentResolver = this.h;
        int i3 = i;
        if (((j + i3) * i3) % l != k) {
            i = j();
            k = j();
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "wait_for_debugger", Settings.Global.getString(contentResolver, "wait_for_debugger"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "wifi_networks_available_notification_on", Settings.Global.getString(this.h, "wifi_networks_available_notification_on"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "accelerometer_rotation", Settings.System.getString(this.h, "accelerometer_rotation"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "dtmf_tone_type_when_dialing", Settings.System.getString(this.h, "dtmf_tone_type"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "dtmf_tone_when_dialing", Settings.System.getString(this.h, "dtmf_tone"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "end_button_behavior", Settings.System.getString(this.h, "end_button_behavior"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "font_scale", Settings.System.getString(this.h, "font_scale"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "haptic_feedback_enabled", Settings.System.getString(this.h, "haptic_feedback_enabled"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "mode_ringer_streams_affected", Settings.System.getString(this.h, "mode_ringer_streams_affected"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "notification_sound", Settings.System.getString(this.h, "notification_sound"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "mute_streams_affected", Settings.System.getString(this.h, "mute_streams_affected"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "ringtone", Settings.System.getString(this.h, "ringtone"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_brightness", Settings.System.getString(this.h, "screen_brightness"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_brightness_mode", Settings.System.getString(this.h, "screen_brightness_mode"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_off_timeout", Settings.System.getString(this.h, "screen_off_timeout"));
        int i4 = i;
        if ((i4 * (j + i4)) % i() != 0) {
            i = j();
            j = 55;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "sound_effects_enabled", Settings.System.getString(this.h, "sound_effects_enabled"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_caps", Settings.System.getString(this.h, "auto_caps"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_punctuate", Settings.System.getString(this.h, "auto_punctuate"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_replace", Settings.System.getString(this.h, "auto_replace"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_show_password", Settings.System.getString(this.h, "show_password"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "time_12_24", Settings.System.getString(this.h, "time_12_24"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "vibrate_on", Settings.System.getString(this.h, "vibrate_on"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "vibrate_when_ringing", Settings.System.getString(this.h, "vibrate_when_ringing"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "external_storage_state", Environment.getExternalStorageState());
        JsonElementBuildersKt.put(jsonObjectBuilder, "accessibility_enabled", Settings.Secure.getString(this.h, "accessibility_enabled"));
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuilder.build()));
    }
}
