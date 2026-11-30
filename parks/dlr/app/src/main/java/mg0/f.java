package mg0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "content", "Lro0/a;", "node", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Lkotlin/Function2;", "", "Landroidx/compose/ui/e;", "", "checkedIndicator", "b", "(Ljava/lang/String;Lro0/a;Lj3/g3;Lkotlin/jvm/functions/Function4;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownCheckBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCheckBox.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCheckBoxKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,31:1\n99#2:32\n95#2,10:33\n106#2:74\n79#3,6:43\n86#3,3:58\n89#3,2:67\n93#3:73\n347#4,9:49\n356#4:69\n357#4,2:71\n4206#5,6:61\n113#6:70\n*S KotlinDebug\n*F\n+ 1 MarkdownCheckBox.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCheckBoxKt\n*L\n27#1:32\n27#1:33,10\n27#1:74\n27#1:43,6\n27#1:58,3\n27#1:67,2\n27#1:73\n27#1:49,9\n27#1:69\n27#1:71,2\n27#1:61,6\n28#1:70\n*E\n"})
public final class f {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<Boolean, androidx.compose.ui.e, n1.m, Integer, Unit> {
        final /* synthetic */ g3 a;

        a(g3 g3Var) {
            this.a = g3Var;
        }

        public final void a(boolean z, androidx.compose.ui.e eVar, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(eVar, "modifier");
            if ((i & 6) == 0) {
                i2 = i | (mVar.t(z) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(eVar) ? 32 : 16;
            }
            if ((i2 & 147) == 146 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-565052515, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox.<anonymous> (MarkdownCheckBox.kt:18)");
            }
            u0.j("[" + (z ? ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR : " ") + "] ", eVar, g3.c(this.a, 0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.b.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777183, (Object) null), mVar, i2 & 112, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Boolean) obj).booleanValue(), (androidx.compose.ui.e) obj2, (n1.m) obj3, ((Number) obj4).intValue());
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
    public static final void b(@NotNull final String str, @NotNull final ro0.a aVar, @NotNull final g3 g3Var, @Nullable Function4<? super Boolean, ? super androidx.compose.ui.e, ? super n1.m, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function4<? super Boolean, ? super androidx.compose.ui.e, ? super n1.m, ? super Integer, Unit> function5;
        Function4<? super Boolean, ? super androidx.compose.ui.e, ? super n1.m, ? super Integer, Unit> function4E;
        int iA;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA2 = mVar.A(-738035122);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA2.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA2.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                function5 = function4;
                i3 |= mVarA2.P(function5) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            if ((i3 & 1171) == 1170 || !mVarA2.b()) {
                if (i4 != 0) {
                    function4E = v1.v.e(-565052515, true, new a(g3Var), mVarA2, 54);
                } else {
                    function4E = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
                }
                boolean zContains$default = StringsKt.contains$default(ro0.d.b(aVar, str), "[x]", false, 2, (Object) null);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, aVar2);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                function4E.invoke(Boolean.valueOf(zContains$default), p2.r(aVar2, 0.0f, 0.0f, x3.h.h(4), 0.0f, 11, (Object) null), mVarA2, Integer.valueOf(((i3 >> 3) & 896) | 48));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA2.n();
                function4E = function5;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final Function4<? super Boolean, ? super androidx.compose.ui.e, ? super n1.m, ? super Integer, Unit> function6 = function4E;
                w3VarC.a(new Function2() { // from class: mg0.e
                    public final Object invoke(Object obj, Object obj2) {
                        return f.c(str, aVar, g3Var, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function4;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                function4E = v1.v.e(-565052515, true, new a(g3Var), mVarA2, 54);
            } else {
                function4E = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
            }
            boolean zContains$default2 = StringsKt.contains$default(ro0.d.b(aVar, str), "[x]", false, 2, (Object) null);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA2, 0);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, aVar4);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar5.e());
            z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, aVar5.f());
            androidx.compose.foundation.layout.g3 g3Var3 = androidx.compose.foundation.layout.g3.a;
            function4E.invoke(Boolean.valueOf(zContains$default2), p2.r(aVar4, 0.0f, 0.0f, x3.h.h(4), 0.0f, 11, (Object) null), mVarA2, Integer.valueOf(((i3 >> 3) & 896) | 48));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            if (i4 != 0) {
                function4E = v1.v.e(-565052515, true, new a(g3Var), mVarA2, 54);
            } else {
                function4E = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(-738035122, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCheckBox (MarkdownCheckBox.kt:24)");
            }
            boolean zContains$default3 = StringsKt.contains$default(ro0.d.b(aVar, str), "[x]", false, 2, (Object) null);
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            x2.d0 d0VarB3 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA2, 0);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF3 = mVarA2.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, aVar6);
            z2.g.a aVar7 = z2.g.k0;
            function0A = aVar7.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB3, aVar7.e());
            z4.b(mVarA, i0VarF3, aVar7.g());
            function2B = aVar7.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE3, aVar7.f());
            androidx.compose.foundation.layout.g3 g3Var4 = androidx.compose.foundation.layout.g3.a;
            function4E.invoke(Boolean.valueOf(zContains$default3), p2.r(aVar6, 0.0f, 0.0f, x3.h.h(4), 0.0f, 11, (Object) null), mVarA2, Integer.valueOf(((i3 >> 3) & 896) | 48));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final Function4 function7 = function4E;
            w3VarC.a(new Function2() { // from class: mg0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.c(str, aVar, g3Var, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(String str, ro0.a aVar, g3 g3Var, Function4 function4, int i, int i2, n1.m mVar, int i3) {
        b(str, aVar, g3Var, function4, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
