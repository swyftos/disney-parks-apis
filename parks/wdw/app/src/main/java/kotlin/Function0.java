package kotlin;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import g3.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: renamed from: ie0.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "Lie0/a;", "type", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lie0/a;Ln1/m;II)V", "compose-wallet-button_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletButton.kt\ncom/google/wallet/button/WalletButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,62:1\n155#2:63\n155#2:64\n155#2:65\n36#3:66\n460#3,13:92\n473#3,3:106\n1057#4,6:67\n67#5,6:73\n73#5:105\n77#5:110\n75#6:79\n76#6,11:81\n89#6:109\n76#7:80\n*S KotlinDebug\n*F\n+ 1 WalletButton.kt\ncom/google/wallet/button/WalletButtonKt\n*L\n47#1:63\n49#1:64\n50#1:65\n52#1:66\n45#1:92,13\n45#1:106,3\n52#1:67,6\n45#1:73,6\n45#1:105\n45#1:110\n45#1:79\n45#1:81,11\n45#1:109\n45#1:80\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: ie0.c$a */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements kotlin.jvm.functions.Function0<Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function0<Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.l = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m370invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m370invoke() {
            this.l.invoke();
        }
    }

    /* JADX INFO: renamed from: ie0.c$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ kotlin.jvm.functions.Function0<Unit> l;
        final /* synthetic */ e p;
        final /* synthetic */ kotlin.a q;
        final /* synthetic */ int r;
        final /* synthetic */ int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.functions.Function0<Unit> function0, e eVar, kotlin.a aVar, int i, int i2) {
            super(2);
            this.l = function0;
            this.p = eVar;
            this.q = aVar;
            this.r = i;
            this.s = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            Function0.a(this.l, this.p, this.q, mVar, this.r | 1, this.s);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01dd  */
    public static final void a(@NotNull kotlin.jvm.functions.Function0<Unit> function0, @Nullable e eVar, @Nullable kotlin.a aVar, @Nullable m mVar, int i, int i2) {
        int i3;
        e eVar2;
        int i4;
        kotlin.a aVar2;
        int i5;
        e eVar3;
        kotlin.a aVar3;
        boolean zChanged;
        Object objN;
        kotlin.jvm.functions.Function0 function0A;
        e eVar4;
        kotlin.a aVar4;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(403786890);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (mVarA.changed(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 112) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 896) == 0) {
                    aVar2 = aVar;
                    if (mVarA.changed(aVar2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 731) == 146 || !mVarA.b()) {
                    if (i6 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar3 = kotlin.a.Add;
                    } else {
                        aVar3 = aVar2;
                    }
                    if (w.P()) {
                        w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
                    }
                    e eVarD = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
                    mVarA.L(1157296644);
                    zChanged = mVarA.changed(function0);
                    objN = mVarA.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new a(function0);
                        mVarA.G(objN);
                    }
                    mVarA.X();
                    e eVarH = z.h(eVarD, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
                    mVarA.L(733328855);
                    b2.e.a aVar5 = b2.e.a;
                    d0 d0VarK = q.k(aVar5.o(), false, mVarA, 0);
                    mVarA.L(-1323940314);
                    d dVar = (d) mVarA.l(g1.f());
                    t tVar = (t) mVarA.l(g1.l());
                    j3 j3Var = (j3) mVarA.l(g1.s());
                    g.a aVar6 = g.k0;
                    function0A = aVar6.a();
                    Function3 function3B = x2.w.b(eVarH);
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A);
                    } else {
                        mVarA.g();
                    }
                    mVarA.S();
                    m mVarA2 = z4.a(mVarA);
                    z4.b(mVarA2, d0VarK, aVar6.e());
                    z4.b(mVarA2, dVar, aVar6.c());
                    z4.b(mVarA2, tVar, aVar6.d());
                    z4.b(mVarA2, j3Var, aVar6.h());
                    mVarA.v();
                    function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                    mVarA.L(2058660585);
                    mVarA.L(-2137368960);
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar5.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
                    mVarA.X();
                    mVarA.X();
                    mVarA.i();
                    mVarA.X();
                    mVarA.X();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar3;
                    aVar4 = aVar3;
                } else {
                    mVarA.n();
                    eVar4 = eVar2;
                    aVar4 = aVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                w3VarC.a(new b(function0, eVar4, aVar4, i, i2));
            }
            i3 |= 384;
            aVar2 = aVar;
            if ((i3 & 731) == 146) {
                if (i6 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar3 = kotlin.a.Add;
                } else {
                    aVar3 = aVar2;
                }
                if (w.P()) {
                    w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
                }
                e eVarD2 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
                mVarA.L(1157296644);
                zChanged = mVarA.changed(function0);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new a(function0);
                    mVarA.G(objN);
                } else {
                    objN = new a(function0);
                    mVarA.G(objN);
                }
                mVarA.X();
                e eVarH2 = z.h(eVarD2, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
                mVarA.L(733328855);
                b2.e.a aVar7 = b2.e.a;
                d0 d0VarK2 = q.k(aVar7.o(), false, mVarA, 0);
                mVarA.L(-1323940314);
                d dVar2 = (d) mVarA.l(g1.f());
                t tVar2 = (t) mVarA.l(g1.l());
                j3 j3Var2 = (j3) mVarA.l(g1.s());
                g.a aVar8 = g.k0;
                function0A = aVar8.a();
                Function3 function3B2 = x2.w.b(eVarH2);
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                mVarA.S();
                m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarK2, aVar8.e());
                z4.b(mVarA3, dVar2, aVar8.c());
                z4.b(mVarA3, tVar2, aVar8.d());
                z4.b(mVarA3, j3Var2, aVar8.h());
                mVarA.v();
                function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                mVarA.L(2058660585);
                mVarA.L(-2137368960);
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar7.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
                mVarA.X();
                mVarA.X();
                mVarA.i();
                mVarA.X();
                mVarA.X();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar3;
                aVar4 = aVar3;
            } else {
                if (i6 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar3 = kotlin.a.Add;
                } else {
                    aVar3 = aVar2;
                }
                if (w.P()) {
                    w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
                }
                e eVarD3 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
                mVarA.L(1157296644);
                zChanged = mVarA.changed(function0);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new a(function0);
                    mVarA.G(objN);
                } else {
                    objN = new a(function0);
                    mVarA.G(objN);
                }
                mVarA.X();
                e eVarH3 = z.h(eVarD3, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
                mVarA.L(733328855);
                b2.e.a aVar9 = b2.e.a;
                d0 d0VarK3 = q.k(aVar9.o(), false, mVarA, 0);
                mVarA.L(-1323940314);
                d dVar3 = (d) mVarA.l(g1.f());
                t tVar3 = (t) mVarA.l(g1.l());
                j3 j3Var3 = (j3) mVarA.l(g1.s());
                g.a aVar10 = g.k0;
                function0A = aVar10.a();
                Function3 function3B3 = x2.w.b(eVarH3);
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                mVarA.S();
                m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarK3, aVar10.e());
                z4.b(mVarA4, dVar3, aVar10.c());
                z4.b(mVarA4, tVar3, aVar10.d());
                z4.b(mVarA4, j3Var3, aVar10.h());
                mVarA.v();
                function3B3.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                mVarA.L(2058660585);
                mVarA.L(-2137368960);
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar9.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
                mVarA.X();
                mVarA.X();
                mVarA.i();
                mVarA.X();
                mVarA.X();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar3;
                aVar4 = aVar3;
            }
            w3VarC = mVarA.C();
            if (w3VarC == null) {
                return;
            }
            w3VarC.a(new b(function0, eVar4, aVar4, i, i2));
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 896) == 0) {
                aVar2 = aVar;
                if (mVarA.changed(aVar2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 731) == 146) {
                if (i6 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar3 = kotlin.a.Add;
                } else {
                    aVar3 = aVar2;
                }
                if (w.P()) {
                    w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
                }
                e eVarD4 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
                mVarA.L(1157296644);
                zChanged = mVarA.changed(function0);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new a(function0);
                    mVarA.G(objN);
                } else {
                    objN = new a(function0);
                    mVarA.G(objN);
                }
                mVarA.X();
                e eVarH4 = z.h(eVarD4, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
                mVarA.L(733328855);
                b2.e.a aVar11 = b2.e.a;
                d0 d0VarK4 = q.k(aVar11.o(), false, mVarA, 0);
                mVarA.L(-1323940314);
                d dVar4 = (d) mVarA.l(g1.f());
                t tVar4 = (t) mVarA.l(g1.l());
                j3 j3Var4 = (j3) mVarA.l(g1.s());
                g.a aVar12 = g.k0;
                function0A = aVar12.a();
                Function3 function3B4 = x2.w.b(eVarH4);
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                mVarA.S();
                m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarK4, aVar12.e());
                z4.b(mVarA5, dVar4, aVar12.c());
                z4.b(mVarA5, tVar4, aVar12.d());
                z4.b(mVarA5, j3Var4, aVar12.h());
                mVarA.v();
                function3B4.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                mVarA.L(2058660585);
                mVarA.L(-2137368960);
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar11.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
                mVarA.X();
                mVarA.X();
                mVarA.i();
                mVarA.X();
                mVarA.X();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar3;
                aVar4 = aVar3;
            } else {
                if (i6 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar3 = kotlin.a.Add;
                } else {
                    aVar3 = aVar2;
                }
                if (w.P()) {
                    w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
                }
                e eVarD5 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
                mVarA.L(1157296644);
                zChanged = mVarA.changed(function0);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new a(function0);
                    mVarA.G(objN);
                } else {
                    objN = new a(function0);
                    mVarA.G(objN);
                }
                mVarA.X();
                e eVarH5 = z.h(eVarD5, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
                mVarA.L(733328855);
                b2.e.a aVar13 = b2.e.a;
                d0 d0VarK5 = q.k(aVar13.o(), false, mVarA, 0);
                mVarA.L(-1323940314);
                d dVar5 = (d) mVarA.l(g1.f());
                t tVar5 = (t) mVarA.l(g1.l());
                j3 j3Var5 = (j3) mVarA.l(g1.s());
                g.a aVar14 = g.k0;
                function0A = aVar14.a();
                Function3 function3B5 = x2.w.b(eVarH5);
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                mVarA.S();
                m mVarA6 = z4.a(mVarA);
                z4.b(mVarA6, d0VarK5, aVar14.e());
                z4.b(mVarA6, dVar5, aVar14.c());
                z4.b(mVarA6, tVar5, aVar14.d());
                z4.b(mVarA6, j3Var5, aVar14.h());
                mVarA.v();
                function3B5.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
                mVarA.L(2058660585);
                mVarA.L(-2137368960);
                androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.a;
                d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar13.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
                mVarA.X();
                mVarA.X();
                mVarA.i();
                mVarA.X();
                mVarA.X();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar3;
                aVar4 = aVar3;
            }
            w3VarC = mVarA.C();
            if (w3VarC == null) {
                return;
            }
            w3VarC.a(new b(function0, eVar4, aVar4, i, i2));
        }
        i3 |= 384;
        aVar2 = aVar;
        if ((i3 & 731) == 146) {
            if (i6 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                aVar3 = kotlin.a.Add;
            } else {
                aVar3 = aVar2;
            }
            if (w.P()) {
                w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
            }
            e eVarD6 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
            mVarA.L(1157296644);
            zChanged = mVarA.changed(function0);
            objN = mVarA.N();
            if (zChanged) {
                objN = new a(function0);
                mVarA.G(objN);
            } else {
                objN = new a(function0);
                mVarA.G(objN);
            }
            mVarA.X();
            e eVarH6 = z.h(eVarD6, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
            mVarA.L(733328855);
            b2.e.a aVar15 = b2.e.a;
            d0 d0VarK6 = q.k(aVar15.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            d dVar6 = (d) mVarA.l(g1.f());
            t tVar6 = (t) mVarA.l(g1.l());
            j3 j3Var6 = (j3) mVarA.l(g1.s());
            g.a aVar16 = g.k0;
            function0A = aVar16.a();
            Function3 function3B6 = x2.w.b(eVarH6);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA7 = z4.a(mVarA);
            z4.b(mVarA7, d0VarK6, aVar16.e());
            z4.b(mVarA7, dVar6, aVar16.c());
            z4.b(mVarA7, tVar6, aVar16.d());
            z4.b(mVarA7, j3Var6, aVar16.h());
            mVarA.v();
            function3B6.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            mVarA.L(-2137368960);
            androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.a;
            d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar15.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
            eVar4 = eVar3;
            aVar4 = aVar3;
        } else {
            if (i6 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                aVar3 = kotlin.a.Add;
            } else {
                aVar3 = aVar2;
            }
            if (w.P()) {
                w.Y(403786890, i3, -1, "com.google.wallet.button.WalletButton (WalletButton.kt:39)");
            }
            e eVarD7 = h.d(f2.e.a(i3.i(i3.w(p2.n(eVar3, x3.h.h(8)), aVar3.getWidth()), x3.h.h(48)), o0.h.d(x3.h.h(24))), k0.d(4280229663L), (x1) null, 2, (Object) null);
            mVarA.L(1157296644);
            zChanged = mVarA.changed(function0);
            objN = mVarA.N();
            if (zChanged) {
                objN = new a(function0);
                mVarA.G(objN);
            } else {
                objN = new a(function0);
                mVarA.G(objN);
            }
            mVarA.X();
            e eVarH7 = z.h(eVarD7, false, (String) null, (j) null, (kotlin.jvm.functions.Function0) objN, 7, (Object) null);
            mVarA.L(733328855);
            b2.e.a aVar17 = b2.e.a;
            d0 d0VarK7 = q.k(aVar17.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            d dVar7 = (d) mVarA.l(g1.f());
            t tVar7 = (t) mVarA.l(g1.l());
            j3 j3Var7 = (j3) mVarA.l(g1.s());
            g.a aVar18 = g.k0;
            function0A = aVar18.a();
            Function3 function3B7 = x2.w.b(eVarH7);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA8 = z4.a(mVarA);
            z4.b(mVarA8, d0VarK7, aVar18.e());
            z4.b(mVarA8, dVar7, aVar18.c());
            z4.b(mVarA8, tVar7, aVar18.d());
            z4.b(mVarA8, j3Var7, aVar18.h());
            mVarA.v();
            function3B7.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            mVarA.L(-2137368960);
            androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.a;
            d1.c(e3.d.c(aVar3.getResourceId(), mVarA, 0), (String) null, i3.f(eVar3, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1, (Object) null), aVar17.e(), x2.h.a.g(), CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, (j0) null, mVarA, 27704, 96);
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
            eVar4 = eVar3;
            aVar4 = aVar3;
        }
        w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(function0, eVar4, aVar4, i, i2));
    }
}
