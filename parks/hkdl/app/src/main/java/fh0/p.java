package fh0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import com.twobigears.audio360.AudioEngine;
import eh0.r;
import eh0.v;
import g1.af;
import g1.u7;
import g3.j2;
import g3.v2;
import g3.z2;
import java.util.Iterator;
import jh0.b;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kh0.c0;
import kh0.e0;
import kh0.h0;
import kh0.i0;
import kh0.l0;
import kh0.n;
import kh0.n0;
import kh0.q;
import kh0.u;
import kh0.w;
import kh0.x;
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
import o0.i3;
import oo0.a;
import r3.j;
import r3.k;
import r3.s;
import so0.c;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aI\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0017H\u0001¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "content", "", "isLocal", "", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "Lkh0/u;", "colors", "Lkh0/i0;", "typography", "Lkh0/q;", "annotator", "Lfh0/e;", "components", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkh0/u;Lkh0/i0;Lkh0/q;Lfh0/e;Landroidx/compose/runtime/Composer;II)V", "Lkh0/n0$c;", "state", "h", "(Landroidx/compose/ui/Modifier;Lkh0/n0$c;Lfh0/e;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "text", "codeBackground", "inlineCodeBackground", "dividerColor", "tableBackground", "m", "(JJJJJLandroidx/compose/runtime/Composer;II)Lkh0/u;", "linkColor", "codeColor", "n", "(JJLandroidx/compose/runtime/Composer;II)Lkh0/i0;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownRoot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownRoot.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownRootKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n75#2:188\n75#2:233\n75#2:234\n75#2:235\n75#2:236\n75#2:237\n75#2:238\n75#2:239\n75#2:240\n75#2:241\n75#2:242\n113#3:189\n87#4:190\n84#4,9:191\n94#4:232\n80#5,6:200\n87#5,3:215\n90#5,2:224\n94#5:231\n391#6,9:206\n400#6:226\n401#6,2:229\n4360#7,6:218\n1869#8,2:227\n*S KotlinDebug\n*F\n+ 1 MarkdownRoot.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownRootKt\n*L\n49#1:188\n126#1:233\n129#1:234\n143#1:235\n152#1:236\n153#1:237\n154#1:238\n155#1:239\n156#1:240\n158#1:241\n174#1:242\n101#1:189\n117#1:190\n117#1:191,9\n117#1:232\n117#1:200,6\n117#1:215,3\n117#1:224,2\n117#1:231\n117#1:206,9\n117#1:226\n117#1:229,2\n117#1:218,6\n118#1:227,2\n*E\n"})
public final class p {
    public static final void e(Modifier modifier, final String str, u uVar, i0 i0Var, q qVar, e eVar, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        u uVarM;
        i0 i0VarN;
        q qVar2;
        e eVar2;
        Composer composer2;
        final Modifier modifier3;
        final u uVar2;
        final i0 i0Var2;
        final q qVar3;
        final e eVar3;
        final Modifier modifier4;
        Composer composer3;
        boolean z;
        q qVarD;
        e eVarB;
        Intrinsics.checkNotNullParameter(str, "content");
        Composer composerD = composer.D(-1111498569);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                uVarM = uVar;
                int i5 = composerD.changed(uVarM) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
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
                int i6 = composerD.R(i0VarN) ? 2048 : 1024;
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
                int i7 = composerD.R(qVar2) ? 16384 : 8192;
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
                eVar2 = eVar;
                int i8 = composerD.changed(eVar2) ? 131072 : 65536;
                i3 |= i8;
            } else {
                eVar2 = eVar;
            }
            i3 |= i8;
        } else {
            eVar2 = eVar;
        }
        if (composerD.g((74899 & i3) != 74898, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                modifier4 = i4 != 0 ? Modifier.a : modifier2;
                if ((i2 & 4) != 0) {
                    composer3 = composerD;
                    i3 &= -897;
                    z = true;
                    uVarM = m(0L, 0L, 0L, 0L, 0L, composer3, 0, 31);
                } else {
                    composer3 = composerD;
                    z = true;
                }
                if ((i2 & 8) != 0) {
                    composerD = composer3;
                    i0VarN = n(0L, 0L, composerD, 0, 3);
                    i3 &= -7169;
                } else {
                    composerD = composer3;
                }
                if ((i2 & 16) != 0) {
                    qVarD = q.d(composerD, 0);
                    i3 &= -57345;
                } else {
                    qVarD = qVar;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    eVarB = C0109i.b();
                } else {
                    eVarB = eVar;
                }
            } else {
                composerD.r();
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
                modifier4 = modifier2;
                qVarD = qVar2;
                eVarB = eVar2;
                z = true;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1111498569, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.DefaultMarkdownRoot (MarkdownRoot.kt:86)");
            }
            int i9 = i3 >> 3;
            String strB = k.b(str, composerD, i9 & 14);
            c cVar = new c(false, false, false, 7, (DefaultConstructorMarker) null);
            Composer composer4 = composerD;
            q qVar4 = qVarD;
            int i10 = i3 << 9;
            composer2 = composer4;
            Modifier modifier5 = modifier4;
            u uVar3 = uVarM;
            i0 i0Var3 = i0VarN;
            v.d(h0.a(strB, false, cVar, new yo0.d(cVar), (l0) null, true, composer4, 196608, 18), uVar3, i0Var3, modifier5, (e0) null, w.a(0.0f, 0.0f, 0.0f, h.h(Integer.MAX_VALUE), 0.0f, 0.0f, 0.0f, composer4, 3072, 119), qj0.d.a, qVar4, (x) null, (c0) null, eVarB, (n) null, (Function3) null, e.a.b(), s1.v.e(538721413, z, new Function3() { // from class: sj0.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p.f(modifier4, str, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer2, (i9 & 896) | (i9 & 112) | 1572864 | (i10 & 7168) | (i10 & 29360128), ((i3 >> 15) & 14) | 27648, 6928);
            if (d.P()) {
                d.X();
            }
            uVar2 = uVar3;
            i0Var2 = i0Var3;
            modifier3 = modifier5;
            qVar3 = qVar4;
            eVar3 = eVarB;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            uVar2 = uVarM;
            i0Var2 = i0VarN;
            qVar3 = qVar;
            eVar3 = eVar;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: sj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return p.g(modifier3, str, uVar2, i0Var2, qVar3, eVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Modifier modifier, String str, Modifier modifier2, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier2, "it");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(538721413, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.DefaultMarkdownRoot.<anonymous> (MarkdownRoot.kt:105)");
            }
            af.g(str, g3.h(modifier, 0.0f, 1, (Object) null), 0L, (i3) null, 0L, (y) null, (d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262140);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, String str, u uVar, i0 i0Var, q qVar, e eVar, int i, int i2, Composer composer, int i3) {
        e(modifier, str, uVar, i0Var, qVar, eVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final Modifier modifier, final n0.c cVar, e eVar, Composer composer, final int i) {
        int i2;
        final e eVar2;
        Composer composerD = composer.D(1448918987);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(eVar) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(1448918987, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.MarkdownRenderer (MarkdownRoot.kt:115)");
            }
            u2.d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            composerD.v(332927555);
            Iterator it = cVar.d().getChildren().iterator();
            while (it.hasNext()) {
                r.a((a) it.next(), eVar, cVar.b(), false, cVar.c(), composerD, (i2 >> 3) & 112, 8);
            }
            eVar2 = eVar;
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            eVar2 = eVar;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: sj0.n
                public final Object invoke(Object obj, Object obj2) {
                    return p.i(modifier, cVar, eVar2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, n0.c cVar, e eVar, int i, Composer composer, int i2) {
        h(modifier, cVar, eVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j(Modifier modifier, final String str, final boolean z, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(str, "content");
        Composer composerD = composer.D(1806368205);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            Modifier modifier5 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1806368205, i3, -1, "com.salesforce.android.smi.ui.internal.common.markdown.MarkdownRoot (MarkdownRoot.kt:42)");
            }
            if (z) {
                composerD.v(1870098046);
                u uVarM = m(0L, androidx.compose.ui.graphics.i0.p(((z2) composerD.p(af.i())).h(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composerD, 0, 29);
                u7 u7Var = u7.a;
                int i5 = u7.b;
                modifier4 = modifier5;
                e(modifier4, str, uVarM, n(pk0.k.j(u7Var, composerD, i5).getChatFeed().getSentBubbleText(), pk0.k.j(u7Var, composerD, i5).getChatFeed().getSentBubbleText(), composerD, 0, 0), null, C0109i.a(), composerD, i3 & 126, 16);
                composerD.t();
            } else {
                int i6 = i3;
                modifier4 = modifier5;
                if (z) {
                    composerD.v(753062168);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(753083707);
                u7 u7Var2 = u7.a;
                int i7 = u7.b;
                u uVarM2 = m(0L, pk0.k.j(u7Var2, composerD, i7).getChatFeed().getReceivedMarkdownCodeBackground(), 0L, pk0.k.j(u7Var2, composerD, i7).getChatFeed().getReceivedMarkdownHorizontalRule(), androidx.compose.ui.graphics.i0.b.i(), composerD, 24576, 5);
                i0 i0VarN = n(pk0.k.j(u7Var2, composerD, i7).getChatFeed().getReceivedMarkdownLinkText(), pk0.k.j(u7Var2, composerD, i7).getChatFeed().getReceivedMarkdownCodeText(), composerD, 0, 0);
                composerD = composerD;
                e(modifier4, str, uVarM2, i0VarN, null, null, composerD, i6 & 126, 48);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: sj0.o
                public final Object invoke(Object obj, Object obj2) {
                    return p.k(modifier3, str, z, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(Modifier modifier, String str, boolean z, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        j(modifier, str, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final u m(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        long jH = (i2 & 1) != 0 ? ((z2) composer.p(af.i())).h() : j;
        long jI = (i2 & 2) != 0 ? androidx.compose.ui.graphics.i0.b.i() : j2;
        long jI2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.i0.b.i() : j3;
        long jH2 = (i2 & 8) != 0 ? ((z2) composer.p(af.i())).h() : j4;
        long jI3 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.i0.b.i() : j5;
        if (d.P()) {
            d.Y(-1670941224, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.defaultMarkdownColors (MarkdownRoot.kt:131)");
        }
        u uVarA = jh0.a.a(jH, jI, jI2, jH2, jI3, composer, i & 65534, 0);
        if (d.P()) {
            d.X();
        }
        return uVarA;
    }

    public static final i0 n(long j, long j2, Composer composer, int i, int i2) {
        long urlText = (i2 & 1) != 0 ? pk0.k.j(u7.a, composer, u7.b).getCommon().getUrlText() : j;
        long jH = (i2 & 2) != 0 ? ((z2) composer.p(af.i())).h() : j2;
        if (d.P()) {
            d.Y(-604517219, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.defaultMarkdownTypography (MarkdownRoot.kt:144)");
        }
        u7 u7Var = u7.a;
        int i3 = u7.b;
        z2 z2VarM = u7Var.e(composer, i3).m();
        z2 z2VarO = u7Var.e(composer, i3).o();
        z2 z2VarQ = u7Var.e(composer, i3).q();
        z2 z2VarY = u7Var.e(composer, i3).y();
        z2 z2VarA = u7Var.e(composer, i3).A();
        z2 z2VarC = u7Var.e(composer, i3).C();
        z2 z2Var = (z2) composer.p(af.i());
        z2 z2Var2 = (z2) composer.p(af.i());
        z2 z2Var3 = (z2) composer.p(af.i());
        z2 z2Var4 = (z2) composer.p(af.i());
        z2 z2Var5 = (z2) composer.p(af.i());
        long j3 = jH;
        v2 v2Var = new v2(z2.c((z2) composer.p(af.i()), urlText, 0L, d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, k.b.d(), (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16773114, (Object) null).P(), (j2) null, (j2) null, (j2) null, 14, (DefaultConstructorMarker) null);
        z2 z2VarC2 = u7Var.e(composer, i3).c();
        l.a aVar = l.b;
        i0 i0VarA = b.a(z2VarM, z2VarO, z2VarQ, z2VarY, z2VarA, z2VarC, z2Var, z2.c(z2VarC2, j3, 0L, (d0) null, (y) null, (z) null, aVar.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777182, (Object) null), z2.c(u7Var.e(composer, i3).c(), j3, 0L, (d0) null, (y) null, (z) null, aVar.c(), (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777182, (Object) null), (z2) null, z2Var2, z2Var3, z2Var4, z2Var5, (z2) null, v2Var, (z2) composer.p(af.i()), composer, 0, 0, 16896);
        if (d.P()) {
            d.X();
        }
        return i0VarA;
    }
}
