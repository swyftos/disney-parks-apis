package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import w2.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/draw/c;", "Landroidx/compose/ui/Modifier$c;", "Lw2/t;", "Lkotlin/Function1;", "Lg2/c;", "", "Lkotlin/ExtensionFunctionType;", "onDraw", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "j", "(Lg2/c;)V", "a", "Lkotlin/jvm/functions/Function1;", "getOnDraw", "()Lkotlin/jvm/functions/Function1;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c extends Modifier.c implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super g2.c, Unit> onDraw;

    public c(Function1<? super g2.c, Unit> function1) {
        this.onDraw = function1;
    }

    public final void M2(Function1<? super g2.c, Unit> function1) {
        this.onDraw = function1;
    }

    @Override // w2.t
    public void j(g2.c cVar) {
        this.onDraw.invoke(cVar);
    }
}
