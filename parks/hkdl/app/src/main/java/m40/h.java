package m40;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001JC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lm40/h;", "", "", "page", "", "isForward", "playOutro", "shouldFadeInFromBottom", "changeFromConflict", "Li40/b;", "conflictFragment", "", "a", "(IZZZZLi40/b;)V", "Lkotlin/Function0;", "fadeOutCallback", "e", "(Lkotlin/jvm/functions/Function0;)V", "fadeInCallback", "c", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static /* synthetic */ void b(h hVar, int i, boolean z, boolean z2, boolean z3, boolean z4, i40.b bVar, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z4 = false;
        }
        boolean z5 = z4;
        if ((i2 & 32) != 0) {
            bVar = null;
        }
        hVar.a(i, z, z2, z3, z5, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(h hVar, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        hVar.c(function0);
    }

    public final void a(int page, boolean isForward, boolean playOutro, boolean shouldFadeInFromBottom, boolean changeFromConflict, i40.b conflictFragment) {
        throw null;
    }

    public final void c(Function0<Unit> fadeInCallback) {
        throw null;
    }

    public final void e(Function0<Unit> fadeOutCallback) {
        throw null;
    }
}
