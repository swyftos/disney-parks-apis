package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class l {

    @NotNull
    public final String a;

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public l(@NotNull dj.d dVar, @NotNull zi.b bVar) {
        JsonConfig.SessionReplay sessionReplay;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        StringBuilder sb = new StringBuilder();
        String strF = dVar.f(dj.c.DEVELOPER_SESSION_REPLAY_URL, "from_configuration");
        if (Intrinsics.areEqual(strF, "from_configuration")) {
            JsonConfig.ProjectConfiguration projectConfigurationB = bVar.b();
            strF = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? null : sessionReplay.getEndpoint();
            if (strF == null) {
                strF = ResidentOffersDataFactory.EMPTY_STRING;
            }
        } else if (strF == null) {
            strF = ResidentOffersDataFactory.EMPTY_STRING;
        }
        sb.append(strF);
        sb.append("/v2/recording-mobile");
        this.a = sb.toString();
    }
}
