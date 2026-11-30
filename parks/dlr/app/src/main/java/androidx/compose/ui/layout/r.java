package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/r;", "Lz2/d0;", "Landroidx/compose/ui/e$c;", "Lkotlin/Function1;", "Lx2/r;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "coordinates", "g", "(Lx2/r;)V", "a", "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r extends androidx.compose.ui.e.c implements z2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super x2.r, Unit> callback;

    public r(@NotNull Function1<? super x2.r, Unit> function1) {
        this.callback = function1;
    }

    public final void M2(@NotNull Function1<? super x2.r, Unit> function1) {
        this.callback = function1;
    }

    @Override // z2.d0
    public void g(@NotNull x2.r coordinates) {
        this.callback.invoke(coordinates);
    }
}
