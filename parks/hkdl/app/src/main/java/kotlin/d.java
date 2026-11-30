package kotlin;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.m;
import androidx.compose.foundation.u;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import apptentive.com.android.feedback.utils.StreamSearcher;
import c2.e;
import d3.j;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.q3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.h;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "Landroidx/compose/ui/graphics/i0;", "borderColor", "onClick", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDialPadButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialPadButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadButtonKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,61:1\n36#2:62\n460#2,13:85\n473#2,3:99\n1114#3,6:63\n154#4:69\n78#5,2:70\n80#5:98\n84#5:103\n75#6:72\n76#6,11:74\n89#6:102\n76#7:73\n*S KotlinDebug\n*F\n+ 1 DialPadButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/dialpad/DialPadButtonKt\n*L\n46#1:62\n43#1:85,13\n43#1:99,3\n46#1:63,6\n50#1:69\n43#1:70,2\n43#1:98\n43#1:103\n43#1:72\n43#1:74,11\n43#1:102\n43#1:73\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m216invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m216invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ Function2<Composer, Integer, Unit> b;
        final /* synthetic */ long c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, long j, Function0<Unit> function0, int i, int i2) {
            super(2);
            this.a = modifier;
            this.b = function2;
            this.c = j;
            this.d = function0;
            this.e = i;
            this.f = i2;
        }

        public final void a(Composer composer, int i) {
            d.a(this.a, this.b, this.c, this.d, composer, k2.a(this.e | 1), this.f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    public static final void a(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, long j, Function0<Unit> function0, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        long j2;
        int i4;
        Modifier modifier3;
        long j3;
        boolean zChanged;
        Object objO;
        Function0 function0A;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(function2, "content");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-986650378);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerD.R(function2) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 896) == 0) {
                j2 = j;
                i3 |= composerD.A(j2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                if (composerD.R(function0)) {
                    i4 = 2048;
                } else {
                    i4 = StreamSearcher.MAX_PATTERN_LENGTH;
                }
                i3 |= i4;
            }
            if ((i3 & 5851) == 1170 || !composerD.c()) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    j3 = i0.b.j();
                } else {
                    j3 = j2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
                }
                Modifier modifierA = e.a(Modifier.a, h.g());
                composerD.N(1157296644);
                zChanged = composerD.changed(function0);
                objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new a(function0);
                    composerD.I(objO);
                }
                composerD.Z();
                Modifier modifierThen = v2.a(m.g(z.h(modifierA, false, (String) null, (j) null, (Function0) objO, 7, (Object) null), u.a(u3.h.h(3), j3), h.g()), "dialPadButton").then(modifier3);
                i.f fVarE = i.a.e();
                y1.e.b bVarG = y1.e.a.g();
                composerD.N(-483455358);
                d0 d0VarA = b0.a(fVarE, bVarG, composerD, 54);
                composerD.N(-1323940314);
                u3.d dVar = (u3.d) composerD.p(g1.f());
                t tVar = (t) composerD.p(g1.l());
                h3 h3Var = (h3) composerD.p(g1.s());
                g.a aVar = g.y0;
                function0A = aVar.a();
                Function3 function3B = w.b(modifierThen);
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerD.U();
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, dVar, aVar.c());
                q3.b(composerA, tVar, aVar.d());
                q3.b(composerA, h3Var, aVar.h());
                composerD.y();
                function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
                composerD.N(2058660585);
                f0 f0Var = f0.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 3) & 14));
                composerD.Z();
                composerD.l();
                composerD.Z();
                composerD.Z();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                j3 = j2;
            }
            d3VarF = composerD.F();
            if (d3VarF == null) {
                return;
            }
            d3VarF.a(new b(modifier3, function2, j3, function0, i, i2));
        }
        i3 |= 384;
        j2 = j;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerD.R(function0)) {
                i4 = 2048;
            } else {
                i4 = StreamSearcher.MAX_PATTERN_LENGTH;
            }
            i3 |= i4;
        }
        if ((i3 & 5851) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                j3 = i0.b.j();
            } else {
                j3 = j2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
            }
            Modifier modifierA2 = e.a(Modifier.a, h.g());
            composerD.N(1157296644);
            zChanged = composerD.changed(function0);
            objO = composerD.O();
            if (zChanged) {
                objO = new a(function0);
                composerD.I(objO);
            } else {
                objO = new a(function0);
                composerD.I(objO);
            }
            composerD.Z();
            Modifier modifierThen2 = v2.a(m.g(z.h(modifierA2, false, (String) null, (j) null, (Function0) objO, 7, (Object) null), u.a(u3.h.h(3), j3), h.g()), "dialPadButton").then(modifier3);
            i.f fVarE2 = i.a.e();
            y1.e.b bVarG2 = y1.e.a.g();
            composerD.N(-483455358);
            d0 d0VarA2 = b0.a(fVarE2, bVarG2, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            g.a aVar2 = g.y0;
            function0A = aVar2.a();
            Function3 function3B2 = w.b(modifierThen2);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar2.e());
            q3.b(composerA2, dVar2, aVar2.c());
            q3.b(composerA2, tVar2, aVar2.d());
            q3.b(composerA2, h3Var2, aVar2.h());
            composerD.y();
            function3B2.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var2 = f0.a;
            function2.invoke(composerD, Integer.valueOf((i3 >> 3) & 14));
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                j3 = i0.b.j();
            } else {
                j3 = j2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-986650378, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadButton (DialPadButton.kt:36)");
            }
            Modifier modifierA3 = e.a(Modifier.a, h.g());
            composerD.N(1157296644);
            zChanged = composerD.changed(function0);
            objO = composerD.O();
            if (zChanged) {
                objO = new a(function0);
                composerD.I(objO);
            } else {
                objO = new a(function0);
                composerD.I(objO);
            }
            composerD.Z();
            Modifier modifierThen3 = v2.a(m.g(z.h(modifierA3, false, (String) null, (j) null, (Function0) objO, 7, (Object) null), u.a(u3.h.h(3), j3), h.g()), "dialPadButton").then(modifier3);
            i.f fVarE3 = i.a.e();
            y1.e.b bVarG3 = y1.e.a.g();
            composerD.N(-483455358);
            d0 d0VarA3 = b0.a(fVarE3, bVarG3, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar3 = (u3.d) composerD.p(g1.f());
            t tVar3 = (t) composerD.p(g1.l());
            h3 h3Var3 = (h3) composerD.p(g1.s());
            g.a aVar3 = g.y0;
            function0A = aVar3.a();
            Function3 function3B3 = w.b(modifierThen3);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA3, aVar3.e());
            q3.b(composerA3, dVar3, aVar3.c());
            q3.b(composerA3, tVar3, aVar3.d());
            q3.b(composerA3, h3Var3, aVar3.h());
            composerD.y();
            function3B3.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var3 = f0.a;
            function2.invoke(composerD, Integer.valueOf((i3 >> 3) & 14));
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(modifier3, function2, j3, function0, i, i2));
    }
}
