package p003jj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import g3.g0;
import g3.u;
import i1.jg;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.q;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.b;
import v1.v;
import x2.d0;
import z.d;
import z2.g;
import zj0.a;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a>\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00002\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "name", "", "timestamp", "", "showFooter", "wasRevised", "Landroidx/compose/ui/graphics/i0;", "color", "", "n", "(Ljava/lang/String;JZZJLn1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "contentDescription", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "content", "i", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", TextBundle.TEXT_ENTRY, "l", "(Ljava/lang/String;Landroidx/compose/ui/e;JLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInboundFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/InboundFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:122\n99#3,6:128\n106#3:164\n80#4,6:134\n87#4,3:149\n90#4,2:158\n94#4:163\n391#5,9:140\n400#5,3:160\n4360#6,6:152\n49#7:165\n1#8:166\n*S KotlinDebug\n*F\n+ 1 InboundFooter.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/InboundFooterKt\n*L\n40#1:116,6\n75#1:122,6\n72#1:128,6\n72#1:164\n72#1:134,6\n72#1:149,3\n72#1:158,2\n72#1:163\n72#1:140,9\n72#1:160,3\n72#1:152,6\n41#1:165\n*E\n"})
public final class o0 {
    private static final void i(e eVar, final String str, final Function3<? super f3, ? super m, ? super Integer, Unit> function3, m mVar, final int i, final int i2) {
        int i3;
        m mVarA = mVar.A(1627095245);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            if (i5 != 0) {
                str = null;
            }
            if (w.P()) {
                w.Y(1627095245, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterRow (InboundFooter.kt:70)");
            }
            e eVarH = i3.h(eVar, 0.0f, 1, (Object) null);
            boolean z = (i3 & 112) == 32;
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: jj0.k0
                    public final Object invoke(Object obj) {
                        return o0.j(str, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarE = u.e(eVarH, true, (Function1) objN);
            b2.e.a aVar = b2.e.a;
            int i6 = ((i3 << 3) & 7168) | 432;
            d0 d0VarB = c3.b(j.a.s(a.c.a.e(), aVar.k()), aVar.i(), mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            function3.invoke(g3.a, mVarA, Integer.valueOf(((i6 >> 6) & 112) | 6));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e eVar2 = eVar;
        final String str2 = str;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.k(eVar2, str2, function3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (str != null) {
            g3.d0.f0(g0Var, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(e eVar, String str, Function3 function3, int i, int i2, m mVar, int i3) {
        i(eVar, str, function3, mVar, b3.a(i | 1), i2);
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
    private static final void l(final String str, e eVar, long j, m mVar, final int i, final int i2) {
        int i3;
        e eVar2;
        long timestamp;
        boolean z;
        m mVar2;
        final e eVar3;
        final long j2;
        w3 w3VarC;
        e eVar4;
        long j3;
        e eVar5;
        m mVarA = mVar.A(-1886843211);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if ((i2 & 4) == 0) {
                    timestamp = j;
                    int i5 = mVarA.x(timestamp) ? 256 : 128;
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
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i4 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 4) != 0) {
                        timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                        i3 &= -897;
                    }
                    j3 = timestamp;
                    eVar5 = eVar4;
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    j3 = timestamp;
                    eVar5 = eVar2;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1886843211, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (InboundFooter.kt:88)");
                }
                mVar2 = mVarA;
                jg.j(str, eVar5, j3, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVarA, z7.b).g(), mVar2, i3 & 1022, 0, 131064);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                j2 = j3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                j2 = timestamp;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.m0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.m(str, eVar3, j2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if ((i2 & 4) == 0) {
                timestamp = j;
                if (mVarA.x(timestamp)) {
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
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 4) != 0) {
                    timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                    i3 &= -897;
                }
                j3 = timestamp;
                eVar5 = eVar4;
            } else {
                if (i4 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 4) != 0) {
                    timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                    i3 &= -897;
                }
                j3 = timestamp;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1886843211, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.FooterText (InboundFooter.kt:88)");
            }
            mVar2 = mVarA;
            jg.j(str, eVar5, j3, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVarA, z7.b).g(), mVar2, i3 & 1022, 0, 131064);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            j2 = j3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            j2 = timestamp;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.m0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.m(str, eVar3, j2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, e eVar, long j, int i, int i2, m mVar, int i3) {
        l(str, eVar, j, mVar, b3.a(i | 1), i2);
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
    public static final void n(@NotNull final String str, final long j, boolean z, boolean z2, long j2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final boolean z3;
        int i4;
        boolean z4;
        int i5;
        long timestamp;
        boolean z5;
        final boolean z6;
        final long j3;
        w3 w3VarC;
        int i6;
        final String strL;
        Object objN;
        String str2;
        Intrinsics.checkNotNullParameter(str, "name");
        m mVarA = mVar.A(-313834814);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.x(j) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i3 |= mVarA.t(z3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA.t(z4)) {
                        i5 = NewHope.SENDB_BYTES;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        timestamp = j2;
                        int i8 = mVarA.x(timestamp) ? 16384 : 8192;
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
                if (mVarA.e(z5, i3 & 1)) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if (i4 != 0) {
                            z4 = false;
                        }
                        if ((i2 & 16) != 0) {
                            timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                            i3 &= -57345;
                        }
                    } else {
                        mVarA.n();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                    }
                    z6 = z4;
                    boolean z7 = z3;
                    i6 = i3;
                    final long j4 = timestamp;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                    }
                    strL = yi0.c.a.l(j);
                    e.a aVar = e.a;
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function1() { // from class: jj0.g0
                            public final Object invoke(Object obj) {
                                return o0.o((e) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    e eVarP = q.p(aVar, z7, (Function1) objN);
                    if (z6) {
                        mVarA.s(691328798);
                        String str3 = strL + "}" + e3.h.a(ui0.h.p1, mVarA, 0);
                        mVarA.q();
                        str2 = str3;
                    } else {
                        mVarA.s(691430323);
                        mVarA.q();
                        str2 = strL;
                    }
                    b bVarE = v.e(-231968532, true, new Function3() { // from class: jj0.h0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return o0.p(str, j4, strL, z6, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54);
                    z3 = z7;
                    i(eVarP, str2, bVarE, mVarA, KyberEngine.KyberPolyBytes, 0);
                    if (w.P()) {
                        w.X();
                    }
                    j3 = j4;
                } else {
                    mVarA.n();
                    z6 = z4;
                    j3 = timestamp;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: jj0.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.s(str, j, z3, z6, j3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    timestamp = j2;
                    if (mVarA.x(timestamp)) {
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
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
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
                        timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                }
                z6 = z4;
                boolean z8 = z3;
                i6 = i3;
                final long j5 = timestamp;
                mVarA.H();
                if (w.P()) {
                    w.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                }
                strL = yi0.c.a.l(j);
                e.a aVar2 = e.a;
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = new Function1() { // from class: jj0.g0
                        public final Object invoke(Object obj) {
                            return o0.o((e) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                e eVarP2 = q.p(aVar2, z8, (Function1) objN);
                if (z6) {
                    mVarA.s(691328798);
                    String str4 = strL + "}" + e3.h.a(ui0.h.p1, mVarA, 0);
                    mVarA.q();
                    str2 = str4;
                } else {
                    mVarA.s(691430323);
                    mVarA.q();
                    str2 = strL;
                }
                b bVarE2 = v.e(-231968532, true, new Function3() { // from class: jj0.h0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o0.p(str, j5, strL, z6, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                z3 = z8;
                i(eVarP2, str2, bVarE2, mVarA, KyberEngine.KyberPolyBytes, 0);
                if (w.P()) {
                    w.X();
                }
                j3 = j5;
            } else {
                mVarA.n();
                z6 = z4;
                j3 = timestamp;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.s(str, j, z3, z6, j3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (mVarA.t(z4)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    timestamp = j2;
                    if (mVarA.x(timestamp)) {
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
            if (mVarA.e(z5, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if ((i2 & 16) != 0) {
                        timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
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
                        timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                        i3 &= -57345;
                    }
                }
                z6 = z4;
                boolean z9 = z3;
                i6 = i3;
                final long j6 = timestamp;
                mVarA.H();
                if (w.P()) {
                    w.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
                }
                strL = yi0.c.a.l(j);
                e.a aVar3 = e.a;
                objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = new Function1() { // from class: jj0.g0
                        public final Object invoke(Object obj) {
                            return o0.o((e) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                e eVarP3 = q.p(aVar3, z9, (Function1) objN);
                if (z6) {
                    mVarA.s(691328798);
                    String str5 = strL + "}" + e3.h.a(ui0.h.p1, mVarA, 0);
                    mVarA.q();
                    str2 = str5;
                } else {
                    mVarA.s(691430323);
                    mVarA.q();
                    str2 = strL;
                }
                b bVarE3 = v.e(-231968532, true, new Function3() { // from class: jj0.h0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return o0.p(str, j6, strL, z6, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                z3 = z9;
                i(eVarP3, str2, bVarE3, mVarA, KyberEngine.KyberPolyBytes, 0);
                if (w.P()) {
                    w.X();
                }
                j3 = j6;
            } else {
                mVarA.n();
                z6 = z4;
                j3 = timestamp;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: jj0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.s(str, j, z3, z6, j3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                timestamp = j2;
                if (mVarA.x(timestamp)) {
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
        if (mVarA.e(z5, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    z3 = true;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if ((i2 & 16) != 0) {
                    timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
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
                    timestamp = k.j(z7.a, mVarA, z7.b).getChatFeed().getTimestamp();
                    i3 &= -57345;
                }
            }
            z6 = z4;
            boolean z10 = z3;
            i6 = i3;
            final long j7 = timestamp;
            mVarA.H();
            if (w.P()) {
                w.Y(-313834814, i6, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter (InboundFooter.kt:36)");
            }
            strL = yi0.c.a.l(j);
            e.a aVar4 = e.a;
            objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: jj0.g0
                    public final Object invoke(Object obj) {
                        return o0.o((e) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarP4 = q.p(aVar4, z10, (Function1) objN);
            if (z6) {
                mVarA.s(691328798);
                String str6 = strL + "}" + e3.h.a(ui0.h.p1, mVarA, 0);
                mVarA.q();
                str2 = str6;
            } else {
                mVarA.s(691430323);
                mVarA.q();
                str2 = strL;
            }
            b bVarE4 = v.e(-231968532, true, new Function3() { // from class: jj0.h0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o0.p(str, j7, strL, z6, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            z3 = z10;
            i(eVarP4, str2, bVarE4, mVarA, KyberEngine.KyberPolyBytes, 0);
            if (w.P()) {
                w.X();
            }
            j3 = j7;
        } else {
            mVarA.n();
            z6 = z4;
            j3 = timestamp;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.s(str, j, z3, z6, j3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e o(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "$this$visible");
        return p2.r(e.a, x3.h.h(a.b.a.c() + a.c.a.f()), 0.0f, 0.0f, 0.0f, 14, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, final long j, String str2, boolean z, f3 f3Var, m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$FooterRow");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-231968532, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous> (InboundFooter.kt:49)");
            }
            l(str, null, j, mVar, 0, 2);
            l(e3.h.a(ui0.h.E0, mVar, 0), null, j, mVar, 0, 2);
            l(str2, null, j, mVar, 0, 2);
            d.f(f3Var, z, (e) null, wi0.e.a.i(500, 1000), androidx.compose.animation.j.a.a(), (String) null, v.e(37321668, true, new Function3() { // from class: jj0.j0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return o0.q(j, (z.e) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, (i2 & 14) | 1572864, 18);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(final long j, z.e eVar, m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (w.P()) {
            w.Y(37321668, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous>.<anonymous> (InboundFooter.kt:57)");
        }
        i(null, null, v.e(-1550972434, true, new Function3() { // from class: jj0.n0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o0.r(j, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
            }
        }, mVar, 54), mVar, KyberEngine.KyberPolyBytes, 3);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(long j, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$FooterRow");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1550972434, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.InboundFooter.<anonymous>.<anonymous>.<anonymous> (InboundFooter.kt:58)");
            }
            l(e3.h.a(ui0.h.E0, mVar, 0), null, j, mVar, 0, 2);
            l(e3.h.a(ui0.h.p1, mVar, 0), null, j, mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, long j, boolean z, boolean z2, long j2, int i, int i2, m mVar, int i3) {
        n(str, j, z, z2, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
