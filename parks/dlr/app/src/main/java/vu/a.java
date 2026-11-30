package vu;

import com.disney.wdpro.ma.support.core.result.ResultKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lvu/a;", "", "Ltq/b;", "Lxq/a;", "configurationRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lqs/a;", "secretSettings", "<init>", "(Ltq/b;Lcom/disney/wdpro/commons/utils/a;Lqs/a;)V", "", "a", "()Z", "Ltq/b;", "Lcom/disney/wdpro/commons/utils/a;", "Lqs/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final tq.b<xq.a> configurationRepository;

    @NotNull
    private final qs.a secretSettings;

    @Inject
    public a(@NotNull tq.b<xq.a> bVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull qs.a aVar2) {
        Intrinsics.checkNotNullParameter(bVar, "configurationRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(aVar2, "secretSettings");
        this.configurationRepository = bVar;
        this.appVersionUtils = aVar;
        this.secretSettings = aVar2;
    }

    public final boolean a() {
        if (this.secretSettings.getOverrideHawkeyeEnabled()) {
            return true;
        }
        xq.a aVar = (xq.a) ResultKt.getData(this.configurationRepository.getContent());
        if (aVar != null && aVar.c()) {
            return this.appVersionUtils.b(aVar.b(), false);
        }
        return false;
    }
}
