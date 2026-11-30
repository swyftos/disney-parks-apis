package lg0;

import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import bp0.d;
import i1.jg;
import i1.z7;
import j3.c3;
import j3.g3;
import j3.o0;
import j3.p2;
import java.util.Iterator;
import kg0.r;
import kg0.v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.z;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pg0.b;
import qg0.c0;
import qg0.e0;
import qg0.h0;
import qg0.i0;
import qg0.l0;
import qg0.n;
import qg0.n0;
import qg0.q;
import qg0.u;
import qg0.x;
import ro0.a;
import u3.j;
import u3.k;
import u3.s;
import vo0.c;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aI\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0017H\u0001¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "content", "", "isLocal", "", "j", "(Landroidx/compose/ui/e;Ljava/lang/String;ZLn1/m;II)V", "Lqg0/u;", "colors", "Lqg0/i0;", "typography", "Lqg0/q;", "annotator", "Llg0/e;", "components", "e", "(Landroidx/compose/ui/e;Ljava/lang/String;Lqg0/u;Lqg0/i0;Lqg0/q;Llg0/e;Ln1/m;II)V", "Lqg0/n0$c;", "state", "h", "(Landroidx/compose/ui/e;Lqg0/n0$c;Llg0/e;Ln1/m;I)V", "Landroidx/compose/ui/graphics/i0;", TextBundle.TEXT_ENTRY, "codeBackground", "inlineCodeBackground", "dividerColor", "tableBackground", "m", "(JJJJJLn1/m;II)Lqg0/u;", "linkColor", "codeColor", "n", "(JJLn1/m;II)Lqg0/i0;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownRoot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownRoot.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownRootKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n75#2:188\n75#2:233\n75#2:234\n75#2:235\n75#2:236\n75#2:237\n75#2:238\n75#2:239\n75#2:240\n75#2:241\n75#2:242\n113#3:189\n87#4:190\n84#4,9:191\n94#4:232\n80#5,6:200\n87#5,3:215\n90#5,2:224\n94#5:231\n391#6,9:206\n400#6:226\n401#6,2:229\n4360#7,6:218\n1869#8,2:227\n*S KotlinDebug\n*F\n+ 1 MarkdownRoot.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownRootKt\n*L\n49#1:188\n126#1:233\n129#1:234\n143#1:235\n152#1:236\n153#1:237\n154#1:238\n155#1:239\n156#1:240\n158#1:241\n174#1:242\n101#1:189\n117#1:190\n117#1:191,9\n117#1:232\n117#1:200,6\n117#1:215,3\n117#1:224,2\n117#1:231\n117#1:206,9\n117#1:226\n117#1:229,2\n117#1:218,6\n118#1:227,2\n*E\n"})
public final class p {
    public static final void e(@Nullable e eVar, @NotNull final String str, @Nullable u uVar, @Nullable i0 i0Var, @Nullable q qVar, @Nullable e eVar2, @Nullable m mVar, final int i, final int i2) {
        e eVar3;
        int i3;
        u uVarM;
        i0 i0VarN;
        q qVar2;
        e eVar4;
        m mVar2;
        final e eVar5;
        final u uVar2;
        final i0 i0Var2;
        final q qVar3;
        final e eVar6;
        final e eVar7;
        m mVar3;
        boolean z;
        q qVarD;
        e eVarB;
        Intrinsics.checkNotNullParameter(str, "content");
        m mVarA = mVar.A(-1111498569);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar3 = eVar;
        } else if ((i & 6) == 0) {
            eVar3 = eVar;
            i3 = (mVarA.changed(eVar3) ? 4 : 2) | i;
        } else {
            eVar3 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                uVarM = uVar;
                int i5 = mVarA.changed(uVarM) ? 256 : 128;
                i3 |= i5;
            } else {
                uVarM = uVar;
            }
            i3 |= i5;
        } else {
            uVarM = uVar;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                i0VarN = i0Var;
                int i6 = mVarA.P(i0VarN) ? NewHope.SENDB_BYTES : 1024;
                i3 |= i6;
            } else {
                i0VarN = i0Var;
            }
            i3 |= i6;
        } else {
            i0VarN = i0Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                qVar2 = qVar;
                int i7 = mVarA.P(qVar2) ? 16384 : 8192;
                i3 |= i7;
            } else {
                qVar2 = qVar;
            }
            i3 |= i7;
        } else {
            qVar2 = qVar;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                eVar4 = eVar2;
                int i8 = mVarA.changed(eVar4) ? 131072 : 65536;
                i3 |= i8;
            } else {
                eVar4 = eVar2;
            }
            i3 |= i8;
        } else {
            eVar4 = eVar2;
        }
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                eVar7 = i4 != 0 ? e.a : eVar3;
                if ((i2 & 4) != 0) {
                    mVar3 = mVarA;
                    i3 &= -897;
                    z = true;
                    uVarM = m(0L, 0L, 0L, 0L, 0L, mVar3, 0, 31);
                } else {
                    mVar3 = mVarA;
                    z = true;
                }
                if ((i2 & 8) != 0) {
                    mVarA = mVar3;
                    i0VarN = n(0L, 0L, mVarA, 0, 3);
                    i3 &= -7169;
                } else {
                    mVarA = mVar3;
                }
                if ((i2 & 16) != 0) {
                    qVarD = q.d(mVarA, 0);
                    i3 &= -57345;
                } else {
                    qVarD = qVar;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    eVarB = C0114i.b();
                } else {
                    eVarB = eVar2;
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                eVar7 = eVar3;
                qVarD = qVar2;
                eVarB = eVar4;
                z = true;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1111498569, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.DefaultMarkdownRoot (MarkdownRoot.kt:86)");
            }
            int i9 = i3 >> 3;
            String strB = k.b(str, mVarA, i9 & 14);
            c cVar = new c(false, false, false, 7, null);
            m mVar4 = mVarA;
            q qVar4 = qVarD;
            int i10 = i3 << 9;
            mVar2 = mVar4;
            e eVar8 = eVar7;
            u uVar3 = uVarM;
            i0 i0Var3 = i0VarN;
            v.d(h0.a(strB, false, cVar, new d(cVar), (l0) null, true, mVar4, 196608, 18), uVar3, i0Var3, eVar8, (e0) null, qg0.w.a(0.0f, 0.0f, 0.0f, h.h(Integer.MAX_VALUE), 0.0f, 0.0f, 0.0f, mVar4, 3072, 119), aj0.d.a, qVar4, (x) null, (c0) null, eVarB, (n) null, (Function3) null, e.a.b(), v1.v.e(538721413, z, new Function3() { // from class: cj0.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p.f(eVar7, str, (e) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar4, 54), mVar2, (i9 & 896) | (i9 & 112) | 1572864 | (i10 & 7168) | (i10 & 29360128), ((i3 >> 15) & 14) | 27648, 6928);
            if (w.P()) {
                w.X();
            }
            uVar2 = uVar3;
            i0Var2 = i0Var3;
            eVar5 = eVar8;
            qVar3 = qVar4;
            eVar6 = eVarB;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar5 = eVar3;
            uVar2 = uVarM;
            i0Var2 = i0VarN;
            qVar3 = qVar;
            eVar6 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: cj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return p.g(eVar5, str, uVar2, i0Var2, qVar3, eVar6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, String str, e eVar2, m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar2, "it");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(538721413, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.DefaultMarkdownRoot.<anonymous> (MarkdownRoot.kt:105)");
            }
            jg.j(str, i3.h(eVar, 0.0f, 1, (Object) null), 0L, (p0.i3) null, 0L, (z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262140);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(e eVar, String str, u uVar, i0 i0Var, q qVar, e eVar2, int i, int i2, m mVar, int i3) {
        e(eVar, str, uVar, i0Var, qVar, eVar2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final e eVar, final n0.c cVar, e eVar2, m mVar, final int i) {
        int i2;
        final e eVar3;
        m mVarA = mVar.A(1448918987);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(cVar) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.changed(eVar2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(1448918987, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.MarkdownRenderer (MarkdownRoot.kt:115)");
            }
            d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            mVarA.s(332927555);
            Iterator<T> it = cVar.d().getChildren().iterator();
            while (it.hasNext()) {
                r.a((a) it.next(), eVar2, cVar.b(), false, cVar.c(), mVarA, (i2 >> 3) & 112, 8);
            }
            eVar3 = eVar2;
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            eVar3 = eVar2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: cj0.n
                public final Object invoke(Object obj, Object obj2) {
                    return p.i(eVar, cVar, eVar3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(e eVar, n0.c cVar, e eVar2, int i, m mVar, int i2) {
        h(eVar, cVar, eVar2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(@Nullable e eVar, @NotNull final String str, final boolean z, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        e eVar2;
        int i3;
        final e eVar3;
        e eVar4;
        Intrinsics.checkNotNullParameter(str, "content");
        m mVarA = mVar.A(1806368205);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.t(z) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            e eVar5 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1806368205, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.MarkdownRoot (MarkdownRoot.kt:42)");
            }
            if (z) {
                mVarA.s(1870098046);
                u uVarM = m(0L, androidx.compose.ui.graphics.i0.q(((g3) mVarA.l(jg.q())).h(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, mVarA, 0, 29);
                z7 z7Var = z7.a;
                int i5 = z7.b;
                eVar4 = eVar5;
                e(eVar4, str, uVarM, n(zj0.k.j(z7Var, mVarA, i5).getChatFeed().getSentBubbleText(), zj0.k.j(z7Var, mVarA, i5).getChatFeed().getSentBubbleText(), mVarA, 0, 0), null, C0114i.a(), mVarA, i3 & 126, 16);
                mVarA.q();
            } else {
                int i6 = i3;
                eVar4 = eVar5;
                if (z) {
                    mVarA.s(753062168);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(753083707);
                z7 z7Var2 = z7.a;
                int i7 = z7.b;
                u uVarM2 = m(0L, zj0.k.j(z7Var2, mVarA, i7).getChatFeed().getReceivedMarkdownCodeBackground(), 0L, zj0.k.j(z7Var2, mVarA, i7).getChatFeed().getReceivedMarkdownHorizontalRule(), androidx.compose.ui.graphics.i0.b.j(), mVarA, 24576, 5);
                i0 i0VarN = n(zj0.k.j(z7Var2, mVarA, i7).getChatFeed().getReceivedMarkdownLinkText(), zj0.k.j(z7Var2, mVarA, i7).getChatFeed().getReceivedMarkdownCodeText(), mVarA, 0, 0);
                mVarA = mVarA;
                e(eVar4, str, uVarM2, i0VarN, null, null, mVarA, i6 & 126, 48);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: cj0.o
                public final Object invoke(Object obj, Object obj2) {
                    return p.k(eVar3, str, z, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(e eVar, String str, boolean z, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        j(eVar, str, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final u m(long j, long j2, long j3, long j4, long j5, @Nullable m mVar, int i, int i2) {
        long jH = (i2 & 1) != 0 ? ((g3) mVar.l(jg.q())).h() : j;
        long j6 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.i0.b.j() : j2;
        long j7 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.i0.b.j() : j3;
        long jH2 = (i2 & 8) != 0 ? ((g3) mVar.l(jg.q())).h() : j4;
        long j8 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.i0.b.j() : j5;
        if (w.P()) {
            w.Y(-1670941224, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.defaultMarkdownColors (MarkdownRoot.kt:131)");
        }
        u uVarA = pg0.a.a(jH, j6, j7, jH2, j8, mVar, i & 65534, 0);
        if (w.P()) {
            w.X();
        }
        return uVarA;
    }

    @NotNull
    public static final i0 n(long j, long j2, @Nullable m mVar, int i, int i2) {
        long urlText = (i2 & 1) != 0 ? zj0.k.j(z7.a, mVar, z7.b).getCommon().getUrlText() : j;
        long jH = (i2 & 2) != 0 ? ((g3) mVar.l(jg.q())).h() : j2;
        if (w.P()) {
            w.Y(-604517219, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.defaultMarkdownTypography (MarkdownRoot.kt:144)");
        }
        z7 z7Var = z7.a;
        int i3 = z7.b;
        g3 g3VarO = z7Var.e(mVar, i3).o();
        g3 g3VarQ = z7Var.e(mVar, i3).q();
        g3 g3VarS = z7Var.e(mVar, i3).s();
        g3 g3VarA = z7Var.e(mVar, i3).A();
        g3 g3VarC = z7Var.e(mVar, i3).C();
        g3 g3VarE = z7Var.e(mVar, i3).E();
        g3 g3Var = (g3) mVar.l(jg.q());
        g3 g3Var2 = (g3) mVar.l(jg.q());
        g3 g3Var3 = (g3) mVar.l(jg.q());
        g3 g3Var4 = (g3) mVar.l(jg.q());
        g3 g3Var5 = (g3) mVar.l(jg.q());
        long j3 = jH;
        c3 c3Var = new c3(g3.c((g3) mVar.l(jg.q()), urlText, 0L, n3.e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, k.b.d(), (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16773114, (Object) null).P(), (p2) null, (p2) null, (p2) null, 14, (DefaultConstructorMarker) null);
        g3 g3VarE2 = z7Var.e(mVar, i3).e();
        n3.m.a aVar = n3.m.b;
        i0 i0VarA = b.a(g3VarO, g3VarQ, g3VarS, g3VarA, g3VarC, g3VarE, g3Var, g3.c(g3VarE2, j3, 0L, (n3.e0) null, (z) null, (a0) null, aVar.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777182, (Object) null), g3.c(z7Var.e(mVar, i3).e(), j3, 0L, (n3.e0) null, (z) null, (a0) null, aVar.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777182, (Object) null), (g3) null, g3Var2, g3Var3, g3Var4, g3Var5, (g3) null, c3Var, (g3) mVar.l(jg.q()), mVar, 0, 0, 16896);
        if (w.P()) {
            w.X();
        }
        return i0VarA;
    }
}
