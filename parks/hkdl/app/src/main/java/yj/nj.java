package yj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class nj extends Lambda implements Function0<String> {
    public final /* synthetic */ zj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj(zj zjVar) {
        super(0);
        this.a = zjVar;
    }

    public final Object invoke() {
        JsonConfig.StaticResourceManager staticResourceManager;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.a.b.b();
        String endpoint = (projectConfigurationB == null || (staticResourceManager = projectConfigurationB.getStaticResourceManager()) == null) ? null : staticResourceManager.getEndpoint();
        return endpoint == null ? "" : endpoint;
    }
}
