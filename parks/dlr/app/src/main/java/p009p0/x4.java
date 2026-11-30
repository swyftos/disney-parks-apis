package p009p0;

import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import j3.TextStyle;
import j3.h3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n3.FontWeight;
import n3.a0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import x2.c0;
import x2.e0;
import x3.b;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Lj3/g3;", "style", "a", "(Landroidx/compose/ui/e;Lj3/g3;)Landroidx/compose/ui/e;", "", "typeface", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt$textFieldMinSize$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,113:1\n75#2:114\n75#2:115\n75#2:116\n1282#3,6:117\n1282#3,6:123\n1282#3,6:129\n1282#3,6:135\n85#4:141\n54#5:142\n59#5:144\n85#6:143\n90#6:145\n*S KotlinDebug\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt$textFieldMinSize$1\n*L\n38#1:114\n39#1:115\n40#1:116\n42#1:117,6\n44#1:123,6\n53#1:129,6\n59#1:135,6\n44#1:141\n64#1:142\n65#1:144\n64#1:143\n65#1:145\n*E\n"})
    static final class a implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextStyle f21010a;

        a(TextStyle textStyle) {
            this.f21010a = textStyle;
        }

        private static final Object d(v4<? extends Object> v4Var) {
            return v4Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 e(u4 u4Var, androidx.compose.ui.layout.m mVar, c0 c0Var, b bVar) {
            long minSize = u4Var.getMinSize();
            final v vVarU0 = c0Var.u0(b.d(bVar.getValue(), RangesKt.coerceIn((int) (minSize >> 32), b.n(bVar.getValue()), b.l(bVar.getValue())), 0, RangesKt.coerceIn((int) (minSize & 4294967295L), b.m(bVar.getValue()), b.k(bVar.getValue())), 0, 10, null));
            return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: p0.w4
                public final Object invoke(Object obj) {
                    return x4.a.f(vVarU0, (v.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(v vVar, v.a aVar) {
            v.a.Q(aVar, vVar, 0, 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        public final e c(e eVar, m mVar, int i6) {
            mVar.s(1582736677);
            if (w.P()) {
                w.Y(1582736677, i6, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            d dVar = (d) mVar.l(g1.f());
            n3.m.b bVar = (n3.m.b) mVar.l(g1.h());
            t tVar = (t) mVar.l(g1.l());
            boolean zChanged = mVar.changed(this.f21010a) | mVar.w(tVar.ordinal());
            TextStyle textStyle = this.f21010a;
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = h3.d(textStyle, tVar);
                mVar.G(objN);
            }
            TextStyle textStyle2 = (TextStyle) objN;
            boolean zChanged2 = mVar.changed(bVar) | mVar.changed(textStyle2);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == m.INSTANCE.a()) {
                n3.m mVarJ = textStyle2.j();
                FontWeight fontWeightO = textStyle2.o();
                if (fontWeightO == null) {
                    fontWeightO = FontWeight.INSTANCE.f();
                }
                z zVarM = textStyle2.m();
                int value = zVarM != null ? zVarM.getValue() : z.INSTANCE.b();
                a0 a0VarN = textStyle2.n();
                objN2 = bVar.a(mVarJ, fontWeightO, value, a0VarN != null ? a0VarN.getValue() : a0.INSTANCE.a());
                mVar.G(objN2);
            }
            v4 v4Var = (v4) objN2;
            TextStyle textStyle3 = this.f21010a;
            Object objN3 = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN3 == companion.a()) {
                Object u4Var = new u4(tVar, dVar, bVar, textStyle3, d(v4Var));
                mVar.G(u4Var);
                objN3 = u4Var;
            }
            final u4 u4Var2 = (u4) objN3;
            u4Var2.c(tVar, dVar, bVar, textStyle2, d(v4Var));
            e.Companion companion2 = e.INSTANCE;
            boolean zP = mVar.P(u4Var2);
            Object objN4 = mVar.N();
            if (zP || objN4 == companion.a()) {
                objN4 = new Function3() { // from class: p0.v4
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return x4.a.e(u4Var2, (androidx.compose.ui.layout.m) obj, (c0) obj2, (b) obj3);
                    }
                };
                mVar.G(objN4);
            }
            e eVarA = j.a(companion2, (Function3) objN4);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarA;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, @NotNull TextStyle textStyle) {
        return c.c(eVar, null, new a(textStyle), 1, null);
    }
}
