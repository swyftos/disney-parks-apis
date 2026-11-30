package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import p2.b;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lp2/a;", "connection", "Lp2/b;", "dispatcher", "a", "(Landroidx/compose/ui/Modifier;Lp2/a;Lp2/b;)Landroidx/compose/ui/Modifier;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final Modifier a(Modifier modifier, p2.a aVar, b bVar) {
        return modifier.then(new NestedScrollElement(aVar, bVar));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, p2.a aVar, b bVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            bVar = null;
        }
        return a(modifier, aVar, bVar);
    }
}
