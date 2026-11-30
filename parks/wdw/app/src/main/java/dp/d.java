package dp;

import g.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Ldp/d;", "Lcp/b;", "Lz80/b;", "mapFeatureToggle", "<init>", "(Lz80/b;)V", "Lg/f;", "activityResultRegistry", "Lcp/a;", "a", "(Lg/f;)Lcp/a;", "Lz80/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements cp.b {

    @NotNull
    private final z80.b mapFeatureToggle;

    public d(@NotNull z80.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        this.mapFeatureToggle = bVar;
    }

    @Override // cp.b
    @NotNull
    public cp.a a(@NotNull f activityResultRegistry) {
        Intrinsics.checkNotNullParameter(activityResultRegistry, "activityResultRegistry");
        return new c(activityResultRegistry, this.mapFeatureToggle);
    }
}
