package p009p0;

import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import r2.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, d2 = {"Lp0/h2;", "a", "Lp0/h2;", "()Lp0/h2;", "platformDefaultKeyMapping", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final h2 f20605a = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p0/j2$a", "Lp0/h2;", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "Lp0/f2;", "a", "(Landroid/view/KeyEvent;)Lp0/f2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements h2 {
        a() {
        }

        @Override // p009p0.h2
        public f2 a(KeyEvent event) {
            f2 f2Var = null;
            if (d.f(event) && d.d(event)) {
                long jA = d.a(event);
                b3 b3Var = b3.f20443a;
                if (r2.a.s(jA, b3Var.j())) {
                    f2Var = f2.SELECT_LINE_LEFT;
                } else if (r2.a.s(jA, b3Var.k())) {
                    f2Var = f2.SELECT_LINE_RIGHT;
                } else if (r2.a.s(jA, b3Var.l())) {
                    f2Var = f2.SELECT_HOME;
                } else if (r2.a.s(jA, b3Var.i())) {
                    f2Var = f2.SELECT_END;
                }
            } else if (d.d(event)) {
                long jA2 = d.a(event);
                b3 b3Var2 = b3.f20443a;
                if (r2.a.s(jA2, b3Var2.j())) {
                    f2Var = f2.LINE_LEFT;
                } else if (r2.a.s(jA2, b3Var2.k())) {
                    f2Var = f2.LINE_RIGHT;
                } else if (r2.a.s(jA2, b3Var2.l())) {
                    f2Var = f2.HOME;
                } else if (r2.a.s(jA2, b3Var2.i())) {
                    f2Var = f2.END;
                }
            }
            return f2Var == null ? Function1.b().a(event) : f2Var;
        }
    }

    @NotNull
    public static final h2 a() {
        return f20605a;
    }
}
