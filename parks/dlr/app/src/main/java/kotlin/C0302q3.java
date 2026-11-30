package kotlin;

import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import f0.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.j;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: renamed from: c1.q3, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "Lf0/m;", "interactionSource", "content", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lx3/h;", "a", "F", "RippleRadius", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material/IconButtonKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,127:1\n70#2:128\n68#2,8:129\n77#2:168\n70#2:169\n68#2,8:170\n77#2:209\n79#3,6:137\n86#3,3:152\n89#3,2:161\n93#3:167\n79#3,6:178\n86#3,3:193\n89#3,2:202\n93#3:208\n347#4,9:143\n356#4:163\n357#4,2:165\n347#4,9:184\n356#4:204\n357#4,2:206\n4206#5,6:155\n4206#5,6:196\n75#6:164\n75#6:205\n113#7:210\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material/IconButtonKt\n*L\n62#1:128\n62#1:129,8\n62#1:168\n106#1:169\n106#1:170,8\n106#1:209\n62#1:137,6\n62#1:152,3\n62#1:161,2\n62#1:167\n106#1:178,6\n106#1:193,3\n106#1:202,2\n106#1:208\n62#1:143,9\n62#1:163\n62#1:165,2\n106#1:184,9\n106#1:204\n106#1:206,2\n62#1:155,6\n106#1:196,6\n75#1:164\n120#1:205\n126#1:210\n*E\n"})
public final class C0302q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9711a = h.h(24);

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:0x0117  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b6  */
    public static final void b(@NotNull final Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable m mVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar2, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        e eVar2;
        int i9;
        boolean z6;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z7;
        final e eVar3;
        final boolean z8;
        final m mVar3;
        w3 w3VarC;
        e eVar4;
        boolean z9;
        m mVar4;
        int iA;
        Function0<g> function0A;
        p008n1.m mVarA;
        Function2<g, Integer, Unit> function2B;
        float fB;
        p008n1.m mVarA2 = mVar2.A(1316660641);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (mVarA2.P(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i14 = i7 & 2;
        if (i14 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (mVarA2.changed(mVar)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 16) != 0) {
                        i8 |= 24576;
                    } else if ((i6 & 24576) == 0) {
                        if (mVarA2.P(function2)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i11 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (w.P()) {
                            w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                        }
                        e eVarF = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                        d0 d0VarI = q.i(b2.e.INSTANCE.e(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        i0 i0VarF = mVarA2.f();
                        e eVarE = c.e(mVarA2, eVarF);
                        g.Companion companion = g.INSTANCE;
                        function0A = companion.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI, companion.e());
                        z4.b(mVarA, i0VarF, companion.g());
                        function2B = companion.b();
                        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, companion.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                        if (z9) {
                            mVarA2.s(-1874697310);
                            fB = ((Number) mVarA2.l(u0.c())).floatValue();
                        } else {
                            mVarA2.s(-1874696477);
                            fB = s0.f9796a.b(mVarA2, 6);
                        }
                        mVarA2.q();
                        h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        mVar3 = mVar4;
                        z8 = z9;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.p3
                            public final Object invoke(Object obj, Object obj2) {
                                return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                    }
                    e eVarF2 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                    d0 d0VarI2 = q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF2 = mVarA2.f();
                    e eVarE2 = c.e(mVarA2, eVarF2);
                    g.Companion companion2 = g.INSTANCE;
                    function0A = companion2.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI2, companion2.e());
                    z4.b(mVarA, i0VarF2, companion2.g());
                    function2B = companion2.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE2, companion2.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                    if (z9) {
                        mVarA2.s(-1874697310);
                        fB = ((Number) mVarA2.l(u0.c())).floatValue();
                    } else {
                        mVarA2.s(-1874696477);
                        fB = s0.f9796a.b(mVarA2, 6);
                    }
                    mVarA2.q();
                    h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                    }
                    e eVarF3 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                    d0 d0VarI3 = q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF3 = mVarA2.f();
                    e eVarE3 = c.e(mVarA2, eVarF3);
                    g.Companion companion3 = g.INSTANCE;
                    function0A = companion3.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI3, companion3.e());
                    z4.b(mVarA, i0VarF3, companion3.g());
                    function2B = companion3.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, companion3.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                    if (z9) {
                        mVarA2.s(-1874697310);
                        fB = ((Number) mVarA2.l(u0.c())).floatValue();
                    } else {
                        mVarA2.s(-1874696477);
                        fB = s0.f9796a.b(mVarA2, 6);
                    }
                    mVarA2.q();
                    h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i14 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i11 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                }
                e eVarF4 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                d0 d0VarI4 = q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF4 = mVarA2.f();
                e eVarE4 = c.e(mVarA2, eVarF4);
                g.Companion companion4 = g.INSTANCE;
                function0A = companion4.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI4, companion4.e());
                z4.b(mVarA, i0VarF4, companion4.g());
                function2B = companion4.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE4, companion4.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                if (z9) {
                    mVarA2.s(-1874697310);
                    fB = ((Number) mVarA2.l(u0.c())).floatValue();
                } else {
                    mVarA2.s(-1874696477);
                    fB = s0.f9796a.b(mVarA2, 6);
                }
                mVarA2.q();
                h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z8 = z6;
                mVar3 = mVar;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA2.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i11 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (w.P()) {
                        w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                    }
                    e eVarF5 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                    d0 d0VarI5 = q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF5 = mVarA2.f();
                    e eVarE5 = c.e(mVarA2, eVarF5);
                    g.Companion companion5 = g.INSTANCE;
                    function0A = companion5.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI5, companion5.e());
                    z4.b(mVarA, i0VarF5, companion5.g());
                    function2B = companion5.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, companion5.f());
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                    if (z9) {
                        mVarA2.s(-1874697310);
                        fB = ((Number) mVarA2.l(u0.c())).floatValue();
                    } else {
                        mVarA2.s(-1874696477);
                        fB = s0.f9796a.b(mVarA2, 6);
                    }
                    mVarA2.q();
                    h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                    mVar3 = mVar4;
                    z8 = z9;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    mVar3 = mVar;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p3
                        public final Object invoke(Object obj, Object obj2) {
                            return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i14 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i11 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                }
                e eVarF6 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                d0 d0VarI6 = q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF6 = mVarA2.f();
                e eVarE6 = c.e(mVarA2, eVarF6);
                g.Companion companion6 = g.INSTANCE;
                function0A = companion6.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI6, companion6.e());
                z4.b(mVarA, i0VarF6, companion6.g());
                function2B = companion6.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE6, companion6.f());
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                if (z9) {
                    mVarA2.s(-1874697310);
                    fB = ((Number) mVarA2.l(u0.c())).floatValue();
                } else {
                    mVarA2.s(-1874696477);
                    fB = s0.f9796a.b(mVarA2, 6);
                }
                mVarA2.q();
                h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z8 = z6;
                mVar3 = mVar;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                if (mVarA2.changed(mVar)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i14 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i11 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (w.P()) {
                    w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                }
                e eVarF7 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
                d0 d0VarI7 = q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF7 = mVarA2.f();
                e eVarE7 = c.e(mVarA2, eVarF7);
                g.Companion companion7 = g.INSTANCE;
                function0A = companion7.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI7, companion7.e());
                z4.b(mVarA, i0VarF7, companion7.g());
                function2B = companion7.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE7, companion7.f());
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                if (z9) {
                    mVarA2.s(-1874697310);
                    fB = ((Number) mVarA2.l(u0.c())).floatValue();
                } else {
                    mVarA2.s(-1874696477);
                    fB = s0.f9796a.b(mVarA2, 6);
                }
                mVarA2.q();
                h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
                mVar3 = mVar4;
                z8 = z9;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z8 = z6;
                mVar3 = mVar;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA2.P(function2)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i8 |= i13;
        }
        if ((i8 & 9363) != 9362) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA2.e(z7, i8 & 1)) {
            if (i14 != 0) {
                eVar4 = e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                z9 = true;
            } else {
                z9 = z6;
            }
            if (i11 != 0) {
                mVar4 = null;
            } else {
                mVar4 = mVar;
            }
            if (w.P()) {
                w.Y(1316660641, i8, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
            }
            e eVarF8 = z.f(w3.e(eVar4), mVar4, g6.h(false, f9711a, 0L, 4, null), z9, null, j.j(j.INSTANCE.a()), function1, 8, null);
            d0 d0VarI8 = q.i(b2.e.INSTANCE.e(), false);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF8 = mVarA2.f();
            e eVarE8 = c.e(mVarA2, eVarF8);
            g.Companion companion8 = g.INSTANCE;
            function0A = companion8.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI8, companion8.e());
            z4.b(mVarA, i0VarF8, companion8.g());
            function2B = companion8.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE8, companion8.f());
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
            if (z9) {
                mVarA2.s(-1874697310);
                fB = ((Number) mVarA2.l(u0.c())).floatValue();
            } else {
                mVarA2.s(-1874696477);
                fB = s0.f9796a.b(mVarA2, 6);
            }
            mVarA2.q();
            h0.c(u0.c().d(Float.valueOf(fB)), function2, mVarA2, ((i8 >> 9) & 112) | x2.f19849i);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
            mVar3 = mVar4;
            z8 = z9;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            z8 = z6;
            mVar3 = mVar;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.p3
                public final Object invoke(Object obj, Object obj2) {
                    return C0302q3.c(function0, eVar3, z8, mVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function0 function0, e eVar, boolean z5, m mVar, Function2 function2, int i6, int i7, p008n1.m mVar2, int i8) {
        b(function0, eVar, z5, mVar, function2, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
