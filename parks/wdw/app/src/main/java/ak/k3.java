package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class k3 extends Lambda implements Function0<xj> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.l.b.b();
        if ((projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0) != 0) {
            JsonConfig.ProjectConfiguration projectConfigurationB2 = this.l.b.b();
            String endpoint = (projectConfigurationB2 == null || (sessionReplay = projectConfigurationB2.getSessionReplay()) == null) ? null : sessionReplay.getEndpoint();
            if (endpoint == null) {
                endpoint = ResidentOffersDataFactory.EMPTY_STRING;
            }
            if (endpoint.length() > 0) {
                return xj.EVALUATE;
            }
        }
        return xj.BREAK;
    }
}
