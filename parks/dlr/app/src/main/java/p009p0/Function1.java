package p009p0;

import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import r2.d;

/* JADX INFO: renamed from: p0.i2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/Function1;", "Lr2/b;", "", "shortcutModifier", "Lp0/h2;", "a", "(Lkotlin/jvm/functions/Function1;)Lp0/h2;", "Lp0/h2;", "b", "()Lp0/h2;", "defaultKeyMapping", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final h2 f20590a = new c(a(new PropertyReference1Impl() { // from class: p0.i2.b
        public Object get(Object obj) {
            return Boolean.valueOf(d.e(((r2.b) obj).getNativeKeyEvent()));
        }
    }));

    /* JADX INFO: renamed from: p0.i2$a */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p0/i2$a", "Lp0/h2;", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "Lp0/f2;", "a", "(Landroid/view/KeyEvent;)Lp0/f2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements h2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function1<r2.b, Boolean> f20591a;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.jvm.functions.Function1<? super r2.b, Boolean> function1) {
            this.f20591a = function1;
        }

        @Override // p009p0.h2
        public f2 a(KeyEvent event) {
            if (((Boolean) this.f20591a.invoke(r2.b.a(event))).booleanValue() && d.f(event)) {
                if (r2.a.s(d.a(event), b3.f20443a.z())) {
                    return f2.REDO;
                }
                return null;
            }
            if (((Boolean) this.f20591a.invoke(r2.b.a(event))).booleanValue()) {
                long jA = d.a(event);
                b3 b3Var = b3.f20443a;
                if (r2.a.s(jA, b3Var.d()) || r2.a.s(jA, b3Var.o())) {
                    return f2.COPY;
                }
                if (r2.a.s(jA, b3Var.w())) {
                    return f2.PASTE;
                }
                if (r2.a.s(jA, b3Var.x())) {
                    return f2.CUT;
                }
                if (r2.a.s(jA, b3Var.a())) {
                    return f2.SELECT_ALL;
                }
                if (r2.a.s(jA, b3Var.y())) {
                    return f2.REDO;
                }
                if (r2.a.s(jA, b3Var.z())) {
                    return f2.UNDO;
                }
                return null;
            }
            if (d.e(event)) {
                return null;
            }
            if (d.f(event)) {
                long jA2 = d.a(event);
                b3 b3Var2 = b3.f20443a;
                if (r2.a.s(jA2, b3Var2.j())) {
                    return f2.SELECT_LEFT_CHAR;
                }
                if (r2.a.s(jA2, b3Var2.k())) {
                    return f2.SELECT_RIGHT_CHAR;
                }
                if (r2.a.s(jA2, b3Var2.l())) {
                    return f2.SELECT_UP;
                }
                if (r2.a.s(jA2, b3Var2.i())) {
                    return f2.SELECT_DOWN;
                }
                if (r2.a.s(jA2, b3Var2.t())) {
                    return f2.SELECT_PAGE_UP;
                }
                if (r2.a.s(jA2, b3Var2.s())) {
                    return f2.SELECT_PAGE_DOWN;
                }
                if (r2.a.s(jA2, b3Var2.q())) {
                    return f2.SELECT_LINE_START;
                }
                if (r2.a.s(jA2, b3Var2.p())) {
                    return f2.SELECT_LINE_END;
                }
                if (r2.a.s(jA2, b3Var2.o())) {
                    return f2.PASTE;
                }
                return null;
            }
            long jA3 = d.a(event);
            b3 b3Var3 = b3.f20443a;
            if (r2.a.s(jA3, b3Var3.j())) {
                return f2.LEFT_CHAR;
            }
            if (r2.a.s(jA3, b3Var3.k())) {
                return f2.RIGHT_CHAR;
            }
            if (r2.a.s(jA3, b3Var3.l())) {
                return f2.UP;
            }
            if (r2.a.s(jA3, b3Var3.i())) {
                return f2.DOWN;
            }
            if (r2.a.s(jA3, b3Var3.h())) {
                return f2.CENTER;
            }
            if (r2.a.s(jA3, b3Var3.t())) {
                return f2.PAGE_UP;
            }
            if (r2.a.s(jA3, b3Var3.s())) {
                return f2.PAGE_DOWN;
            }
            if (r2.a.s(jA3, b3Var3.q())) {
                return f2.LINE_START;
            }
            if (r2.a.s(jA3, b3Var3.p())) {
                return f2.LINE_END;
            }
            if (r2.a.s(jA3, b3Var3.m()) || r2.a.s(jA3, b3Var3.r())) {
                return f2.NEW_LINE;
            }
            if (r2.a.s(jA3, b3Var3.c())) {
                return f2.DELETE_PREV_CHAR;
            }
            if (r2.a.s(jA3, b3Var3.g())) {
                return f2.DELETE_NEXT_CHAR;
            }
            if (r2.a.s(jA3, b3Var3.u())) {
                return f2.PASTE;
            }
            if (r2.a.s(jA3, b3Var3.f())) {
                return f2.CUT;
            }
            if (r2.a.s(jA3, b3Var3.e())) {
                return f2.COPY;
            }
            if (r2.a.s(jA3, b3Var3.v())) {
                return f2.TAB;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p0.i2$c */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p0/i2$c", "Lp0/h2;", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "Lp0/f2;", "a", "(Landroid/view/KeyEvent;)Lp0/f2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements h2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f20593a;

        c(h2 h2Var) {
            this.f20593a = h2Var;
        }

        @Override // p009p0.h2
        public f2 a(KeyEvent event) {
            f2 f2Var = null;
            if (d.f(event) && d.e(event)) {
                long jA = d.a(event);
                b3 b3Var = b3.f20443a;
                if (r2.a.s(jA, b3Var.j())) {
                    f2Var = f2.SELECT_LEFT_WORD;
                } else if (r2.a.s(jA, b3Var.k())) {
                    f2Var = f2.SELECT_RIGHT_WORD;
                } else if (r2.a.s(jA, b3Var.l())) {
                    f2Var = f2.SELECT_PREV_PARAGRAPH;
                } else if (r2.a.s(jA, b3Var.i())) {
                    f2Var = f2.SELECT_NEXT_PARAGRAPH;
                }
            } else if (d.e(event)) {
                long jA2 = d.a(event);
                b3 b3Var2 = b3.f20443a;
                if (r2.a.s(jA2, b3Var2.j())) {
                    f2Var = f2.LEFT_WORD;
                } else if (r2.a.s(jA2, b3Var2.k())) {
                    f2Var = f2.RIGHT_WORD;
                } else if (r2.a.s(jA2, b3Var2.l())) {
                    f2Var = f2.PREV_PARAGRAPH;
                } else if (r2.a.s(jA2, b3Var2.i())) {
                    f2Var = f2.NEXT_PARAGRAPH;
                } else if (r2.a.s(jA2, b3Var2.n())) {
                    f2Var = f2.DELETE_PREV_CHAR;
                } else if (r2.a.s(jA2, b3Var2.g())) {
                    f2Var = f2.DELETE_NEXT_WORD;
                } else if (r2.a.s(jA2, b3Var2.c())) {
                    f2Var = f2.DELETE_PREV_WORD;
                } else if (r2.a.s(jA2, b3Var2.b())) {
                    f2Var = f2.DESELECT;
                }
            } else if (d.f(event)) {
                long jA3 = d.a(event);
                b3 b3Var3 = b3.f20443a;
                if (r2.a.s(jA3, b3Var3.q())) {
                    f2Var = f2.SELECT_LINE_START;
                } else if (r2.a.s(jA3, b3Var3.p())) {
                    f2Var = f2.SELECT_LINE_END;
                }
            } else if (d.d(event)) {
                long jA4 = d.a(event);
                b3 b3Var4 = b3.f20443a;
                if (r2.a.s(jA4, b3Var4.c())) {
                    f2Var = f2.DELETE_FROM_LINE_START;
                } else if (r2.a.s(jA4, b3Var4.g())) {
                    f2Var = f2.DELETE_TO_LINE_END;
                }
            }
            return f2Var == null ? this.f20593a.a(event) : f2Var;
        }
    }

    @NotNull
    public static final h2 a(@NotNull kotlin.jvm.functions.Function1<? super r2.b, Boolean> function1) {
        return new a(function1);
    }

    @NotNull
    public static final h2 b() {
        return f20590a;
    }
}
