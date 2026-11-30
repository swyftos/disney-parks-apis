package p003zj0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import b3.h;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import d3.u;
import g1.af;
import g1.u7;
import i2.q;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import pk0.a;
import pk0.k;
import r3.j;
import s1.b;
import s1.v;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a>\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00002\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "name", "", "timestamp", "", "showFooter", "wasRevised", "Landroidx/compose/ui/graphics/i0;", "color", "", "n", "(Ljava/lang/String;JZZJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "contentDescription", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "content", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "text", "l", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInboundFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/InboundFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:122\n99#3,6:128\n106#3:164\n80#4,6:134\n87#4,3:149\n90#4,2:158\n94#4:163\n391#5,9:140\n400#5,3:160\n4360#6,6:152\n49#7:165\n1#8:166\n*S KotlinDebug\n*F\n+ 1 InboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/InboundFooterKt\n*L\n40#1:116,6\n75#1:122,6\n72#1:128,6\n72#1:164\n72#1:134,6\n72#1:149,3\n72#1:158,2\n72#1:163\n72#1:140,9\n72#1:160,3\n72#1:152,6\n41#1:165\n*E\n"})
public final class o0 {
    private static final void i(Modifier modifier, final String str, final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerD = composer.D(1627095245);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (i5 != 0) {
                str = null;
            }
            if (d.P()) {
                d.Y(1627095245, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterRow (InboundFooter.kt:70)");
            }
            Modifier modifierH = g3.h(modifier, 0.0f, 1, (Object) null);
            boolean z = (i3 & 112) == 32;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: zj0.k0
                    public final Object invoke(Object obj) {
                        return o0.j(str, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(modifierH, true, (Function1) objO);
            e.a aVar = e.a;
            int i6 = ((i3 << 3) & 7168) | 432;
            d0 d0VarB = b3.b(i.a.s(a.c.a.e(), aVar.k()), aVar.i(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierE);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar2.f());
            function3.invoke(f3.a, composerD, Integer.valueOf(((i6 >> 6) & 112) | 6));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        final String str2 = str;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.k(modifier2, str2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str != null) {
            d3.d0.d0(f0Var, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, String str, Function3 function3, int i, int i2, Composer composer, int i3) {
        i(modifier, str, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    private static final void l(final String str, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        long timestamp;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final long j2;
        d3 d3VarF;
        Modifier modifier4;
        long j3;
        Modifier modifier5;
        Composer composerD = composer.D(-1886843211);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    timestamp = j;
                    int i5 = composerD.A(timestamp) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                    i3 |= i5;
                } else {
                    timestamp = j;
                }
                i3 |= i5;
            } else {
                timestamp = j;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i4 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                        i3 &= -897;
                    }
                    j3 = timestamp;
                    modifier5 = modifier4;
                } else {
                    composerD.r();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    j3 = timestamp;
                    modifier5 = modifier2;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(-1886843211, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (InboundFooter.kt:88)");
                }
                composer2 = composerD;
                af.g(str, modifier5, j3, (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composerD, u7.b).e(), composer2, i3 & 1022, 0, 131064);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                j2 = j3;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j2 = timestamp;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.m0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.m(str, modifier3, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                timestamp = j;
                if (composerD.A(timestamp)) {
                }
                i3 |= i5;
            } else {
                timestamp = j;
            }
            i3 |= i5;
        } else {
            timestamp = j;
        }
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                    i3 &= -897;
                }
                j3 = timestamp;
                modifier5 = modifier4;
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                    i3 &= -897;
                }
                j3 = timestamp;
                modifier5 = modifier4;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1886843211, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (InboundFooter.kt:88)");
            }
            composer2 = composerD;
            af.g(str, modifier5, j3, (i3) null, 0L, (y) null, (k3.d0) null, (l) null, 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composerD, u7.b).e(), composer2, i3 & 1022, 0, 131064);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
            j2 = j3;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            j2 = timestamp;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.m0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.m(str, modifier3, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, Modifier modifier, long j, int i, int i2, Composer composer, int i3) {
        l(str, modifier, j, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0153  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0103, please report this as an issue */
    public static final void n(final String str, final long j, boolean z, boolean z2, long j2, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z3;
        int i4;
        boolean z4;
        int i5;
        long timestamp;
        boolean z5;
        final boolean z6;
        final long j3;
        d3 d3VarF;
        int i6;
        final String strL;
        Object objO;
        String str2;
        Intrinsics.checkNotNullParameter(str, "name");
        Composer composerD = composer.D(-313834814);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.A(j) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerD.w(z4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        timestamp = j2;
                        int i8 = composerD.A(timestamp) ? 16384 : 8192;
                        i3 |= i8;
                    } else {
                        timestamp = j2;
                    }
                    i3 |= i8;
                } else {
                    timestamp = j2;
                }
                if ((i3 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerD.g(z5, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if (i4 != 0) {
                            z4 = false;
                        }
                        if ((i2 & 16) != 0) {
                            timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                            i3 &= -57345;
                        }
                    } else {
                        composerD.r();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                    }
                    z6 = z4;
                    boolean z7 = z3;
                    i6 = i3;
                    final long j4 = timestamp;
                    composerD.J();
                    if (d.P()) {
                        d.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                    }
                    strL = oj0.c.a.l(j);
                    Modifier.a aVar = Modifier.a;
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: zj0.g0
                            public final Object invoke(Object obj) {
                                return o0.o((Modifier) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierP = q.p(aVar, z7, (Function1) objO);
                    if (z6) {
                        composerD.v(691328798);
                        String str3 = strL + "}" + h.a(kj0.h.p1, composerD, 0);
                        composerD.t();
                        str2 = str3;
                    } else {
                        composerD.v(691430323);
                        composerD.t();
                        str2 = strL;
                    }
                    b bVarE = v.e(-231968532, true, new Function3() { // from class: zj0.h0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return o0.p(str, j4, strL, z6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54);
                    z3 = z7;
                    i(modifierP, str2, bVarE, composerD, 384, 0);
                    if (d.P()) {
                        d.X();
                    }
                    j3 = j4;
                } else {
                    composerD.r();
                    z6 = z4;
                    j3 = timestamp;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: zj0.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.s(str, j, z3, z6, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    timestamp = j2;
                    if (composerD.A(timestamp)) {
                    }
                    i3 |= i8;
                } else {
                    timestamp = j2;
                }
                i3 |= i8;
            } else {
                timestamp = j2;
            }
            if ((i3 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                }
                z6 = z4;
                boolean z8 = z3;
                i6 = i3;
                final long j5 = timestamp;
                composerD.J();
                if (d.P()) {
                    d.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                }
                strL = oj0.c.a.l(j);
                Modifier.a aVar2 = Modifier.a;
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: zj0.g0
                        public final Object invoke(Object obj) {
                            return o0.o((Modifier) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierP2 = q.p(aVar2, z8, (Function1) objO);
                if (z6) {
                    composerD.v(691328798);
                    String str4 = strL + "}" + h.a(kj0.h.p1, composerD, 0);
                    composerD.t();
                    str2 = str4;
                } else {
                    composerD.v(691430323);
                    composerD.t();
                    str2 = strL;
                }
                b bVarE2 = v.e(-231968532, true, new Function3() { // from class: zj0.h0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o0.p(str, j5, strL, z6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54);
                z3 = z8;
                i(modifierP2, str2, bVarE2, composerD, 384, 0);
                if (d.P()) {
                    d.X();
                }
                j3 = j5;
            } else {
                composerD.r();
                z6 = z4;
                j3 = timestamp;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.s(str, j, z3, z6, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerD.w(z4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    timestamp = j2;
                    if (composerD.A(timestamp)) {
                    }
                    i3 |= i8;
                } else {
                    timestamp = j2;
                }
                i3 |= i8;
            } else {
                timestamp = j2;
            }
            if ((i3 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                } else {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                }
                z6 = z4;
                boolean z9 = z3;
                i6 = i3;
                final long j6 = timestamp;
                composerD.J();
                if (d.P()) {
                    d.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                }
                strL = oj0.c.a.l(j);
                Modifier.a aVar3 = Modifier.a;
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: zj0.g0
                        public final Object invoke(Object obj) {
                            return o0.o((Modifier) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierP3 = q.p(aVar3, z9, (Function1) objO);
                if (z6) {
                    composerD.v(691328798);
                    String str5 = strL + "}" + h.a(kj0.h.p1, composerD, 0);
                    composerD.t();
                    str2 = str5;
                } else {
                    composerD.v(691430323);
                    composerD.t();
                    str2 = strL;
                }
                b bVarE3 = v.e(-231968532, true, new Function3() { // from class: zj0.h0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o0.p(str, j6, strL, z6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54);
                z3 = z9;
                i(modifierP3, str2, bVarE3, composerD, 384, 0);
                if (d.P()) {
                    d.X();
                }
                j3 = j6;
            } else {
                composerD.r();
                z6 = z4;
                j3 = timestamp;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zj0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.s(str, j, z3, z6, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                timestamp = j2;
                if (composerD.A(timestamp)) {
                }
                i3 |= i8;
            } else {
                timestamp = j2;
            }
            i3 |= i8;
        } else {
            timestamp = j2;
        }
        if ((i3 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerD.g(z5, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if ((i2 & 16) != 0) {
                    timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                    i3 &= -57345;
                }
            } else {
                if (i7 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if ((i2 & 16) != 0) {
                    timestamp = k.j(u7.a, composerD, u7.b).getChatFeed().getTimestamp();
                    i3 &= -57345;
                }
            }
            z6 = z4;
            boolean z10 = z3;
            i6 = i3;
            final long j7 = timestamp;
            composerD.J();
            if (d.P()) {
                d.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
            }
            strL = oj0.c.a.l(j);
            Modifier.a aVar4 = Modifier.a;
            objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: zj0.g0
                    public final Object invoke(Object obj) {
                        return o0.o((Modifier) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierP4 = q.p(aVar4, z10, (Function1) objO);
            if (z6) {
                composerD.v(691328798);
                String str6 = strL + "}" + h.a(kj0.h.p1, composerD, 0);
                composerD.t();
                str2 = str6;
            } else {
                composerD.v(691430323);
                composerD.t();
                str2 = strL;
            }
            b bVarE4 = v.e(-231968532, true, new Function3() { // from class: zj0.h0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o0.p(str, j7, strL, z6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54);
            z3 = z10;
            i(modifierP4, str2, bVarE4, composerD, 384, 0);
            if (d.P()) {
                d.X();
            }
            j3 = j7;
        } else {
            composerD.r();
            z6 = z4;
            j3 = timestamp;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zj0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.s(str, j, z3, z6, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier o(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "$this$visible");
        return o2.r(Modifier.a, u3.h.h(a.b.a.c() + a.c.a.f()), 0.0f, 0.0f, 0.0f, 14, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, final long j, String str2, boolean z, e3 e3Var, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(e3Var, "$this$FooterRow");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(e3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-231968532, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous> (InboundFooter.kt:49)");
            }
            l(str, null, j, composer, 0, 2);
            l(h.a(kj0.h.E0, composer, 0), null, j, composer, 0, 2);
            l(str2, null, j, composer, 0, 2);
            y.d.e(e3Var, z, (Modifier) null, mj0.e.a.i(500, 1000), androidx.compose.animation.j.a.a(), (String) null, v.e(37321668, true, new Function3() { // from class: zj0.j0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o0.q(j, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, (i2 & 14) | 1572864, 18);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(final long j, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(37321668, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous>.<anonymous> (InboundFooter.kt:57)");
        }
        i(null, null, v.e(-1550972434, true, new Function3() { // from class: zj0.n0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o0.r(j, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 384, 3);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(long j, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$FooterRow");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1550972434, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous>.<anonymous>.<anonymous> (InboundFooter.kt:58)");
            }
            l(h.a(kj0.h.E0, composer, 0), null, j, composer, 0, 2);
            l(h.a(kj0.h.p1, composer, 0), null, j, composer, 0, 2);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, long j, boolean z, boolean z2, long j2, int i, int i2, Composer composer, int i3) {
        n(str, j, z, z2, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
