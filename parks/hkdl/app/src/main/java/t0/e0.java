package t0;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R$\u0010*\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lt0/e0;", "Landroidx/compose/ui/window/q;", "popupPositionProvider", "<init>", "(Landroidx/compose/ui/window/q;)V", "Lu3/p;", "anchorBounds", "Lu3/r;", "windowSize", "Lu3/t;", "layoutDirection", "popupContentSize", "Lu3/n;", "a", "(Lu3/p;JLu3/t;J)J", "Landroidx/compose/ui/window/q;", "getPopupPositionProvider", "()Landroidx/compose/ui/window/q;", "b", "Lu3/r;", "getPreviousWindowSize-bOM6tXw", "()Lu3/r;", "setPreviousWindowSize-fhxjrPA", "(Lu3/r;)V", "previousWindowSize", "c", "Lu3/t;", "getPreviousLayoutDirection", "()Lu3/t;", "setPreviousLayoutDirection", "(Lu3/t;)V", "previousLayoutDirection", "d", "getPreviousPopupContentSize-bOM6tXw", "setPreviousPopupContentSize-fhxjrPA", "previousPopupContentSize", "e", "Lu3/n;", "getPreviousPosition-JyOPPKE", "()Lu3/n;", "setPreviousPosition-fg0MpWk", "(Lu3/n;)V", "previousPosition", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e0 implements androidx.compose.ui.window.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.window.q popupPositionProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private u3.r previousWindowSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private u3.t previousLayoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private u3.r previousPopupContentSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private u3.n previousPosition;

    public e0(androidx.compose.ui.window.q qVar) {
        this.popupPositionProvider = qVar;
    }

    @Override // androidx.compose.ui.window.q
    public long a(u3.p anchorBounds, long windowSize, u3.t layoutDirection, long popupContentSize) {
        u3.n nVar = this.previousPosition;
        if (nVar != null) {
            u3.r rVar = this.previousWindowSize;
            if ((rVar == null ? false : u3.r.e(rVar.getPackedValue(), windowSize)) && this.previousLayoutDirection == layoutDirection) {
                u3.r rVar2 = this.previousPopupContentSize;
                if (rVar2 != null ? u3.r.e(rVar2.getPackedValue(), popupContentSize) : false) {
                    return nVar.getPackedValue();
                }
            }
        }
        long jA = this.popupPositionProvider.a(anchorBounds, windowSize, layoutDirection, popupContentSize);
        this.previousWindowSize = u3.r.b(windowSize);
        this.previousLayoutDirection = layoutDirection;
        this.previousPopupContentSize = u3.r.b(popupContentSize);
        this.previousPosition = u3.n.c(jA);
        return jA;
    }
}
