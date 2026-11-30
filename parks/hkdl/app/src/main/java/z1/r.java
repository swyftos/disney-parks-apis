package z1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0001\u001a\u00020\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "dataType", "Lz1/q;", "a", "(I)Lz1/q;", "b", "(Lz1/q;)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {
    public static final q a(int i6) {
        return f.a(f.b(i6));
    }

    public static final int b(q qVar) {
        Intrinsics.checkNotNull(qVar, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentDataType");
        return ((f) qVar).getAndroidAutofillType();
    }
}
