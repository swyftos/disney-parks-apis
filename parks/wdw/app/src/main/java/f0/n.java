package f0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.j0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lf0/n;", "Lf0/m;", "<init>", "()V", "Lf0/j;", "interaction", "", "a", "(Lf0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lf0/j;)Z", "Lpo0/c0;", "Lpo0/c0;", "d", "()Lpo0/c0;", "interactions", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c0<j> interactions = j0.b(0, 16, oo0.a.DROP_OLDEST, 1, (Object) null);

    @Override // f0.m
    @Nullable
    public Object a(@NotNull j jVar, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = c().emit(jVar, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // f0.m
    public boolean b(@NotNull j interaction) {
        return c().h(interaction);
    }

    @Override // f0.k
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c0<j> c() {
        return this.interactions;
    }
}
