package androidx.compose.ui.focus;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/ui/focus/k;", "focusRequester", "a", "(Landroidx/compose/ui/e;Landroidx/compose/ui/focus/k;)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull k kVar) {
        return eVar.then(new FocusRequesterElement(kVar));
    }
}
