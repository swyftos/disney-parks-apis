package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lj3/e$d;", "Lj3/e$a;", "", "a", "(Lj3/e$d;)Lj3/e$d;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t2 {
    @NotNull
    public static final e.Range<String> a(@NotNull e.Range<? extends e.a> range) {
        e.a aVarG = range.g();
        Intrinsics.checkNotNull(aVarG, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
        return new e.Range<>(((s2) aVarG).getValue(), range.h(), range.f(), range.getTag());
    }
}
