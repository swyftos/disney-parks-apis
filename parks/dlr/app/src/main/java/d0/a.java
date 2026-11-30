package d0;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s2.e;
import x3.y;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0096@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lr80/a;", "Ls2/a;", "", "consumeHorizontal", "consumeVertical", "<init>", "(ZZ)V", "Lh2/e;", "consumed", "available", "Ls2/e;", "source", "g0", "(JJI)J", "Lx3/y;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "b", "pager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class a implements s2.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean consumeHorizontal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean consumeVertical;

    public a(boolean z, boolean z2) {
        this.consumeHorizontal = z;
        this.consumeVertical = z2;
    }

    @Nullable
    public Object M(long j, long j2, @NotNull Continuation<? super y> continuation) {
        return y.b(b.g(j2, this.consumeHorizontal, this.consumeVertical));
    }

    public long g0(long consumed, long available, int source) {
        return e.e(source, e.a.a()) ? b.f(available, this.consumeHorizontal, this.consumeVertical) : h2.e.b.c();
    }
}
