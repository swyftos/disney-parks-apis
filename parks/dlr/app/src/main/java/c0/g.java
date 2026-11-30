package c0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.i0;
import p008n1.w3;
import p008n1.z4;
import x2.d0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001ap\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aH\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lc0/q;", "state", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lc0/o;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "onOpenGesture", "content", "i", "(Lc0/q;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "f", "(Lc0/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuArea.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,88:1\n1282#2,6:89\n1282#2,6:95\n1282#2,6:142\n70#3:101\n67#3,9:102\n77#3:141\n80#4,6:111\n87#4,3:126\n90#4,2:135\n94#4:140\n391#5,9:117\n400#5,3:137\n4360#6,6:129\n*S KotlinDebug\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n*L\n45#1:89,6\n50#1:95,6\n79#1:142,6\n57#1:101\n57#1:102,9\n57#1:141\n57#1:111,6\n57#1:126,3\n57#1:135,2\n57#1:140\n57#1:117,9\n57#1:137,3\n57#1:129,6\n*E\n"})
public final class g {
    public static final void f(@NotNull final ContextMenuState contextMenuState, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @NotNull final Function1<? super o, Unit> function1, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        w3 w3VarC;
        Function2<? super p008n1.m, ? super Integer, Unit> function2;
        p008n1.m mVarA = mVar.A(645832757);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(contextMenuState) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function0) ? 32 : 16;
        }
        int i9 = i7 & 4;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            eVar2 = eVar;
            if (p008n1.w.P()) {
                p008n1.w.Y(645832757, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.android.kt:73)");
            }
            ContextMenuState.a aVarA = contextMenuState.a();
            if (aVarA instanceof ContextMenuState.a.Open) {
                ContextMenuState.a.Open open = (ContextMenuState.a.Open) aVarA;
                boolean zChanged = mVarA.changed(open);
                Object objN = mVarA.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    l lVar = new l(x3.o.d(open.getOffset()), (Function2) null, 2, (DefaultConstructorMarker) null);
                    mVarA.G(lVar);
                    objN = lVar;
                }
                mVar2 = mVarA;
                y.o((l) objN, function0, eVar2, function1, mVar2, i8 & 8176, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: c0.e
                        public final Object invoke(Object obj, Object obj2) {
                            return g.g(contextMenuState, function0, eVar2, function1, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            }
            w3VarC.a(function2);
        }
        mVar2 = mVarA;
        mVar2.n();
        eVar2 = eVar;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            function2 = new Function2() { // from class: c0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(contextMenuState, function0, eVar2, function1, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ContextMenuState contextMenuState, Function0 function0, androidx.compose.ui.e eVar, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        f(contextMenuState, function0, eVar, function1, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ContextMenuState contextMenuState, Function0 function0, androidx.compose.ui.e eVar, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        f(contextMenuState, function0, eVar, function1, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x0149  */
    /* JADX WARN: Code duplicated, block: B:114:0x017a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0186  */
    /* JADX WARN: Code duplicated, block: B:118:0x018a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x0204  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public static final void i(@NotNull final ContextMenuState contextMenuState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super o, Unit> function1, @Nullable androidx.compose.ui.e eVar, boolean z5, @Nullable Function0<Unit> function2, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        Function0<Unit> function4;
        int i9;
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        int i12;
        boolean z6;
        int i13;
        int i14;
        final Function0<Unit> function5;
        int i15;
        int i16;
        boolean z7;
        final boolean z8;
        final Function0<Unit> function6;
        w3 w3VarC;
        androidx.compose.ui.e eVarA;
        int iHashCode;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objN;
        Object objN2;
        p008n1.m mVarA2 = mVar.A(1877873755);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(contextMenuState) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function4 = function0;
                i8 |= mVarA2.P(function4) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                if ((i6 & 384) == 0) {
                    if (mVarA2.P(function1)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i8 |= i9;
                }
                i10 = i7 & 8;
                if (i10 != 0) {
                    if ((i6 & 3072) == 0) {
                        eVar2 = eVar;
                        if (mVarA2.changed(eVar2)) {
                            i11 = 2048;
                        } else {
                            i11 = 1024;
                        }
                        i8 |= i11;
                    }
                    i12 = i7 & 16;
                    if (i12 != 0) {
                        if ((i6 & 24576) == 0) {
                            z6 = z5;
                            if (mVarA2.t(z6)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i8 |= i13;
                        }
                        i14 = i7 & 32;
                        if (i14 != 0) {
                            if ((196608 & i6) == 0) {
                                function5 = function2;
                                if (mVarA2.P(function5)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                            if ((i7 & 64) != 0) {
                                i8 |= 1572864;
                            } else if ((i6 & 1572864) == 0) {
                                if (mVarA2.P(function3)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i8 |= i16;
                            }
                            if ((i8 & 599187) != 599186) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA2.e(z7, i8 & 1)) {
                                if (i10 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i12 != 0) {
                                    z6 = true;
                                }
                                if (i14 != 0) {
                                    objN2 = mVarA2.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = new Function0() { // from class: c0.b
                                            public final Object invoke() {
                                                return g.j();
                                            }
                                        };
                                        mVarA2.G(objN2);
                                    }
                                    function5 = (Function0) objN2;
                                }
                                if (p008n1.w.P()) {
                                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                                }
                                if (z6) {
                                    mVarA2.s(1788348907);
                                    if ((458752 & i8) == 131072) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if ((i8 & 14) == 4) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    z11 = z9 | z10;
                                    objN = mVarA2.N();
                                    if (z11 || objN == p008n1.m.INSTANCE.a()) {
                                        objN = new Function1() { // from class: c0.c
                                            public final Object invoke(Object obj) {
                                                return g.k(function5, contextMenuState, (h2.e) obj);
                                            }
                                        };
                                        mVarA2.G(objN);
                                    }
                                    eVarA = i.a(eVar2, (Function1) objN);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1788505767);
                                    mVarA2.q();
                                    eVarA = eVar2;
                                }
                                d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                                i0 i0VarF = mVarA2.f();
                                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                                z2.g.Companion companion = z2.g.INSTANCE;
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
                                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                    mVarA.G(Integer.valueOf(iHashCode));
                                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                                }
                                z4.b(mVarA, eVarE, companion.f());
                                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                                mVarA2.i();
                                if (p008n1.w.P()) {
                                    p008n1.w.X();
                                }
                            } else {
                                mVarA2.n();
                            }
                            z8 = z6;
                            function6 = function5;
                            w3VarC = mVarA2.C();
                            if (w3VarC != null) {
                                final androidx.compose.ui.e eVar3 = eVar2;
                                w3VarC.a(new Function2() { // from class: c0.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return g.l(contextMenuState, function0, function1, eVar3, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 196608;
                        function5 = function2;
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA2.e(z7, i8 & 1)) {
                            if (i10 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if (i14 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function0() { // from class: c0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z6) {
                                mVarA2.s(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z9 | z10;
                                objN = mVarA2.N();
                                if (z11) {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                } else {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                eVarA = i.a(eVar2, (Function1) objN);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1788505767);
                                mVarA2.q();
                                eVarA = eVar2;
                            }
                            d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                            i0 i0VarF2 = mVarA2.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.Companion companion2 = z2.g.INSTANCE;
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
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE2, companion2.f());
                            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                        } else {
                            mVarA2.n();
                        }
                        z8 = z6;
                        function6 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar4 = eVar2;
                            w3VarC.a(new Function2() { // from class: c0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, eVar4, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    z6 = z5;
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA2.e(z7, i8 & 1)) {
                            if (i10 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if (i14 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function0() { // from class: c0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z6) {
                                mVarA2.s(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z9 | z10;
                                objN = mVarA2.N();
                                if (z11) {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                } else {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                eVarA = i.a(eVar2, (Function1) objN);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1788505767);
                                mVarA2.q();
                                eVarA = eVar2;
                            }
                            d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                            i0 i0VarF3 = mVarA2.f();
                            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.Companion companion3 = z2.g.INSTANCE;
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
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE3, companion3.f());
                            androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                        } else {
                            mVarA2.n();
                        }
                        z8 = z6;
                        function6 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar5 = eVar2;
                            w3VarC.a(new Function2() { // from class: c0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, eVar5, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF4 = mVarA2.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion4 = z2.g.INSTANCE;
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
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE4, companion4.f());
                        androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar6 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar6, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                eVar2 = eVar;
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z6 = z5;
                        if (mVarA2.t(z6)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA2.e(z7, i8 & 1)) {
                            if (i10 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if (i14 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function0() { // from class: c0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z6) {
                                mVarA2.s(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z9 | z10;
                                objN = mVarA2.N();
                                if (z11) {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                } else {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                eVarA = i.a(eVar2, (Function1) objN);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1788505767);
                                mVarA2.q();
                                eVarA = eVar2;
                            }
                            d0 d0VarI5 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                            i0 i0VarF5 = mVarA2.f();
                            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.Companion companion5 = z2.g.INSTANCE;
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
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE5, companion5.f());
                            androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                        } else {
                            mVarA2.n();
                        }
                        z8 = z6;
                        function6 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar7 = eVar2;
                            w3VarC.a(new Function2() { // from class: c0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, eVar7, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI6 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF6 = mVarA2.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion6 = z2.g.INSTANCE;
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
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE6, companion6.f());
                        androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar8 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar8, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z6 = z5;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI7 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF7 = mVarA2.f();
                        androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion7 = z2.g.INSTANCE;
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
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE7, companion7.f());
                        androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar9 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar9, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI8 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF8 = mVarA2.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion8 = z2.g.INSTANCE;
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
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE8, companion8.f());
                    androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar10 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar10, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z6 = z5;
                        if (mVarA2.t(z6)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA2.e(z7, i8 & 1)) {
                            if (i10 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if (i14 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function0() { // from class: c0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z6) {
                                mVarA2.s(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z9 | z10;
                                objN = mVarA2.N();
                                if (z11) {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                } else {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                eVarA = i.a(eVar2, (Function1) objN);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1788505767);
                                mVarA2.q();
                                eVarA = eVar2;
                            }
                            d0 d0VarI9 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                            i0 i0VarF9 = mVarA2.f();
                            androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.Companion companion9 = z2.g.INSTANCE;
                            function0A = companion9.a();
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
                            z4.b(mVarA, d0VarI9, companion9.e());
                            z4.b(mVarA, i0VarF9, companion9.g());
                            function2B = companion9.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE9, companion9.f());
                            androidx.compose.foundation.layout.w wVar9 = androidx.compose.foundation.layout.w.f3820a;
                            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                        } else {
                            mVarA2.n();
                        }
                        z8 = z6;
                        function6 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar11 = eVar2;
                            w3VarC.a(new Function2() { // from class: c0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, eVar11, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI10 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF10 = mVarA2.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion10 = z2.g.INSTANCE;
                        function0A = companion10.a();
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
                        z4.b(mVarA, d0VarI10, companion10.e());
                        z4.b(mVarA, i0VarF10, companion10.g());
                        function2B = companion10.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE10, companion10.f());
                        androidx.compose.foundation.layout.w wVar10 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar12 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar12, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z6 = z5;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI11 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF11 = mVarA2.f();
                        androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion11 = z2.g.INSTANCE;
                        function0A = companion11.a();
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
                        z4.b(mVarA, d0VarI11, companion11.e());
                        z4.b(mVarA, i0VarF11, companion11.g());
                        function2B = companion11.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE11, companion11.f());
                        androidx.compose.foundation.layout.w wVar11 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar13 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar13, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI12 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF12 = mVarA2.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion12 = z2.g.INSTANCE;
                    function0A = companion12.a();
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
                    z4.b(mVarA, d0VarI12, companion12.e());
                    z4.b(mVarA, i0VarF12, companion12.g());
                    function2B = companion12.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE12, companion12.f());
                    androidx.compose.foundation.layout.w wVar12 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar14 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar14, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI13 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF13 = mVarA2.f();
                        androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion13 = z2.g.INSTANCE;
                        function0A = companion13.a();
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
                        z4.b(mVarA, d0VarI13, companion13.e());
                        z4.b(mVarA, i0VarF13, companion13.g());
                        function2B = companion13.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE13, companion13.f());
                        androidx.compose.foundation.layout.w wVar13 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar15 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar15, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI14 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF14 = mVarA2.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion14 = z2.g.INSTANCE;
                    function0A = companion14.a();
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
                    z4.b(mVarA, d0VarI14, companion14.e());
                    z4.b(mVarA, i0VarF14, companion14.g());
                    function2B = companion14.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE14, companion14.f());
                    androidx.compose.foundation.layout.w wVar14 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar16 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar16, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z6 = z5;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI15 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF15 = mVarA2.f();
                    androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion15 = z2.g.INSTANCE;
                    function0A = companion15.a();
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
                    z4.b(mVarA, d0VarI15, companion15.e());
                    z4.b(mVarA, i0VarF15, companion15.g());
                    function2B = companion15.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE15, companion15.f());
                    androidx.compose.foundation.layout.w wVar15 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar17 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar17, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if (i14 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: c0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function5 = (Function0) objN2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z6) {
                    mVarA2.s(1788348907);
                    if ((458752 & i8) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objN = mVarA2.N();
                    if (z11) {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    eVarA = i.a(eVar2, (Function1) objN);
                    mVarA2.q();
                } else {
                    mVarA2.s(1788505767);
                    mVarA2.q();
                    eVarA = eVar2;
                }
                d0 d0VarI16 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF16 = mVarA2.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion16 = z2.g.INSTANCE;
                function0A = companion16.a();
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
                z4.b(mVarA, d0VarI16, companion16.e());
                z4.b(mVarA, i0VarF16, companion16.g());
                function2B = companion16.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE16, companion16.f());
                androidx.compose.foundation.layout.w wVar16 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            z8 = z6;
            function6 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar18 = eVar2;
                w3VarC.a(new Function2() { // from class: c0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, eVar18, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function4 = function0;
        if ((i7 & 4) != 0) {
            if ((i6 & 384) == 0) {
                if (mVarA2.P(function1)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z6 = z5;
                        if (mVarA2.t(z6)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA2.e(z7, i8 & 1)) {
                            if (i10 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if (i14 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = new Function0() { // from class: c0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z6) {
                                mVarA2.s(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z9 | z10;
                                objN = mVarA2.N();
                                if (z11) {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                } else {
                                    objN = new Function1() { // from class: c0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (h2.e) obj);
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                eVarA = i.a(eVar2, (Function1) objN);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1788505767);
                                mVarA2.q();
                                eVarA = eVar2;
                            }
                            d0 d0VarI17 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                            i0 i0VarF17 = mVarA2.f();
                            androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.Companion companion17 = z2.g.INSTANCE;
                            function0A = companion17.a();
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
                            z4.b(mVarA, d0VarI17, companion17.e());
                            z4.b(mVarA, i0VarF17, companion17.g());
                            function2B = companion17.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE17, companion17.f());
                            androidx.compose.foundation.layout.w wVar17 = androidx.compose.foundation.layout.w.f3820a;
                            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            mVarA2.i();
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                        } else {
                            mVarA2.n();
                        }
                        z8 = z6;
                        function6 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar19 = eVar2;
                            w3VarC.a(new Function2() { // from class: c0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, eVar19, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI18 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF18 = mVarA2.f();
                        androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion18 = z2.g.INSTANCE;
                        function0A = companion18.a();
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
                        z4.b(mVarA, d0VarI18, companion18.e());
                        z4.b(mVarA, i0VarF18, companion18.g());
                        function2B = companion18.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE18, companion18.f());
                        androidx.compose.foundation.layout.w wVar18 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar110 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar110, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z6 = z5;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI19 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF19 = mVarA2.f();
                        androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion19 = z2.g.INSTANCE;
                        function0A = companion19.a();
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
                        z4.b(mVarA, d0VarI19, companion19.e());
                        z4.b(mVarA, i0VarF19, companion19.g());
                        function2B = companion19.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE19, companion19.f());
                        androidx.compose.foundation.layout.w wVar19 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar111 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar111, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI110 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF110 = mVarA2.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion110 = z2.g.INSTANCE;
                    function0A = companion110.a();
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
                    z4.b(mVarA, d0VarI110, companion110.e());
                    z4.b(mVarA, i0VarF110, companion110.g());
                    function2B = companion110.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE110, companion110.f());
                    androidx.compose.foundation.layout.w wVar110 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar112 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar112, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI111 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF111 = mVarA2.f();
                        androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion111 = z2.g.INSTANCE;
                        function0A = companion111.a();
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
                        z4.b(mVarA, d0VarI111, companion111.e());
                        z4.b(mVarA, i0VarF111, companion111.g());
                        function2B = companion111.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE111, companion111.f());
                        androidx.compose.foundation.layout.w wVar111 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar113 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar113, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI112 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF112 = mVarA2.f();
                    androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion112 = z2.g.INSTANCE;
                    function0A = companion112.a();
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
                    z4.b(mVarA, d0VarI112, companion112.e());
                    z4.b(mVarA, i0VarF112, companion112.g());
                    function2B = companion112.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE112, companion112.f());
                    androidx.compose.foundation.layout.w wVar112 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar114 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar114, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z6 = z5;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI113 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF113 = mVarA2.f();
                    androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion113 = z2.g.INSTANCE;
                    function0A = companion113.a();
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
                    z4.b(mVarA, d0VarI113, companion113.e());
                    z4.b(mVarA, i0VarF113, companion113.g());
                    function2B = companion113.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE113, companion113.f());
                    androidx.compose.foundation.layout.w wVar113 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar115 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar115, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if (i14 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: c0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function5 = (Function0) objN2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z6) {
                    mVarA2.s(1788348907);
                    if ((458752 & i8) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objN = mVarA2.N();
                    if (z11) {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    eVarA = i.a(eVar2, (Function1) objN);
                    mVarA2.q();
                } else {
                    mVarA2.s(1788505767);
                    mVarA2.q();
                    eVarA = eVar2;
                }
                d0 d0VarI114 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF114 = mVarA2.f();
                androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion114 = z2.g.INSTANCE;
                function0A = companion114.a();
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
                z4.b(mVarA, d0VarI114, companion114.e());
                z4.b(mVarA, i0VarF114, companion114.g());
                function2B = companion114.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE114, companion114.f());
                androidx.compose.foundation.layout.w wVar114 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            z8 = z6;
            function6 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar116 = eVar2;
                w3VarC.a(new Function2() { // from class: c0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, eVar116, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                if (mVarA2.changed(eVar2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if (i14 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function0() { // from class: c0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z6) {
                            mVarA2.s(1788348907);
                            if ((458752 & i8) == 131072) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z9 | z10;
                            objN = mVarA2.N();
                            if (z11) {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            } else {
                                objN = new Function1() { // from class: c0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (h2.e) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            eVarA = i.a(eVar2, (Function1) objN);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1788505767);
                            mVarA2.q();
                            eVarA = eVar2;
                        }
                        d0 d0VarI115 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                        i0 i0VarF115 = mVarA2.f();
                        androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA2, eVarA);
                        z2.g.Companion companion115 = z2.g.INSTANCE;
                        function0A = companion115.a();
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
                        z4.b(mVarA, d0VarI115, companion115.e());
                        z4.b(mVarA, i0VarF115, companion115.g());
                        function2B = companion115.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE115, companion115.f());
                        androidx.compose.foundation.layout.w wVar115 = androidx.compose.foundation.layout.w.f3820a;
                        function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        mVarA2.i();
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    z8 = z6;
                    function6 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar117 = eVar2;
                        w3VarC.a(new Function2() { // from class: c0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, eVar117, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI116 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF116 = mVarA2.f();
                    androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion116 = z2.g.INSTANCE;
                    function0A = companion116.a();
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
                    z4.b(mVarA, d0VarI116, companion116.e());
                    z4.b(mVarA, i0VarF116, companion116.g());
                    function2B = companion116.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE116, companion116.f());
                    androidx.compose.foundation.layout.w wVar116 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar118 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar118, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z6 = z5;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI117 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF117 = mVarA2.f();
                    androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion117 = z2.g.INSTANCE;
                    function0A = companion117.a();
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
                    z4.b(mVarA, d0VarI117, companion117.e());
                    z4.b(mVarA, i0VarF117, companion117.g());
                    function2B = companion117.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE117, companion117.f());
                    androidx.compose.foundation.layout.w wVar117 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar119 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar119, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if (i14 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: c0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function5 = (Function0) objN2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z6) {
                    mVarA2.s(1788348907);
                    if ((458752 & i8) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objN = mVarA2.N();
                    if (z11) {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    eVarA = i.a(eVar2, (Function1) objN);
                    mVarA2.q();
                } else {
                    mVarA2.s(1788505767);
                    mVarA2.q();
                    eVarA = eVar2;
                }
                d0 d0VarI118 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF118 = mVarA2.f();
                androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion118 = z2.g.INSTANCE;
                function0A = companion118.a();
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
                z4.b(mVarA, d0VarI118, companion118.e());
                z4.b(mVarA, i0VarF118, companion118.g());
                function2B = companion118.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE118, companion118.f());
                androidx.compose.foundation.layout.w wVar118 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            z8 = z6;
            function6 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1110 = eVar2;
                w3VarC.a(new Function2() { // from class: c0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, eVar1110, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z6 = z5;
                if (mVarA2.t(z6)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if (i14 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = new Function0() { // from class: c0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z6) {
                        mVarA2.s(1788348907);
                        if ((458752 & i8) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z9 | z10;
                        objN = mVarA2.N();
                        if (z11) {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        } else {
                            objN = new Function1() { // from class: c0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (h2.e) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        eVarA = i.a(eVar2, (Function1) objN);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1788505767);
                        mVarA2.q();
                        eVarA = eVar2;
                    }
                    d0 d0VarI119 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                    i0 i0VarF119 = mVarA2.f();
                    androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.Companion companion119 = z2.g.INSTANCE;
                    function0A = companion119.a();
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
                    z4.b(mVarA, d0VarI119, companion119.e());
                    z4.b(mVarA, i0VarF119, companion119.g());
                    function2B = companion119.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE119, companion119.f());
                    androidx.compose.foundation.layout.w wVar119 = androidx.compose.foundation.layout.w.f3820a;
                    function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                z8 = z6;
                function6 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar1111 = eVar2;
                    w3VarC.a(new Function2() { // from class: c0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, eVar1111, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if (i14 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: c0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function5 = (Function0) objN2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z6) {
                    mVarA2.s(1788348907);
                    if ((458752 & i8) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objN = mVarA2.N();
                    if (z11) {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    eVarA = i.a(eVar2, (Function1) objN);
                    mVarA2.q();
                } else {
                    mVarA2.s(1788505767);
                    mVarA2.q();
                    eVarA = eVar2;
                }
                d0 d0VarI1110 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF1110 = mVarA2.f();
                androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion1110 = z2.g.INSTANCE;
                function0A = companion1110.a();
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
                z4.b(mVarA, d0VarI1110, companion1110.e());
                z4.b(mVarA, i0VarF1110, companion1110.g());
                function2B = companion1110.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1110, companion1110.f());
                androidx.compose.foundation.layout.w wVar1110 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            z8 = z6;
            function6 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1112 = eVar2;
                w3VarC.a(new Function2() { // from class: c0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, eVar1112, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        z6 = z5;
        i14 = i7 & 32;
        if (i14 != 0) {
            if ((196608 & i6) == 0) {
                function5 = function2;
                if (mVarA2.P(function5)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if (i14 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: c0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function5 = (Function0) objN2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z6) {
                    mVarA2.s(1788348907);
                    if ((458752 & i8) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z9 | z10;
                    objN = mVarA2.N();
                    if (z11) {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    } else {
                        objN = new Function1() { // from class: c0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (h2.e) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    eVarA = i.a(eVar2, (Function1) objN);
                    mVarA2.q();
                } else {
                    mVarA2.s(1788505767);
                    mVarA2.q();
                    eVarA = eVar2;
                }
                d0 d0VarI1111 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                i0 i0VarF1111 = mVarA2.f();
                androidx.compose.ui.e eVarE1111 = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.Companion companion1111 = z2.g.INSTANCE;
                function0A = companion1111.a();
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
                z4.b(mVarA, d0VarI1111, companion1111.e());
                z4.b(mVarA, i0VarF1111, companion1111.g());
                function2B = companion1111.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1111, companion1111.f());
                androidx.compose.foundation.layout.w wVar1111 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            z8 = z6;
            function6 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1113 = eVar2;
                w3VarC.a(new Function2() { // from class: c0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, eVar1113, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function5 = function2;
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA2.P(function3)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i8 |= i16;
        }
        if ((i8 & 599187) != 599186) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA2.e(z7, i8 & 1)) {
            if (i10 != 0) {
                eVar2 = androidx.compose.ui.e.INSTANCE;
            }
            if (i12 != 0) {
                z6 = true;
            }
            if (i14 != 0) {
                objN2 = mVarA2.N();
                if (objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new Function0() { // from class: c0.b
                        public final Object invoke() {
                            return g.j();
                        }
                    };
                    mVarA2.G(objN2);
                }
                function5 = (Function0) objN2;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
            }
            if (z6) {
                mVarA2.s(1788348907);
                if ((458752 & i8) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((i8 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z9 | z10;
                objN = mVarA2.N();
                if (z11) {
                    objN = new Function1() { // from class: c0.c
                        public final Object invoke(Object obj) {
                            return g.k(function5, contextMenuState, (h2.e) obj);
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function1() { // from class: c0.c
                        public final Object invoke(Object obj) {
                            return g.k(function5, contextMenuState, (h2.e) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                eVarA = i.a(eVar2, (Function1) objN);
                mVarA2.q();
            } else {
                mVarA2.s(1788505767);
                mVarA2.q();
                eVarA = eVar2;
            }
            d0 d0VarI1112 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), true);
            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
            i0 i0VarF1112 = mVarA2.f();
            androidx.compose.ui.e eVarE1112 = androidx.compose.ui.c.e(mVarA2, eVarA);
            z2.g.Companion companion1112 = z2.g.INSTANCE;
            function0A = companion1112.a();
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
            z4.b(mVarA, d0VarI1112, companion1112.e());
            z4.b(mVarA, i0VarF1112, companion1112.g());
            function2B = companion1112.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE1112, companion1112.f());
            androidx.compose.foundation.layout.w wVar1112 = androidx.compose.foundation.layout.w.f3820a;
            function3.invoke(mVarA2, Integer.valueOf((i8 >> 18) & 14));
            f(contextMenuState, function4, null, function1, mVarA2, (i8 & 126) | ((i8 << 3) & 7168), 4);
            mVarA2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA2.n();
        }
        z8 = z6;
        function6 = function5;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar1114 = eVar2;
            w3VarC.a(new Function2() { // from class: c0.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(contextMenuState, function0, function1, eVar1114, z8, function6, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, ContextMenuState contextMenuState, h2.e eVar) {
        function0.invoke();
        contextMenuState.b(new ContextMenuState.a.Open(eVar.getPackedValue(), null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ContextMenuState contextMenuState, Function0 function0, Function1 function1, androidx.compose.ui.e eVar, boolean z5, Function0 function2, Function2 function3, int i6, int i7, p008n1.m mVar, int i8) {
        i(contextMenuState, function0, function1, eVar, z5, function2, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
