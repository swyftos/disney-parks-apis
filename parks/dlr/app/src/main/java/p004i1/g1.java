package p004i1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\\\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aP\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Li1/b1;", "colors", "Li1/d1;", "elevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;Li1/b1;Li1/d1;Landroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "e", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;Li1/b1;Li1/d1;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n*L\n148#1:848,6\n*E\n"})
public final class g1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,847:1\n87#2:848\n83#2,10:849\n94#2:889\n79#3,6:859\n86#3,3:874\n89#3,2:883\n93#3:888\n347#4,9:865\n356#4,3:885\n4206#5,6:877\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n*L\n96#1:848\n96#1:849,10\n96#1:889\n96#1:859,6\n96#1:874,3\n96#1:883,2\n96#1:888\n96#1:865,9\n96#1:885,3\n96#1:877,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f13420a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f13420a = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-97109725, i6, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:95)");
            }
            Function3<f0, m, Integer, Unit> function3 = this.f13420a;
            e.Companion companion = e.INSTANCE;
            d0 d0VarA = c0.a(j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, companion);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            function3.invoke(g0.f3571a, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0140  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void c(@Nullable e eVar, @Nullable x1 x1Var, @Nullable b1 b1Var, @Nullable d1 d1Var, @Nullable BorderStroke borderStroke, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        x1 x1Var2;
        b1 b1Var2;
        d1 d1VarC;
        BorderStroke borderStroke2;
        int i9;
        boolean z5;
        final e eVar3;
        final x1 x1Var3;
        final b1 b1Var3;
        final d1 d1Var2;
        final BorderStroke borderStroke3;
        w3 w3VarC;
        e eVar4;
        x1 x1VarI;
        b1 b1VarA;
        boolean z6;
        e eVar5;
        d1 d1Var3;
        BorderStroke borderStroke4;
        x1 x1Var4;
        m mVarA = mVar.A(1359693790);
        int i10 = i7 & 1;
        if (i10 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                x1Var2 = x1Var;
                int i11 = mVarA.changed(x1Var2) ? 32 : 16;
                i8 |= i11;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i11;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                b1Var2 = b1Var;
                int i12 = mVarA.changed(b1Var2) ? 256 : 128;
                i8 |= i12;
            } else {
                b1Var2 = b1Var;
            }
            i8 |= i12;
        } else {
            b1Var2 = b1Var;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                d1VarC = d1Var;
                int i13 = mVarA.changed(d1VarC) ? 2048 : 1024;
                i8 |= i13;
            } else {
                d1VarC = d1Var;
            }
            i8 |= i13;
        } else {
            d1VarC = d1Var;
        }
        int i14 = i7 & 16;
        if (i14 == 0) {
            if ((i6 & 24576) == 0) {
                borderStroke2 = borderStroke;
                i8 |= mVarA.changed(borderStroke2) ? 16384 : 8192;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i10 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 2) != 0) {
                        x1VarI = c1.f12852a.i(mVarA, 6);
                        i8 &= -113;
                    } else {
                        x1VarI = x1Var2;
                    }
                    if ((i7 & 4) != 0) {
                        b1VarA = c1.f12852a.a(mVarA, 6);
                        i8 &= -897;
                    } else {
                        b1VarA = b1Var2;
                    }
                    if ((i7 & 8) != 0) {
                        z6 = true;
                        d1VarC = c1.f12852a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                        i8 &= -7169;
                    } else {
                        z6 = true;
                    }
                    d1 d1Var4 = d1VarC;
                    eVar5 = eVar4;
                    d1Var3 = d1Var4;
                    if (i14 != 0) {
                        x1Var4 = x1VarI;
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                        x1Var4 = x1VarI;
                    }
                } else {
                    mVarA.n();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    d1Var3 = d1VarC;
                    borderStroke4 = borderStroke2;
                    eVar5 = eVar2;
                    x1Var4 = x1Var2;
                    b1VarA = b1Var2;
                    z6 = true;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1359693790, i8, -1, "androidx.compose.material3.Card (Card.kt:86)");
                }
                gf.c(eVar5, x1Var4, b1VarA.a(z6), b1VarA.b(z6), 0.0f, d1Var3.f(z6, null, mVarA, ((i8 >> 3) & 896) | 54).getValue().getValue(), borderStroke4, v.e(-97109725, z6, new a(function3), mVarA, 54), mVarA, (i8 & 14) | 12582912 | (i8 & 112) | (3670016 & (i8 << 6)), 16);
                mVarA = mVarA;
                if (w.P()) {
                    w.X();
                }
                b1Var3 = b1VarA;
                x1Var3 = x1Var4;
                borderStroke3 = borderStroke4;
                d1Var2 = d1Var3;
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                b1Var3 = b1Var2;
                d1Var2 = d1VarC;
                borderStroke3 = borderStroke;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return g1.d(eVar3, x1Var3, b1Var3, d1Var2, borderStroke3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        borderStroke2 = borderStroke;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.P(function3)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i8 |= i9;
        }
        if ((74899 & i8) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    x1VarI = c1.f12852a.i(mVarA, 6);
                    i8 &= -113;
                } else {
                    x1VarI = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    b1VarA = c1.f12852a.a(mVarA, 6);
                    i8 &= -897;
                } else {
                    b1VarA = b1Var2;
                }
                if ((i7 & 8) != 0) {
                    z6 = true;
                    d1VarC = c1.f12852a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                    i8 &= -7169;
                } else {
                    z6 = true;
                }
                d1 d1Var5 = d1VarC;
                eVar5 = eVar4;
                d1Var3 = d1Var5;
                if (i14 != 0) {
                    x1Var4 = x1VarI;
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                    x1Var4 = x1VarI;
                }
            } else {
                if (i10 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    x1VarI = c1.f12852a.i(mVarA, 6);
                    i8 &= -113;
                } else {
                    x1VarI = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    b1VarA = c1.f12852a.a(mVarA, 6);
                    i8 &= -897;
                } else {
                    b1VarA = b1Var2;
                }
                if ((i7 & 8) != 0) {
                    z6 = true;
                    d1VarC = c1.f12852a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                    i8 &= -7169;
                } else {
                    z6 = true;
                }
                d1 d1Var6 = d1VarC;
                eVar5 = eVar4;
                d1Var3 = d1Var6;
                if (i14 != 0) {
                    x1Var4 = x1VarI;
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                    x1Var4 = x1VarI;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1359693790, i8, -1, "androidx.compose.material3.Card (Card.kt:86)");
            }
            gf.c(eVar5, x1Var4, b1VarA.a(z6), b1VarA.b(z6), 0.0f, d1Var3.f(z6, null, mVarA, ((i8 >> 3) & 896) | 54).getValue().getValue(), borderStroke4, v.e(-97109725, z6, new a(function3), mVarA, 54), mVarA, (i8 & 14) | 12582912 | (i8 & 112) | (3670016 & (i8 << 6)), 16);
            mVarA = mVarA;
            if (w.P()) {
                w.X();
            }
            b1Var3 = b1VarA;
            x1Var3 = x1Var4;
            borderStroke3 = borderStroke4;
            d1Var2 = d1Var3;
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            x1Var3 = x1Var2;
            b1Var3 = b1Var2;
            d1Var2 = d1VarC;
            borderStroke3 = borderStroke;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.e1
                public final Object invoke(Object obj, Object obj2) {
                    return g1.d(eVar3, x1Var3, b1Var3, d1Var2, borderStroke3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(e eVar, x1 x1Var, b1 b1Var, d1 d1Var, BorderStroke borderStroke, Function3 function3, int i6, int i7, m mVar, int i8) {
        c(eVar, x1Var, b1Var, d1Var, borderStroke, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014d  */
    /* JADX WARN: Code duplicated, block: B:103:0x015b  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    public static final void e(@Nullable e eVar, @Nullable x1 x1Var, @Nullable b1 b1Var, @Nullable d1 d1Var, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        x1 x1Var2;
        b1 b1Var2;
        d1 d1Var2;
        boolean z5;
        m mVar2;
        final e eVar3;
        final x1 x1Var3;
        final b1 b1Var3;
        final d1 d1Var3;
        w3 w3VarC;
        e eVar4;
        x1 x1VarH;
        b1 b1VarD;
        m mVar3;
        x1 x1Var4;
        b1 b1Var4;
        d1 d1VarE;
        e eVar5;
        m mVarA = mVar.A(-1464672362);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                x1Var2 = x1Var;
                int i10 = mVarA.changed(x1Var2) ? 32 : 16;
                i8 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i10;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                b1Var2 = b1Var;
                int i11 = mVarA.changed(b1Var2) ? 256 : 128;
                i8 |= i11;
            } else {
                b1Var2 = b1Var;
            }
            i8 |= i11;
        } else {
            b1Var2 = b1Var;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                d1Var2 = d1Var;
                int i12 = mVarA.changed(d1Var2) ? 2048 : 1024;
                i8 |= i12;
            } else {
                d1Var2 = d1Var;
            }
            i8 |= i12;
        } else {
            d1Var2 = d1Var;
        }
        if ((i7 & 16) == 0) {
            if ((i6 & 24576) == 0) {
                i8 |= mVarA.P(function3) ? 16384 : 8192;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i9 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 2) != 0) {
                        x1VarH = c1.f12852a.h(mVarA, 6);
                        i8 &= -113;
                    } else {
                        x1VarH = x1Var2;
                    }
                    if ((i7 & 4) != 0) {
                        b1VarD = c1.f12852a.d(mVarA, 6);
                        i8 &= -897;
                    } else {
                        b1VarD = b1Var2;
                    }
                    if ((i7 & 8) != 0) {
                        mVar3 = mVarA;
                        i8 &= -7169;
                        eVar5 = eVar4;
                        x1Var4 = x1VarH;
                        b1Var4 = b1VarD;
                        d1VarE = c1.f12852a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVar3, 1572864, 63);
                    } else {
                        mVar3 = mVarA;
                        x1Var4 = x1VarH;
                        b1Var4 = b1VarD;
                        d1VarE = d1Var2;
                        eVar5 = eVar4;
                    }
                } else {
                    mVarA.n();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    x1Var4 = x1Var2;
                    b1Var4 = b1Var2;
                    d1VarE = d1Var2;
                    mVar3 = mVarA;
                    eVar5 = eVar2;
                }
                mVar3.H();
                if (w.P()) {
                    w.Y(-1464672362, i8, -1, "androidx.compose.material3.ElevatedCard (Card.kt:197)");
                }
                m mVar4 = mVar3;
                c(eVar5, x1Var4, b1Var4, d1VarE, null, function3, mVar4, (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 << 3) & 458752), 0);
                mVar2 = mVar4;
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                x1Var3 = x1Var4;
                b1Var3 = b1Var4;
                d1Var3 = d1VarE;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                b1Var3 = b1Var2;
                d1Var3 = d1Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.f1
                    public final Object invoke(Object obj, Object obj2) {
                        return g1.f(eVar3, x1Var3, b1Var3, d1Var3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    x1VarH = c1.f12852a.h(mVarA, 6);
                    i8 &= -113;
                } else {
                    x1VarH = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    b1VarD = c1.f12852a.d(mVarA, 6);
                    i8 &= -897;
                } else {
                    b1VarD = b1Var2;
                }
                if ((i7 & 8) != 0) {
                    mVar3 = mVarA;
                    i8 &= -7169;
                    eVar5 = eVar4;
                    x1Var4 = x1VarH;
                    b1Var4 = b1VarD;
                    d1VarE = c1.f12852a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVar3, 1572864, 63);
                } else {
                    mVar3 = mVarA;
                    x1Var4 = x1VarH;
                    b1Var4 = b1VarD;
                    d1VarE = d1Var2;
                    eVar5 = eVar4;
                }
            } else {
                if (i9 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    x1VarH = c1.f12852a.h(mVarA, 6);
                    i8 &= -113;
                } else {
                    x1VarH = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    b1VarD = c1.f12852a.d(mVarA, 6);
                    i8 &= -897;
                } else {
                    b1VarD = b1Var2;
                }
                if ((i7 & 8) != 0) {
                    mVar3 = mVarA;
                    i8 &= -7169;
                    eVar5 = eVar4;
                    x1Var4 = x1VarH;
                    b1Var4 = b1VarD;
                    d1VarE = c1.f12852a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVar3, 1572864, 63);
                } else {
                    mVar3 = mVarA;
                    x1Var4 = x1VarH;
                    b1Var4 = b1VarD;
                    d1VarE = d1Var2;
                    eVar5 = eVar4;
                }
            }
            mVar3.H();
            if (w.P()) {
                w.Y(-1464672362, i8, -1, "androidx.compose.material3.ElevatedCard (Card.kt:197)");
            }
            m mVar5 = mVar3;
            c(eVar5, x1Var4, b1Var4, d1VarE, null, function3, mVar5, (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 << 3) & 458752), 0);
            mVar2 = mVar5;
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            x1Var3 = x1Var4;
            b1Var3 = b1Var4;
            d1Var3 = d1VarE;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            x1Var3 = x1Var2;
            b1Var3 = b1Var2;
            d1Var3 = d1Var2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.f1
                public final Object invoke(Object obj, Object obj2) {
                    return g1.f(eVar3, x1Var3, b1Var3, d1Var3, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, x1 x1Var, b1 b1Var, d1 d1Var, Function3 function3, int i6, int i7, m mVar, int i8) {
        e(eVar, x1Var, b1Var, d1Var, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
