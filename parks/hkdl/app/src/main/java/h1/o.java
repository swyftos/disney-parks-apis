package h1;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0002\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Lu3/h;", "a", "F", "getHorizontalSemanticsBoundsPadding", "()F", "getHorizontalSemanticsBoundsPadding$annotations", "()V", "HorizontalSemanticsBoundsPadding", "b", "getVerticalSemanticsBoundsPadding", "getVerticalSemanticsBoundsPadding$annotations", "VerticalSemanticsBoundsPadding", "Landroidx/compose/ui/Modifier;", "c", "Landroidx/compose/ui/Modifier;", "getIncreaseHorizontalSemanticsBounds", "()Landroidx/compose/ui/Modifier;", "IncreaseHorizontalSemanticsBounds", "d", "m", "IncreaseVerticalSemanticsBounds", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n*L\n28#1:79\n29#1:80\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Modifier f16266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Modifier f16267d;

    static {
        float f6 = 10;
        float fH = u3.h.h(f6);
        f16264a = fH;
        float fH2 = u3.h.h(f6);
        f16265b = fH2;
        Modifier.Companion companion = Modifier.INSTANCE;
        f16266c = androidx.compose.foundation.layout.o2.p(p004d3.u.e(androidx.compose.ui.layout.j.a(companion, new Function3() { // from class: h1.i
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.g((androidx.compose.ui.layout.m) obj, (u2.c0) obj2, (u3.b) obj3);
            }
        }), true, new Function1() { // from class: h1.j
            public final Object invoke(Object obj) {
                return o.i((p004d3.f0) obj);
            }
        }), fH, 0.0f, 2, null);
        f16267d = androidx.compose.foundation.layout.o2.p(p004d3.u.e(androidx.compose.ui.layout.j.a(companion, new Function3() { // from class: h1.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.j((androidx.compose.ui.layout.m) obj, (u2.c0) obj2, (u3.b) obj3);
            }
        }), true, new Function1() { // from class: h1.l
            public final Object invoke(Object obj) {
                return o.l((p004d3.f0) obj);
            }
        }), 0.0f, fH2, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.e0 g(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, u3.b bVar) {
        final int iO1 = mVar.o1(f16264a);
        long value = bVar.getValue();
        int i6 = iO1 * 2;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.i(value, i6, 0));
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth() - i6, vVarN0.getHeight(), null, new Function1() { // from class: h1.n
            public final Object invoke(Object obj) {
                return o.h(vVarN0, iO1, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.v vVar, int i6, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, -i6, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(p004d3.f0 f0Var) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u2.e0 j(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, u3.b bVar) {
        final int iO1 = mVar.o1(f16265b);
        long value = bVar.getValue();
        int i6 = iO1 * 2;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.i(value, 0, i6));
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight() - i6, null, new Function1() { // from class: h1.m
            public final Object invoke(Object obj) {
                return o.k(vVarN0, iO1, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.v vVar, int i6, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, -i6, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(p004d3.f0 f0Var) {
        return Unit.INSTANCE;
    }

    public static final Modifier m() {
        return f16267d;
    }
}
