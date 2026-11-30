package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ug extends Lambda implements Function0<xj> {
    public final /* synthetic */ ah a;
    public final /* synthetic */ ej.d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(ah ahVar, ej.d dVar) {
        super(0);
        this.a = ahVar;
        this.b = dVar;
    }

    public final Object invoke() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.a.b.b();
        List<String> listB = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? null : sessionReplay.b();
        return (listB == null || ej.g.i(this.b.d(), listB)) ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
