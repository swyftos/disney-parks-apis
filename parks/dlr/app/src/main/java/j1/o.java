package j1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0002\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Lx3/h;", "a", "F", "getHorizontalSemanticsBoundsPadding", "()F", "getHorizontalSemanticsBoundsPadding$annotations", "()V", "HorizontalSemanticsBoundsPadding", "b", "getVerticalSemanticsBoundsPadding", "getVerticalSemanticsBoundsPadding$annotations", "VerticalSemanticsBoundsPadding", "Landroidx/compose/ui/e;", "c", "Landroidx/compose/ui/e;", "m", "()Landroidx/compose/ui/e;", "IncreaseHorizontalSemanticsBounds", "d", "n", "IncreaseVerticalSemanticsBounds", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n*L\n28#1:79\n29#1:80\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.e f16627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.e f16628d;

    static {
        float f6 = 10;
        float fH = x3.h.h(f6);
        f16625a = fH;
        float fH2 = x3.h.h(f6);
        f16626b = fH2;
        androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
        f16627c = androidx.compose.foundation.layout.p2.p(p002g3.u.e(androidx.compose.ui.layout.j.a(companion, new Function3() { // from class: j1.i
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.g((androidx.compose.ui.layout.m) obj, (x2.c0) obj2, (x3.b) obj3);
            }
        }), true, new Function1() { // from class: j1.j
            public final Object invoke(Object obj) {
                return o.i((p002g3.g0) obj);
            }
        }), fH, 0.0f, 2, null);
        f16628d = androidx.compose.foundation.layout.p2.p(p002g3.u.e(androidx.compose.ui.layout.j.a(companion, new Function3() { // from class: j1.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.j((androidx.compose.ui.layout.m) obj, (x2.c0) obj2, (x3.b) obj3);
            }
        }), true, new Function1() { // from class: j1.l
            public final Object invoke(Object obj) {
                return o.l((p002g3.g0) obj);
            }
        }), 0.0f, fH2, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 g(androidx.compose.ui.layout.m mVar, x2.c0 c0Var, x3.b bVar) {
        final int iR1 = mVar.r1(f16625a);
        long value = bVar.getValue();
        int i6 = iR1 * 2;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.i(value, i6, 0));
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth() - i6, vVarU0.getHeight(), null, new Function1() { // from class: j1.n
            public final Object invoke(Object obj) {
                return o.h(vVarU0, iR1, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.v vVar, int i6, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, -i6, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(p002g3.g0 g0Var) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 j(androidx.compose.ui.layout.m mVar, x2.c0 c0Var, x3.b bVar) {
        final int iR1 = mVar.r1(f16626b);
        long value = bVar.getValue();
        int i6 = iR1 * 2;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.i(value, 0, i6));
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight() - i6, null, new Function1() { // from class: j1.m
            public final Object invoke(Object obj) {
                return o.k(vVarU0, iR1, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.v vVar, int i6, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, 0, -i6, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(p002g3.g0 g0Var) {
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e m() {
        return f16627c;
    }

    @NotNull
    public static final androidx.compose.ui.e n() {
        return f16628d;
    }
}
