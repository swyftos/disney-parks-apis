package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l {
    public final String a;

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public l(bj.d dVar, xi.b bVar) {
        JsonConfig.SessionReplay sessionReplay;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        StringBuilder sb = new StringBuilder();
        String strF = dVar.f(bj.c.DEVELOPER_SESSION_REPLAY_URL, "from_configuration");
        if (Intrinsics.areEqual(strF, "from_configuration")) {
            JsonConfig.ProjectConfiguration projectConfigurationB = bVar.b();
            strF = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? null : sessionReplay.getEndpoint();
            if (strF == null) {
                strF = "";
            }
        } else if (strF == null) {
            strF = "";
        }
        sb.append(strF);
        sb.append("/v2/recording-mobile");
        this.a = sb.toString();
    }
}
