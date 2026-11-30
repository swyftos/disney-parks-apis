package d0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lr80/e;", "Lr80/d;", "Lr80/f;", "state", "<init>", "(Lr80/f;)V", "a", "Lr80/f;", "", "()I", "currentPage", "", "b", "()F", "currentPageOffset", "pager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class e implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final PagerState state;

    public e(@NotNull PagerState pagerState) {
        Intrinsics.checkNotNullParameter(pagerState, "state");
        this.state = pagerState;
    }

    @Override // d0.d
    public int a() {
        return this.state.f();
    }

    @Override // d0.d
    public float b() {
        return this.state.h();
    }
}
