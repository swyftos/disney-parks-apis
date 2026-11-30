package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class ug extends Lambda implements Function0<xj> {
    public final /* synthetic */ ah l;
    public final /* synthetic */ gj.d p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(ah ahVar, gj.d dVar) {
        super(0);
        this.l = ahVar;
        this.p = dVar;
    }

    public final Object invoke() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.l.b.b();
        List<String> listB = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? null : sessionReplay.b();
        return (listB == null || gj.g.i(this.p.d(), listB)) ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
