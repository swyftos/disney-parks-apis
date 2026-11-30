package xt;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lxt/e;", "Lwt/j;", "Lo80/b;", "mapFeatureToggle", "<init>", "(Lo80/b;)V", "", "a", "()Z", "Lo80/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements wt.j {
    private final o80.b mapFeatureToggle;

    @Inject
    public e(o80.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        this.mapFeatureToggle = bVar;
    }

    @Override // wt.j
    public boolean a() {
        return this.mapFeatureToggle.a();
    }
}
