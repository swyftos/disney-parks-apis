package gh0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.platform.g1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.C0084r;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", "Lg3/z2;", "style", MMEConstants.EMPTY, "c", "(Ljava/lang/String;Loo0/a;Lg3/z2;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownBlockQuote.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownBlockQuote.kt\ncom/mikepenz/markdown/compose/elements/MarkdownBlockQuoteKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,82:1\n75#2:83\n75#2:85\n75#2:86\n75#2:87\n75#2:88\n75#2:89\n75#2:90\n75#2:134\n635#3:84\n1247#4,6:91\n87#5:97\n84#5,9:98\n94#5:144\n79#6,6:107\n86#6,3:122\n89#6,2:131\n93#6:143\n347#7,9:113\n356#7:133\n357#7,2:141\n4206#8,6:125\n1#9:135\n1#9:137\n2767#10:136\n1878#10,3:138\n30#11:145\n30#11:152\n53#12,3:146\n70#12:150\n53#12,3:153\n61#13:149\n22#14:151\n*S KotlinDebug\n*F\n+ 1 MarkdownBlockQuote.kt\ncom/mikepenz/markdown/compose/elements/MarkdownBlockQuoteKt\n*L\n30#1:83\n35#1:85\n37#1:86\n38#1:87\n39#1:88\n40#1:89\n41#1:90\n55#1:134\n32#1:84\n45#1:91,6\n43#1:97\n43#1:98,9\n43#1:144\n43#1:107,6\n43#1:122,3\n43#1:131,2\n43#1:143\n43#1:113,9\n43#1:133\n43#1:141,2\n43#1:125,6\n57#1:137\n57#1:136\n57#1:138,3\n49#1:145\n50#1:152\n49#1:146,3\n50#1:150\n50#1:153,3\n50#1:149\n50#1:151\n*E\n"})
public final class d {
    public static final void c(final String str, final oo0.a aVar, z2 z2Var, Composer composer, final int i, final int i2) {
        int i3;
        z2 quote;
        z2 z2Var2;
        z2 z2Var3;
        fh0.e eVar;
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(925655087);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                quote = z2Var;
                int i4 = composerD.changed(quote) ? 256 : 128;
                i3 |= i4;
            } else {
                quote = z2Var;
            }
            i3 |= i4;
        } else {
            quote = z2Var;
        }
        if ((i3 & 147) == 146 && composerD.c()) {
            composerD.r();
            z2Var2 = quote;
        } else {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                quote = ((kotlin.i0) composerD.p(g2.O())).getQuote();
                i3 &= -897;
            }
            int i5 = i3;
            z2 z2Var4 = quote;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(925655087, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownBlockQuote (MarkdownBlockQuote.kt:30)");
            }
            composerD.v(496313821);
            final long jH = z2Var4.h() != 16 ? z2Var4.h() : ((kotlin.u) composerD.p(g2.I())).getText();
            composerD.t();
            final float blockQuoteThickness = ((kotlin.v) composerD.p(g2.K())).getBlockQuoteThickness();
            r2 blockQuote = ((kotlin.e0) composerD.p(g2.N())).getBlockQuote();
            r2 blockQuoteText = ((kotlin.e0) composerD.p(g2.N())).getBlockQuoteText();
            final r2.a blockQuoteBar = ((kotlin.e0) composerD.p(g2.N())).getBlockQuoteBar();
            fh0.e eVar2 = (fh0.e) composerD.p(g2.J());
            Modifier.a aVar2 = Modifier.a;
            composerD.v(-1746271574);
            boolean zX = composerD.x(blockQuoteThickness) | composerD.changed(blockQuoteBar) | composerD.A(jH);
            Object objO = composerD.O();
            if (zX || objO == Composer.a.a()) {
                objO = new Function1() { // from class: gh0.b
                    public final Object invoke(Object obj) {
                        return d.d(blockQuoteThickness, blockQuoteBar, jH, (g2.f) obj);
                    }
                };
                composerD.I(objO);
            }
            composerD.t();
            Modifier modifierL = o2.l(androidx.compose.ui.draw.b.b(aVar2, (Function1) objO), blockQuote);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierL);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composerD.v(-1311315795);
            float fM = ((u3.d) composerD.p(g1.f())).M(((kotlin.i0) composerD.p(g2.O())).getQuote().l());
            composerD.t();
            composerD.v(-1311310003);
            int i6 = 0;
            boolean z = false;
            for (Object obj : aVar.getChildren()) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                oo0.a aVar4 = (oo0.a) obj;
                if (Intrinsics.areEqual(aVar4.getType(), no0.c.f)) {
                    composerD.v(255258854);
                    composerD.v(-545951961);
                    if (!z && i6 != 0) {
                        j3.a(g3.i(Modifier.a, blockQuoteText.a()), composerD, 0);
                    }
                    composerD.t();
                    c(str2, aVar4, z2Var4, composerD, i5 & 910, 0);
                    z2Var3 = z2Var4;
                    composerD.t();
                    z = true;
                } else {
                    z2Var3 = z2Var4;
                    if (Intrinsics.areEqual(aVar4.getType(), no0.e.q)) {
                        composerD.v(255622639);
                        j3.a(g3.i(Modifier.a, fM), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(255728132);
                        composerD.v(-545937085);
                        if (i6 == 0 || z) {
                            j3.a(g3.i(Modifier.a, blockQuoteText.d()), composerD, 0);
                        }
                        composerD.t();
                        Composer composer2 = composerD;
                        fh0.e eVar3 = eVar2;
                        int i8 = i6;
                        eVar = eVar3;
                        C0084r.a(aVar4, eVar, str, false, true, composer2, ((i5 << 6) & 896) | 27648, 0);
                        composerD = composer2;
                        if (i8 == CollectionsKt.getLastIndex(aVar.getChildren())) {
                            j3.a(g3.i(Modifier.a, blockQuoteText.a()), composerD, 0);
                        }
                        composerD.t();
                        z = false;
                    }
                    str2 = str;
                    eVar2 = eVar;
                    i6 = i7;
                    z2Var4 = z2Var3;
                }
                eVar = eVar2;
                str2 = str;
                eVar2 = eVar;
                i6 = i7;
                z2Var4 = z2Var3;
            }
            z2Var2 = z2Var4;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final z2 z2Var5 = z2Var2;
            d3VarF.a(new Function2() { // from class: gh0.c
                public final Object invoke(Object obj2, Object obj3) {
                    return d.e(str, aVar, z2Var5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(float f, r2.a aVar, long j, g2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fV1 = fVar.V1(f);
        u3.t tVar = u3.t.Ltr;
        float fV2 = fVar.V1(o2.k(aVar, tVar));
        g2.f.Z0(fVar, j, e2.e.e((((long) Float.floatToRawIntBits(fVar.V1(aVar.d()))) & 4294967295L) | (Float.floatToRawIntBits(fV2) << 32)), e2.e.e((((long) Float.floatToRawIntBits(fVar.V1(o2.k(aVar, tVar)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fVar.V1(aVar.a()))))), fV1, 0, (l1) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, 496, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, oo0.a aVar, z2 z2Var, int i, int i2, Composer composer, int i3) {
        c(str, aVar, z2Var, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
