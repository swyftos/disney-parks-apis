package p004i1;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import f0.l;
import f0.m;
import j1.y0;
import kotlin.Metadata;
import kotlin.Unit;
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
import z2.g;

/* JADX INFO: renamed from: i1.l7, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a_\u0010\u000e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "Li1/h7;", "colors", "Lf0/m;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "shape", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLi1/h7;Lf0/m;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/x1;Li1/h7;Lf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n1282#2,6:936\n1282#2,6:982\n1282#2,6:1028\n1282#2,6:1034\n1282#2,6:1040\n1282#2,6:1046\n1282#2,6:1052\n70#3:942\n68#3,8:943\n77#3:981\n70#3:988\n68#3,8:989\n77#3:1027\n79#4,6:951\n86#4,3:966\n89#4,2:975\n93#4:980\n79#4,6:997\n86#4,3:1012\n89#4,2:1021\n93#4:1026\n347#5,9:957\n356#5,3:977\n347#5,9:1003\n356#5,3:1023\n4206#6,6:969\n4206#6,6:1015\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n*L\n174#1:936,6\n323#1:982,6\n442#1:1028,6\n558#1:1034,6\n678#1:1040,6\n701#1:1046,6\n733#1:1052,6\n175#1:942\n175#1:943,8\n175#1:981\n324#1:988\n324#1:989,8\n324#1:1027\n175#1:951,6\n175#1:966,3\n175#1:975,2\n175#1:980\n324#1:997,6\n324#1:1012,3\n324#1:1021,2\n324#1:1026\n175#1:957,9\n175#1:977,3\n324#1:1003,9\n324#1:1023,3\n175#1:969,6\n324#1:1015,6\n*E\n"})
public final class C0309l7 {
    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0114  */
    /* JADX WARN: Code duplicated, block: B:106:0x011f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0125  */
    /* JADX WARN: Code duplicated, block: B:110:0x012f  */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public static final void c(@NotNull final Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable h7 h7Var, @Nullable m mVar, @Nullable x1 x1Var, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar2, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        e eVar2;
        int i9;
        boolean z6;
        int i10;
        h7 h7VarC;
        int i11;
        m mVar3;
        int i12;
        x1 x1VarB;
        Function2<? super p008n1.m, ? super Integer, Unit> function3;
        int i13;
        boolean z7;
        p008n1.m mVar4;
        final e eVar3;
        final boolean z8;
        final h7 h7Var2;
        final m mVar5;
        final x1 x1Var2;
        w3 w3VarC;
        e eVar4;
        e eVar5;
        p008n1.m mVarA = mVar2.A(1413012038);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.P(function1) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i14 = i7 & 2;
        if (i14 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        h7VarC = h7Var;
                        int i15 = mVarA.changed(h7VarC) ? 2048 : 1024;
                        i8 |= i15;
                    } else {
                        h7VarC = h7Var;
                    }
                    i8 |= i15;
                } else {
                    h7VarC = h7Var;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            x1VarB = x1Var;
                            int i16 = mVarA.changed(x1VarB) ? 131072 : 65536;
                            i8 |= i16;
                        } else {
                            x1VarB = x1Var;
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                        function3 = function2;
                    } else {
                        function3 = function2;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function3)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i8 |= i13;
                        }
                    }
                    if ((599187 & i8) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i14 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                h7VarC = i7.f13799a.c(mVarA, 6);
                            }
                            if (i11 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                                eVar5 = eVar4;
                                x1VarB = i7.f13799a.b(mVarA, 6);
                            } else {
                                eVar5 = eVar4;
                            }
                        } else {
                            mVarA.n();
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            eVar5 = eVar2;
                        }
                        h7 h7Var3 = h7VarC;
                        m mVar6 = mVar3;
                        boolean z9 = z6;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                        }
                        int i17 = i8 << 3;
                        mVar4 = mVarA;
                        e(eVar5, function1, z9, x1VarB, h7Var3, mVar6, function3, mVar4, ((i8 >> 3) & 14) | (i17 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i17) | (i17 & 458752) | (i8 & 3670016));
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z8 = z9;
                        h7Var2 = h7Var3;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA;
                        mVar4.n();
                        eVar3 = eVar2;
                        z8 = z6;
                        h7Var2 = h7VarC;
                        mVar5 = mVar3;
                    }
                    x1Var2 = x1VarB;
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j7
                            public final Object invoke(Object obj, Object obj2) {
                                return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    }
                    h7 h7Var4 = h7VarC;
                    m mVar7 = mVar3;
                    boolean z10 = z6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i18 = i8 << 3;
                    mVar4 = mVarA;
                    e(eVar5, function1, z10, x1VarB, h7Var4, mVar7, function3, mVar4, ((i8 >> 3) & 14) | (i18 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i18) | (i18 & 458752) | (i8 & 3670016));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z8 = z10;
                    h7Var2 = h7Var4;
                    mVar5 = mVar7;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    h7Var2 = h7VarC;
                    mVar5 = mVar3;
                }
                x1Var2 = x1VarB;
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    h7VarC = h7Var;
                    if (mVarA.changed(h7VarC)) {
                    }
                    i8 |= i15;
                } else {
                    h7VarC = h7Var;
                }
                i8 |= i15;
            } else {
                h7VarC = h7Var;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    }
                    h7 h7Var5 = h7VarC;
                    m mVar8 = mVar3;
                    boolean z11 = z6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i19 = i8 << 3;
                    mVar4 = mVarA;
                    e(eVar5, function1, z11, x1VarB, h7Var5, mVar8, function3, mVar4, ((i8 >> 3) & 14) | (i19 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i19) | (i19 & 458752) | (i8 & 3670016));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z8 = z11;
                    h7Var2 = h7Var5;
                    mVar5 = mVar8;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    h7Var2 = h7VarC;
                    mVar5 = mVar3;
                }
                x1Var2 = x1VarB;
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                }
                h7 h7Var6 = h7VarC;
                m mVar9 = mVar3;
                boolean z12 = z6;
                mVarA.H();
                if (w.P()) {
                    w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i110 = i8 << 3;
                mVar4 = mVarA;
                e(eVar5, function1, z12, x1VarB, h7Var6, mVar9, function3, mVar4, ((i8 >> 3) & 14) | (i110 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i110) | (i110 & 458752) | (i8 & 3670016));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z8 = z12;
                h7Var2 = h7Var6;
                mVar5 = mVar9;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z8 = z6;
                h7Var2 = h7VarC;
                mVar5 = mVar3;
            }
            x1Var2 = x1VarB;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    h7VarC = h7Var;
                    if (mVarA.changed(h7VarC)) {
                    }
                    i8 |= i15;
                } else {
                    h7VarC = h7Var;
                }
                i8 |= i15;
            } else {
                h7VarC = h7Var;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        x1VarB = x1Var;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i16;
                    } else {
                        x1VarB = x1Var;
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function3)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                }
                if ((599187 & i8) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    } else {
                        if (i14 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            h7VarC = i7.f13799a.c(mVarA, 6);
                        }
                        if (i11 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                            eVar5 = eVar4;
                            x1VarB = i7.f13799a.b(mVarA, 6);
                        } else {
                            eVar5 = eVar4;
                        }
                    }
                    h7 h7Var7 = h7VarC;
                    m mVar10 = mVar3;
                    boolean z13 = z6;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                    }
                    int i111 = i8 << 3;
                    mVar4 = mVarA;
                    e(eVar5, function1, z13, x1VarB, h7Var7, mVar10, function3, mVar4, ((i8 >> 3) & 14) | (i111 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i111) | (i111 & 458752) | (i8 & 3670016));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z8 = z13;
                    h7Var2 = h7Var7;
                    mVar5 = mVar10;
                } else {
                    mVar4 = mVarA;
                    mVar4.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    h7Var2 = h7VarC;
                    mVar5 = mVar3;
                }
                x1Var2 = x1VarB;
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j7
                        public final Object invoke(Object obj, Object obj2) {
                            return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                }
                h7 h7Var8 = h7VarC;
                m mVar11 = mVar3;
                boolean z14 = z6;
                mVarA.H();
                if (w.P()) {
                    w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i112 = i8 << 3;
                mVar4 = mVarA;
                e(eVar5, function1, z14, x1VarB, h7Var8, mVar11, function3, mVar4, ((i8 >> 3) & 14) | (i112 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i112) | (i112 & 458752) | (i8 & 3670016));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z8 = z14;
                h7Var2 = h7Var8;
                mVar5 = mVar11;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z8 = z6;
                h7Var2 = h7VarC;
                mVar5 = mVar3;
            }
            x1Var2 = x1VarB;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                h7VarC = h7Var;
                if (mVarA.changed(h7VarC)) {
                }
                i8 |= i15;
            } else {
                h7VarC = h7Var;
            }
            i8 |= i15;
        } else {
            h7VarC = h7Var;
        }
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1VarB = x1Var;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i16;
                } else {
                    x1VarB = x1Var;
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
            }
            if ((599187 & i8) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                } else {
                    if (i14 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        h7VarC = i7.f13799a.c(mVarA, 6);
                    }
                    if (i11 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                        eVar5 = eVar4;
                        x1VarB = i7.f13799a.b(mVarA, 6);
                    } else {
                        eVar5 = eVar4;
                    }
                }
                h7 h7Var9 = h7VarC;
                m mVar12 = mVar3;
                boolean z15 = z6;
                mVarA.H();
                if (w.P()) {
                    w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
                }
                int i113 = i8 << 3;
                mVar4 = mVarA;
                e(eVar5, function1, z15, x1VarB, h7Var9, mVar12, function3, mVar4, ((i8 >> 3) & 14) | (i113 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i113) | (i113 & 458752) | (i8 & 3670016));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z8 = z15;
                h7Var2 = h7Var9;
                mVar5 = mVar12;
            } else {
                mVar4 = mVarA;
                mVar4.n();
                eVar3 = eVar2;
                z8 = z6;
                h7Var2 = h7VarC;
                mVar5 = mVar3;
            }
            x1Var2 = x1VarB;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j7
                    public final Object invoke(Object obj, Object obj2) {
                        return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar3 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1VarB = x1Var;
                if (mVarA.changed(x1VarB)) {
                }
                i8 |= i16;
            } else {
                x1VarB = x1Var;
            }
            i8 |= i16;
        } else {
            x1VarB = x1Var;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
            function3 = function2;
        } else {
            function3 = function2;
            if ((i6 & 1572864) == 0) {
                if (mVarA.P(function3)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
        }
        if ((599187 & i8) != 599186) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    h7VarC = i7.f13799a.c(mVarA, 6);
                }
                if (i11 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    eVar5 = eVar4;
                    x1VarB = i7.f13799a.b(mVarA, 6);
                } else {
                    eVar5 = eVar4;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    h7VarC = i7.f13799a.c(mVarA, 6);
                }
                if (i11 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    i8 &= -458753;
                    eVar5 = eVar4;
                    x1VarB = i7.f13799a.b(mVarA, 6);
                } else {
                    eVar5 = eVar4;
                }
            }
            h7 h7Var10 = h7VarC;
            m mVar13 = mVar3;
            boolean z16 = z6;
            mVarA.H();
            if (w.P()) {
                w.Y(1413012038, i8, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
            }
            int i114 = i8 << 3;
            mVar4 = mVarA;
            e(eVar5, function1, z16, x1VarB, h7Var10, mVar13, function3, mVar4, ((i8 >> 3) & 14) | (i114 & 112) | (i8 & 896) | ((i8 >> 6) & 7168) | (57344 & i114) | (i114 & 458752) | (i8 & 3670016));
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            z8 = z16;
            h7Var2 = h7Var10;
            mVar5 = mVar13;
        } else {
            mVar4 = mVarA;
            mVar4.n();
            eVar3 = eVar2;
            z8 = z6;
            h7Var2 = h7VarC;
            mVar5 = mVar3;
        }
        x1Var2 = x1VarB;
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.j7
                public final Object invoke(Object obj, Object obj2) {
                    return C0309l7.d(function0, eVar3, z8, h7Var2, mVar5, x1Var2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function0 function0, e eVar, boolean z5, h7 h7Var, m mVar, x1 x1Var, Function2 function2, int i6, int i7, p008n1.m mVar2, int i8) {
        c(function0, eVar, z5, h7Var, mVar, x1Var, function2, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void e(final e eVar, final Function0<Unit> function0, final boolean z5, final x1 x1Var, final h7 h7Var, final m mVar, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar2, final int i6) {
        int i7;
        m mVar3;
        p008n1.m mVarA = mVar2.A(-1134296466);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(x1Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(h7Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(mVar) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i7) != 599186, i7 & 1)) {
            if (w.P()) {
                w.Y(-1134296466, i7, -1, "androidx.compose.material3.IconButtonImpl (IconButton.kt:171)");
            }
            if (mVar == null) {
                mVarA.s(977045485);
                Object objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                mVar3 = (m) objN;
                mVarA.q();
            } else {
                mVarA.s(862800938);
                mVarA.q();
                mVar3 = mVar;
            }
            int i8 = i7;
            e eVarC = y0.c(z.f(h.c(f2.e.a(i3.s(w7.h(eVar), i7.e(i7.f13799a, 0, 1, null)), x1Var), h7Var.a(z5), x1Var), mVar3, bb.e(false, 0.0f, 0L, 7, null), z5, null, j.j(j.INSTANCE.a()), function0, 8, null), null, 1, null);
            d0 d0VarI = q.i(b2.e.INSTANCE.e(), false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarC);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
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
            z4.b(mVarA2, d0VarI, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(h7Var.b(z5))), function2, mVarA, x2.f19849i | ((i8 >> 15) & 112));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.k7
                public final Object invoke(Object obj, Object obj2) {
                    return C0309l7.f(eVar, function0, z5, x1Var, h7Var, mVar, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e eVar, Function0 function0, boolean z5, x1 x1Var, h7 h7Var, m mVar, Function2 function2, int i6, p008n1.m mVar2, int i7) {
        e(eVar, function0, z5, x1Var, h7Var, mVar, function2, mVar2, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
