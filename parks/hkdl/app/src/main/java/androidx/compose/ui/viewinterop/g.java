package androidx.compose.ui.viewinterop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.i;
import d2.m;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/viewinterop/g;", "Landroidx/compose/ui/Modifier$c;", "Ld2/m;", "<init>", "()V", "Landroidx/compose/ui/focus/i;", "focusProperties", "", "I1", "(Landroidx/compose/ui/focus/i;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g extends Modifier.c implements m {
    @Override // d2.m
    public void I1(i focusProperties) {
        focusProperties.e(getNode().getIsAttached() && e.g(this).hasFocusable());
    }
}
