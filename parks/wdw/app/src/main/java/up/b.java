package up;

import com.disney.wdpro.analytics.o;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vp.Breadcrumb;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lup/b;", "Lup/a;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lwp/a;", "secretConfig", "<init>", "(Lcom/disney/wdpro/analytics/o;Lwp/a;)V", "Lvp/a;", "breadcrumb", "", "a", "(Lvp/a;)V", "Lcom/disney/wdpro/analytics/o;", "Lwp/a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final wp.a secretConfig;

    @Inject
    public b(@NotNull o oVar, @NotNull wp.a aVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar, "secretConfig");
        this.crashHelper = oVar;
        this.secretConfig = aVar;
    }

    @Override // up.a
    public void a(@NotNull Breadcrumb breadcrumb) {
        Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
        Map mutableMap = MapsKt.toMutableMap(breadcrumb.a());
        mutableMap.put(Breadcrumb.ENVIRONMENT, this.secretConfig.getEnvironment());
        this.crashHelper.recordBreadcrumb(breadcrumb.getName(), mutableMap);
        breadcrumb.getName();
        Objects.toString(breadcrumb.a().get("message"));
    }
}
