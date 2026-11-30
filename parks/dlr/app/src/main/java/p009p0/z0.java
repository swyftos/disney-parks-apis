package p009p0;

import c0.ContextMenuState;
import c0.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class z0 implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function0<Unit> f21050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ContextMenuState f21051b;

    public z0(Function0<Unit> function0, ContextMenuState contextMenuState) {
        this.f21050a = function0;
        this.f21051b = contextMenuState;
    }

    public final void a() {
        this.f21050a.invoke();
        r.a(this.f21051b);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
