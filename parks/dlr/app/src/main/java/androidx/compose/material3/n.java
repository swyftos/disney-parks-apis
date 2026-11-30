package androidx.compose.material3;

import a0.l1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.material3.n;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import m1.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.bb;
import p004i1.hf;
import p004i1.jf;
import p004i1.r2;
import p004i1.s9;
import p004i1.vc;
import p004i1.w7;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001ai\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001d\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017\"\u0014\u0010!\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "thumbContent", "enabled", "Li1/hf;", "colors", "Lf0/m;", "interactionSource", "c", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;ZLi1/hf;Lf0/m;Ln1/m;II)V", "Lf0/k;", "Landroidx/compose/ui/graphics/x1;", "thumbShape", "e", "(Landroidx/compose/ui/e;ZZLi1/hf;Lkotlin/jvm/functions/Function2;Lf0/k;Landroidx/compose/ui/graphics/x1;Ln1/m;I)V", "Lx3/h;", "a", "F", "k", "()F", "ThumbDiameter", "b", "l", "UncheckedThumbDiameter", "SwitchWidth", "d", "SwitchHeight", "ThumbPadding", "La0/l1;", "", "f", "La0/l1;", "SnapSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n1282#2,6:632\n70#3:638\n67#3,9:639\n70#3:676\n68#3,8:677\n77#3:715\n77#3:719\n79#4,6:648\n86#4,3:663\n89#4,2:672\n79#4,6:685\n86#4,3:700\n89#4,2:709\n93#4:714\n93#4:718\n347#5,9:654\n356#5:674\n347#5,9:691\n356#5,3:711\n357#5,2:716\n4206#6,6:666\n4206#6,6:703\n60#7:675\n52#7,9:720\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n*L\n101#1:632,6\n149#1:638\n149#1:639,9\n154#1:676\n154#1:677,8\n154#1:715\n149#1:719\n149#1:648,6\n149#1:663,3\n149#1:672,2\n154#1:685,6\n154#1:700,3\n154#1:709,2\n154#1:714\n149#1:718\n149#1:654,9\n149#1:674\n154#1:691,9\n154#1:711,3\n149#1:716,2\n149#1:666,6\n154#1:703,6\n168#1:675\n629#1:720,9\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f4770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f4771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f4772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final l1<Float> f4773f;

    static {
        u0 u0Var = u0.f18796a;
        float fP = u0Var.p();
        f4768a = fP;
        f4769b = u0Var.z();
        f4770c = u0Var.w();
        float fT = u0Var.t();
        f4771d = fT;
        f4772e = x3.h.h(x3.h.h(fT - fP) / 2);
        f4773f = new l1<>(0, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x013c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0147  */
    /* JADX WARN: Code duplicated, block: B:113:0x0159  */
    /* JADX WARN: Code duplicated, block: B:115:0x0167  */
    /* JADX WARN: Code duplicated, block: B:117:0x0174  */
    /* JADX WARN: Code duplicated, block: B:118:0x0191  */
    /* JADX WARN: Code duplicated, block: B:121:0x01da  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
    public static final void c(final boolean z5, @Nullable final Function1<? super Boolean, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function2, boolean z6, @Nullable hf hfVar, @Nullable f0.m mVar, @Nullable p008n1.m mVar2, final int i6, final int i7) {
        boolean z7;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        Function2<? super p008n1.m, ? super Integer, Unit> function3;
        int i10;
        int i11;
        boolean z8;
        int i12;
        hf hfVarA;
        int i13;
        f0.m mVar3;
        int i14;
        boolean z9;
        p008n1.m mVar4;
        final androidx.compose.ui.e eVar3;
        final Function2<? super p008n1.m, ? super Integer, Unit> function4;
        final boolean z10;
        final hf hfVar2;
        final f0.m mVar5;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        f0.m mVar6;
        Function2<? super p008n1.m, ? super Integer, Unit> function5;
        androidx.compose.ui.e eVar5;
        f0.m mVar7;
        boolean z11;
        boolean z12;
        androidx.compose.ui.e eVarA;
        Object objN;
        p008n1.m mVarA = mVar2.A(-263339167);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z7 = z5;
        } else if ((i6 & 6) == 0) {
            z7 = z5;
            i8 = (mVarA.t(z7) ? 4 : 2) | i6;
        } else {
            z7 = z5;
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function1) ? 32 : 16;
        }
        int i15 = i7 & 4;
        if (i15 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    function3 = function2;
                    if (mVarA.P(function3)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        z8 = z6;
                        if (mVarA.t(z8)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            hfVarA = hfVar;
                            int i16 = mVarA.changed(hfVarA) ? 131072 : 65536;
                            i8 |= i16;
                        } else {
                            hfVarA = hfVar;
                        }
                        i8 |= i16;
                    } else {
                        hfVarA = hfVar;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i6) == 0) {
                            mVar3 = mVar;
                            if (mVarA.changed(mVar3)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i8 |= i14;
                        }
                        if ((i8 & 599187) != 599186) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i15 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (i9 != 0) {
                                    function3 = null;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if ((i7 & 32) != 0) {
                                    i8 &= -458753;
                                    hfVarA = jf.f13961a.a(mVarA, 6);
                                }
                                if (i13 != 0) {
                                    mVar6 = null;
                                } else {
                                    mVar6 = mVar3;
                                }
                                function5 = function3;
                                eVar5 = eVar4;
                            } else {
                                mVarA.n();
                                if ((i7 & 32) != 0) {
                                    i8 &= -458753;
                                }
                                i8 = i8;
                                z8 = z8;
                                hfVarA = hfVarA;
                                mVar6 = mVar3;
                                function5 = function3;
                                eVar5 = eVar2;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                            }
                            if (mVar6 == null) {
                                mVarA.s(1768604058);
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = f0.l.a();
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                mVar7 = (f0.m) objN;
                            } else {
                                mVarA.s(334145757);
                                mVarA.q();
                                mVar7 = mVar6;
                            }
                            if (function1 != null) {
                                z11 = z8;
                                z12 = false;
                                eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                            } else {
                                z11 = z8;
                                z12 = false;
                                eVarA = androidx.compose.ui.e.INSTANCE;
                            }
                            int i17 = i8 << 3;
                            int i18 = i8 >> 6;
                            mVar4 = mVarA;
                            androidx.compose.ui.e eVar6 = eVar5;
                            e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i17 & 112) | (i18 & 896) | (i18 & 7168) | (i17 & 57344));
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar6;
                            z10 = z11;
                            hfVar2 = hfVarA;
                            function4 = function5;
                            mVar5 = mVar6;
                        } else {
                            mVar4 = mVarA;
                            mVar4.n();
                            eVar3 = eVar2;
                            function4 = function3;
                            z10 = z8;
                            hfVar2 = hfVarA;
                            mVar5 = mVar3;
                        }
                        w3VarC = mVar4.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.kf
                                public final Object invoke(Object obj, Object obj2) {
                                    return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    mVar3 = mVar;
                    if ((i8 & 599187) != 599186) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                        }
                        if (mVar6 == null) {
                            mVarA.s(1768604058);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = f0.l.a();
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar7 = (f0.m) objN;
                        } else {
                            mVarA.s(334145757);
                            mVarA.q();
                            mVar7 = mVar6;
                        }
                        if (function1 != null) {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                        } else {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.ui.e.INSTANCE;
                        }
                        int i19 = i8 << 3;
                        int i110 = i8 >> 6;
                        mVar4 = mVarA;
                        androidx.compose.ui.e eVar7 = eVar5;
                        e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i19 & 112) | (i110 & 896) | (i110 & 7168) | (i19 & 57344));
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar7;
                        z10 = z11;
                        hfVar2 = hfVarA;
                        function4 = function5;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        function4 = function3;
                        z10 = z8;
                        hfVar2 = hfVarA;
                        mVar5 = mVar3;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.kf
                            public final Object invoke(Object obj, Object obj2) {
                                return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z8 = z6;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        hfVarA = hfVar;
                        if (mVarA.changed(hfVarA)) {
                        }
                        i8 |= i16;
                    } else {
                        hfVarA = hfVar;
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 599187) != 599186) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                        }
                        if (mVar6 == null) {
                            mVarA.s(1768604058);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = f0.l.a();
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar7 = (f0.m) objN;
                        } else {
                            mVarA.s(334145757);
                            mVarA.q();
                            mVar7 = mVar6;
                        }
                        if (function1 != null) {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                        } else {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.ui.e.INSTANCE;
                        }
                        int i111 = i8 << 3;
                        int i112 = i8 >> 6;
                        mVar4 = mVarA;
                        androidx.compose.ui.e eVar8 = eVar5;
                        e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i111 & 112) | (i112 & 896) | (i112 & 7168) | (i111 & 57344));
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar8;
                        z10 = z11;
                        hfVar2 = hfVarA;
                        function4 = function5;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        function4 = function3;
                        z10 = z8;
                        hfVar2 = hfVarA;
                        mVar5 = mVar3;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.kf
                            public final Object invoke(Object obj, Object obj2) {
                                return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                mVar3 = mVar;
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i113 = i8 << 3;
                    int i114 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar9 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i113 & 112) | (i114 & 896) | (i114 & 7168) | (i113 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar9;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function3 = function2;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        hfVarA = hfVar;
                        if (mVarA.changed(hfVarA)) {
                        }
                        i8 |= i16;
                    } else {
                        hfVarA = hfVar;
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 599187) != 599186) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                        }
                        if (mVar6 == null) {
                            mVarA.s(1768604058);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = f0.l.a();
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar7 = (f0.m) objN;
                        } else {
                            mVarA.s(334145757);
                            mVarA.q();
                            mVar7 = mVar6;
                        }
                        if (function1 != null) {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                        } else {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.ui.e.INSTANCE;
                        }
                        int i115 = i8 << 3;
                        int i116 = i8 >> 6;
                        mVar4 = mVarA;
                        androidx.compose.ui.e eVar10 = eVar5;
                        e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i115 & 112) | (i116 & 896) | (i116 & 7168) | (i115 & 57344));
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar10;
                        z10 = z11;
                        hfVar2 = hfVarA;
                        function4 = function5;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        function4 = function3;
                        z10 = z8;
                        hfVar2 = hfVarA;
                        mVar5 = mVar3;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.kf
                            public final Object invoke(Object obj, Object obj2) {
                                return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                mVar3 = mVar;
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i117 = i8 << 3;
                    int i118 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar11 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i117 & 112) | (i118 & 896) | (i118 & 7168) | (i117 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar11;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z8 = z6;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    hfVarA = hfVar;
                    if (mVarA.changed(hfVarA)) {
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i8 |= i16;
            } else {
                hfVarA = hfVar;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i119 = i8 << 3;
                    int i1110 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar12 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i119 & 112) | (i1110 & 896) | (i1110 & 7168) | (i119 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar12;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            mVar3 = mVar;
            if ((i8 & 599187) != 599186) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                } else {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                }
                if (mVar6 == null) {
                    mVarA.s(1768604058);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar7 = (f0.m) objN;
                } else {
                    mVarA.s(334145757);
                    mVarA.q();
                    mVar7 = mVar6;
                }
                if (function1 != null) {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                int i1111 = i8 << 3;
                int i1112 = i8 >> 6;
                mVar4 = mVarA;
                androidx.compose.ui.e eVar13 = eVar5;
                e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i1111 & 112) | (i1112 & 896) | (i1112 & 7168) | (i1111 & 57344));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar13;
                z10 = z11;
                hfVar2 = hfVarA;
                function4 = function5;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                function4 = function3;
                z10 = z8;
                hfVar2 = hfVarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.kf
                    public final Object invoke(Object obj, Object obj2) {
                        return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                function3 = function2;
                if (mVarA.P(function3)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        hfVarA = hfVar;
                        if (mVarA.changed(hfVarA)) {
                        }
                        i8 |= i16;
                    } else {
                        hfVarA = hfVar;
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 599187) != 599186) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        } else {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                function3 = null;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                hfVarA = jf.f13961a.a(mVarA, 6);
                            }
                            if (i13 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            function5 = function3;
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                        }
                        if (mVar6 == null) {
                            mVarA.s(1768604058);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = f0.l.a();
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            mVar7 = (f0.m) objN;
                        } else {
                            mVarA.s(334145757);
                            mVarA.q();
                            mVar7 = mVar6;
                        }
                        if (function1 != null) {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                        } else {
                            z11 = z8;
                            z12 = false;
                            eVarA = androidx.compose.ui.e.INSTANCE;
                        }
                        int i1113 = i8 << 3;
                        int i1114 = i8 >> 6;
                        mVar4 = mVarA;
                        androidx.compose.ui.e eVar14 = eVar5;
                        e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i1113 & 112) | (i1114 & 896) | (i1114 & 7168) | (i1113 & 57344));
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar14;
                        z10 = z11;
                        hfVar2 = hfVarA;
                        function4 = function5;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        function4 = function3;
                        z10 = z8;
                        hfVar2 = hfVarA;
                        mVar5 = mVar3;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.kf
                            public final Object invoke(Object obj, Object obj2) {
                                return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                mVar3 = mVar;
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i1115 = i8 << 3;
                    int i1116 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar15 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i1115 & 112) | (i1116 & 896) | (i1116 & 7168) | (i1115 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar15;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z8 = z6;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    hfVarA = hfVar;
                    if (mVarA.changed(hfVarA)) {
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i8 |= i16;
            } else {
                hfVarA = hfVar;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i1117 = i8 << 3;
                    int i1118 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar16 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i1117 & 112) | (i1118 & 896) | (i1118 & 7168) | (i1117 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar16;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            mVar3 = mVar;
            if ((i8 & 599187) != 599186) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                } else {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                }
                if (mVar6 == null) {
                    mVarA.s(1768604058);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar7 = (f0.m) objN;
                } else {
                    mVarA.s(334145757);
                    mVarA.q();
                    mVar7 = mVar6;
                }
                if (function1 != null) {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                int i1119 = i8 << 3;
                int i11110 = i8 >> 6;
                mVar4 = mVarA;
                androidx.compose.ui.e eVar17 = eVar5;
                e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i1119 & 112) | (i11110 & 896) | (i11110 & 7168) | (i1119 & 57344));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar17;
                z10 = z11;
                hfVar2 = hfVarA;
                function4 = function5;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                function4 = function3;
                z10 = z8;
                hfVar2 = hfVarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.kf
                    public final Object invoke(Object obj, Object obj2) {
                        return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function3 = function2;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                z8 = z6;
                if (mVarA.t(z8)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    hfVarA = hfVar;
                    if (mVarA.changed(hfVarA)) {
                    }
                    i8 |= i16;
                } else {
                    hfVarA = hfVar;
                }
                i8 |= i16;
            } else {
                hfVarA = hfVar;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i8 & 599187) != 599186) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    } else {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            function3 = null;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            hfVarA = jf.f13961a.a(mVarA, 6);
                        }
                        if (i13 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        function5 = function3;
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                    }
                    if (mVar6 == null) {
                        mVarA.s(1768604058);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f0.l.a();
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        mVar7 = (f0.m) objN;
                    } else {
                        mVarA.s(334145757);
                        mVarA.q();
                        mVar7 = mVar6;
                    }
                    if (function1 != null) {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z11 = z8;
                        z12 = false;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    int i11111 = i8 << 3;
                    int i11112 = i8 >> 6;
                    mVar4 = mVarA;
                    androidx.compose.ui.e eVar18 = eVar5;
                    e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i11111 & 112) | (i11112 & 896) | (i11112 & 7168) | (i11111 & 57344));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar18;
                    z10 = z11;
                    hfVar2 = hfVarA;
                    function4 = function5;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    function4 = function3;
                    z10 = z8;
                    hfVar2 = hfVarA;
                    mVar5 = mVar3;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.kf
                        public final Object invoke(Object obj, Object obj2) {
                            return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            mVar3 = mVar;
            if ((i8 & 599187) != 599186) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                } else {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                }
                if (mVar6 == null) {
                    mVarA.s(1768604058);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar7 = (f0.m) objN;
                } else {
                    mVarA.s(334145757);
                    mVarA.q();
                    mVar7 = mVar6;
                }
                if (function1 != null) {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                int i11113 = i8 << 3;
                int i11114 = i8 >> 6;
                mVar4 = mVarA;
                androidx.compose.ui.e eVar19 = eVar5;
                e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i11113 & 112) | (i11114 & 896) | (i11114 & 7168) | (i11113 & 57344));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar19;
                z10 = z11;
                hfVar2 = hfVarA;
                function4 = function5;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                function4 = function3;
                z10 = z8;
                hfVar2 = hfVarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.kf
                    public final Object invoke(Object obj, Object obj2) {
                        return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        z8 = z6;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                hfVarA = hfVar;
                if (mVarA.changed(hfVarA)) {
                }
                i8 |= i16;
            } else {
                hfVarA = hfVar;
            }
            i8 |= i16;
        } else {
            hfVarA = hfVar;
        }
        i13 = i7 & 64;
        if (i13 != 0) {
            if ((1572864 & i6) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i8 & 599187) != 599186) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                } else {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        hfVarA = jf.f13961a.a(mVarA, 6);
                    }
                    if (i13 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    function5 = function3;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                }
                if (mVar6 == null) {
                    mVarA.s(1768604058);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    mVar7 = (f0.m) objN;
                } else {
                    mVarA.s(334145757);
                    mVarA.q();
                    mVar7 = mVar6;
                }
                if (function1 != null) {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z11 = z8;
                    z12 = false;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                int i11115 = i8 << 3;
                int i11116 = i8 >> 6;
                mVar4 = mVarA;
                androidx.compose.ui.e eVar110 = eVar5;
                e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i11115 & 112) | (i11116 & 896) | (i11116 & 7168) | (i11115 & 57344));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar110;
                z10 = z11;
                hfVar2 = hfVarA;
                function4 = function5;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                function4 = function3;
                z10 = z8;
                hfVar2 = hfVarA;
                mVar5 = mVar3;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.kf
                    public final Object invoke(Object obj, Object obj2) {
                        return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        mVar3 = mVar;
        if ((i8 & 599187) != 599186) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (mVarA.e(z9, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    function3 = null;
                }
                if (i11 != 0) {
                    z8 = true;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    hfVarA = jf.f13961a.a(mVarA, 6);
                }
                if (i13 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                function5 = function3;
                eVar5 = eVar4;
            } else {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    function3 = null;
                }
                if (i11 != 0) {
                    z8 = true;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    hfVarA = jf.f13961a.a(mVarA, 6);
                }
                if (i13 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                function5 = function3;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-263339167, i8, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
            }
            if (mVar6 == null) {
                mVarA.s(1768604058);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                mVarA.q();
                mVar7 = (f0.m) objN;
            } else {
                mVarA.s(334145757);
                mVarA.q();
                mVar7 = mVar6;
            }
            if (function1 != null) {
                z11 = z8;
                z12 = false;
                eVarA = androidx.compose.foundation.selection.c.a(w7.h(androidx.compose.ui.e.INSTANCE), z7, mVar7, null, z11, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
            } else {
                z11 = z8;
                z12 = false;
                eVarA = androidx.compose.ui.e.INSTANCE;
            }
            int i11117 = i8 << 3;
            int i11118 = i8 >> 6;
            mVar4 = mVarA;
            androidx.compose.ui.e eVar111 = eVar5;
            e(i3.n(i3.C(eVar5.then(eVarA), b2.e.INSTANCE.e(), z12, 2, null), f4770c, f4771d), z5, z11, hfVarA, function5, mVar7, vc.i(u0.f18796a.m(), mVarA, 6), mVar4, (i11117 & 112) | (i11118 & 896) | (i11118 & 7168) | (i11117 & 57344));
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar111;
            z10 = z11;
            hfVar2 = hfVarA;
            function4 = function5;
            mVar5 = mVar6;
        } else {
            mVar4 = mVarA;
            mVar4.n();
            eVar3 = eVar2;
            function4 = function3;
            z10 = z8;
            hfVar2 = hfVarA;
            mVar5 = mVar3;
        }
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.kf
                public final Object invoke(Object obj, Object obj2) {
                    return n.d(z5, function1, eVar3, function4, z10, hfVar2, mVar5, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(boolean z5, Function1 function1, androidx.compose.ui.e eVar, Function2 function2, boolean z6, hf hfVar, f0.m mVar, int i6, int i7, p008n1.m mVar2, int i8) {
        c(z5, function1, eVar, function2, z6, hfVar, mVar, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void e(final androidx.compose.ui.e eVar, final boolean z5, final boolean z6, final hf hfVar, final Function2<? super p008n1.m, ? super Integer, Unit> function2, final f0.k kVar, x1 x1Var, p008n1.m mVar, final int i6) {
        int i7;
        final x1 x1Var2 = x1Var;
        p008n1.m mVarA = mVar.A(-670917213);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(hfVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(kVar) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.changed(x1Var2) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i7) != 599186, i7 & 1)) {
            if (w.P()) {
                w.Y(-670917213, i7, -1, "androidx.compose.material3.SwitchImpl (Switch.kt:143)");
            }
            long jD = hfVar.d(z6, z5);
            long jC = hfVar.c(z6, z5);
            u0 u0Var = u0.f18796a;
            x1 x1VarI = vc.i(u0Var.v(), mVarA, 6);
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVar, u0Var.u(), hfVar.a(z6, z5), x1VarI), jD, x1VarI);
            b2.e.Companion companion = b2.e.INSTANCE;
            d0 d0VarI = q.i(companion.o(), false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarC);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            androidx.compose.ui.e eVarD = h1.d(androidx.compose.foundation.layout.w.f3820a.h(androidx.compose.ui.e.INSTANCE, companion.h()).then(new ThumbElement(kVar, z5, s9.b(b0.FastSpatial, mVarA, 6))), kVar, bb.e(false, x3.h.h(u0Var.s() / 2), 0L, 4, null));
            x1Var2 = x1Var;
            androidx.compose.ui.e eVarC2 = androidx.compose.foundation.h.c(eVarD, jC, x1Var2);
            d0 d0VarI2 = q.i(companion.e(), false);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarC2);
            Function0<z2.g> function0A2 = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI2, companion2.e());
            z4.b(mVarA3, i0VarF2, companion2.g());
            Function2<z2.g, Integer, Unit> function2B2 = companion2.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion2.f());
            if (function2 != null) {
                mVarA.s(1235836927);
                h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(hfVar.b(z6, z5))), function2, mVarA, x2.f19849i | ((i7 >> 9) & 112));
                mVarA.q();
            } else {
                mVarA.s(1236071411);
                mVarA.q();
            }
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.lf
                public final Object invoke(Object obj, Object obj2) {
                    return n.f(eVar, z5, z6, hfVar, function2, kVar, x1Var2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.ui.e eVar, boolean z5, boolean z6, hf hfVar, Function2 function2, f0.k kVar, x1 x1Var, int i6, p008n1.m mVar, int i7) {
        e(eVar, z5, z6, hfVar, function2, kVar, x1Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final float k() {
        return f4768a;
    }

    public static final float l() {
        return f4769b;
    }
}
