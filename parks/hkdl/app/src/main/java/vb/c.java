package vb;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import rb.ErrorResult;
import rb.SuccessResult;
import rb.l;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lvb/c;", "Lvb/d;", "Lvb/e;", "target", "Lrb/l;", "result", "<init>", "(Lvb/e;Lrb/l;)V", "", "a", "()V", "Lvb/e;", "b", "Lrb/l;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l result;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lvb/c$a;", "Lvb/d$a;", "<init>", "()V", "Lvb/e;", "target", "Lrb/l;", "result", "Lvb/d;", "a", "(Lvb/e;Lrb/l;)Lvb/d;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements d.a {
        @Override // vb.d.a
        public d a(e target, l result) {
            return new c(target, result);
        }
    }

    public c(e eVar, l lVar) {
        this.target = eVar;
        this.result = lVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // vb.d
    public void a() throws NoWhenBranchMatchedException {
        l lVar = this.result;
        if (lVar instanceof SuccessResult) {
            this.target.c(((SuccessResult) lVar).getImage());
        } else {
            if (!(lVar instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            this.target.d(((ErrorResult) lVar).getImage());
        }
    }
}
