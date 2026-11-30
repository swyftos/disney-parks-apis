package yv;

import a30.d;
import javax.inject.Inject;
import jw.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pv.e0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lyv/b;", "La30/d;", "Ljw/f;", "hkdlEnvironment", "Lpv/e0;", "hkdlStartUpEntities", "<init>", "(Ljw/f;Lpv/e0;)V", "", "b", "()Z", "isEnabled", "", "a", "(Z)V", "Ljw/f;", "getHkdlEnvironment", "()Ljw/f;", "Lpv/e0;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements d {
    private final f hkdlEnvironment;
    private final e0 hkdlStartUpEntities;

    @Inject
    public b(f fVar, e0 e0Var) {
        Intrinsics.checkNotNullParameter(fVar, "hkdlEnvironment");
        Intrinsics.checkNotNullParameter(e0Var, "hkdlStartUpEntities");
        this.hkdlEnvironment = fVar;
        this.hkdlStartUpEntities = e0Var;
    }

    public void a(boolean isEnabled) {
        this.hkdlStartUpEntities.v(this.hkdlEnvironment, isEnabled);
    }

    public boolean b() {
        return true;
    }
}
