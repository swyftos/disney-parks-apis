package b1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p008n1.w2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Ln1/w2;", "Lb1/o2;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalTextSelectionColors", "Landroidx/compose/ui/graphics/i0;", "b", "J", "DefaultSelectionColor", "Lb1/o2;", "getDefaultTextSelectionColors$annotations", "()V", "DefaultTextSelectionColors", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<SelectionColors> f8256a = p008n1.h0.h(null, new Function0() { // from class: b1.p2
        public final Object invoke() {
            return q2.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f8257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final SelectionColors f8258c;

    static {
        long jD = androidx.compose.ui.graphics.k0.d(4282550004L);
        f8257b = jD;
        f8258c = new SelectionColors(jD, androidx.compose.ui.graphics.i0.q(jD, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionColors b() {
        return f8258c;
    }

    @NotNull
    public static final w2<SelectionColors> c() {
        return f8256a;
    }
}
