package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/r;", "Lw2/d0;", "Landroidx/compose/ui/Modifier$c;", "Lkotlin/Function1;", "Lu2/r;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "coordinates", "C", "(Lu2/r;)V", "a", "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r extends Modifier.c implements w2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super u2.r, Unit> callback;

    public r(Function1<? super u2.r, Unit> function1) {
        this.callback = function1;
    }

    @Override // w2.d0
    public void C(u2.r coordinates) {
        this.callback.invoke(coordinates);
    }

    public final void M2(Function1<? super u2.r, Unit> function1) {
        this.callback = function1;
    }
}
