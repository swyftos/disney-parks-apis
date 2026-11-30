package k1;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c0.w0;
import com.twobigears.audio360.AudioEngine;
import e0.m;
import e0.p;
import g1.af;
import g1.b6;
import g1.c1;
import g1.d1;
import g1.e1;
import g1.j1;
import g1.r0;
import g1.s0;
import g1.t0;
import g1.u7;
import g1.z0;
import g3.i0;
import g3.z2;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.h;
import o0.i3;
import pk0.a;
import pk0.k;
import r3.j;
import r3.q;
import r3.u;
import s1.v;
import u2.d0;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aF\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a{\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0085\u0001\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u001b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\f\u0010 \u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isScrollable", "Lg1/c1;", "colors", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "", "Lkotlin/ExtensionFunctionType;", "content", "f", "(Landroidx/compose/ui/Modifier;ZLg1/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "text", "Lkotlin/Function0;", "leadingIcon", "trailingIcon", "onClick", "isLastItem", "Lr3/j;", "textAlign", "Lg3/z2;", "textStyle", "Lg1/r0;", "j", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZILg3/z2;Lg1/r0;Landroidx/compose/runtime/Composer;II)V", "", "Landroidx/compose/ui/graphics/i0;", "pressedColor", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZILg3/z2;Lg1/r0;JLandroidx/compose/runtime/Composer;II)V", "isPressed", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
  0x00a2: PHI (r1v8 androidx.compose.ui.Modifier) = (r1v5 androidx.compose.ui.Modifier), (r1v10 androidx.compose.ui.Modifier) binds: [B:65:0x00b1, B:56:0x00a0] A[DONT_GENERATE, DONT_INLINE]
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
    public static final void f(Modifier modifier, boolean z, c1 c1Var, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        c1 c1VarB;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        final boolean z4;
        final c1 c1Var2;
        d3 d3VarF;
        int i4;
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(822032678);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    c1VarB = c1Var;
                    int i7 = composerD.changed(c1VarB) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                    i3 |= i7;
                } else {
                    c1VarB = c1Var;
                }
                i3 |= i7;
            } else {
                c1VarB = c1Var;
            }
            if ((i & 3072) == 0) {
                if (composerD.R(function3)) {
                    i4 = 2048;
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
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i5 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                    if ((i2 & 4) != 0) {
                        composer2 = composerD;
                        i3 &= -897;
                        c1VarB = d1.a.b(k.j(u7.a, composerD, u7.b).getCommon().getCardBackground(), 0L, 0L, 0L, composer2, d1.b << 12, 14);
                    }
                    composer2.J();
                    if (d.P()) {
                        d.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
                    }
                    final v2 v2VarD = k2.d(0, composer2, 0, 1);
                    j1.e(g3.h(modifier3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), c1VarB, (e1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: nj0.n
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.g(v2VarD, z4, function3, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, (i3 & 896) | 196608, 24);
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    modifier3 = modifier2;
                    z4 = z2;
                }
                composer2 = composerD;
                composer2.J();
                if (d.P()) {
                    d.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
                }
                final v2 v2VarD2 = k2.d(0, composer2, 0, 1);
                j1.e(g3.h(modifier3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), c1VarB, (e1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: nj0.n
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.g(v2VarD2, z4, function3, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, (i3 & 896) | 196608, 24);
                if (d.P()) {
                    d.X();
                }
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
            }
            c1Var2 = c1VarB;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.o
                    public final Object invoke(Object obj, Object obj2) {
                        return s.h(modifier3, z4, c1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                c1VarB = c1Var;
                if (composerD.changed(c1VarB)) {
                }
                i3 |= i7;
            } else {
                c1VarB = c1Var;
            }
            i3 |= i7;
        } else {
            c1VarB = c1Var;
        }
        if ((i & 3072) == 0) {
            if (composerD.R(function3)) {
                i4 = 2048;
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
        if (composerD.g(z3, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i2 & 4) != 0) {
                    composer2 = composerD;
                    i3 &= -897;
                    c1VarB = d1.a.b(k.j(u7.a, composerD, u7.b).getCommon().getCardBackground(), 0L, 0L, 0L, composer2, d1.b << 12, 14);
                } else {
                    composer2 = composerD;
                }
            } else {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                if ((i2 & 4) != 0) {
                    composer2 = composerD;
                    i3 &= -897;
                    c1VarB = d1.a.b(k.j(u7.a, composerD, u7.b).getCommon().getCardBackground(), 0L, 0L, 0L, composer2, d1.b << 12, 14);
                } else {
                    composer2 = composerD;
                }
            }
            composer2.J();
            if (d.P()) {
                d.Y(822032678, i3, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu (CardMenu.kt:45)");
            }
            final v2 v2VarD3 = k2.d(0, composer2, 0, 1);
            j1.e(g3.h(modifier3, 0.0f, 1, (Object) null), h.d(a.d.a.a()), c1VarB, (e1) null, (t) null, v.e(2128029940, true, new Function3() { // from class: nj0.n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.g(v2VarD3, z4, function3, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, (i3 & 896) | 196608, 24);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z4 = z2;
        }
        c1Var2 = c1VarB;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.o
                public final Object invoke(Object obj, Object obj2) {
                    return s.h(modifier3, z4, c1Var2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(v2 v2Var, boolean z, Function3 function3, e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$Card");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(2128029940, i, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenu.<anonymous> (CardMenu.kt:55)");
            }
            Modifier modifierI = k2.i(o2.p(Modifier.a, a.c.a.b(), 0.0f, 2, (Object) null), v2Var, z, (w0) null, false, 12, (Object) null);
            d0 d0VarA = b0.a(i.a.d(), e.a.g(), composer, 54);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierI);
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            function3.invoke(f0.a, composer, 6);
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, boolean z, c1 c1Var, Function3 function3, int i, int i2, Composer composer, int i3) {
        f(modifier, z, c1Var, function3, composer, k2.a(i | 1), i2);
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
    public static final void i(Modifier modifier, final String str, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, final Function0<Unit> function0, boolean z, int i, z2 z2Var, r0 r0Var, long j, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function5;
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
        final z2 z2Var2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final boolean z4;
        final int i14;
        final r0 r0Var2;
        final long j2;
        d3 d3VarF;
        int iA;
        z2 z2VarC;
        r0 r0VarW;
        int i15;
        r0 r0Var3;
        boolean z5;
        long jI;
        Object objO;
        long j3;
        int i16;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-1205407675);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.changed(str) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 == 0) {
            if ((i2 & 384) == 0) {
                function4 = function2;
                i4 |= composerD.R(function4) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    function5 = function3;
                    if (composerD.R(function5)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if (composerD.R(function0)) {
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
                        if (composerD.w(z2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            i9 = i;
                            int i19 = composerD.z(i9) ? 1048576 : 524288;
                            i4 |= i19;
                        } else {
                            i9 = i;
                        }
                        i4 |= i19;
                    } else {
                        i9 = i;
                    }
                    if ((i2 & 12582912) != 0) {
                        i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                            if (composerD.A(j)) {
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
                    if (composerD.g(z3, i4 & 1)) {
                        composerD.S();
                        if ((i2 & 1) != 0 || composerD.s()) {
                            if (i12 != 0) {
                                modifier2 = Modifier.a;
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
                                iA = j.b.a();
                                i4 &= -3670017;
                            } else {
                                iA = i9;
                            }
                            if ((i3 & 128) != 0) {
                                z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                                i4 &= -29360129;
                            } else {
                                z2VarC = z2Var;
                            }
                            if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                                r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                                i4 = (-234881025) & i4;
                            } else {
                                r0VarW = r0Var;
                            }
                            if (i11 != 0) {
                                z5 = z2;
                                jI = androidx.compose.ui.graphics.i0.b.i();
                                modifier3 = modifier2;
                                i15 = i4;
                                r0Var3 = r0VarW;
                            } else {
                                modifier3 = modifier2;
                                i15 = i4;
                                r0Var3 = r0VarW;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                            }
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = e0.l.a();
                                composerD.I(objO);
                            }
                            if (k(p.a((m) objO, composerD, 6))) {
                                long j4 = jI;
                                androidx.compose.foundation.h.d(modifier3, j4, (x1) null, 2, (Object) null);
                                j3 = j4;
                            } else {
                                j3 = jI;
                            }
                            final int i20 = iA;
                            final z2 z2Var3 = z2VarC;
                            final Function2<? super Composer, ? super Integer, Unit> function8 = function4;
                            final Function2<? super Composer, ? super Integer, Unit> function9 = function5;
                            int i21 = i15 >> 12;
                            z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return s.l(function8, str, i20, z2Var3, function9, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, ((i15 << 3) & 112) | (i21 & 14) | 805306368 | (i21 & 57344), 484);
                            if (z5) {
                                composerD.v(-82073123);
                            } else {
                                composerD.v(-77110054);
                                b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                            }
                            composerD.t();
                            if (d.P()) {
                                d.X();
                            }
                            r0Var2 = r0Var3;
                            z4 = z5;
                            j2 = j3;
                            function6 = function8;
                            function7 = function9;
                            i14 = i20;
                            z2Var2 = z2Var3;
                        } else {
                            composerD.r();
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                i4 &= -29360129;
                            }
                            if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                                i4 &= -234881025;
                            }
                            z2VarC = z2Var;
                            modifier3 = modifier2;
                            i15 = i4;
                            iA = i9;
                            r0Var3 = r0Var;
                        }
                        z5 = z2;
                        jI = j;
                        composerD.J();
                        if (d.P()) {
                            d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                        }
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = e0.l.a();
                            composerD.I(objO);
                        }
                        if (k(p.a((m) objO, composerD, 6))) {
                            long j5 = jI;
                            androidx.compose.foundation.h.d(modifier3, j5, (x1) null, 2, (Object) null);
                            j3 = j5;
                        } else {
                            j3 = jI;
                        }
                        final int i22 = iA;
                        final z2 z2Var4 = z2VarC;
                        final Function2 function10 = function4;
                        final Function2 function11 = function5;
                        int i23 = i15 >> 12;
                        z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return s.l(function10, str, i22, z2Var4, function11, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i15 << 3) & 112) | (i23 & 14) | 805306368 | (i23 & 57344), 484);
                        if (z5) {
                            composerD.v(-77110054);
                            b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                        } else {
                            composerD.v(-82073123);
                        }
                        composerD.t();
                        if (d.P()) {
                            d.X();
                        }
                        r0Var2 = r0Var3;
                        z4 = z5;
                        j2 = j3;
                        function6 = function10;
                        function7 = function11;
                        i14 = i22;
                        z2Var2 = z2Var4;
                    } else {
                        composerD.r();
                        z2Var2 = z2Var;
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z4 = z2;
                        i14 = i9;
                        r0Var2 = r0Var;
                        j2 = j;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: nj0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                z2 = z;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (composerD.z(i9)) {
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
                    i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                        if (composerD.A(j)) {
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
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    if (k(p.a((m) objO, composerD, 6))) {
                        long j6 = jI;
                        androidx.compose.foundation.h.d(modifier3, j6, (x1) null, 2, (Object) null);
                        j3 = j6;
                    } else {
                        j3 = jI;
                    }
                    final int i24 = iA;
                    final z2 z2Var5 = z2VarC;
                    final Function2 function12 = function4;
                    final Function2 function13 = function5;
                    int i25 = i15 >> 12;
                    z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function12, str, i24, z2Var5, function13, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i15 << 3) & 112) | (i25 & 14) | 805306368 | (i25 & 57344), 484);
                    if (z5) {
                        composerD.v(-77110054);
                        b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                    } else {
                        composerD.v(-82073123);
                    }
                    composerD.t();
                    if (d.P()) {
                        d.X();
                    }
                    r0Var2 = r0Var3;
                    z4 = z5;
                    j2 = j3;
                    function6 = function12;
                    function7 = function13;
                    i14 = i24;
                    z2Var2 = z2Var5;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    r0Var2 = r0Var;
                    j2 = j;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function5 = function3;
            if ((i2 & 24576) == 0) {
                if (composerD.R(function0)) {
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
                    if (composerD.w(z2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (composerD.z(i9)) {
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
                    i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                        if (composerD.A(j)) {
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
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    if (k(p.a((m) objO, composerD, 6))) {
                        long j7 = jI;
                        androidx.compose.foundation.h.d(modifier3, j7, (x1) null, 2, (Object) null);
                        j3 = j7;
                    } else {
                        j3 = jI;
                    }
                    final int i26 = iA;
                    final z2 z2Var6 = z2VarC;
                    final Function2 function14 = function4;
                    final Function2 function15 = function5;
                    int i27 = i15 >> 12;
                    z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function14, str, i26, z2Var6, function15, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i15 << 3) & 112) | (i27 & 14) | 805306368 | (i27 & 57344), 484);
                    if (z5) {
                        composerD.v(-77110054);
                        b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                    } else {
                        composerD.v(-82073123);
                    }
                    composerD.t();
                    if (d.P()) {
                        d.X();
                    }
                    r0Var2 = r0Var3;
                    z4 = z5;
                    j2 = j3;
                    function6 = function14;
                    function7 = function15;
                    i14 = i26;
                    z2Var2 = z2Var6;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    r0Var2 = r0Var;
                    j2 = j;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (composerD.z(i9)) {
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
                i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                    if (composerD.A(j)) {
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
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                if (k(p.a((m) objO, composerD, 6))) {
                    long j8 = jI;
                    androidx.compose.foundation.h.d(modifier3, j8, (x1) null, 2, (Object) null);
                    j3 = j8;
                } else {
                    j3 = jI;
                }
                final int i28 = iA;
                final z2 z2Var7 = z2VarC;
                final Function2 function16 = function4;
                final Function2 function17 = function5;
                int i29 = i15 >> 12;
                z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function16, str, i28, z2Var7, function17, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i15 << 3) & 112) | (i29 & 14) | 805306368 | (i29 & 57344), 484);
                if (z5) {
                    composerD.v(-77110054);
                    b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                } else {
                    composerD.v(-82073123);
                }
                composerD.t();
                if (d.P()) {
                    d.X();
                }
                r0Var2 = r0Var3;
                z4 = z5;
                j2 = j3;
                function6 = function16;
                function7 = function17;
                i14 = i28;
                z2Var2 = z2Var7;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                r0Var2 = r0Var;
                j2 = j;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        function4 = function2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                function5 = function3;
                if (composerD.R(function5)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (composerD.R(function0)) {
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
                    if (composerD.w(z2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        i9 = i;
                        if (composerD.z(i9)) {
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
                    i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                        if (composerD.A(j)) {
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
                if (composerD.g(z3, i4 & 1)) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.a;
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
                            iA = j.b.a();
                            i4 &= -3670017;
                        } else {
                            iA = i9;
                        }
                        if ((i3 & 128) != 0) {
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            i4 &= -29360129;
                        } else {
                            z2VarC = z2Var;
                        }
                        if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                            i4 = (-234881025) & i4;
                        } else {
                            r0VarW = r0Var;
                        }
                        if (i11 != 0) {
                            z5 = z2;
                            jI = androidx.compose.ui.graphics.i0.b.i();
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                        } else {
                            modifier3 = modifier2;
                            i15 = i4;
                            r0Var3 = r0VarW;
                            z5 = z2;
                            jI = j;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    if (k(p.a((m) objO, composerD, 6))) {
                        long j9 = jI;
                        androidx.compose.foundation.h.d(modifier3, j9, (x1) null, 2, (Object) null);
                        j3 = j9;
                    } else {
                        j3 = jI;
                    }
                    final int i210 = iA;
                    final z2 z2Var8 = z2VarC;
                    final Function2 function18 = function4;
                    final Function2 function19 = function5;
                    int i211 = i15 >> 12;
                    z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return s.l(function18, str, i210, z2Var8, function19, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i15 << 3) & 112) | (i211 & 14) | 805306368 | (i211 & 57344), 484);
                    if (z5) {
                        composerD.v(-77110054);
                        b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                    } else {
                        composerD.v(-82073123);
                    }
                    composerD.t();
                    if (d.P()) {
                        d.X();
                    }
                    r0Var2 = r0Var3;
                    z4 = z5;
                    j2 = j3;
                    function6 = function18;
                    function7 = function19;
                    i14 = i210;
                    z2Var2 = z2Var8;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i14 = i9;
                    r0Var2 = r0Var;
                    j2 = j;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: nj0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (composerD.z(i9)) {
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
                i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                    if (composerD.A(j)) {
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
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                if (k(p.a((m) objO, composerD, 6))) {
                    long j10 = jI;
                    androidx.compose.foundation.h.d(modifier3, j10, (x1) null, 2, (Object) null);
                    j3 = j10;
                } else {
                    j3 = jI;
                }
                final int i212 = iA;
                final z2 z2Var9 = z2VarC;
                final Function2 function110 = function4;
                final Function2 function111 = function5;
                int i213 = i15 >> 12;
                z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function110, str, i212, z2Var9, function111, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i15 << 3) & 112) | (i213 & 14) | 805306368 | (i213 & 57344), 484);
                if (z5) {
                    composerD.v(-77110054);
                    b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                } else {
                    composerD.v(-82073123);
                }
                composerD.t();
                if (d.P()) {
                    d.X();
                }
                r0Var2 = r0Var3;
                z4 = z5;
                j2 = j3;
                function6 = function110;
                function7 = function111;
                i14 = i212;
                z2Var2 = z2Var9;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                r0Var2 = r0Var;
                j2 = j;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function5 = function3;
        if ((i2 & 24576) == 0) {
            if (composerD.R(function0)) {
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
                if (composerD.w(z2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    i9 = i;
                    if (composerD.z(i9)) {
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
                i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                    if (composerD.A(j)) {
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
            if (composerD.g(z3, i4 & 1)) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.a;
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
                        iA = j.b.a();
                        i4 &= -3670017;
                    } else {
                        iA = i9;
                    }
                    if ((i3 & 128) != 0) {
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        i4 &= -29360129;
                    } else {
                        z2VarC = z2Var;
                    }
                    if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                        i4 = (-234881025) & i4;
                    } else {
                        r0VarW = r0Var;
                    }
                    if (i11 != 0) {
                        z5 = z2;
                        jI = androidx.compose.ui.graphics.i0.b.i();
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                    } else {
                        modifier3 = modifier2;
                        i15 = i4;
                        r0Var3 = r0VarW;
                        z5 = z2;
                        jI = j;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
                }
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                if (k(p.a((m) objO, composerD, 6))) {
                    long j11 = jI;
                    androidx.compose.foundation.h.d(modifier3, j11, (x1) null, 2, (Object) null);
                    j3 = j11;
                } else {
                    j3 = jI;
                }
                final int i214 = iA;
                final z2 z2Var10 = z2VarC;
                final Function2 function112 = function4;
                final Function2 function113 = function5;
                int i215 = i15 >> 12;
                z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.l(function112, str, i214, z2Var10, function113, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i15 << 3) & 112) | (i215 & 14) | 805306368 | (i215 & 57344), 484);
                if (z5) {
                    composerD.v(-77110054);
                    b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
                } else {
                    composerD.v(-82073123);
                }
                composerD.t();
                if (d.P()) {
                    d.X();
                }
                r0Var2 = r0Var3;
                z4 = z5;
                j2 = j3;
                function6 = function112;
                function7 = function113;
                i14 = i214;
                z2Var2 = z2Var10;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i14 = i9;
                r0Var2 = r0Var;
                j2 = j;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        z2 = z;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                i9 = i;
                if (composerD.z(i9)) {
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
            i4 |= ((i3 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
        }
        if ((i2 & 100663296) != 0) {
            i4 |= ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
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
                if (composerD.A(j)) {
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
        if (composerD.g(z3, i4 & 1)) {
            composerD.S();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.a;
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
                    iA = j.b.a();
                    i4 &= -3670017;
                } else {
                    iA = i9;
                }
                if ((i3 & 128) != 0) {
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    i4 &= -29360129;
                } else {
                    z2VarC = z2Var;
                }
                if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                    i4 = (-234881025) & i4;
                } else {
                    r0VarW = r0Var;
                }
                if (i11 != 0) {
                    z5 = z2;
                    jI = androidx.compose.ui.graphics.i0.b.i();
                    modifier3 = modifier2;
                    i15 = i4;
                    r0Var3 = r0VarW;
                } else {
                    modifier3 = modifier2;
                    i15 = i4;
                    r0Var3 = r0VarW;
                    z5 = z2;
                    jI = j;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.a;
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
                    iA = j.b.a();
                    i4 &= -3670017;
                } else {
                    iA = i9;
                }
                if ((i3 & 128) != 0) {
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    i4 &= -29360129;
                } else {
                    z2VarC = z2Var;
                }
                if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composerD, s0.r << 12, 13);
                    i4 = (-234881025) & i4;
                } else {
                    r0VarW = r0Var;
                }
                if (i11 != 0) {
                    z5 = z2;
                    jI = androidx.compose.ui.graphics.i0.b.i();
                    modifier3 = modifier2;
                    i15 = i4;
                    r0Var3 = r0VarW;
                } else {
                    modifier3 = modifier2;
                    i15 = i4;
                    r0Var3 = r0VarW;
                    z5 = z2;
                    jI = j;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1205407675, i15, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:104)");
            }
            objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            if (k(p.a((m) objO, composerD, 6))) {
                long j12 = jI;
                androidx.compose.foundation.h.d(modifier3, j12, (x1) null, 2, (Object) null);
                j3 = j12;
            } else {
                j3 = jI;
            }
            final int i216 = iA;
            final z2 z2Var11 = z2VarC;
            final Function2 function114 = function4;
            final Function2 function115 = function5;
            int i217 = i15 >> 12;
            z0.m(function0, modifier3, false, h.d(a.d.a.a()), r0Var3, (t0) null, (t) null, (r2) null, (m) null, v.e(-906094398, true, new Function3() { // from class: nj0.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.l(function114, str, i216, z2Var11, function115, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i15 << 3) & 112) | (i217 & 14) | 805306368 | (i217 & 57344), 484);
            if (z5) {
                composerD.v(-77110054);
                b6.c((Modifier) null, a.f.a.a(), 0L, composerD, 48, 5);
            } else {
                composerD.v(-82073123);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
            r0Var2 = r0Var3;
            z4 = z5;
            j2 = j3;
            function6 = function114;
            function7 = function115;
            i14 = i216;
            z2Var2 = z2Var11;
        } else {
            composerD.r();
            z2Var2 = z2Var;
            modifier3 = modifier2;
            function6 = function4;
            function7 = function5;
            z4 = z2;
            i14 = i9;
            r0Var2 = r0Var;
            j2 = j;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.m(modifier3, str, function6, function7, function0, z4, i14, z2Var2, r0Var2, j2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void j(Modifier modifier, final int i, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, final Function0<Unit> function0, boolean z, int i2, z2 z2Var, r0 r0Var, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        boolean z3;
        z2 z2Var2;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        boolean z4;
        final int i11;
        final r0 r0Var2;
        d3 d3VarF;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function2<? super Composer, ? super Integer, Unit> function9;
        boolean z5;
        int iA;
        z2 z2VarC;
        int i12;
        Composer composer2;
        r0 r0VarW;
        Modifier modifier4;
        Function2<? super Composer, ? super Integer, Unit> function10;
        int i13;
        Function2<? super Composer, ? super Integer, Unit> function11;
        int i14;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(1128029674);
        int i15 = i4 & 1;
        if (i15 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerD.changed(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerD.z(i) ? 32 : 16;
        }
        int i16 = i4 & 4;
        if (i16 == 0) {
            if ((i3 & 384) == 0) {
                function4 = function2;
                i5 |= composerD.R(function4) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function5 = function3;
                    if (composerD.R(function5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if (composerD.R(function0)) {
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
                        if (composerD.w(z2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            i10 = i2;
                            int i17 = composerD.z(i10) ? 1048576 : 524288;
                            i5 |= i17;
                        } else {
                            i10 = i2;
                        }
                        i5 |= i17;
                    } else {
                        i10 = i2;
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                    }
                    if ((i3 & 100663296) != 0) {
                        i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
                    }
                    if ((i5 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerD.g(z3, i5 & 1)) {
                        composerD.S();
                        if ((i3 & 1) != 0 || composerD.s()) {
                            if (i15 != 0) {
                                modifier3 = Modifier.a;
                            } else {
                                modifier3 = modifier2;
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
                                iA = j.b.a();
                            } else {
                                iA = i10;
                            }
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                                z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                            } else {
                                z2VarC = z2Var;
                            }
                            i12 = i5;
                            if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                                composer2 = composerD;
                                i5 = i12 & (-234881025);
                                modifier4 = modifier3;
                                r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                                i13 = iA;
                                function11 = function8;
                                z4 = z5;
                                z2Var2 = z2VarC;
                                function10 = function9;
                            } else {
                                composer2 = composerD;
                                r0VarW = r0Var;
                                modifier4 = modifier3;
                                function10 = function9;
                                i13 = iA;
                                function11 = function8;
                                z4 = z5;
                                z2Var2 = z2VarC;
                                i5 = i12;
                            }
                        } else {
                            composerD.r();
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                            }
                            if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                                i5 &= -234881025;
                            }
                            z2Var2 = z2Var;
                            modifier4 = modifier2;
                            function11 = function4;
                            function10 = function5;
                            z4 = z2;
                            i13 = i10;
                            r0VarW = r0Var;
                            composer2 = composerD;
                        }
                        composer2.J();
                        if (d.P()) {
                            d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                        }
                        composerD = composer2;
                        i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                        if (d.P()) {
                            d.X();
                        }
                        function7 = function10;
                        i11 = i13;
                        r0Var2 = r0VarW;
                        modifier2 = modifier4;
                        function6 = function11;
                    } else {
                        composerD.r();
                        z2Var2 = z2Var;
                        function6 = function4;
                        function7 = function5;
                        z4 = z2;
                        i11 = i10;
                        r0Var2 = r0Var;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier5 = modifier2;
                        final boolean z6 = z4;
                        final z2 z2Var3 = z2Var2;
                        d3VarF.a(new Function2() { // from class: nj0.p
                            public final Object invoke(Object obj, Object obj2) {
                                return s.n(modifier5, i, function6, function7, function0, z6, i11, z2Var3, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 196608;
                z2 = z;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (composerD.z(i10)) {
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
                    i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    }
                    composer2.J();
                    if (d.P()) {
                        d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    composerD = composer2;
                    i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                    if (d.P()) {
                        d.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    r0Var2 = r0VarW;
                    modifier2 = modifier4;
                    function6 = function11;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    r0Var2 = r0Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier6 = modifier2;
                    final boolean z7 = z4;
                    final z2 z2Var4 = z2Var2;
                    d3VarF.a(new Function2() { // from class: nj0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(modifier6, i, function6, function7, function0, z7, i11, z2Var4, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function5 = function3;
            if ((i3 & 24576) == 0) {
                if (composerD.R(function0)) {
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
                    if (composerD.w(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (composerD.z(i10)) {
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
                    i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    }
                    composer2.J();
                    if (d.P()) {
                        d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    composerD = composer2;
                    i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                    if (d.P()) {
                        d.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    r0Var2 = r0VarW;
                    modifier2 = modifier4;
                    function6 = function11;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    r0Var2 = r0Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier7 = modifier2;
                    final boolean z8 = z4;
                    final z2 z2Var5 = z2Var2;
                    d3VarF.a(new Function2() { // from class: nj0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(modifier7, i, function6, function7, function0, z8, i11, z2Var5, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            z2 = z;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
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
                i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                }
                composer2.J();
                if (d.P()) {
                    d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                composerD = composer2;
                i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                if (d.P()) {
                    d.X();
                }
                function7 = function10;
                i11 = i13;
                r0Var2 = r0VarW;
                modifier2 = modifier4;
                function6 = function11;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                r0Var2 = r0Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier8 = modifier2;
                final boolean z9 = z4;
                final z2 z2Var6 = z2Var2;
                d3VarF.a(new Function2() { // from class: nj0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(modifier8, i, function6, function7, function0, z9, i11, z2Var6, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        function4 = function2;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                function5 = function3;
                if (composerD.R(function5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if (composerD.R(function0)) {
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
                    if (composerD.w(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i10 = i2;
                        if (composerD.z(i10)) {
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
                    i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
                }
                if ((i5 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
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
                            iA = j.b.a();
                        } else {
                            iA = i10;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                            z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                        } else {
                            z2VarC = z2Var;
                        }
                        i12 = i5;
                        if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                            composer2 = composerD;
                            i5 = i12 & (-234881025);
                            modifier4 = modifier3;
                            r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            function10 = function9;
                        } else {
                            composer2 = composerD;
                            r0VarW = r0Var;
                            modifier4 = modifier3;
                            function10 = function9;
                            i13 = iA;
                            function11 = function8;
                            z4 = z5;
                            z2Var2 = z2VarC;
                            i5 = i12;
                        }
                    }
                    composer2.J();
                    if (d.P()) {
                        d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                    }
                    composerD = composer2;
                    i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                    if (d.P()) {
                        d.X();
                    }
                    function7 = function10;
                    i11 = i13;
                    r0Var2 = r0VarW;
                    modifier2 = modifier4;
                    function6 = function11;
                } else {
                    composerD.r();
                    z2Var2 = z2Var;
                    function6 = function4;
                    function7 = function5;
                    z4 = z2;
                    i11 = i10;
                    r0Var2 = r0Var;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier9 = modifier2;
                    final boolean z10 = z4;
                    final z2 z2Var7 = z2Var2;
                    d3VarF.a(new Function2() { // from class: nj0.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.n(modifier9, i, function6, function7, function0, z10, i11, z2Var7, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            z2 = z;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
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
                i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                }
                composer2.J();
                if (d.P()) {
                    d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                composerD = composer2;
                i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                if (d.P()) {
                    d.X();
                }
                function7 = function10;
                i11 = i13;
                r0Var2 = r0VarW;
                modifier2 = modifier4;
                function6 = function11;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                r0Var2 = r0Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier10 = modifier2;
                final boolean z11 = z4;
                final z2 z2Var8 = z2Var2;
                d3VarF.a(new Function2() { // from class: nj0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(modifier10, i, function6, function7, function0, z11, i11, z2Var8, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        function5 = function3;
        if ((i3 & 24576) == 0) {
            if (composerD.R(function0)) {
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
                if (composerD.w(z2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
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
                i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
            }
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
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
                        iA = j.b.a();
                    } else {
                        iA = i10;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                    } else {
                        z2VarC = z2Var;
                    }
                    i12 = i5;
                    if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                        composer2 = composerD;
                        i5 = i12 & (-234881025);
                        modifier4 = modifier3;
                        r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        function10 = function9;
                    } else {
                        composer2 = composerD;
                        r0VarW = r0Var;
                        modifier4 = modifier3;
                        function10 = function9;
                        i13 = iA;
                        function11 = function8;
                        z4 = z5;
                        z2Var2 = z2VarC;
                        i5 = i12;
                    }
                }
                composer2.J();
                if (d.P()) {
                    d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
                }
                composerD = composer2;
                i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
                if (d.P()) {
                    d.X();
                }
                function7 = function10;
                i11 = i13;
                r0Var2 = r0VarW;
                modifier2 = modifier4;
                function6 = function11;
            } else {
                composerD.r();
                z2Var2 = z2Var;
                function6 = function4;
                function7 = function5;
                z4 = z2;
                i11 = i10;
                r0Var2 = r0Var;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier11 = modifier2;
                final boolean z12 = z4;
                final z2 z2Var9 = z2Var2;
                d3VarF.a(new Function2() { // from class: nj0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(modifier11, i, function6, function7, function0, z12, i11, z2Var9, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        z2 = z;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                i10 = i2;
                if (composerD.z(i10)) {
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
            i5 |= ((i4 & 128) == 0 || !composerD.changed(z2Var)) ? 4194304 : 8388608;
        }
        if ((i3 & 100663296) != 0) {
            i5 |= ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0 || !composerD.changed(r0Var)) ? 33554432 : 67108864;
        }
        if ((i5 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i5 & 1)) {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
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
                    iA = j.b.a();
                } else {
                    iA = i10;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    z2VarC = z2Var;
                }
                i12 = i5;
                if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    composer2 = composerD;
                    i5 = i12 & (-234881025);
                    modifier4 = modifier3;
                    r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    z2Var2 = z2VarC;
                    function10 = function9;
                } else {
                    composer2 = composerD;
                    r0VarW = r0Var;
                    modifier4 = modifier3;
                    function10 = function9;
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    z2Var2 = z2VarC;
                    i5 = i12;
                }
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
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
                    iA = j.b.a();
                } else {
                    iA = i10;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    z2VarC = z2.c(u7.a.e(composerD, u7.b).y(), 0L, 0L, k3.d0.b.f(), (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777211, (Object) null);
                } else {
                    z2VarC = z2Var;
                }
                i12 = i5;
                if ((i4 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    composer2 = composerD;
                    i5 = i12 & (-234881025);
                    modifier4 = modifier3;
                    r0VarW = s0.a.w(0L, k.j(u7.a, composerD, u7.b).getCommon().getCtaButtonsText(), 0L, 0L, composer2, s0.r << 12, 13);
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    z2Var2 = z2VarC;
                    function10 = function9;
                } else {
                    composer2 = composerD;
                    r0VarW = r0Var;
                    modifier4 = modifier3;
                    function10 = function9;
                    i13 = iA;
                    function11 = function8;
                    z4 = z5;
                    z2Var2 = z2VarC;
                    i5 = i12;
                }
            }
            composer2.J();
            if (d.P()) {
                d.Y(1128029674, i5, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem (CardMenu.kt:78)");
            }
            composerD = composer2;
            i(modifier4, b3.h.a(i, composer2, (i5 >> 3) & 14), function11, function10, function0, z4, i13, z2Var2, r0VarW, 0L, composerD, 268435342 & i5, 512);
            if (d.P()) {
                d.X();
            }
            function7 = function10;
            i11 = i13;
            r0Var2 = r0VarW;
            modifier2 = modifier4;
            function6 = function11;
        } else {
            composerD.r();
            z2Var2 = z2Var;
            function6 = function4;
            function7 = function5;
            z4 = z2;
            i11 = i10;
            r0Var2 = r0Var;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier12 = modifier2;
            final boolean z13 = z4;
            final z2 z2Var10 = z2Var2;
            d3VarF.a(new Function2() { // from class: nj0.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.n(modifier12, i, function6, function7, function0, z13, i11, z2Var10, r0Var2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean k(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function2 function2, String str, int i, z2 z2Var, Function2 function3, e3 e3Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (d.P()) {
                d.Y(-906094398, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.CardMenuItem.<anonymous> (CardMenu.kt:113)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierN = o2.n(g3.h(aVar, 0.0f, 1, (Object) null), a.c.a.e());
            d0 d0VarB = b3.b(i.a.h(), e.a.i(), composer, 54);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierN);
            g.a aVar2 = g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            if (function2 == null) {
                composer.v(-1647777541);
            } else {
                composer.v(223940550);
                function2.invoke(composer, 0);
            }
            composer.t();
            af.g(str, f3Var.a(aVar, 1.0f, true), 0L, (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (r3.k) null, j.h(i), 0L, 0, false, 0, 0, (Function1) null, z2Var, composer, 0, 0, 130044);
            if (function3 == null) {
                composer.v(-1647633701);
            } else {
                composer.v(223945190);
                function3.invoke(composer, 0);
            }
            composer.t();
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Modifier modifier, String str, Function2 function2, Function2 function3, Function0 function0, boolean z, int i, z2 z2Var, r0 r0Var, long j, int i2, int i3, Composer composer, int i4) {
        i(modifier, str, function2, function3, function0, z, i, z2Var, r0Var, j, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Modifier modifier, int i, Function2 function2, Function2 function3, Function0 function0, boolean z, int i2, z2 z2Var, r0 r0Var, int i3, int i4, Composer composer, int i5) {
        j(modifier, i, function2, function3, function0, z, i2, z2Var, r0Var, composer, k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
