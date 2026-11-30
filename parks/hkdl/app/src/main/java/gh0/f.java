package gh0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", "Lg3/z2;", "style", "Lkotlin/Function2;", MMEConstants.EMPTY, "Landroidx/compose/ui/Modifier;", MMEConstants.EMPTY, "checkedIndicator", "b", "(Ljava/lang/String;Loo0/a;Lg3/z2;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownCheckBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCheckBox.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCheckBoxKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,31:1\n99#2:32\n95#2,10:33\n106#2:74\n79#3,6:43\n86#3,3:58\n89#3,2:67\n93#3:73\n347#4,9:49\n356#4:69\n357#4,2:71\n4206#5,6:61\n113#6:70\n*S KotlinDebug\n*F\n+ 1 MarkdownCheckBox.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCheckBoxKt\n*L\n27#1:32\n27#1:33,10\n27#1:74\n27#1:43,6\n27#1:58,3\n27#1:67,2\n27#1:73\n27#1:49,9\n27#1:69\n27#1:71,2\n27#1:61,6\n28#1:70\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements Function4<Boolean, Modifier, Composer, Integer, Unit> {
        final /* synthetic */ z2 a;

        a(z2 z2Var) {
            this.a = z2Var;
        }

        public final void a(boolean z, Modifier modifier, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i & 6) == 0) {
                i2 = i | (composer.w(z) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composer.changed(modifier) ? 32 : 16;
            }
            if ((i2 & 147) == 146 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-565052515, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox.<anonymous> (MarkdownCheckBox.kt:18)");
            }
            u0.j("[" + (z ? "x" : " ") + "] ", modifier, z2.c(this.a, 0L, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, k3.l.b.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777183, (Object) null), composer, i2 & 112, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Boolean) obj).booleanValue(), (Modifier) obj2, (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void b(final String str, final oo0.a aVar, final z2 z2Var, Function4<? super Boolean, ? super Modifier, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2) {
        int i3;
        Function4<? super Boolean, ? super Modifier, ? super Composer, ? super Integer, Unit> function5;
        Function4<? super Boolean, ? super Modifier, ? super Composer, ? super Integer, Unit> function4E;
        int iA;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(-738035122);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.changed(z2Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                function5 = function4;
                i3 |= composerD.R(function5) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerD.c()) {
                if (i4 != 0) {
                    function4E = s1.v.e(-565052515, true, new a(z2Var), composerD, 54);
                } else {
                    function4E = function5;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
                }
                boolean zContains$default = StringsKt.contains$default(oo0.d.b(aVar, str), "[x]", false, 2, (Object) null);
                Modifier.a aVar2 = Modifier.a;
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar2);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                f3 f3Var = f3.a;
                function4E.invoke(Boolean.valueOf(zContains$default), o2.r(aVar2, 0.0f, 0.0f, u3.h.h(4), 0.0f, 11, (Object) null), composerD, Integer.valueOf(((i3 >> 3) & 896) | 48));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                function4E = function5;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Function4<? super Boolean, ? super Modifier, ? super Composer, ? super Integer, Unit> function6 = function4E;
                d3VarF.a(new Function2() { // from class: gh0.e
                    public final Object invoke(Object obj, Object obj2) {
                        return f.c(str, aVar, z2Var, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function4;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                function4E = s1.v.e(-565052515, true, new a(z2Var), composerD, 54);
            } else {
                function4E = function5;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
            }
            boolean zContains$default2 = StringsKt.contains$default(oo0.d.b(aVar, str), "[x]", false, 2, (Object) null);
            Modifier.a aVar4 = Modifier.a;
            u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar4);
            w2.g.a aVar5 = w2.g.y0;
            function0A = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar5.e());
            q3.b(composerA, c0VarI2, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, aVar5.f());
            f3 f3Var2 = f3.a;
            function4E.invoke(Boolean.valueOf(zContains$default2), o2.r(aVar4, 0.0f, 0.0f, u3.h.h(4), 0.0f, 11, (Object) null), composerD, Integer.valueOf(((i3 >> 3) & 896) | 48));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            if (i4 != 0) {
                function4E = s1.v.e(-565052515, true, new a(z2Var), composerD, 54);
            } else {
                function4E = function5;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
            }
            boolean zContains$default3 = StringsKt.contains$default(oo0.d.b(aVar, str), "[x]", false, 2, (Object) null);
            Modifier.a aVar6 = Modifier.a;
            u2.d0 d0VarB3 = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar6);
            w2.g.a aVar7 = w2.g.y0;
            function0A = aVar7.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB3, aVar7.e());
            q3.b(composerA, c0VarI3, aVar7.g());
            function2B = aVar7.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE3, aVar7.f());
            f3 f3Var3 = f3.a;
            function4E.invoke(Boolean.valueOf(zContains$default3), o2.r(aVar6, 0.0f, 0.0f, u3.h.h(4), 0.0f, 11, (Object) null), composerD, Integer.valueOf(((i3 >> 3) & 896) | 48));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Function4 function7 = function4E;
            d3VarF.a(new Function2() { // from class: gh0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.c(str, aVar, z2Var, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(String str, oo0.a aVar, z2 z2Var, Function4 function4, int i, int i2, Composer composer, int i3) {
        b(str, aVar, z2Var, function4, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
