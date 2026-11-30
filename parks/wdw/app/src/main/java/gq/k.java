package gq;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import i1.f9;
import i1.gd;
import i1.o9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ak\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "dragHandle", "Landroidx/compose/ui/graphics/i0;", "scrimColor", "containerColor", "Ln1/b2;", "", "sheetVisibility", "onDismiss", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLn1/b2;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnBHalfStackDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnBHalfStackDialog.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnBHalfStackDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,55:1\n1282#2,6:56\n1282#2,6:62\n1282#2,6:105\n87#3:68\n84#3,9:69\n94#3:114\n80#4,6:78\n87#4,3:93\n90#4,2:102\n94#4:113\n391#5,9:84\n400#5:104\n401#5,2:111\n4360#6,6:96\n*S KotlinDebug\n*F\n+ 1 FnBHalfStackDialog.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/dialog/FnBHalfStackDialogKt\n*L\n29#1:56,6\n30#1:62,6\n46#1:105,6\n35#1:68\n35#1:69,9\n35#1:114\n35#1:78,6\n35#1:93,3\n35#1:102,2\n35#1:113\n35#1:84,9\n35#1:104\n35#1:111,2\n35#1:96,6\n*E\n"})
public final class k {
    /* JADX WARN: Code duplicated, block: B:101:0x013c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0148  */
    /* JADX WARN: Code duplicated, block: B:105:0x0153  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:111:0x019c  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x01db  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x020b  */
    /* JADX WARN: Code duplicated, block: B:126:0x020d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0216  */
    /* JADX WARN: Code duplicated, block: B:130:0x0219  */
    /* JADX WARN: Code duplicated, block: B:133:0x0223  */
    /* JADX WARN: Code duplicated, block: B:135:0x022b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0274  */
    /* JADX WARN: Code duplicated, block: B:141:0x0285  */
    /* JADX WARN: Code duplicated, block: B:143:0x0291  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x012b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0138  */
    public static final void e(@Nullable androidx.compose.ui.e eVar, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable Function2<? super n1.m, ? super Integer, Unit> function3, long j, long j2, @Nullable b2<Boolean> b2Var, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function2<? super n1.m, ? super Integer, Unit> function4;
        int i4;
        int i5;
        int i6;
        long j3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        n1.m mVar2;
        final Function0<Unit> function1;
        final androidx.compose.ui.e eVar3;
        final Function2<? super n1.m, ? super Integer, Unit> function5;
        final long j4;
        final long j5;
        final b2<Boolean> b2Var2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function2<? super n1.m, ? super Integer, Unit> function2B;
        long jD;
        long jK;
        final Function0<Unit> function6;
        gd gdVarT;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN;
        Object objN2;
        Object objN3;
        Intrinsics.checkNotNullParameter(function2, "content");
        n1.m mVarA2 = mVar.A(136311111);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function2) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 384) == 0) {
                function4 = function3;
                i3 |= mVarA2.P(function4) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA2.x(j)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        j3 = j2;
                        if (mVarA2.x(j3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (mVarA2.changed(b2Var)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA2.P(function0)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            function2B = b.INSTANCE.b();
                        } else {
                            function2B = function4;
                        }
                        if (i4 != 0) {
                            jD = n3.a.D();
                        } else {
                            jD = j;
                        }
                        if (i6 != 0) {
                            jK = i0.b.k();
                        } else {
                            jK = j3;
                        }
                        if (i8 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                                mVarA2.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                        } else {
                            b2Var2 = b2Var;
                        }
                        if (i10 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: gq.g
                                    public final Object invoke() {
                                        return k.f();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function6 = (Function0) objN2;
                        } else {
                            function6 = function0;
                        }
                        if (w.P()) {
                            w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                        }
                        gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                        androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                        d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarH);
                        z2.g.a aVar = z2.g.k0;
                        function0A = aVar.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarA, aVar.e());
                        z4.b(mVarA, i0VarF, aVar.g());
                        function2B2 = aVar.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B2);
                        }
                        z4.b(mVarA, eVarE, aVar.f());
                        g0 g0Var = g0.a;
                        if (((Boolean) b2Var2.getValue()).booleanValue()) {
                            mVarA2.s(309184707);
                            if ((458752 & i3) == 131072) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((i3 & 3670016) == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z2 | z3;
                            objN = mVarA2.N();
                            if (z4 || objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: gq.h
                                    public final Object invoke() {
                                        return k.g(b2Var2, function6);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                            mVar2 = mVarA2;
                        } else {
                            mVar2 = mVarA2;
                            mVar2.s(307644689);
                        }
                        mVar2.q();
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        function1 = function6;
                        eVar3 = eVar4;
                        j4 = jK;
                        j5 = jD;
                        function5 = function2B;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        function1 = function0;
                        eVar3 = eVar2;
                        function5 = function4;
                        j4 = j3;
                        j5 = j;
                        b2Var2 = b2Var;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: gq.j
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                j3 = j2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.changed(b2Var)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function0)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        function2B = b.INSTANCE.b();
                    } else {
                        function2B = function4;
                    }
                    if (i4 != 0) {
                        jD = n3.a.D();
                    } else {
                        jD = j;
                    }
                    if (i6 != 0) {
                        jK = i0.b.k();
                    } else {
                        jK = j3;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                            mVarA2.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                    } else {
                        b2Var2 = b2Var;
                    }
                    if (i10 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: gq.g
                                public final Object invoke() {
                                    return k.f();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    } else {
                        function6 = function0;
                    }
                    if (w.P()) {
                        w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                    }
                    gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                    androidx.compose.ui.e eVarH2 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarH2);
                    z2.g.a aVar2 = z2.g.k0;
                    function0A = aVar2.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA2, aVar2.e());
                    z4.b(mVarA, i0VarF2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    }
                    z4.b(mVarA, eVarE2, aVar2.f());
                    g0 g0Var2 = g0.a;
                    if (((Boolean) b2Var2.getValue()).booleanValue()) {
                        mVarA2.s(309184707);
                        if ((458752 & i3) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objN = mVarA2.N();
                        if (z4) {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                        mVar2 = mVarA2;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.s(307644689);
                    }
                    mVar2.q();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    function1 = function6;
                    eVar3 = eVar4;
                    j4 = jK;
                    j5 = jD;
                    function5 = function2B;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    function1 = function0;
                    eVar3 = eVar2;
                    function5 = function4;
                    j4 = j3;
                    j5 = j;
                    b2Var2 = b2Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.j
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    j3 = j2;
                    if (mVarA2.x(j3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.changed(b2Var)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function0)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        function2B = b.INSTANCE.b();
                    } else {
                        function2B = function4;
                    }
                    if (i4 != 0) {
                        jD = n3.a.D();
                    } else {
                        jD = j;
                    }
                    if (i6 != 0) {
                        jK = i0.b.k();
                    } else {
                        jK = j3;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                            mVarA2.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                    } else {
                        b2Var2 = b2Var;
                    }
                    if (i10 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: gq.g
                                public final Object invoke() {
                                    return k.f();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    } else {
                        function6 = function0;
                    }
                    if (w.P()) {
                        w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                    }
                    gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                    androidx.compose.ui.e eVarH3 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    d0 d0VarA3 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarH3);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA3, aVar3.e());
                    z4.b(mVarA, i0VarF3, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    }
                    z4.b(mVarA, eVarE3, aVar3.f());
                    g0 g0Var3 = g0.a;
                    if (((Boolean) b2Var2.getValue()).booleanValue()) {
                        mVarA2.s(309184707);
                        if ((458752 & i3) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objN = mVarA2.N();
                        if (z4) {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                        mVar2 = mVarA2;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.s(307644689);
                    }
                    mVar2.q();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    function1 = function6;
                    eVar3 = eVar4;
                    j4 = jK;
                    j5 = jD;
                    function5 = function2B;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    function1 = function0;
                    eVar3 = eVar2;
                    function5 = function4;
                    j4 = j3;
                    j5 = j;
                    b2Var2 = b2Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.j
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            j3 = j2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.changed(b2Var)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function0)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    function2B = b.INSTANCE.b();
                } else {
                    function2B = function4;
                }
                if (i4 != 0) {
                    jD = n3.a.D();
                } else {
                    jD = j;
                }
                if (i6 != 0) {
                    jK = i0.b.k();
                } else {
                    jK = j3;
                }
                if (i8 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA2.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                } else {
                    b2Var2 = b2Var;
                }
                if (i10 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: gq.g
                            public final Object invoke() {
                                return k.f();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                } else {
                    function6 = function0;
                }
                if (w.P()) {
                    w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                }
                gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                androidx.compose.ui.e eVarH4 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                d0 d0VarA4 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarH4);
                z2.g.a aVar4 = z2.g.k0;
                function0A = aVar4.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA4, aVar4.e());
                z4.b(mVarA, i0VarF4, aVar4.g());
                function2B2 = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                }
                z4.b(mVarA, eVarE4, aVar4.f());
                g0 g0Var4 = g0.a;
                if (((Boolean) b2Var2.getValue()).booleanValue()) {
                    mVarA2.s(309184707);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                    mVar2 = mVarA2;
                } else {
                    mVar2 = mVarA2;
                    mVar2.s(307644689);
                }
                mVar2.q();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                function1 = function6;
                eVar3 = eVar4;
                j4 = jK;
                j5 = jD;
                function5 = function2B;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                function1 = function0;
                eVar3 = eVar2;
                function5 = function4;
                j4 = j3;
                j5 = j;
                b2Var2 = b2Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.j
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function3;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                if (mVarA2.x(j)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    j3 = j2;
                    if (mVarA2.x(j3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (mVarA2.changed(b2Var)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function0)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        function2B = b.INSTANCE.b();
                    } else {
                        function2B = function4;
                    }
                    if (i4 != 0) {
                        jD = n3.a.D();
                    } else {
                        jD = j;
                    }
                    if (i6 != 0) {
                        jK = i0.b.k();
                    } else {
                        jK = j3;
                    }
                    if (i8 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                            mVarA2.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                    } else {
                        b2Var2 = b2Var;
                    }
                    if (i10 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: gq.g
                                public final Object invoke() {
                                    return k.f();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    } else {
                        function6 = function0;
                    }
                    if (w.P()) {
                        w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                    }
                    gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                    androidx.compose.ui.e eVarH5 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    d0 d0VarA5 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarH5);
                    z2.g.a aVar5 = z2.g.k0;
                    function0A = aVar5.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA5, aVar5.e());
                    z4.b(mVarA, i0VarF5, aVar5.g());
                    function2B2 = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B2);
                    }
                    z4.b(mVarA, eVarE5, aVar5.f());
                    g0 g0Var5 = g0.a;
                    if (((Boolean) b2Var2.getValue()).booleanValue()) {
                        mVarA2.s(309184707);
                        if ((458752 & i3) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 3670016) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objN = mVarA2.N();
                        if (z4) {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function0() { // from class: gq.h
                                public final Object invoke() {
                                    return k.g(b2Var2, function6);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                        mVar2 = mVarA2;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.s(307644689);
                    }
                    mVar2.q();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    function1 = function6;
                    eVar3 = eVar4;
                    j4 = jK;
                    j5 = jD;
                    function5 = function2B;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    function1 = function0;
                    eVar3 = eVar2;
                    function5 = function4;
                    j4 = j3;
                    j5 = j;
                    b2Var2 = b2Var;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: gq.j
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            j3 = j2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.changed(b2Var)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function0)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    function2B = b.INSTANCE.b();
                } else {
                    function2B = function4;
                }
                if (i4 != 0) {
                    jD = n3.a.D();
                } else {
                    jD = j;
                }
                if (i6 != 0) {
                    jK = i0.b.k();
                } else {
                    jK = j3;
                }
                if (i8 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA2.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                } else {
                    b2Var2 = b2Var;
                }
                if (i10 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: gq.g
                            public final Object invoke() {
                                return k.f();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                } else {
                    function6 = function0;
                }
                if (w.P()) {
                    w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                }
                gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                androidx.compose.ui.e eVarH6 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                d0 d0VarA6 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarH6);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA6, aVar6.e());
                z4.b(mVarA, i0VarF6, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                }
                z4.b(mVarA, eVarE6, aVar6.f());
                g0 g0Var6 = g0.a;
                if (((Boolean) b2Var2.getValue()).booleanValue()) {
                    mVarA2.s(309184707);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                    mVar2 = mVarA2;
                } else {
                    mVar2 = mVarA2;
                    mVar2.s(307644689);
                }
                mVar2.q();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                function1 = function6;
                eVar3 = eVar4;
                j4 = jK;
                j5 = jD;
                function5 = function2B;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                function1 = function0;
                eVar3 = eVar2;
                function5 = function4;
                j4 = j3;
                j5 = j;
                b2Var2 = b2Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.j
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                j3 = j2;
                if (mVarA2.x(j3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (mVarA2.changed(b2Var)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function0)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    function2B = b.INSTANCE.b();
                } else {
                    function2B = function4;
                }
                if (i4 != 0) {
                    jD = n3.a.D();
                } else {
                    jD = j;
                }
                if (i6 != 0) {
                    jK = i0.b.k();
                } else {
                    jK = j3;
                }
                if (i8 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                        mVarA2.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                } else {
                    b2Var2 = b2Var;
                }
                if (i10 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: gq.g
                            public final Object invoke() {
                                return k.f();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                } else {
                    function6 = function0;
                }
                if (w.P()) {
                    w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
                }
                gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
                androidx.compose.ui.e eVarH7 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                d0 d0VarA7 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarH7);
                z2.g.a aVar7 = z2.g.k0;
                function0A = aVar7.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA7, aVar7.e());
                z4.b(mVarA, i0VarF7, aVar7.g());
                function2B2 = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B2);
                }
                z4.b(mVarA, eVarE7, aVar7.f());
                g0 g0Var7 = g0.a;
                if (((Boolean) b2Var2.getValue()).booleanValue()) {
                    mVarA2.s(309184707);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 3670016) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objN = mVarA2.N();
                    if (z4) {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function0() { // from class: gq.h
                            public final Object invoke() {
                                return k.g(b2Var2, function6);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                    mVar2 = mVarA2;
                } else {
                    mVar2 = mVarA2;
                    mVar2.s(307644689);
                }
                mVar2.q();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                function1 = function6;
                eVar3 = eVar4;
                j4 = jK;
                j5 = jD;
                function5 = function2B;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                function1 = function0;
                eVar3 = eVar2;
                function5 = function4;
                j4 = j3;
                j5 = j;
                b2Var2 = b2Var;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: gq.j
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        j3 = j2;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (mVarA2.changed(b2Var)) {
                i9 = 131072;
            } else {
                i9 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i3 |= i9;
        }
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (mVarA2.P(function0)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i12 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i13 != 0) {
                function2B = b.INSTANCE.b();
            } else {
                function2B = function4;
            }
            if (i4 != 0) {
                jD = n3.a.D();
            } else {
                jD = j;
            }
            if (i6 != 0) {
                jK = i0.b.k();
            } else {
                jK = j3;
            }
            if (i8 != 0) {
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                    mVarA2.G(objN3);
                }
                b2Var2 = (b2) objN3;
            } else {
                b2Var2 = b2Var;
            }
            if (i10 != 0) {
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: gq.g
                        public final Object invoke() {
                            return k.f();
                        }
                    };
                    mVarA2.G(objN2);
                }
                function6 = (Function0) objN2;
            } else {
                function6 = function0;
            }
            if (w.P()) {
                w.Y(136311111, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog (FnBHalfStackDialog.kt:30)");
            }
            gdVarT = f9.T(false, (Function1) null, mVarA2, 6, 2);
            androidx.compose.ui.e eVarH8 = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            d0 d0VarA8 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarH8);
            z2.g.a aVar8 = z2.g.k0;
            function0A = aVar8.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA8, aVar8.e());
            z4.b(mVarA, i0VarF8, aVar8.g());
            function2B2 = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B2);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B2);
            }
            z4.b(mVarA, eVarE8, aVar8.f());
            g0 g0Var8 = g0.a;
            if (((Boolean) b2Var2.getValue()).booleanValue()) {
                mVarA2.s(309184707);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objN = mVarA2.N();
                if (z4) {
                    objN = new Function0() { // from class: gq.h
                        public final Object invoke() {
                            return k.g(b2Var2, function6);
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function0() { // from class: gq.h
                        public final Object invoke() {
                            return k.g(b2Var2, function6);
                        }
                    };
                    mVarA2.G(objN);
                }
                f9.s((Function0) objN, eVar4, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, jD, function2B, (Function2) null, (o9) null, v.e(-117399880, true, new Function3() { // from class: gq.i
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return k.h(function2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), mVarA2, ((i3 << 3) & 112) | ((i3 << 6) & 3670016) | ((i3 << 18) & 1879048192), ((i3 >> 6) & 14) | 3072, 6584);
                mVar2 = mVarA2;
            } else {
                mVar2 = mVarA2;
                mVar2.s(307644689);
            }
            mVar2.q();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            function1 = function6;
            eVar3 = eVar4;
            j4 = jK;
            j5 = jD;
            function5 = function2B;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            function1 = function0;
            eVar3 = eVar2;
            function5 = function4;
            j4 = j3;
            j5 = j;
            b2Var2 = b2Var;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: gq.j
                public final Object invoke(Object obj, Object obj2) {
                    return k.i(eVar3, function2, function5, j5, j4, b2Var2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(b2 b2Var, Function0 function0) {
        b2Var.setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheet");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-117399880, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.FnBHalfStackDialog.<anonymous>.<anonymous> (FnBHalfStackDialog.kt:49)");
            }
            function2.invoke(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, Function2 function2, Function2 function3, long j, long j2, b2 b2Var, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        e(eVar, function2, function3, j, j2, b2Var, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
