package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002:\b\u0002\u0010\t\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/focus/s;", "focusability", "Lkotlin/Function2;", "Lg2/q;", "Lkotlin/ParameterName;", "name", "previous", "current", "", "onFocusChange", "Landroidx/compose/ui/focus/o;", "a", "(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/o;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {
    @NotNull
    public static final o a(int i6, @Nullable Function2<? super g2.q, ? super g2.q, Unit> function2) {
        return new FocusTargetNode(i6, function2, null, 4, null);
    }

    public static /* synthetic */ o b(int i6, Function2 function2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = s.INSTANCE.a();
        }
        if ((i7 & 2) != 0) {
            function2 = null;
        }
        return a(i6, function2);
    }
}
