package p009o0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import f0.e;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import u3.h;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lg3/z2;", "textStyle", "", "minLines", "maxLines", "a", "(Landroidx/compose/ui/Modifier;Lg3/z2;II)Landroidx/compose/ui/Modifier;", "", "b", "(II)V", "", "typeface", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,130:1\n110#2:131\n97#3,4:132\n97#3,4:136\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n56#1:131\n123#1:132,4\n126#1:136,4\n*E\n"})
public final class a2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n1#1,110:1\n57#2,5:111\n*E\n"})
    public static final class a extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f19912c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i6, int i7, TextStyle textStyle) {
            super(1);
            this.f19910a = i6;
            this.f19911b = i7;
            this.f19912c = textStyle;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("heightInLines");
            y1Var.getProperties().a("minLines", Integer.valueOf(this.f19910a));
            y1Var.getProperties().a("maxLines", Integer.valueOf(this.f19911b));
            y1Var.getProperties().a("textStyle", this.f19912c);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,130:1\n75#2:131\n75#2:132\n75#2:133\n1282#3,6:134\n1282#3,6:140\n1282#3,3:146\n1285#3,3:151\n1282#3,3:154\n1285#3,3:159\n59#4:149\n59#4:157\n90#5:150\n90#5:158\n85#6:162\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n*L\n66#1:131\n67#1:132\n68#1:133\n73#1:134,6\n75#1:140,6\n85#1:146,3\n85#1:151,3\n97#1:154,3\n97#1:159,3\n93#1:149\n106#1:157\n93#1:150\n106#1:158\n75#1:162\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f19915c;

        b(int i6, int i7, TextStyle textStyle) {
            this.f19913a = i6;
            this.f19914b = i7;
            this.f19915c = textStyle;
        }

        private static final Object b(n3<? extends Object> n3Var) {
            return n3Var.getValue();
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(408240218);
            if (d.P()) {
                d.Y(408240218, i6, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:62)");
            }
            a2.b(this.f19913a, this.f19914b);
            if (this.f19913a == 1 && this.f19914b == Integer.MAX_VALUE) {
                Modifier.Companion companion = Modifier.INSTANCE;
                if (d.P()) {
                    d.X();
                }
                composer.t();
                return companion;
            }
            u3.d dVar = (u3.d) composer.p(g1.f());
            l.b bVar = (l.b) composer.p(g1.h());
            t tVar = (t) composer.p(g1.l());
            boolean zChanged = composer.changed(this.f19915c) | composer.z(tVar.ordinal());
            TextStyle textStyle = this.f19915c;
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
            boolean zChanged3 = composer.changed(b(n3Var)) | composer.changed(dVar) | composer.changed(bVar) | composer.changed(this.f19915c) | composer.z(tVar.ordinal());
            Object objO3 = composer.O();
            if (zChanged3 || objO3 == Composer.INSTANCE.a()) {
                objO3 = Integer.valueOf((int) (t3.a(textStyle2, dVar, bVar, t3.d(), 1) & 4294967295L));
                composer.I(objO3);
            }
            int iIntValue = ((Number) objO3).intValue();
            boolean z6 = composer.z(tVar.ordinal()) | composer.changed(dVar) | composer.changed(bVar) | composer.changed(this.f19915c) | composer.changed(b(n3Var));
            Object objO4 = composer.O();
            if (z6 || objO4 == Composer.INSTANCE.a()) {
                objO4 = Integer.valueOf((int) (t3.a(textStyle2, dVar, bVar, t3.d() + '\n' + t3.d(), 2) & 4294967295L));
                composer.I(objO4);
            }
            int iIntValue2 = ((Number) objO4).intValue() - iIntValue;
            int i7 = this.f19913a;
            Integer numValueOf = i7 == 1 ? null : Integer.valueOf(((i7 - 1) * iIntValue2) + iIntValue);
            int i8 = this.f19914b;
            Integer numValueOf2 = i8 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i8 - 1))) : null;
            Modifier modifierJ = g3.j(Modifier.INSTANCE, numValueOf != null ? dVar.z0(numValueOf.intValue()) : h.INSTANCE.c(), numValueOf2 != null ? dVar.z0(numValueOf2.intValue()) : h.INSTANCE.c());
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierJ;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier a(Modifier modifier, TextStyle textStyle, int i6, int i7) {
        return c.b(modifier, w1.b() ? new a(i6, i7, textStyle) : w1.a(), new b(i6, i7, textStyle));
    }

    public static final void b(int i6, int i7) {
        if (!(i6 > 0 && i7 > 0)) {
            e.a("both minLines " + i6 + " and maxLines " + i7 + " must be greater than zero");
        }
        if (i6 <= i7) {
            return;
        }
        e.a("minLines " + i6 + " must be less than or equal to maxLines " + i7);
    }
}
