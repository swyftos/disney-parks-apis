package rrdmyaixwdidvtq;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνΰννΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSystemSettingsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemSettingsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,127:1\n27#2,4:128\n*S KotlinDebug\n*F\n+ 1 SystemSettingsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/SystemSettingsLogsProvider\n*L\n19#1:128,4\n*E\n"})
public final class C0087 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: у0443044304430443уу, reason: contains not printable characters */
    public static int f2220443044304430443 = 0;

    /* JADX INFO: renamed from: у04430443у0443уу, reason: contains not printable characters */
    public static int f223044304430443 = 90;

    /* JADX INFO: renamed from: ууу04430443уу, reason: contains not printable characters */
    public static int f22404430443 = 1;

    /* JADX INFO: renamed from: ууууу0443у, reason: contains not printable characters */
    public static int f2250443 = 2;

    /* JADX INFO: renamed from: ѓ04530453ѓѓ0453ѓ, reason: contains not printable characters */
    private final ContentResolver f226045304530453;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0087(Context context) {
        super(C0058.C0059.f6604630463.m192904540454045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f226045304530453 = context.getContentResolver();
    }

    /* JADX INFO: renamed from: у0443у04430443уу, reason: contains not printable characters */
    public static int m2078044304430443() {
        return 2;
    }

    /* JADX INFO: renamed from: уу044304430443уу, reason: contains not printable characters */
    public static int m2079044304430443() {
        return 4;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0073
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        int i = f223044304430443;
        if (((f22404430443 + i) * i) % m2078044304430443() != f2220443044304430443) {
            f223044304430443 = 44;
            f2220443044304430443 = 16;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        ContentResolver contentResolver = this.f226045304530453;
        int i2 = f223044304430443;
        if (((f22404430443 + i2) * i2) % f2250443 != f2220443044304430443) {
            f223044304430443 = m2079044304430443();
            f2220443044304430443 = m2079044304430443();
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "wait_for_debugger", Settings.Global.getString(contentResolver, "wait_for_debugger"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "wifi_networks_available_notification_on", Settings.Global.getString(this.f226045304530453, "wifi_networks_available_notification_on"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "accelerometer_rotation", Settings.System.getString(this.f226045304530453, "accelerometer_rotation"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "dtmf_tone_type_when_dialing", Settings.System.getString(this.f226045304530453, "dtmf_tone_type"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "dtmf_tone_when_dialing", Settings.System.getString(this.f226045304530453, "dtmf_tone"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "end_button_behavior", Settings.System.getString(this.f226045304530453, "end_button_behavior"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "font_scale", Settings.System.getString(this.f226045304530453, "font_scale"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "haptic_feedback_enabled", Settings.System.getString(this.f226045304530453, "haptic_feedback_enabled"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "mode_ringer_streams_affected", Settings.System.getString(this.f226045304530453, "mode_ringer_streams_affected"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "notification_sound", Settings.System.getString(this.f226045304530453, "notification_sound"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "mute_streams_affected", Settings.System.getString(this.f226045304530453, "mute_streams_affected"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "ringtone", Settings.System.getString(this.f226045304530453, "ringtone"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_brightness", Settings.System.getString(this.f226045304530453, "screen_brightness"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_brightness_mode", Settings.System.getString(this.f226045304530453, "screen_brightness_mode"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "screen_off_timeout", Settings.System.getString(this.f226045304530453, "screen_off_timeout"));
        int i3 = f223044304430443;
        if ((i3 * (f22404430443 + i3)) % m2078044304430443() != 0) {
            f223044304430443 = m2079044304430443();
            f22404430443 = 55;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "sound_effects_enabled", Settings.System.getString(this.f226045304530453, "sound_effects_enabled"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_caps", Settings.System.getString(this.f226045304530453, "auto_caps"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_punctuate", Settings.System.getString(this.f226045304530453, "auto_punctuate"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_auto_replace", Settings.System.getString(this.f226045304530453, "auto_replace"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_show_password", Settings.System.getString(this.f226045304530453, "show_password"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "time_12_24", Settings.System.getString(this.f226045304530453, "time_12_24"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "vibrate_on", Settings.System.getString(this.f226045304530453, "vibrate_on"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "vibrate_when_ringing", Settings.System.getString(this.f226045304530453, "vibrate_when_ringing"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "external_storage_state", Environment.getExternalStorageState());
        JsonElementBuildersKt.put(jsonObjectBuilder, "accessibility_enabled", Settings.Secure.getString(this.f226045304530453, "accessibility_enabled"));
        return new JsonArray(CollectionsKt.listOf(jsonObjectBuilder.build()));
    }
}
