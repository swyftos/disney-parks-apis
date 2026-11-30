package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class mi {
    public final dj.e a;
    public final xi.b b;

    public mi(dj.e eVar, xi.b bVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = eVar;
        this.b = bVar;
    }

    public JSONObject a(rf rfVar) throws JSONException {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        JSONObject jSONObject = new JSONObject();
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        if (projectConfigurationB != null) {
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, projectConfigurationB.getCsProjectId());
        }
        jSONObject.put("application", this.a.getBuildInformation().c());
        jSONObject.put(MapBundleKey.MapObjKey.OBJ_LEVEL, "info");
        jSONObject.put("version", this.a.getBuildInformation().i());
        jSONObject.put("date", System.currentTimeMillis());
        String strG = this.a.g();
        if (strG == null) {
            strG = "";
        }
        jSONObject.put("device_model", strG);
        jSONObject.put("os_type", "android");
        jSONObject.put("os_version", this.a.h());
        jSONObject.put("os_api", this.a.i());
        jSONObject.put("bundle_id", this.a.getBuildInformation().b());
        jSONObject.put("app_version", this.a.getBuildInformation().d());
        jSONObject.put("app_build_version", this.a.getBuildInformation().e());
        jSONObject.put("report", rfVar.a);
        return jSONObject;
    }

    public abstract JSONObject b(rf rfVar);
}
