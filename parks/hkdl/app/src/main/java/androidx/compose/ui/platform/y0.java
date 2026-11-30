package androidx.compose.ui.platform;

import android.view.ViewGroup;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/y0;", "Landroidx/compose/ui/Modifier$c;", "La3/a;", "Landroid/view/ViewGroup;", "view", "<init>", "(Landroid/view/ViewGroup;)V", "Lu2/r;", "childCoordinates", "Lkotlin/Function0;", "Le2/g;", "boundsProvider", "", "s1", "(Lu2/r;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/view/ViewGroup;", "getView", "()Landroid/view/ViewGroup;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y0 extends Modifier.c implements a3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ViewGroup view;

    public y0(ViewGroup viewGroup) {
        this.view = viewGroup;
    }

    public final void M2(ViewGroup viewGroup) {
        this.view = viewGroup;
    }

    @Override // a3.a
    public Object s1(u2.r rVar, Function0<e2.g> function0, Continuation<? super Unit> continuation) {
        long jE = u2.s.e(rVar);
        e2.g gVar = (e2.g) function0.invoke();
        e2.g gVarT = gVar != null ? gVar.t(jE) : null;
        if (gVarT != null) {
            this.view.requestRectangleOnScreen(androidx.compose.ui.graphics.p1.a(gVarT), false);
        }
        return Unit.INSTANCE;
    }
}
