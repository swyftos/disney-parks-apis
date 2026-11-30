package p009p0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import j3.TextStyle;
import j3.h3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import n3.a0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import x3.d;
import x3.h;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Lj3/g3;", "textStyle", "", "minLines", "maxLines", "a", "(Landroidx/compose/ui/e;Lj3/g3;II)Landroidx/compose/ui/e;", "", "b", "(II)V", "", "typeface", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,130:1\n110#2:131\n97#3,4:132\n97#3,4:136\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n56#1:131\n123#1:132,4\n126#1:136,4\n*E\n"})
public final class a2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n1#1,110:1\n57#2,5:111\n*E\n"})
    public static final class a extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f20406l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f20407p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ TextStyle f20408q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i6, int i7, TextStyle textStyle) {
            super(1);
            this.f20406l = i6;
            this.f20407p = i7;
            this.f20408q = textStyle;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("heightInLines");
            y1Var.getProperties().a("minLines", Integer.valueOf(this.f20406l));
            y1Var.getProperties().a("maxLines", Integer.valueOf(this.f20407p));
            y1Var.getProperties().a("textStyle", this.f20408q);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,130:1\n75#2:131\n75#2:132\n75#2:133\n1282#3,6:134\n1282#3,6:140\n1282#3,3:146\n1285#3,3:151\n1282#3,3:154\n1285#3,3:159\n59#4:149\n59#4:157\n90#5:150\n90#5:158\n85#6:162\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n*L\n66#1:131\n67#1:132\n68#1:133\n73#1:134,6\n75#1:140,6\n85#1:146,3\n85#1:151,3\n97#1:154,3\n97#1:159,3\n93#1:149\n106#1:157\n93#1:150\n106#1:158\n75#1:162\n*E\n"})
    static final class b implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f20411c;

        b(int i6, int i7, TextStyle textStyle) {
            this.f20409a = i6;
            this.f20410b = i7;
            this.f20411c = textStyle;
        }

        private static final Object b(v4<? extends Object> v4Var) {
            return v4Var.getValue();
        }

        public final e a(e eVar, m mVar, int i6) {
            mVar.s(408240218);
            if (w.P()) {
                w.Y(408240218, i6, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:62)");
            }
            a2.b(this.f20409a, this.f20410b);
            if (this.f20409a == 1 && this.f20410b == Integer.MAX_VALUE) {
                e.Companion companion = e.INSTANCE;
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return companion;
            }
            d dVar = (d) mVar.l(g1.f());
            n3.m.b bVar = (n3.m.b) mVar.l(g1.h());
            t tVar = (t) mVar.l(g1.l());
            boolean zChanged = mVar.changed(this.f20411c) | mVar.w(tVar.ordinal());
            TextStyle textStyle = this.f20411c;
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
            boolean zChanged3 = mVar.changed(b(v4Var)) | mVar.changed(dVar) | mVar.changed(bVar) | mVar.changed(this.f20411c) | mVar.w(tVar.ordinal());
            Object objN3 = mVar.N();
            if (zChanged3 || objN3 == m.INSTANCE.a()) {
                objN3 = Integer.valueOf((int) (t3.a(textStyle2, dVar, bVar, t3.d(), 1) & 4294967295L));
                mVar.G(objN3);
            }
            int iIntValue = ((Number) objN3).intValue();
            boolean zW = mVar.w(tVar.ordinal()) | mVar.changed(dVar) | mVar.changed(bVar) | mVar.changed(this.f20411c) | mVar.changed(b(v4Var));
            Object objN4 = mVar.N();
            if (zW || objN4 == m.INSTANCE.a()) {
                objN4 = Integer.valueOf((int) (t3.a(textStyle2, dVar, bVar, t3.d() + '\n' + t3.d(), 2) & 4294967295L));
                mVar.G(objN4);
            }
            int iIntValue2 = ((Number) objN4).intValue() - iIntValue;
            int i7 = this.f20409a;
            Integer numValueOf = i7 == 1 ? null : Integer.valueOf(((i7 - 1) * iIntValue2) + iIntValue);
            int i8 = this.f20410b;
            Integer numValueOf2 = i8 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i8 - 1))) : null;
            e eVarJ = i3.j(e.INSTANCE, numValueOf != null ? dVar.v0(numValueOf.intValue()) : h.INSTANCE.c(), numValueOf2 != null ? dVar.v0(numValueOf2.intValue()) : h.INSTANCE.c());
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarJ;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final e a(@NotNull e eVar, @NotNull TextStyle textStyle, int i6, int i7) {
        return c.b(eVar, w1.b() ? new a(i6, i7, textStyle) : w1.a(), new b(i6, i7, textStyle));
    }

    public static final void b(int i6, int i7) {
        if (!(i6 > 0 && i7 > 0)) {
            g0.e.a("both minLines " + i6 + " and maxLines " + i7 + " must be greater than zero");
        }
        if (i6 <= i7) {
            return;
        }
        g0.e.a("minLines " + i6 + " must be less than or equal to maxLines " + i7);
    }
}
