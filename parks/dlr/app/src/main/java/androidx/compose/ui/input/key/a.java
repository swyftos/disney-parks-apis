package androidx.compose.ui.input.key;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Lr2/b;", "", "onKeyEvent", "a", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "onPreviewKeyEvent", "b", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @NotNull
    public static final e a(@NotNull e eVar, @NotNull Function1<? super r2.b, Boolean> function1) {
        return eVar.then(new KeyInputElement(function1, null));
    }

    @NotNull
    public static final e b(@NotNull e eVar, @NotNull Function1<? super r2.b, Boolean> function1) {
        return eVar.then(new KeyInputElement(null, function1));
    }
}
