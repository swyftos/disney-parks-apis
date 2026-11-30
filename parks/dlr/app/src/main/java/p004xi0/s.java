package p004xi0;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.w2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import d0.w0;
import f0.l;
import f0.p;
import i1.b1;
import i1.c1;
import i1.d1;
import i1.f6;
import i1.g1;
import i1.jg;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.y0;
import i1.z7;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import o0.h;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.q;
import u3.u;
import v1.v;
import x2.d0;
import z2.g;
import zj0.a;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aF\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a{\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0085\u0001\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u001b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\f\u0010 \u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "isScrollable", "Li1/b1;", "colors", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "", "Lkotlin/ExtensionFunctionType;", "content", "f", "(Landroidx/compose/ui/e;ZLi1/b1;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "", TextBundle.TEXT_ENTRY, "Lkotlin/Function0;", "leadingIcon", "trailingIcon", "onClick", "isLastItem", "Lu3/j;", "textAlign", "Lj3/g3;", "textStyle", "Li1/q0;", "j", "(Landroidx/compose/ui/e;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZILj3/g3;Li1/q0;Ln1/m;II)V", "", "Landroidx/compose/ui/graphics/i0;", "pressedColor", "i", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZILj3/g3;Li1/q0;JLn1/m;II)V", "isPressed", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardMenu.kt\ncom/salesforce/android/smi/ui/internal/common/component/CardMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,143:1\n1282#2,6:144\n87#3,6:150\n94#3:186\n80#4,6:156\n87#4,3:171\n90#4,2:180\n94#4:185\n80#4,6:194\n87#4,3:209\n90#4,2:218\n94#4:223\n391#5,9:162\n400#5,3:182\n391#5,9:200\n400#5,3:220\n4360#6,6:174\n4360#6,6:212\n85#7:187\n99#8,6:188\n106#8:224\n*S KotlinDebug\n*F\n+ 1 CardMenu.kt\ncom/salesforce/android/smi/ui/internal/common/component/CardMenuKt\n*L\n106#1:144,6\n56#1:150,6\n56#1:186\n56#1:156,6\n56#1:171,3\n56#1:180,2\n56#1:185\n114#1:194,6\n114#1:209,3\n114#1:218,2\n114#1:223\n56#1:162,9\n56#1:182,3\n114#1:200,9\n114#1:220,3\n56#1:174,6\n114#1:212,6\n107#1:187\n114#1:188,6\n114#1:224\n*E\n"})
public final class s {
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[PHI: r1 r2 r3
  0x00a2: PHI (r1v8 androidx.compose.ui.e) = (r1v5 androidx.compose.ui.e), (r1v10 androidx.compose.ui.e) binds: [B:65:0x00b1, B:56:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r2v10 boolean) = (r2v7 boolean), (r2v11 boolean) binds: [B:65:0x00b1, B:56:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r3v15 int) = (r3v10 int), (r3v16 int) binds: [B:65:0x00b1, B:56:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0127  */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void f(@Nullable e eVar, boolean z, @Nullable b1 b1Var, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        boolean z2;
        b1 b1VarB;
        boolean z3;
        m mVar2;
        final e eVar3;
        final boolean z4;
        final b1 b1Var2;
        w3 w3VarC;
        int i4;
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(822032678);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= mVarA.t(z2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if ((i2 & 4) == 0) {
                    b1VarB = b1Var;
                    int i7 = mVarA.changed(b1VarB) ? 256 : 128;
                    i3 |= i7;
                } else {
                    b1VarB = b1Var;
                }
                i3 |= i7;
            } else {
                b1VarB = b1Var;
            }
            if ((i & 3072) == 0) {
                if (mVarA.P(function3)) {
                    i4 = NewHope.SENDB_BYTES;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i5 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i2 & 4) != 0) {
                        mVar2 = mVarA;
                        i3 &= -897;
                        b1VarB = c1.a.b(k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, mVar2, c1.b << 12, 14);
                    }
                    mVar2.H();
                    if (w.P()) {
                        w.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
                    }
                    final w2 w2VarD = l2.d(0, mVar2, 0, 1);
                    g1.c(i3.h(eVar3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), b1VarB, (d1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: xi0.n
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.g(w2VarD, z4, function3, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVar2, 54), mVar2, (i3 & 896) | 196608, 24);
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    eVar3 = eVar2;
                    z4 = z2;
                }
                mVar2 = mVarA;
                mVar2.H();
                if (w.P()) {
                    w.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
                }
                final w2 w2VarD2 = l2.d(0, mVar2, 0, 1);
                g1.c(i3.h(eVar3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), b1VarB, (d1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: xi0.n
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.g(w2VarD2, z4, function3, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar2, 54), mVar2, (i3 & 896) | 196608, 24);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                z4 = z2;
            }
            b1Var2 = b1VarB;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.o
                    public final Object invoke(Object obj, Object obj2) {
                        return s.h(eVar3, z4, b1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                b1VarB = b1Var;
                if (mVarA.changed(b1VarB)) {
                }
                i3 |= i7;
            } else {
                b1VarB = b1Var;
            }
            i3 |= i7;
        } else {
            b1VarB = b1Var;
        }
        if ((i & 3072) == 0) {
            if (mVarA.P(function3)) {
                i4 = NewHope.SENDB_BYTES;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i2 & 4) != 0) {
                    mVar2 = mVarA;
                    i3 &= -897;
                    b1VarB = c1.a.b(k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, mVar2, c1.b << 12, 14);
                } else {
                    mVar2 = mVarA;
                }
            } else {
                if (i5 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i2 & 4) != 0) {
                    mVar2 = mVarA;
                    i3 &= -897;
                    b1VarB = c1.a.b(k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, mVar2, c1.b << 12, 14);
                } else {
                    mVar2 = mVarA;
                }
            }
            mVar2.H();
            if (w.P()) {
                w.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
            }
            final w2 w2VarD3 = l2.d(0, mVar2, 0, 1);
            g1.c(i3.h(eVar3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), b1VarB, (d1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: xi0.n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.g(w2VarD3, z4, function3, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar2, 54), mVar2, (i3 & 896) | 196608, 24);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            z4 = z2;
        }
        b1Var2 = b1VarB;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.o
                public final Object invoke(Object obj, Object obj2) {
                    return s.h(eVar3, z4, b1Var2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(w2 w2Var, boolean z, Function3 function3, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(2128029940, i, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu.<anonymous> (CardMenu.kt:55)");
            }
            e eVarI = l2.i(p2.p(e.a, a.c.a.b(), 0.0f, 2, (Object) null), w2Var, z, (w0) null, false, 12, (Object) null);
            d0 d0VarA = c0.a(j.a.d(), b2.e.a.g(), mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarI);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            function3.invoke(g0.a, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e eVar, boolean z, b1 b1Var, Function3 function3, int i, int i2, m mVar, int i3) {
        f(eVar, z, b1Var, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0135  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:125:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0180  */
    /* JADX WARN: Code duplicated, block: B:131:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x0186  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0195  */
    /* JADX WARN: Code duplicated, block: B:140:0x019a  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:145:0x0213  */
    /* JADX WARN: Code duplicated, block: B:147:0x0217  */
    /* JADX WARN: Code duplicated, block: B:148:0x0226  */
    /* JADX WARN: Code duplicated, block: B:151:0x0234  */
    /* JADX WARN: Code duplicated, block: B:152:0x0240  */
    /* JADX WARN: Code duplicated, block: B:155:0x024e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0262  */
    /* JADX WARN: Code duplicated, block: B:159:0x0275  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0308  */
    /* JADX WARN: Code duplicated, block: B:172:0x031e  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    public static final void i(@Nullable e eVar, @NotNull final String str, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable Function2<? super m, ? super Integer, Unit> function3, @NotNull final Function0<Unit> function0, boolean z, int i, @Nullable g3 g3Var, @Nullable q0 q0Var, long j, @Nullable m mVar, final int i2, final int i3) {
        e eVar2;
        int i4;
        Function2<? super m, ? super Integer, Unit> function4;
        int i5;
        Function2<? super m, ? super Integer, Unit> function5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        final g3 g3Var2;
        final e eVar3;
        final Function2<? super m, ? super Integer, Unit> function6;
        final Function2<? super m, ? super Integer, Unit> function7;
        final boolean z4;
        final int i14;
        final q0 q0Var2;
        final long j2;
        w3 w3VarC;
        int iA;
        g3 g3VarC;
        q0 q0VarW;
        int i15;
        q0 q0Var3;
        boolean z5;
        long j3;
        Object objN;
        long j4;
        int i16;
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(-1205407675);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 == 0) {
            if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                function4 = function2;
                i4 |= mVarA.P(function4) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i6 = NewHope.SENDB_BYTES;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if (mVarA.P(function0)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i4 |= i16;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        z2 = z;
                        if (mVarA.t(z2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            i9 = i;
                            int i19 = mVarA.w(i9) ? 1048576 : 524288;
                            i4 |= i19;
                        } else {
                            i9 = i;
                        }
                        i4 |= i19;
                    } else {
                        i9 = i;
                    }
                    if ((i2 & 12582912) != 0) {
                        i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                    }
                    i10 = i3 & 512;
                    if (i10 != 0) {
                        i4 |= 805306368;
                        i11 = i10;
                        i12 = i17;
                    } else {
                        i11 = i10;
                        i12 = i17;
                        if ((i2 & 805306368) == 0) {
                            if (mVarA.x(j)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (mVarA.e(z3, i4 & 1)) {
                        mVarA.Q();
                        if ((i2 & 1) != 0 || mVarA.p()) {
                            if (i12 != 0) {
                                eVar2 = e.a;
                            }
                            if (i18 != 0) {
                                function4 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            }
                            if (i7 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 64) != 0) {
                                iA = u3.j.b.a();
                                i4 &= -3670017;
                            } else {
                                iA = i9;
                            }
                            if ((i3 & 128) != 0) {
                                g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                                i4 &= -29360129;
                            } else {
                                g3VarC = g3Var;
                            }
                            if ((i3 & 256) != 0) {
                                q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                                i4 = (-234881025) & i4;
                            } else {
                                q0VarW = q0Var;
                            }
                            if (i11 != 0) {
                                z5 = z2;
                                j3 = androidx.compose.ui.graphics.i0.b.j();
                                eVar3 = eVar2;
                                i15 = i4;
                                q0Var3 = q0VarW;
                            } else {
                                eVar3 = eVar2;
                                i15 = i4;
                                q0Var3 = q0VarW;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                            }
                            objN = mVarA.N();
                            if (objN == m.a.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            if (k(p.a((f0.m) objN, mVarA, 6))) {
                                long j5 = j3;
                                androidx.compose.foundation.h.d(eVar3, j5, (x1) null, 2, (Object) null);
                                j4 = j5;
                            } else {
                                j4 = j3;
                            }
                            final int i20 = iA;
                            final g3 g3Var3 = g3VarC;
                            final Function2<? super m, ? super Integer, Unit> function8 = function4;
                            final Function2<? super m, ? super Integer, Unit> function9 = function5;
                            int i21 = i15 >> 12;
                            y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return s.l(function8, str, i20, g3Var3, function9, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i21 & 14) | 805306368 | (i21 & 57344), 484);
                            if (z5) {
                                mVarA.s(-82073123);
                            } else {
                                mVarA.s(-77110054);
                                f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                            }
                            mVarA.q();
                            if (w.P()) {
                                w.X();
                            }
                            q0Var2 = q0Var3;
                            z4 = z5;
                            j2 = j4;
                            function6 = function8;
                            function7 = function9;
                            i14 = i20;
                            g3Var2 = g3Var3;
                        } else {
                            mVarA.n();
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                i4 &= -29360129;
                            }
                            if ((i3 & 256) != 0) {
                                i4 &= -234881025;
                            }
                            g3VarC = g3Var;
                            eVar3 = eVar2;
                            i15 = i4;
                            iA = i9;
                            q0Var3 = q0Var;
                        }
                        z5 = z2;
                        j3 = j;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                        }
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        if (k(p.a((f0.m) objN, mVarA, 6))) {
                            long j6 = j3;
                            androidx.compose.foundation.h.d(eVar3, j6, (x1) null, 2, (Object) null);
                            j4 = j6;
                        } else {
                            j4 = j3;
                        }
                        final int i22 = iA;
                        final g3 g3Var4 = g3VarC;
                        final Function2 function10 = function4;
                        final Function2 function11 = function5;
                        int i23 = i15 >> 12;
                        y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return s.l(function10, str, i22, g3Var4, function11, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i23 & 14) | 805306368 | (i23 & 57344), 484);
                        if (z5) {
                            mVarA.s(-77110054);
                            f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                        } else {
                            mVarA.s(-82073123);
                        }
                        mVarA.q();
                        if (w.P()) {
                            w.X();
                        }
                        q0Var2 = q0Var3;
                        z4 = z5;
                        j2 = j4;
                        function6 = function10;
                        function7 = function11;
                        i14 = i22;
                        g3Var2 = g3Var4;
                    } else {
                        mVarA.n();
                        g3Var2 = g3Var;
                        eVar3 = eVar2;
                        function6 = function4;
                        function7 = function5;
                        z4 = z2;
                        i14 = i9;
                        q0Var2 = q0Var;
                        j2 = j;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: xi0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                z2 = z;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (mVarA.w(i9)) {
                        }
                        i4 |= i19;
                    } else {
                        i9 = i;
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                i10 = i3 & 512;
                if (i10 != 0) {
                    i4 |= 805306368;
                    i11 = i10;
                    i12 = i17;
                } else {
                    i11 = i10;
                    i12 = i17;
                    if ((i2 & 805306368) == 0) {
                        if (mVarA.x(j)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    if (k(p.a((f0.m) objN, mVarA, 6))) {
                        long j7 = j3;
                        androidx.compose.foundation.h.d(eVar3, j7, (x1) null, 2, (Object) null);
                        j4 = j7;
                    } else {
                        j4 = j3;
                    }
                    final int i24 = iA;
                    final g3 g3Var5 = g3VarC;
                    final Function2 function12 = function4;
                    final Function2 function13 = function5;
                    int i25 = i15 >> 12;
                    y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function12, str, i24, g3Var5, function13, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i25 & 14) | 805306368 | (i25 & 57344), 484);
                    if (z5) {
                        mVarA.s(-77110054);
                        f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                    } else {
                        mVarA.s(-82073123);
                    }
                    mVarA.q();
                    if (w.P()) {
                        w.X();
                    }
                    q0Var2 = q0Var3;
                    z4 = z5;
                    j2 = j4;
                    function6 = function12;
                    function7 = function13;
                    i14 = i24;
                    g3Var2 = g3Var5;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    q0Var2 = q0Var;
                    j2 = j;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function5 = function3;
            if ((i2 & 24576) == 0) {
                if (mVarA.P(function0)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i4 |= i16;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (mVarA.w(i9)) {
                        }
                        i4 |= i19;
                    } else {
                        i9 = i;
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                i10 = i3 & 512;
                if (i10 != 0) {
                    i4 |= 805306368;
                    i11 = i10;
                    i12 = i17;
                } else {
                    i11 = i10;
                    i12 = i17;
                    if ((i2 & 805306368) == 0) {
                        if (mVarA.x(j)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    if (k(p.a((f0.m) objN, mVarA, 6))) {
                        long j8 = j3;
                        androidx.compose.foundation.h.d(eVar3, j8, (x1) null, 2, (Object) null);
                        j4 = j8;
                    } else {
                        j4 = j3;
                    }
                    final int i26 = iA;
                    final g3 g3Var6 = g3VarC;
                    final Function2 function14 = function4;
                    final Function2 function15 = function5;
                    int i27 = i15 >> 12;
                    y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function14, str, i26, g3Var6, function15, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i27 & 14) | 805306368 | (i27 & 57344), 484);
                    if (z5) {
                        mVarA.s(-77110054);
                        f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                    } else {
                        mVarA.s(-82073123);
                    }
                    mVarA.q();
                    if (w.P()) {
                        w.X();
                    }
                    q0Var2 = q0Var3;
                    z4 = z5;
                    j2 = j4;
                    function6 = function14;
                    function7 = function15;
                    i14 = i26;
                    g3Var2 = g3Var6;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    q0Var2 = q0Var;
                    j2 = j;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (mVarA.w(i9)) {
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                i4 |= i19;
            } else {
                i9 = i;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            i10 = i3 & 512;
            if (i10 != 0) {
                i4 |= 805306368;
                i11 = i10;
                i12 = i17;
            } else {
                i11 = i10;
                i12 = i17;
                if ((i2 & 805306368) == 0) {
                    if (mVarA.x(j)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                if (k(p.a((f0.m) objN, mVarA, 6))) {
                    long j9 = j3;
                    androidx.compose.foundation.h.d(eVar3, j9, (x1) null, 2, (Object) null);
                    j4 = j9;
                } else {
                    j4 = j3;
                }
                final int i28 = iA;
                final g3 g3Var7 = g3VarC;
                final Function2 function16 = function4;
                final Function2 function17 = function5;
                int i29 = i15 >> 12;
                y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function16, str, i28, g3Var7, function17, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i29 & 14) | 805306368 | (i29 & 57344), 484);
                if (z5) {
                    mVarA.s(-77110054);
                    f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                } else {
                    mVarA.s(-82073123);
                }
                mVarA.q();
                if (w.P()) {
                    w.X();
                }
                q0Var2 = q0Var3;
                z4 = z5;
                j2 = j4;
                function6 = function16;
                function7 = function17;
                i14 = i28;
                g3Var2 = g3Var7;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                eVar3 = eVar2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                q0Var2 = q0Var;
                j2 = j;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= KyberEngine.KyberPolyBytes;
        function4 = function2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                function5 = function3;
                if (mVarA.P(function5)) {
                    i6 = NewHope.SENDB_BYTES;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (mVarA.P(function0)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i4 |= i16;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (mVarA.w(i9)) {
                        }
                        i4 |= i19;
                    } else {
                        i9 = i;
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                i10 = i3 & 512;
                if (i10 != 0) {
                    i4 |= 805306368;
                    i11 = i10;
                    i12 = i17;
                } else {
                    i11 = i10;
                    i12 = i17;
                    if ((i2 & 805306368) == 0) {
                        if (mVarA.x(j)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i4 & 1)) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = e.a;
                        }
                        if (i18 != 0) {
                            function4 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 64) != 0) {
                            iA = u3.j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            g3VarC = g3Var;
                        }
                        if ((i3 & 256) != 0) {
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            q0VarW = q0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            j3 = androidx.compose.ui.graphics.i0.b.j();
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                        } else {
                            eVar3 = eVar2;
                            i15 = i4;
                            q0Var3 = q0VarW;
                            z5 = z2;
                            j3 = j;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    if (k(p.a((f0.m) objN, mVarA, 6))) {
                        long j10 = j3;
                        androidx.compose.foundation.h.d(eVar3, j10, (x1) null, 2, (Object) null);
                        j4 = j10;
                    } else {
                        j4 = j3;
                    }
                    final int i210 = iA;
                    final g3 g3Var8 = g3VarC;
                    final Function2 function18 = function4;
                    final Function2 function19 = function5;
                    int i211 = i15 >> 12;
                    y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function18, str, i210, g3Var8, function19, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i211 & 14) | 805306368 | (i211 & 57344), 484);
                    if (z5) {
                        mVarA.s(-77110054);
                        f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                    } else {
                        mVarA.s(-82073123);
                    }
                    mVarA.q();
                    if (w.P()) {
                        w.X();
                    }
                    q0Var2 = q0Var3;
                    z4 = z5;
                    j2 = j4;
                    function6 = function18;
                    function7 = function19;
                    i14 = i210;
                    g3Var2 = g3Var8;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    eVar3 = eVar2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    q0Var2 = q0Var;
                    j2 = j;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: xi0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (mVarA.w(i9)) {
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                i4 |= i19;
            } else {
                i9 = i;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            i10 = i3 & 512;
            if (i10 != 0) {
                i4 |= 805306368;
                i11 = i10;
                i12 = i17;
            } else {
                i11 = i10;
                i12 = i17;
                if ((i2 & 805306368) == 0) {
                    if (mVarA.x(j)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                if (k(p.a((f0.m) objN, mVarA, 6))) {
                    long j11 = j3;
                    androidx.compose.foundation.h.d(eVar3, j11, (x1) null, 2, (Object) null);
                    j4 = j11;
                } else {
                    j4 = j3;
                }
                final int i212 = iA;
                final g3 g3Var9 = g3VarC;
                final Function2 function110 = function4;
                final Function2 function111 = function5;
                int i213 = i15 >> 12;
                y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function110, str, i212, g3Var9, function111, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i213 & 14) | 805306368 | (i213 & 57344), 484);
                if (z5) {
                    mVarA.s(-77110054);
                    f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                } else {
                    mVarA.s(-82073123);
                }
                mVarA.q();
                if (w.P()) {
                    w.X();
                }
                q0Var2 = q0Var3;
                z4 = z5;
                j2 = j4;
                function6 = function110;
                function7 = function111;
                i14 = i212;
                g3Var2 = g3Var9;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                eVar3 = eVar2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                q0Var2 = q0Var;
                j2 = j;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function5 = function3;
        if ((i2 & 24576) == 0) {
            if (mVarA.P(function0)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i4 |= i16;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (mVarA.t(z2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (mVarA.w(i9)) {
                    }
                    i4 |= i19;
                } else {
                    i9 = i;
                }
                i4 |= i19;
            } else {
                i9 = i;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            i10 = i3 & 512;
            if (i10 != 0) {
                i4 |= 805306368;
                i11 = i10;
                i12 = i17;
            } else {
                i11 = i10;
                i12 = i17;
                if ((i2 & 805306368) == 0) {
                    if (mVarA.x(j)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = e.a;
                    }
                    if (i18 != 0) {
                        function4 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 64) != 0) {
                        iA = u3.j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        g3VarC = g3Var;
                    }
                    if ((i3 & 256) != 0) {
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        q0VarW = q0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                    } else {
                        eVar3 = eVar2;
                        i15 = i4;
                        q0Var3 = q0VarW;
                        z5 = z2;
                        j3 = j;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                if (k(p.a((f0.m) objN, mVarA, 6))) {
                    long j12 = j3;
                    androidx.compose.foundation.h.d(eVar3, j12, (x1) null, 2, (Object) null);
                    j4 = j12;
                } else {
                    j4 = j3;
                }
                final int i214 = iA;
                final g3 g3Var10 = g3VarC;
                final Function2 function112 = function4;
                final Function2 function113 = function5;
                int i215 = i15 >> 12;
                y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function112, str, i214, g3Var10, function113, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i215 & 14) | 805306368 | (i215 & 57344), 484);
                if (z5) {
                    mVarA.s(-77110054);
                    f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
                } else {
                    mVarA.s(-82073123);
                }
                mVarA.q();
                if (w.P()) {
                    w.X();
                }
                q0Var2 = q0Var3;
                z4 = z5;
                j2 = j4;
                function6 = function112;
                function7 = function113;
                i14 = i214;
                g3Var2 = g3Var10;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                eVar3 = eVar2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                q0Var2 = q0Var;
                j2 = j;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xi0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        z2 = z;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                i9 = i;
                if (mVarA.w(i9)) {
                }
                i4 |= i19;
            } else {
                i9 = i;
            }
            i4 |= i19;
        } else {
            i9 = i;
        }
        if ((i2 & 12582912) != 0) {
            i4 |= ((i3 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
        }
        if ((i2 & 100663296) != 0) {
            i4 |= ((i3 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
        }
        i10 = i3 & 512;
        if (i10 != 0) {
            i4 |= 805306368;
            i11 = i10;
            i12 = i17;
        } else {
            i11 = i10;
            i12 = i17;
            if ((i2 & 805306368) == 0) {
                if (mVarA.x(j)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
        }
        if ((i4 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    eVar2 = e.a;
                }
                if (i18 != 0) {
                    function4 = null;
                }
                if (i5 != 0) {
                    function5 = null;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                if ((i3 & 64) != 0) {
                    iA = u3.j.b.a();
                    i4 &= -3670017;
                } else {
                    iA = i9;
                }
                if ((i3 & 128) != 0) {
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    i4 &= -29360129;
                } else {
                    g3VarC = g3Var;
                }
                if ((i3 & 256) != 0) {
                    q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                    i4 = (-234881025) & i4;
                } else {
                    q0VarW = q0Var;
                }
                if (i11 != 0) {
                    z5 = z2;
                    j3 = androidx.compose.ui.graphics.i0.b.j();
                    eVar3 = eVar2;
                    i15 = i4;
                    q0Var3 = q0VarW;
                } else {
                    eVar3 = eVar2;
                    i15 = i4;
                    q0Var3 = q0VarW;
                    z5 = z2;
                    j3 = j;
                }
            } else {
                if (i12 != 0) {
                    eVar2 = e.a;
                }
                if (i18 != 0) {
                    function4 = null;
                }
                if (i5 != 0) {
                    function5 = null;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                if ((i3 & 64) != 0) {
                    iA = u3.j.b.a();
                    i4 &= -3670017;
                } else {
                    iA = i9;
                }
                if ((i3 & 128) != 0) {
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    i4 &= -29360129;
                } else {
                    g3VarC = g3Var;
                }
                if ((i3 & 256) != 0) {
                    q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVarA, r0.r << 12, 13);
                    i4 = (-234881025) & i4;
                } else {
                    q0VarW = q0Var;
                }
                if (i11 != 0) {
                    z5 = z2;
                    j3 = androidx.compose.ui.graphics.i0.b.j();
                    eVar3 = eVar2;
                    i15 = i4;
                    q0Var3 = q0VarW;
                } else {
                    eVar3 = eVar2;
                    i15 = i4;
                    q0Var3 = q0VarW;
                    z5 = z2;
                    j3 = j;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
            }
            objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            if (k(p.a((f0.m) objN, mVarA, 6))) {
                long j13 = j3;
                androidx.compose.foundation.h.d(eVar3, j13, (x1) null, 2, (Object) null);
                j4 = j13;
            } else {
                j4 = j3;
            }
            final int i216 = iA;
            final g3 g3Var11 = g3VarC;
            final Function2 function114 = function4;
            final Function2 function115 = function5;
            int i217 = i15 >> 12;
            y0.m(function0, eVar3, false, h.d(a.d.a.a()), q0Var3, (s0) null, (t) null, (s2) null, (f0.m) null, v.e(-906094398, true, new Function3() { // from class: xi0.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.l(function114, str, i216, g3Var11, function115, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i15 << 3) & 112) | (i217 & 14) | 805306368 | (i217 & 57344), 484);
            if (z5) {
                mVarA.s(-77110054);
                f6.c((e) null, a.f.a.a(), 0L, mVarA, 48, 5);
            } else {
                mVarA.s(-82073123);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
            q0Var2 = q0Var3;
            z4 = z5;
            j2 = j4;
            function6 = function114;
            function7 = function115;
            i14 = i216;
            g3Var2 = g3Var11;
        } else {
            mVarA.n();
            g3Var2 = g3Var;
            eVar3 = eVar2;
            function6 = function4;
            function7 = function5;
            z4 = z2;
            i14 = i9;
            q0Var2 = q0Var;
            j2 = j;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xi0.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.m(eVar3, str, function6, function7, function0, z4, i14, g3Var2, q0Var2, j2, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0126  */
    /* JADX WARN: Code duplicated, block: B:114:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0152  */
    /* JADX WARN: Code duplicated, block: B:119:0x0156  */
    /* JADX WARN: Code duplicated, block: B:120:0x0159  */
    /* JADX WARN: Code duplicated, block: B:123:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0161  */
    /* JADX WARN: Code duplicated, block: B:126:0x0164  */
    /* JADX WARN: Code duplicated, block: B:129:0x016a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0175  */
    /* JADX WARN: Code duplicated, block: B:133:0x017b  */
    /* JADX WARN: Code duplicated, block: B:135:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:139:0x0203  */
    /* JADX WARN: Code duplicated, block: B:142:0x021b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:147:0x024a  */
    /* JADX WARN: Code duplicated, block: B:150:0x025b  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final void j(@Nullable e eVar, final int i, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable Function2<? super m, ? super Integer, Unit> function3, @NotNull final Function0<Unit> function0, boolean z, int i2, @Nullable g3 g3Var, @Nullable q0 q0Var, @Nullable m mVar, final int i3, final int i4) {
        e eVar2;
        int i5;
        Function2<? super m, ? super Integer, Unit> function4;
        int i6;
        Function2<? super m, ? super Integer, Unit> function5;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        boolean z3;
        g3 g3Var2;
        final Function2<? super m, ? super Integer, Unit> function6;
        final Function2<? super m, ? super Integer, Unit> function7;
        boolean z4;
        final int i11;
        final q0 q0Var2;
        w3 w3VarC;
        e eVar3;
        Function2<? super m, ? super Integer, Unit> function8;
        Function2<? super m, ? super Integer, Unit> function9;
        boolean z5;
        int iA;
        g3 g3VarC;
        int i12;
        m mVar2;
        q0 q0VarW;
        e eVar4;
        Function2<? super m, ? super Integer, Unit> function10;
        int i13;
        Function2<? super m, ? super Integer, Unit> function11;
        int i14;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        m mVarA = mVar.A(1128029674);
        int i15 = i4 & 1;
        if (i15 != 0) {
            i5 = i3 | 6;
            eVar2 = eVar;
        } else if ((i3 & 6) == 0) {
            eVar2 = eVar;
            i5 = (mVarA.changed(eVar2) ? 4 : 2) | i3;
        } else {
            eVar2 = eVar;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= mVarA.w(i) ? 32 : 16;
        }
        int i16 = i4 & 4;
        if (i16 == 0) {
            if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
                function4 = function2;
                i5 |= mVarA.P(function4) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i7 = NewHope.SENDB_BYTES;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if (mVarA.P(function0)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i5 |= i14;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        z2 = z;
                        if (mVarA.t(z2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            i10 = i2;
                            int i17 = mVarA.w(i10) ? 1048576 : 524288;
                            i5 |= i17;
                        } else {
                            i10 = i2;
                        }
                        i5 |= i17;
                    } else {
                        i10 = i2;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                    }
                    if ((i3 & 100663296) != 0) {
                        i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (mVarA.e(z3, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0 || mVarA.p()) {
                            if (i15 != 0) {
                                eVar3 = e.a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i16 != 0) {
                                function8 = null;
                            } else {
                                function8 = function4;
                            }
                            function9 = i6 == 0 ? function5 : null;
                            if (i8 != 0) {
                                z5 = false;
                            } else {
                                z5 = z2;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                iA = u3.j.b.a();
                            } else {
                                iA = i10;
                            }
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                                g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            } else {
                                g3VarC = g3Var;
                            }
                            i12 = i5;
                            if ((i4 & 256) != 0) {
                                mVar2 = mVarA;
                                i5 = i12 & (-234881025);
                                eVar4 = eVar3;
                                q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                                i13 = iA;
                                function11 = function8;
                                z4 = z5;
                                g3Var2 = g3VarC;
                                function10 = function9;
                            } else {
                                mVar2 = mVarA;
                                q0VarW = q0Var;
                                eVar4 = eVar3;
                                function10 = function9;
                                i13 = iA;
                                function11 = function8;
                                z4 = z5;
                                g3Var2 = g3VarC;
                                i5 = i12;
                            }
                        } else {
                            mVarA.n();
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                            }
                            g3Var2 = g3Var;
                            eVar4 = eVar2;
                            function11 = function4;
                            function10 = function5;
                            z4 = z2;
                            i13 = i10;
                            q0VarW = q0Var;
                            mVar2 = mVarA;
                        }
                        mVar2.H();
                        if (w.P()) {
                            w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                        }
                        mVarA = mVar2;
                        i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                        if (w.P()) {
                            w.X();
                        }
                        function7 = function10;
                        i11 = i13;
                        q0Var2 = q0VarW;
                        eVar2 = eVar4;
                        function6 = function11;
                    } else {
                        mVarA.n();
                        g3Var2 = g3Var;
                        function6 = function4;
                        function7 = function5;
                        z4 = z2;
                        i11 = i10;
                        q0Var2 = q0Var;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final e eVar5 = eVar2;
                        final boolean z6 = z4;
                        final g3 g3Var3 = g3Var2;
                        w3VarC.a(new Function2() { // from class: xi0.p
                            public final Object invoke(Object obj, Object obj2) {
                                return s.n(eVar5, i, function6, function7, function0, z6, i11, g3Var3, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 196608;
                z2 = z;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (mVarA.w(i10)) {
                        }
                        i5 |= i17;
                    } else {
                        i10 = i2;
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    }
                    mVar2.H();
                    if (w.P()) {
                        w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    mVarA = mVar2;
                    i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    q0Var2 = q0VarW;
                    eVar2 = eVar4;
                    function6 = function11;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    q0Var2 = q0Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar6 = eVar2;
                    final boolean z7 = z4;
                    final g3 g3Var4 = g3Var2;
                    w3VarC.a(new Function2() { // from class: xi0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(eVar6, i, function6, function7, function0, z7, i11, g3Var4, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            if ((i3 & 24576) == 0) {
                if (mVarA.P(function0)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i5 |= i14;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (mVarA.w(i10)) {
                        }
                        i5 |= i17;
                    } else {
                        i10 = i2;
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    }
                    mVar2.H();
                    if (w.P()) {
                        w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    mVarA = mVar2;
                    i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    q0Var2 = q0VarW;
                    eVar2 = eVar4;
                    function6 = function11;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    q0Var2 = q0Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar7 = eVar2;
                    final boolean z8 = z4;
                    final g3 g3Var5 = g3Var2;
                    w3VarC.a(new Function2() { // from class: xi0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(eVar7, i, function6, function7, function0, z8, i11, g3Var5, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            z2 = z;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (mVarA.w(i10)) {
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                i5 |= i17;
            } else {
                i10 = i2;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                }
                mVar2.H();
                if (w.P()) {
                    w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                mVarA = mVar2;
                i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                if (w.P()) {
                    w.X();
                }
                function7 = function10;
                i11 = i13;
                q0Var2 = q0VarW;
                eVar2 = eVar4;
                function6 = function11;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                q0Var2 = q0Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar8 = eVar2;
                final boolean z9 = z4;
                final g3 g3Var6 = g3Var2;
                w3VarC.a(new Function2() { // from class: xi0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(eVar8, i, function6, function7, function0, z9, i11, g3Var6, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= KyberEngine.KyberPolyBytes;
        function4 = function2;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                function5 = function3;
                if (mVarA.P(function5)) {
                    i7 = NewHope.SENDB_BYTES;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if (mVarA.P(function0)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i5 |= i14;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (mVarA.w(i10)) {
                        }
                        i5 |= i17;
                    } else {
                        i10 = i2;
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function4;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            iA = u3.j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            g3VarC = g3Var;
                        }
                        i12 = i5;
                        if ((i4 & 256) != 0) {
                            mVar2 = mVarA;
                            i5 = i12 & (-234881025);
                            eVar4 = eVar3;
                            q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            function10 = function9;
                        } else {
                            mVar2 = mVarA;
                            q0VarW = q0Var;
                            eVar4 = eVar3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            g3Var2 = g3VarC;
                            i5 = i12;
                        }
                    }
                    mVar2.H();
                    if (w.P()) {
                        w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    mVarA = mVar2;
                    i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    q0Var2 = q0VarW;
                    eVar2 = eVar4;
                    function6 = function11;
                } else {
                    mVarA.n();
                    g3Var2 = g3Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    q0Var2 = q0Var;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar9 = eVar2;
                    final boolean z10 = z4;
                    final g3 g3Var7 = g3Var2;
                    w3VarC.a(new Function2() { // from class: xi0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(eVar9, i, function6, function7, function0, z10, i11, g3Var7, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            z2 = z;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (mVarA.w(i10)) {
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                i5 |= i17;
            } else {
                i10 = i2;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                }
                mVar2.H();
                if (w.P()) {
                    w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                mVarA = mVar2;
                i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                if (w.P()) {
                    w.X();
                }
                function7 = function10;
                i11 = i13;
                q0Var2 = q0VarW;
                eVar2 = eVar4;
                function6 = function11;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                q0Var2 = q0Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar10 = eVar2;
                final boolean z11 = z4;
                final g3 g3Var8 = g3Var2;
                w3VarC.a(new Function2() { // from class: xi0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(eVar10, i, function6, function7, function0, z11, i11, g3Var8, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        function5 = function3;
        if ((i3 & 24576) == 0) {
            if (mVarA.P(function0)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i5 |= i14;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                z2 = z;
                if (mVarA.t(z2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (mVarA.w(i10)) {
                    }
                    i5 |= i17;
                } else {
                    i10 = i2;
                }
                i5 |= i17;
            } else {
                i10 = i2;
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        iA = u3.j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        g3VarC = g3Var;
                    }
                    i12 = i5;
                    if ((i4 & 256) != 0) {
                        mVar2 = mVarA;
                        i5 = i12 & (-234881025);
                        eVar4 = eVar3;
                        q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        function10 = function9;
                    } else {
                        mVar2 = mVarA;
                        q0VarW = q0Var;
                        eVar4 = eVar3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        g3Var2 = g3VarC;
                        i5 = i12;
                    }
                }
                mVar2.H();
                if (w.P()) {
                    w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                mVarA = mVar2;
                i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
                if (w.P()) {
                    w.X();
                }
                function7 = function10;
                i11 = i13;
                q0Var2 = q0VarW;
                eVar2 = eVar4;
                function6 = function11;
            } else {
                mVarA.n();
                g3Var2 = g3Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                q0Var2 = q0Var;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar11 = eVar2;
                final boolean z12 = z4;
                final g3 g3Var9 = g3Var2;
                w3VarC.a(new Function2() { // from class: xi0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(eVar11, i, function6, function7, function0, z12, i11, g3Var9, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        z2 = z;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                i10 = i2;
                if (mVarA.w(i10)) {
                }
                i5 |= i17;
            } else {
                i10 = i2;
            }
            i5 |= i17;
        } else {
            i10 = i2;
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !mVarA.changed(g3Var)) ? 4194304 : 8388608;
        }
        if ((i3 & 100663296) != 0) {
            i5 |= ((i4 & 256) == 0 || !mVarA.changed(q0Var)) ? 33554432 : 67108864;
        }
        if ((i5 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i5 & 1)) {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    iA = u3.j.b.a();
                } else {
                    iA = i10;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    g3VarC = g3Var;
                }
                i12 = i5;
                if ((i4 & 256) != 0) {
                    mVar2 = mVarA;
                    i5 = i12 & (-234881025);
                    eVar4 = eVar3;
                    q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    g3Var2 = g3VarC;
                    function10 = function9;
                } else {
                    mVar2 = mVarA;
                    q0VarW = q0Var;
                    eVar4 = eVar3;
                    function10 = function9;
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    g3Var2 = g3VarC;
                    i5 = i12;
                }
            } else {
                if (i15 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    iA = u3.j.b.a();
                } else {
                    iA = i10;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    g3VarC = g3.c(z7.a.e(mVarA, z7.b).A(), 0L, 0L, e0.b.f(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    g3VarC = g3Var;
                }
                i12 = i5;
                if ((i4 & 256) != 0) {
                    mVar2 = mVarA;
                    i5 = i12 & (-234881025);
                    eVar4 = eVar3;
                    q0VarW = r0.a.w(0L, k.j(z7.a, mVarA, z7.b).getCommon().getCtaButtonsText(), 0L, 0L, mVar2, r0.r << 12, 13);
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    g3Var2 = g3VarC;
                    function10 = function9;
                } else {
                    mVar2 = mVarA;
                    q0VarW = q0Var;
                    eVar4 = eVar3;
                    function10 = function9;
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    g3Var2 = g3VarC;
                    i5 = i12;
                }
            }
            mVar2.H();
            if (w.P()) {
                w.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
            }
            mVarA = mVar2;
            i(eVar4, e3.h.a(i, mVar2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, g3Var2, q0VarW, 0L, mVarA, 268435342 & i5, 512);
            if (w.P()) {
                w.X();
            }
            function7 = function10;
            i11 = i13;
            q0Var2 = q0VarW;
            eVar2 = eVar4;
            function6 = function11;
        } else {
            mVarA.n();
            g3Var2 = g3Var;
            function6 = function4;
            function7 = function5;
            z4 = z2;
            i11 = i10;
            q0Var2 = q0Var;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar12 = eVar2;
            final boolean z13 = z4;
            final g3 g3Var10 = g3Var2;
            w3VarC.a(new Function2() { // from class: xi0.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.n(eVar12, i, function6, function7, function0, z13, i11, g3Var10, q0Var2, i3, i4, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean k(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function2 function2, String str, int i, g3 g3Var, Function2 function3, f3 f3Var, m mVar, int i2) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (w.P()) {
                w.Y(-906094398, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem.<anonymous> (CardMenu.kt:113)");
            }
            e.a aVar = e.a;
            e eVarN = p2.n(i3.h(aVar, 0.0f, 1, (Object) null), a.c.a.e());
            d0 d0VarB = c3.b(j.a.h(), b2.e.a.i(), mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarN);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            if (function2 == null) {
                mVar.s(-1647777541);
            } else {
                mVar.s(223940550);
                function2.invoke(mVar, 0);
            }
            mVar.q();
            jg.j(str, g3Var2.a(aVar, 1.0f, true), 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(i), 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 130044);
            if (function3 == null) {
                mVar.s(-1647633701);
            } else {
                mVar.s(223945190);
                function3.invoke(mVar, 0);
            }
            mVar.q();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e eVar, String str, Function2 function2, Function2 function3, Function0 function0, boolean z, int i, g3 g3Var, q0 q0Var, long j, int i2, int i3, m mVar, int i4) {
        i(eVar, str, function2, function3, function0, z, i, g3Var, q0Var, j, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e eVar, int i, Function2 function2, Function2 function3, Function0 function0, boolean z, int i2, g3 g3Var, q0 q0Var, int i3, int i4, m mVar, int i5) {
        j(eVar, i, function2, function3, function0, z, i2, g3Var, q0Var, mVar, b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
