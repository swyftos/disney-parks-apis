package b1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.w2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\"\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lb1/b1;", "", "selectableId", "", "d", "(Lb1/b1;J)Z", "Ln1/w2;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalSelectionRegistrar", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<b1> f7850a = p008n1.h0.h(null, new Function0() { // from class: b1.c1
        public final Object invoke() {
            return d1.b();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 b() {
        return null;
    }

    @NotNull
    public static final w2<b1> c() {
        return f7850a;
    }

    public static final boolean d(@Nullable b1 b1Var, long j6) {
        androidx.collection.x<Selection> xVarG;
        if (b1Var == null || (xVarG = b1Var.g()) == null) {
            return false;
        }
        return xVarG.a(j6);
    }
}
