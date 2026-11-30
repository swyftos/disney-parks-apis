package mg0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.platform.g1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.C0103r;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "content", "Lro0/a;", "node", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "", "c", "(Ljava/lang/String;Lro0/a;Lj3/g3;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownBlockQuote.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownBlockQuote.kt\ncom/mikepenz/markdown/compose/elements/MarkdownBlockQuoteKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,82:1\n75#2:83\n75#2:85\n75#2:86\n75#2:87\n75#2:88\n75#2:89\n75#2:90\n75#2:134\n635#3:84\n1247#4,6:91\n87#5:97\n84#5,9:98\n94#5:144\n79#6,6:107\n86#6,3:122\n89#6,2:131\n93#6:143\n347#7,9:113\n356#7:133\n357#7,2:141\n4206#8,6:125\n1#9:135\n1#9:137\n2767#10:136\n1878#10,3:138\n30#11:145\n30#11:152\n53#12,3:146\n70#12:150\n53#12,3:153\n61#13:149\n22#14:151\n*S KotlinDebug\n*F\n+ 1 MarkdownBlockQuote.kt\ncom/mikepenz/markdown/compose/elements/MarkdownBlockQuoteKt\n*L\n30#1:83\n35#1:85\n37#1:86\n38#1:87\n39#1:88\n40#1:89\n41#1:90\n55#1:134\n32#1:84\n45#1:91,6\n43#1:97\n43#1:98,9\n43#1:144\n43#1:107,6\n43#1:122,3\n43#1:131,2\n43#1:143\n43#1:113,9\n43#1:133\n43#1:141,2\n43#1:125,6\n57#1:137\n57#1:136\n57#1:138,3\n49#1:145\n50#1:152\n49#1:146,3\n50#1:150\n50#1:153,3\n50#1:149\n50#1:151\n*E\n"})
public final class d {
    public static final void c(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable g3 g3Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        g3 quote;
        g3 g3Var2;
        g3 g3Var3;
        lg0.e eVar;
        int i4;
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(925655087);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                quote = g3Var;
                if (mVarA.changed(quote)) {
                    i4 = 256;
                }
                i3 |= i4;
            } else {
                quote = g3Var;
            }
            i4 = Gestures.TYPE_LONG_PRESS;
            i3 |= i4;
        } else {
            quote = g3Var;
        }
        if ((i3 & 147) == 146 && mVarA.b()) {
            mVarA.n();
            g3Var2 = quote;
        } else {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                quote = ((p001qg0.i0) mVarA.l(w2.O())).getQuote();
                i3 &= -897;
            }
            int i5 = i3;
            g3 g3Var4 = quote;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(925655087, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownBlockQuote (MarkdownBlockQuote.kt:30)");
            }
            mVarA.s(496313821);
            final long jH = g3Var4.h() != 16 ? g3Var4.h() : ((p001qg0.u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            mVarA.q();
            final float blockQuoteThickness = ((p001qg0.v) mVarA.l(w2.K())).getBlockQuoteThickness();
            s2 blockQuote = ((p001qg0.e0) mVarA.l(w2.N())).getBlockQuote();
            s2 blockQuoteText = ((p001qg0.e0) mVarA.l(w2.N())).getBlockQuoteText();
            final s2.a blockQuoteBar = ((p001qg0.e0) mVarA.l(w2.N())).getBlockQuoteBar();
            lg0.e eVar2 = (lg0.e) mVarA.l(w2.J());
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            mVarA.s(-1746271574);
            boolean zU = mVarA.u(blockQuoteThickness) | mVarA.changed(blockQuoteBar) | mVarA.x(jH);
            Object objN = mVarA.N();
            if (zU || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: mg0.b
                    public final Object invoke(Object obj) {
                        return d.d(blockQuoteThickness, blockQuoteBar, jH, (j2.f) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVarA.q();
            androidx.compose.ui.e eVarL = p2.l(androidx.compose.ui.draw.b.b(aVar2, (Function1) objN), blockQuote);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iA = n1.h.a(mVarA, 0);
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarL);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(-1311315795);
            float fP = ((x3.d) mVarA.l(g1.f())).P(((p001qg0.i0) mVarA.l(w2.O())).getQuote().l());
            mVarA.q();
            mVarA.s(-1311310003);
            int i6 = 0;
            boolean z = false;
            for (Object obj : aVar.getChildren()) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ro0.a aVar4 = (ro0.a) obj;
                if (Intrinsics.areEqual(aVar4.getType(), qo0.c.f)) {
                    mVarA.s(255258854);
                    mVarA.s(-545951961);
                    if (!z && i6 != 0) {
                        l3.a(i3.i(androidx.compose.ui.e.a, blockQuoteText.a()), mVarA, 0);
                    }
                    mVarA.q();
                    c(str2, aVar4, g3Var4, mVarA, i5 & 910, 0);
                    g3Var3 = g3Var4;
                    mVarA.q();
                    z = true;
                } else {
                    g3Var3 = g3Var4;
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.e.q)) {
                        mVarA.s(255622639);
                        l3.a(i3.i(androidx.compose.ui.e.a, fP), mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(255728132);
                        mVarA.s(-545937085);
                        if (i6 == 0 || z) {
                            l3.a(i3.i(androidx.compose.ui.e.a, blockQuoteText.d()), mVarA, 0);
                        }
                        mVarA.q();
                        n1.m mVar2 = mVarA;
                        lg0.e eVar3 = eVar2;
                        int i8 = i6;
                        eVar = eVar3;
                        C0103r.a(aVar4, eVar, str, false, true, mVar2, ((i5 << 6) & 896) | 27648, 0);
                        mVarA = mVar2;
                        if (i8 == CollectionsKt.getLastIndex(aVar.getChildren())) {
                            l3.a(i3.i(androidx.compose.ui.e.a, blockQuoteText.a()), mVarA, 0);
                        }
                        mVarA.q();
                        z = false;
                    }
                    str2 = str;
                    eVar2 = eVar;
                    i6 = i7;
                    g3Var4 = g3Var3;
                }
                eVar = eVar2;
                str2 = str;
                eVar2 = eVar;
                i6 = i7;
                g3Var4 = g3Var3;
            }
            g3Var2 = g3Var4;
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final g3 g3Var5 = g3Var2;
            w3VarC.a(new Function2() { // from class: mg0.c
                public final Object invoke(Object obj2, Object obj3) {
                    return d.e(str, aVar, g3Var5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(float f, s2.a aVar, long j, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fT1 = fVar.T1(f);
        x3.t tVar = x3.t.Ltr;
        float fT2 = fVar.T1(p2.k(aVar, tVar));
        j2.f.g2(fVar, j, h2.e.e((((long) Float.floatToRawIntBits(fVar.T1(aVar.d()))) & 4294967295L) | (Float.floatToRawIntBits(fT2) << 32)), h2.e.e((((long) Float.floatToRawIntBits(fVar.T1(p2.k(aVar, tVar)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fVar.T1(aVar.a()))))), fT1, 0, (l1) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, 496, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, ro0.a aVar, g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        c(str, aVar, g3Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
