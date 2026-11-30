package kotlin;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p008n1.h0;
import p008n1.w2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ln1/w2;", "Lc1/s6;", "a", "Ln1/w2;", "c", "()Ln1/w2;", "LocalShapes", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Shapes> f9900a = h0.j(new Function0() { // from class: c1.t6
        public final Object invoke() {
            return u6.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shapes b() {
        return new Shapes(null, null, null, 7, null);
    }

    @NotNull
    public static final w2<Shapes> c() {
        return f9900a;
    }
}
