package p004i1;

import androidx.compose.foundation.layout.b4;
import androidx.compose.foundation.layout.c4;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import j1.a2;
import j1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.j0;
import m1.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import v1.v;
import x3.h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\"\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010#R\u0011\u0010&\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0011\u0010*\u001a\u00020'8G¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Li1/l0;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "modifier", "Lx3/h;", "width", "height", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Landroidx/compose/ui/e;FFLandroidx/compose/ui/graphics/x1;JLn1/m;II)V", "b", "F", "g", "()F", "Elevation", "getSheetPeekHeight-D9Ej5fM", "SheetPeekHeight", "d", "k", "SheetMaxWidth", "e", "i", "PositionalThreshold", "f", "l", "VelocityThreshold", "h", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "ExpandedShape", "(Ln1/m;I)J", "ContainerColor", "j", "ScrimColor", "Landroidx/compose/foundation/layout/u3;", "m", "(Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n1282#3,6:550\n113#4:556\n113#4:557\n113#4:558\n113#4:559\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n*L\n417#1:549\n420#1:550,6\n394#1:556\n397#1:557\n404#1:558\n406#1:559\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float SheetPeekHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float PositionalThreshold;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l0 f13562a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = o0.f17962a.f();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float SheetMaxWidth = h.h(640);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float VelocityThreshold = h.h(125);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f13569b;

        a(float f6, float f7) {
            this.f13568a = f6;
            this.f13569b = f7;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1039573072, i6, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:425)");
            }
            q.b(i3.t(e.INSTANCE, this.f13568a, this.f13569b), mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 56;
        SheetPeekHeight = h.h(f6);
        PositionalThreshold = h.h(f6);
    }

    private l0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, g0 g0Var) {
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(l0 l0Var, e eVar, float f6, float f7, x1 x1Var, long j6, int i6, int i7, m mVar, int i8) {
        l0Var.c(eVar, f6, f7, x1Var, j6, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0181  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0179  */
    public final void c(@Nullable e eVar, float f6, float f7, @Nullable x1 x1Var, long j6, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        float fE;
        int i9;
        float fD;
        int i10;
        x1 extraLarge;
        long jN;
        boolean z5;
        m mVar2;
        final e eVar3;
        final float f8;
        final float f9;
        final x1 x1Var2;
        final long j7;
        w3 w3VarC;
        final String strB;
        boolean zChanged;
        Object objN;
        m mVarA = mVar.A(-1364277227);
        int i11 = i7 & 1;
        if (i11 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        int i12 = i7 & 2;
        if (i12 == 0) {
            if ((i6 & 48) == 0) {
                fE = f6;
                i8 |= mVarA.u(fE) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    fD = f7;
                    if (mVarA.u(fD)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        extraLarge = x1Var;
                        int i13 = mVarA.changed(extraLarge) ? 2048 : 1024;
                        i8 |= i13;
                    } else {
                        extraLarge = x1Var;
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jN = j6;
                        int i14 = mVarA.x(jN) ? 16384 : 8192;
                        i8 |= i14;
                    } else {
                        jN = j6;
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0 || mVarA.p()) {
                        if (i11 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i12 != 0) {
                            fE = o0.f17962a.e();
                        }
                        if (i9 != 0) {
                            fD = o0.f17962a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                        }
                        if ((i7 & 16) != 0) {
                            jN = h2.n(o0.f17962a.c(), mVarA, 6);
                            i8 &= -57345;
                        }
                    } else {
                        mVarA.n();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        eVar3 = eVar2;
                    }
                    float f10 = fD;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                    }
                    a2.Companion companion = a2.INSTANCE;
                    strB = b2.b(a2.a(wa.m3c_bottom_sheet_drag_handle_description), mVarA, 0);
                    e eVarP = p2.p(eVar3, 0.0f, bd.f12298a, 1, null);
                    zChanged = mVarA.changed(strB);
                    objN = mVarA.N();
                    if (zChanged || objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.j0
                            public final Object invoke(Object obj) {
                                return l0.d(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    int i15 = i8 >> 6;
                    mVar2 = mVarA;
                    gf.c(u.f(eVarP, false, (Function1) objN, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f10), mVarA, 54), mVar2, (i15 & 112) | 12582912 | (i15 & 896), 120);
                    if (w.P()) {
                        w.X();
                    }
                    f8 = f10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    f8 = fD;
                }
                f9 = fE;
                x1Var2 = extraLarge;
                j7 = jN;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return l0.e(this.f13446a, eVar3, f9, f8, x1Var2, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            fD = f7;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    extraLarge = x1Var;
                    if (mVarA.changed(extraLarge)) {
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i12 != 0) {
                        fE = o0.f17962a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f17962a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = h2.n(o0.f17962a.c(), mVarA, 6);
                        i8 &= -57345;
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i12 != 0) {
                        fE = o0.f17962a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f17962a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = h2.n(o0.f17962a.c(), mVarA, 6);
                        i8 &= -57345;
                    }
                }
                float f11 = fD;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                }
                a2.Companion companion2 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_bottom_sheet_drag_handle_description), mVarA, 0);
                e eVarP2 = p2.p(eVar3, 0.0f, bd.f12298a, 1, null);
                zChanged = mVarA.changed(strB);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function1() { // from class: i1.j0
                        public final Object invoke(Object obj) {
                            return l0.d(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: i1.j0
                        public final Object invoke(Object obj) {
                            return l0.d(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                int i16 = i8 >> 6;
                mVar2 = mVarA;
                gf.c(u.f(eVarP2, false, (Function1) objN, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f11), mVarA, 54), mVar2, (i16 & 112) | 12582912 | (i16 & 896), 120);
                if (w.P()) {
                    w.X();
                }
                f8 = f11;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                f8 = fD;
            }
            f9 = fE;
            x1Var2 = extraLarge;
            j7 = jN;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return l0.e(this.f13446a, eVar3, f9, f8, x1Var2, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        fE = f6;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                fD = f7;
                if (mVarA.u(fD)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    extraLarge = x1Var;
                    if (mVarA.changed(extraLarge)) {
                    }
                    i8 |= i13;
                } else {
                    extraLarge = x1Var;
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i14;
                } else {
                    jN = j6;
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i12 != 0) {
                        fE = o0.f17962a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f17962a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = h2.n(o0.f17962a.c(), mVarA, 6);
                        i8 &= -57345;
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i12 != 0) {
                        fE = o0.f17962a.e();
                    }
                    if (i9 != 0) {
                        fD = o0.f17962a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                    }
                    if ((i7 & 16) != 0) {
                        jN = h2.n(o0.f17962a.c(), mVarA, 6);
                        i8 &= -57345;
                    }
                }
                float f12 = fD;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                }
                a2.Companion companion3 = a2.INSTANCE;
                strB = b2.b(a2.a(wa.m3c_bottom_sheet_drag_handle_description), mVarA, 0);
                e eVarP3 = p2.p(eVar3, 0.0f, bd.f12298a, 1, null);
                zChanged = mVarA.changed(strB);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function1() { // from class: i1.j0
                        public final Object invoke(Object obj) {
                            return l0.d(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: i1.j0
                        public final Object invoke(Object obj) {
                            return l0.d(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                int i17 = i8 >> 6;
                mVar2 = mVarA;
                gf.c(u.f(eVarP3, false, (Function1) objN, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f12), mVarA, 54), mVar2, (i17 & 112) | 12582912 | (i17 & 896), 120);
                if (w.P()) {
                    w.X();
                }
                f8 = f12;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                f8 = fD;
            }
            f9 = fE;
            x1Var2 = extraLarge;
            j7 = jN;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return l0.e(this.f13446a, eVar3, f9, f8, x1Var2, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        fD = f7;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                extraLarge = x1Var;
                if (mVarA.changed(extraLarge)) {
                }
                i8 |= i13;
            } else {
                extraLarge = x1Var;
            }
            i8 |= i13;
        } else {
            extraLarge = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jN = j6;
                if (mVarA.x(jN)) {
                }
                i8 |= i14;
            } else {
                jN = j6;
            }
            i8 |= i14;
        } else {
            jN = j6;
        }
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i12 != 0) {
                    fE = o0.f17962a.e();
                }
                if (i9 != 0) {
                    fD = o0.f17962a.d();
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                }
                if ((i7 & 16) != 0) {
                    jN = h2.n(o0.f17962a.c(), mVarA, 6);
                    i8 &= -57345;
                }
            } else {
                if (i11 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i12 != 0) {
                    fE = o0.f17962a.e();
                }
                if (i9 != 0) {
                    fD = o0.f17962a.d();
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    extraLarge = z7.f15373a.d(mVarA, 6).getExtraLarge();
                }
                if ((i7 & 16) != 0) {
                    jN = h2.n(o0.f17962a.c(), mVarA, 6);
                    i8 &= -57345;
                }
            }
            float f13 = fD;
            mVarA.H();
            if (w.P()) {
                w.Y(-1364277227, i8, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
            }
            a2.Companion companion4 = a2.INSTANCE;
            strB = b2.b(a2.a(wa.m3c_bottom_sheet_drag_handle_description), mVarA, 0);
            e eVarP4 = p2.p(eVar3, 0.0f, bd.f12298a, 1, null);
            zChanged = mVarA.changed(strB);
            objN = mVarA.N();
            if (zChanged) {
                objN = new Function1() { // from class: i1.j0
                    public final Object invoke(Object obj) {
                        return l0.d(strB, (g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: i1.j0
                    public final Object invoke(Object obj) {
                        return l0.d(strB, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i18 = i8 >> 6;
            mVar2 = mVarA;
            gf.c(u.f(eVarP4, false, (Function1) objN, 1, null), extraLarge, jN, 0L, 0.0f, 0.0f, null, v.e(-1039573072, true, new a(fE, f13), mVarA, 54), mVar2, (i18 & 112) | 12582912 | (i18 & 896), 120);
            if (w.P()) {
                w.X();
            }
            f8 = f13;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            f8 = fD;
        }
        f9 = fE;
        x1Var2 = extraLarge;
        j7 = jN;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.k0
                public final Object invoke(Object obj, Object obj2) {
                    return l0.e(this.f13446a, eVar3, f9, f8, x1Var2, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @JvmName(name = "getContainerColor")
    public final long f(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(433375448, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:383)");
        }
        long jN = h2.n(o0.f17962a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    public final float g() {
        return Elevation;
    }

    @JvmName(name = "getExpandedShape")
    @NotNull
    public final x1 h(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1683783414, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:379)");
        }
        x1 x1VarI = vc.i(o0.f17962a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    public final float i() {
        return PositionalThreshold;
    }

    @JvmName(name = "getScrimColor")
    public final long j(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2040719176, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:390)");
        }
        long jQ = i0.q(h2.n(j0.f17819a.a(), mVar, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (w.P()) {
            w.X();
        }
        return jQ;
    }

    public final float k() {
        return SheetMaxWidth;
    }

    public final float l() {
        return VelocityThreshold;
    }

    @JvmName(name = "getWindowInsets")
    @NotNull
    public final u3 m(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-511309409, i6, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:401)");
        }
        u3 u3VarE = c4.e(u3.INSTANCE, mVar, 6);
        b4.Companion companion = b4.INSTANCE;
        u3 u3VarI = x3.i(u3VarE, b4.l(companion.e(), companion.g()));
        if (w.P()) {
            w.X();
        }
        return u3VarI;
    }
}
