package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class mi {

    @NotNull
    public final fj.e a;

    @NotNull
    public final zi.b b;

    public mi(@NotNull fj.e eVar, @NotNull zi.b bVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = eVar;
        this.b = bVar;
    }

    @NotNull
    public JSONObject a(@NotNull rf rfVar) throws JSONException {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        JSONObject jSONObject = new JSONObject();
        JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
        if (projectConfigurationB != null) {
            jSONObject.put("pid", projectConfigurationB.getCsProjectId());
        }
        jSONObject.put("application", this.a.getBuildInformation().c());
        jSONObject.put("level", "info");
        jSONObject.put("version", this.a.getBuildInformation().i());
        jSONObject.put("date", System.currentTimeMillis());
        String strG = this.a.g();
        if (strG == null) {
            strG = ResidentOffersDataFactory.EMPTY_STRING;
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

    @NotNull
    public abstract JSONObject b(@NotNull rf rfVar);
}
