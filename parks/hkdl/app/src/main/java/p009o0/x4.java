package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import g3.TextStyle;
import g3.a3;
import k3.FontWeight;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p008k1.n3;
import u2.c0;
import u2.e0;
import u3.b;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lg3/z2;", "style", "a", "(Landroidx/compose/ui/Modifier;Lg3/z2;)Landroidx/compose/ui/Modifier;", "", "typeface", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt$textFieldMinSize$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,113:1\n75#2:114\n75#2:115\n75#2:116\n1282#3,6:117\n1282#3,6:123\n1282#3,6:129\n1282#3,6:135\n85#4:141\n54#5:142\n59#5:144\n85#6:143\n90#6:145\n*S KotlinDebug\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt$textFieldMinSize$1\n*L\n38#1:114\n39#1:115\n40#1:116\n42#1:117,6\n44#1:123,6\n53#1:129,6\n59#1:135,6\n44#1:141\n64#1:142\n65#1:144\n64#1:143\n65#1:145\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextStyle f20514a;

        a(TextStyle textStyle) {
            this.f20514a = textStyle;
        }

        private static final Object d(n3<? extends Object> n3Var) {
            return n3Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 e(u4 u4Var, m mVar, c0 c0Var, b bVar) {
            long minSize = u4Var.getMinSize();
            final v vVarN0 = c0Var.n0(b.d(bVar.getValue(), RangesKt.coerceIn((int) (minSize >> 32), b.n(bVar.getValue()), b.l(bVar.getValue())), 0, RangesKt.coerceIn((int) (minSize & 4294967295L), b.m(bVar.getValue()), b.k(bVar.getValue())), 0, 10, null));
            return m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: o0.w4
                public final Object invoke(Object obj) {
                    return x4.a.f(vVarN0, (v.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(v vVar, v.a aVar) {
            v.a.R(aVar, vVar, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        public final Modifier c(Modifier modifier, Composer composer, int i6) {
            composer.v(1582736677);
            if (d.P()) {
                d.Y(1582736677, i6, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            u3.d dVar = (u3.d) composer.p(g1.f());
            l.b bVar = (l.b) composer.p(g1.h());
            t tVar = (t) composer.p(g1.l());
            boolean zChanged = composer.changed(this.f20514a) | composer.z(tVar.ordinal());
            TextStyle textStyle = this.f20514a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = a3.d(textStyle, tVar);
                composer.I(objO);
            }
            TextStyle textStyle2 = (TextStyle) objO;
            boolean zChanged2 = composer.changed(bVar) | composer.changed(textStyle2);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                l lVarJ = textStyle2.j();
                FontWeight fontWeightO = textStyle2.o();
                if (fontWeightO == null) {
                    fontWeightO = FontWeight.INSTANCE.f();
                }
                y yVarM = textStyle2.m();
                int value = yVarM != null ? yVarM.getValue() : y.INSTANCE.b();
                z zVarN = textStyle2.n();
                objO2 = bVar.b(lVarJ, fontWeightO, value, zVarN != null ? zVarN.getValue() : z.INSTANCE.a());
                composer.I(objO2);
            }
            n3 n3Var = (n3) objO2;
            TextStyle textStyle3 = this.f20514a;
            Object objO3 = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO3 == companion.a()) {
                Object u4Var = new u4(tVar, dVar, bVar, textStyle3, d(n3Var));
                composer.I(u4Var);
                objO3 = u4Var;
            }
            final u4 u4Var2 = (u4) objO3;
            u4Var2.c(tVar, dVar, bVar, textStyle2, d(n3Var));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zR = composer.R(u4Var2);
            Object objO4 = composer.O();
            if (zR || objO4 == companion.a()) {
                objO4 = new Function3() { // from class: o0.v4
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return x4.a.e(u4Var2, (m) obj, (c0) obj2, (b) obj3);
                    }
                };
                composer.I(objO4);
            }
            Modifier modifierA = j.a(companion2, (Function3) objO4);
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierA;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, TextStyle textStyle) {
        return c.c(modifier, null, new a(textStyle), 1, null);
    }
}
