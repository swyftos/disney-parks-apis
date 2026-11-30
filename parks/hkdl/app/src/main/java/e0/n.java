package e0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import ln0.c0;
import ln0.j0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Le0/n;", "Le0/m;", "<init>", "()V", "Le0/j;", "interaction", "", "b", "(Le0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Le0/j;)Z", "Lln0/c0;", "Lln0/c0;", "d", "()Lln0/c0;", "interactions", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c0<j> interactions = j0.b(0, 16, kn0.a.DROP_OLDEST, 1, (Object) null);

    @Override // e0.m
    public boolean a(j interaction) {
        return c().h(interaction);
    }

    @Override // e0.m
    public Object b(j jVar, Continuation<? super Unit> continuation) {
        Object objEmit = c().emit(jVar, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // e0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c0<j> c() {
        return this.interactions;
    }
}
