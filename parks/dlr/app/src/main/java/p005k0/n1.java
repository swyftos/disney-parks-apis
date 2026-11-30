package p005k0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p008n1.b2;
import p008n1.j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\b\u0088\u0001\u0004\u0092\u0001\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\n"}, d2 = {"Lk0/n1;", "", "Ln1/b2;", "", "state", "b", "(Ln1/b2;)Ln1/b2;", "a", "(Ln1/b2;)V", "d", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class n1 {
    public static final void a(b2<Unit> b2Var) {
        b2Var.getValue();
    }

    @NotNull
    public static b2<Unit> b(@NotNull b2<Unit> b2Var) {
        return b2Var;
    }

    public static /* synthetic */ b2 c(b2 b2Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            b2Var = j4.h(Unit.INSTANCE, j4.j());
        }
        return b(b2Var);
    }

    public static final void d(b2<Unit> b2Var) {
        b2Var.setValue(Unit.INSTANCE);
    }
}
