package p009o0;

import b0.ContextMenuState;
import b0.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class z0 implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function0<Unit> f20554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ContextMenuState f20555b;

    public z0(Function0<Unit> function0, ContextMenuState contextMenuState) {
        this.f20554a = function0;
        this.f20555b = contextMenuState;
    }

    public final void a() {
        this.f20554a.invoke();
        r.a(this.f20555b);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
