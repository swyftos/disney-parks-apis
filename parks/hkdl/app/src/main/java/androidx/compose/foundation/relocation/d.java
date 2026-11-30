package androidx.compose.foundation.relocation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0005\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll0/a;", "a", "()Ll0/a;", "Landroidx/compose/ui/Modifier;", "bringIntoViewRequester", "b", "(Landroidx/compose/ui/Modifier;Ll0/a;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
final /* synthetic */ class d {
    public static final l0.a a() {
        return new b();
    }

    public static final Modifier b(Modifier modifier, l0.a aVar) {
        return modifier.then(new BringIntoViewRequesterElement(aVar));
    }
}
