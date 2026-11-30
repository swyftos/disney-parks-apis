package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class nj extends Lambda implements Function0<String> {
    public final /* synthetic */ zj l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj(zj zjVar) {
        super(0);
        this.l = zjVar;
    }

    public final Object invoke() {
        JsonConfig.StaticResourceManager staticResourceManager;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.l.b.b();
        String endpoint = (projectConfigurationB == null || (staticResourceManager = projectConfigurationB.getStaticResourceManager()) == null) ? null : staticResourceManager.getEndpoint();
        return endpoint == null ? ResidentOffersDataFactory.EMPTY_STRING : endpoint;
    }
}
