package b0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.q3;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001ap\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aH\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lb0/q;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lb0/o;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "onOpenGesture", "content", "i", "(Lb0/q;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "f", "(Lb0/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuArea.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,88:1\n1282#2,6:89\n1282#2,6:95\n1282#2,6:142\n70#3:101\n67#3,9:102\n77#3:141\n80#4,6:111\n87#4,3:126\n90#4,2:135\n94#4:140\n391#5,9:117\n400#5,3:137\n4360#6,6:129\n*S KotlinDebug\n*F\n+ 1 ContextMenuArea.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuArea_androidKt\n*L\n45#1:89,6\n50#1:95,6\n79#1:142,6\n57#1:101\n57#1:102,9\n57#1:141\n57#1:111,6\n57#1:126,3\n57#1:135,2\n57#1:140\n57#1:117,9\n57#1:137,3\n57#1:129,6\n*E\n"})
public final class g {
    public static final void f(final ContextMenuState contextMenuState, final Function0<Unit> function0, Modifier modifier, final Function1<? super o, Unit> function1, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composer2;
        final Modifier modifier2;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerD = composer.D(645832757);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(contextMenuState) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        int i9 = i7 & 4;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(645832757, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.android.kt:73)");
            }
            ContextMenuState.a aVarA = contextMenuState.a();
            if (aVarA instanceof ContextMenuState.a.Open) {
                ContextMenuState.a.Open open = (ContextMenuState.a.Open) aVarA;
                boolean zChanged = composerD.changed(open);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    l lVar = new l(u3.o.d(open.getOffset()), (Function2) null, 2, (DefaultConstructorMarker) null);
                    composerD.I(lVar);
                    objO = lVar;
                }
                composer2 = composerD;
                y.o((l) objO, function0, modifier2, function1, composer2, i8 & 8176, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: b0.e
                        public final Object invoke(Object obj, Object obj2) {
                            return g.g(contextMenuState, function0, modifier2, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            }
            d3VarF.a(function2);
        }
        composer2 = composerD;
        composer2.r();
        modifier2 = modifier;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: b0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(contextMenuState, function0, modifier2, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ContextMenuState contextMenuState, Function0 function0, Modifier modifier, Function1 function1, int i6, int i7, Composer composer, int i8) {
        f(contextMenuState, function0, modifier, function1, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ContextMenuState contextMenuState, Function0 function0, Modifier modifier, Function1 function1, int i6, int i7, Composer composer, int i8) {
        f(contextMenuState, function0, modifier, function1, composer, k2.a(i6 | 1), i7);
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
    public static final void i(final ContextMenuState contextMenuState, final Function0<Unit> function0, final Function1<? super o, Unit> function1, Modifier modifier, boolean z6, Function0<Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Function0<Unit> function4;
        int i9;
        int i10;
        Modifier modifier2;
        int i11;
        int i12;
        boolean z7;
        int i13;
        int i14;
        final Function0<Unit> function5;
        int i15;
        int i16;
        boolean z8;
        final boolean z9;
        final Function0<Unit> function6;
        d3 d3VarF;
        Modifier modifierA;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objO;
        Object objO2;
        Composer composerD = composer.D(1877873755);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(contextMenuState) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function4 = function0;
                i8 |= composerD.R(function4) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                if ((i6 & 384) == 0) {
                    if (composerD.R(function1)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i8 |= i9;
                }
                i10 = i7 & 8;
                if (i10 != 0) {
                    if ((i6 & 3072) == 0) {
                        modifier2 = modifier;
                        if (composerD.changed(modifier2)) {
                            i11 = 2048;
                        } else {
                            i11 = 1024;
                        }
                        i8 |= i11;
                    }
                    i12 = i7 & 16;
                    if (i12 != 0) {
                        if ((i6 & 24576) == 0) {
                            z7 = z6;
                            if (composerD.w(z7)) {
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
                                if (composerD.R(function5)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                            if ((i7 & 64) != 0) {
                                i8 |= 1572864;
                            } else if ((i6 & 1572864) == 0) {
                                if (composerD.R(function3)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i8 |= i16;
                            }
                            if ((i8 & 599187) != 599186) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i8 & 1)) {
                                if (i10 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if (i14 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = new Function0() { // from class: b0.b
                                            public final Object invoke() {
                                                return g.j();
                                            }
                                        };
                                        composerD.I(objO2);
                                    }
                                    function5 = (Function0) objO2;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                                }
                                if (z7) {
                                    composerD.v(1788348907);
                                    if ((458752 & i8) == 131072) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if ((i8 & 14) == 4) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    z12 = z10 | z11;
                                    objO = composerD.O();
                                    if (z12 || objO == Composer.INSTANCE.a()) {
                                        objO = new Function1() { // from class: b0.c
                                            public final Object invoke(Object obj) {
                                                return g.k(function5, contextMenuState, (e2.e) obj);
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    modifierA = i.a(modifier2, (Function1) objO);
                                    composerD.t();
                                } else {
                                    composerD.v(1788505767);
                                    composerD.t();
                                    modifierA = modifier2;
                                }
                                d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                                c0 c0VarI = composerD.i();
                                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                                w2.g.Companion companion = w2.g.INSTANCE;
                                function0A = companion.a();
                                if (composerD.E() == null) {
                                    p008k1.g.d();
                                }
                                composerD.n();
                                if (composerD.getInserting()) {
                                    composerD.V(function0A);
                                } else {
                                    composerD.j();
                                }
                                composerA = q3.a(composerD);
                                q3.b(composerA, d0VarI, companion.e());
                                q3.b(composerA, c0VarI, companion.g());
                                function2B = companion.b();
                                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                    composerA.I(Integer.valueOf(iHashCode));
                                    composerA.e(Integer.valueOf(iHashCode), function2B);
                                }
                                q3.b(composerA, modifierE, companion.f());
                                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                                composerD.l();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                            } else {
                                composerD.r();
                            }
                            z9 = z7;
                            function6 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                final Modifier modifier3 = modifier2;
                                d3VarF.a(new Function2() { // from class: b0.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return g.l(contextMenuState, function0, function1, modifier3, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 196608;
                        function5 = function2;
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if (i14 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function0() { // from class: b0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z7) {
                                composerD.v(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z10 | z11;
                                objO = composerD.O();
                                if (z12) {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                } else {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                modifierA = i.a(modifier2, (Function1) objO);
                                composerD.t();
                            } else {
                                composerD.v(1788505767);
                                composerD.t();
                                modifierA = modifier2;
                            }
                            d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            c0 c0VarI2 = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA);
                            w2.g.Companion companion2 = w2.g.INSTANCE;
                            function0A = companion2.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI2, companion2.e());
                            q3.b(composerA, c0VarI2, companion2.g());
                            function2B = companion2.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE2, companion2.f());
                            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
                            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                        }
                        z9 = z7;
                        function6 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier4 = modifier2;
                            d3VarF.a(new Function2() { // from class: b0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, modifier4, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    z7 = z6;
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (composerD.R(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if (i14 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function0() { // from class: b0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z7) {
                                composerD.v(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z10 | z11;
                                objO = composerD.O();
                                if (z12) {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                } else {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                modifierA = i.a(modifier2, (Function1) objO);
                                composerD.t();
                            } else {
                                composerD.v(1788505767);
                                composerD.t();
                                modifierA = modifier2;
                            }
                            d0 d0VarI3 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            c0 c0VarI3 = composerD.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA);
                            w2.g.Companion companion3 = w2.g.INSTANCE;
                            function0A = companion3.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI3, companion3.e());
                            q3.b(composerA, c0VarI3, companion3.g());
                            function2B = companion3.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE3, companion3.f());
                            androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.f3649a;
                            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                        }
                        z9 = z7;
                        function6 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier5 = modifier2;
                            d3VarF.a(new Function2() { // from class: b0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, modifier5, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI4 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion4 = w2.g.INSTANCE;
                        function0A = companion4.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI4, companion4.e());
                        q3.b(composerA, c0VarI4, companion4.g());
                        function2B = companion4.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE4, companion4.f());
                        androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier6 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier6, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                modifier2 = modifier;
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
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
                            if (composerD.R(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if (i14 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function0() { // from class: b0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z7) {
                                composerD.v(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z10 | z11;
                                objO = composerD.O();
                                if (z12) {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                } else {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                modifierA = i.a(modifier2, (Function1) objO);
                                composerD.t();
                            } else {
                                composerD.v(1788505767);
                                composerD.t();
                                modifierA = modifier2;
                            }
                            d0 d0VarI5 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            c0 c0VarI5 = composerD.i();
                            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierA);
                            w2.g.Companion companion5 = w2.g.INSTANCE;
                            function0A = companion5.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI5, companion5.e());
                            q3.b(composerA, c0VarI5, companion5.g());
                            function2B = companion5.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE5, companion5.f());
                            androidx.compose.foundation.layout.v vVar5 = androidx.compose.foundation.layout.v.f3649a;
                            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                        }
                        z9 = z7;
                        function6 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier7 = modifier2;
                            d3VarF.a(new Function2() { // from class: b0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, modifier7, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI6 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI6 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion6 = w2.g.INSTANCE;
                        function0A = companion6.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI6, companion6.e());
                        q3.b(composerA, c0VarI6, companion6.g());
                        function2B = companion6.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE6, companion6.f());
                        androidx.compose.foundation.layout.v vVar6 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier8 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier8, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z7 = z6;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI7 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI7 = composerD.i();
                        Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion7 = w2.g.INSTANCE;
                        function0A = companion7.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI7, companion7.e());
                        q3.b(composerA, c0VarI7, companion7.g());
                        function2B = companion7.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE7, companion7.f());
                        androidx.compose.foundation.layout.v vVar7 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier9 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier9, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI8 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI8 = composerD.i();
                    Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion8 = w2.g.INSTANCE;
                    function0A = companion8.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI8, companion8.e());
                    q3.b(composerA, c0VarI8, companion8.g());
                    function2B = companion8.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE8, companion8.f());
                    androidx.compose.foundation.layout.v vVar8 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier10 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier10, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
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
                            if (composerD.R(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if (i14 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function0() { // from class: b0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z7) {
                                composerD.v(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z10 | z11;
                                objO = composerD.O();
                                if (z12) {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                } else {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                modifierA = i.a(modifier2, (Function1) objO);
                                composerD.t();
                            } else {
                                composerD.v(1788505767);
                                composerD.t();
                                modifierA = modifier2;
                            }
                            d0 d0VarI9 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            c0 c0VarI9 = composerD.i();
                            Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierA);
                            w2.g.Companion companion9 = w2.g.INSTANCE;
                            function0A = companion9.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI9, companion9.e());
                            q3.b(composerA, c0VarI9, companion9.g());
                            function2B = companion9.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE9, companion9.f());
                            androidx.compose.foundation.layout.v vVar9 = androidx.compose.foundation.layout.v.f3649a;
                            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                        }
                        z9 = z7;
                        function6 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier11 = modifier2;
                            d3VarF.a(new Function2() { // from class: b0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, modifier11, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI10 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI10 = composerD.i();
                        Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion10 = w2.g.INSTANCE;
                        function0A = companion10.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI10, companion10.e());
                        q3.b(composerA, c0VarI10, companion10.g());
                        function2B = companion10.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE10, companion10.f());
                        androidx.compose.foundation.layout.v vVar10 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier12 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier12, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z7 = z6;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI11 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI11 = composerD.i();
                        Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion11 = w2.g.INSTANCE;
                        function0A = companion11.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI11, companion11.e());
                        q3.b(composerA, c0VarI11, companion11.g());
                        function2B = companion11.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE11, companion11.f());
                        androidx.compose.foundation.layout.v vVar11 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier13 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier13, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI12 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI12 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion12 = w2.g.INSTANCE;
                    function0A = companion12.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI12, companion12.e());
                    q3.b(composerA, c0VarI12, companion12.g());
                    function2B = companion12.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE12, companion12.f());
                    androidx.compose.foundation.layout.v vVar12 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier14 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier14, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            modifier2 = modifier;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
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
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI13 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI13 = composerD.i();
                        Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion13 = w2.g.INSTANCE;
                        function0A = companion13.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI13, companion13.e());
                        q3.b(composerA, c0VarI13, companion13.g());
                        function2B = companion13.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE13, companion13.f());
                        androidx.compose.foundation.layout.v vVar13 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier15 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier15, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI14 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI14 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion14 = w2.g.INSTANCE;
                    function0A = companion14.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI14, companion14.e());
                    q3.b(composerA, c0VarI14, companion14.g());
                    function2B = companion14.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE14, companion14.f());
                    androidx.compose.foundation.layout.v vVar14 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier16 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier16, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z7 = z6;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI15 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI15 = composerD.i();
                    Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion15 = w2.g.INSTANCE;
                    function0A = companion15.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI15, companion15.e());
                    q3.b(composerA, c0VarI15, companion15.g());
                    function2B = companion15.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE15, companion15.f());
                    androidx.compose.foundation.layout.v vVar15 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier17 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier17, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if (i14 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: b0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z7) {
                    composerD.v(1788348907);
                    if ((458752 & i8) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z10 | z11;
                    objO = composerD.O();
                    if (z12) {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierA = i.a(modifier2, (Function1) objO);
                    composerD.t();
                } else {
                    composerD.v(1788505767);
                    composerD.t();
                    modifierA = modifier2;
                }
                d0 d0VarI16 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI16 = composerD.i();
                Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion16 = w2.g.INSTANCE;
                function0A = companion16.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI16, companion16.e());
                q3.b(composerA, c0VarI16, companion16.g());
                function2B = companion16.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE16, companion16.f());
                androidx.compose.foundation.layout.v vVar16 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            z9 = z7;
            function6 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier18 = modifier2;
                d3VarF.a(new Function2() { // from class: b0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, modifier18, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function4 = function0;
        if ((i7 & 4) != 0) {
            if ((i6 & 384) == 0) {
                if (composerD.R(function1)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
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
                            if (composerD.R(function5)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((i7 & 64) != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i10 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if (i14 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function0() { // from class: b0.b
                                        public final Object invoke() {
                                            return g.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                            }
                            if (z7) {
                                composerD.v(1788348907);
                                if ((458752 & i8) == 131072) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((i8 & 14) == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z10 | z11;
                                objO = composerD.O();
                                if (z12) {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                } else {
                                    objO = new Function1() { // from class: b0.c
                                        public final Object invoke(Object obj) {
                                            return g.k(function5, contextMenuState, (e2.e) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                modifierA = i.a(modifier2, (Function1) objO);
                                composerD.t();
                            } else {
                                composerD.v(1788505767);
                                composerD.t();
                                modifierA = modifier2;
                            }
                            d0 d0VarI17 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            c0 c0VarI17 = composerD.i();
                            Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierA);
                            w2.g.Companion companion17 = w2.g.INSTANCE;
                            function0A = companion17.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI17, companion17.e());
                            q3.b(composerA, c0VarI17, companion17.g());
                            function2B = companion17.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE17, companion17.f());
                            androidx.compose.foundation.layout.v vVar17 = androidx.compose.foundation.layout.v.f3649a;
                            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                        } else {
                            composerD.r();
                        }
                        z9 = z7;
                        function6 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier19 = modifier2;
                            d3VarF.a(new Function2() { // from class: b0.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return g.l(contextMenuState, function0, function1, modifier19, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI18 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI18 = composerD.i();
                        Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion18 = w2.g.INSTANCE;
                        function0A = companion18.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI18, companion18.e());
                        q3.b(composerA, c0VarI18, companion18.g());
                        function2B = companion18.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE18, companion18.f());
                        androidx.compose.foundation.layout.v vVar18 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier110 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier110, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z7 = z6;
                i14 = i7 & 32;
                if (i14 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI19 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI19 = composerD.i();
                        Modifier modifierE19 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion19 = w2.g.INSTANCE;
                        function0A = companion19.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI19, companion19.e());
                        q3.b(composerA, c0VarI19, companion19.g());
                        function2B = companion19.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE19, companion19.f());
                        androidx.compose.foundation.layout.v vVar19 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier111 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier111, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI110 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI110 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion110 = w2.g.INSTANCE;
                    function0A = companion110.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI110, companion110.e());
                    q3.b(composerA, c0VarI110, companion110.g());
                    function2B = companion110.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE110, companion110.f());
                    androidx.compose.foundation.layout.v vVar110 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier112 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier112, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            modifier2 = modifier;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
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
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI111 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI111 = composerD.i();
                        Modifier modifierE111 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion111 = w2.g.INSTANCE;
                        function0A = companion111.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI111, companion111.e());
                        q3.b(composerA, c0VarI111, companion111.g());
                        function2B = companion111.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE111, companion111.f());
                        androidx.compose.foundation.layout.v vVar111 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier113 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier113, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI112 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI112 = composerD.i();
                    Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion112 = w2.g.INSTANCE;
                    function0A = companion112.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI112, companion112.e());
                    q3.b(composerA, c0VarI112, companion112.g());
                    function2B = companion112.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE112, companion112.f());
                    androidx.compose.foundation.layout.v vVar112 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier114 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier114, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z7 = z6;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI113 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI113 = composerD.i();
                    Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion113 = w2.g.INSTANCE;
                    function0A = companion113.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI113, companion113.e());
                    q3.b(composerA, c0VarI113, companion113.g());
                    function2B = companion113.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE113, companion113.f());
                    androidx.compose.foundation.layout.v vVar113 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier115 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier115, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if (i14 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: b0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z7) {
                    composerD.v(1788348907);
                    if ((458752 & i8) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z10 | z11;
                    objO = composerD.O();
                    if (z12) {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierA = i.a(modifier2, (Function1) objO);
                    composerD.t();
                } else {
                    composerD.v(1788505767);
                    composerD.t();
                    modifierA = modifier2;
                }
                d0 d0VarI114 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI114 = composerD.i();
                Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion114 = w2.g.INSTANCE;
                function0A = companion114.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI114, companion114.e());
                q3.b(composerA, c0VarI114, companion114.g());
                function2B = companion114.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE114, companion114.f());
                androidx.compose.foundation.layout.v vVar114 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            z9 = z7;
            function6 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier116 = modifier2;
                d3VarF.a(new Function2() { // from class: b0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, modifier116, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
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
                        if (composerD.R(function5)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((i7 & 64) != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if (i14 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function0() { // from class: b0.b
                                    public final Object invoke() {
                                        return g.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                        }
                        if (z7) {
                            composerD.v(1788348907);
                            if ((458752 & i8) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((i8 & 14) == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z10 | z11;
                            objO = composerD.O();
                            if (z12) {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function1() { // from class: b0.c
                                    public final Object invoke(Object obj) {
                                        return g.k(function5, contextMenuState, (e2.e) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            modifierA = i.a(modifier2, (Function1) objO);
                            composerD.t();
                        } else {
                            composerD.v(1788505767);
                            composerD.t();
                            modifierA = modifier2;
                        }
                        d0 d0VarI115 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI115 = composerD.i();
                        Modifier modifierE115 = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.Companion companion115 = w2.g.INSTANCE;
                        function0A = companion115.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI115, companion115.e());
                        q3.b(composerA, c0VarI115, companion115.g());
                        function2B = companion115.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE115, companion115.f());
                        androidx.compose.foundation.layout.v vVar115 = androidx.compose.foundation.layout.v.f3649a;
                        function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                        f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    z9 = z7;
                    function6 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier117 = modifier2;
                        d3VarF.a(new Function2() { // from class: b0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return g.l(contextMenuState, function0, function1, modifier117, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI116 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI116 = composerD.i();
                    Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion116 = w2.g.INSTANCE;
                    function0A = companion116.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI116, companion116.e());
                    q3.b(composerA, c0VarI116, companion116.g());
                    function2B = companion116.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE116, companion116.f());
                    androidx.compose.foundation.layout.v vVar116 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier118 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier118, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z7 = z6;
            i14 = i7 & 32;
            if (i14 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI117 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI117 = composerD.i();
                    Modifier modifierE117 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion117 = w2.g.INSTANCE;
                    function0A = companion117.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI117, companion117.e());
                    q3.b(composerA, c0VarI117, companion117.g());
                    function2B = companion117.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE117, companion117.f());
                    androidx.compose.foundation.layout.v vVar117 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier119 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier119, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if (i14 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: b0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z7) {
                    composerD.v(1788348907);
                    if ((458752 & i8) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z10 | z11;
                    objO = composerD.O();
                    if (z12) {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierA = i.a(modifier2, (Function1) objO);
                    composerD.t();
                } else {
                    composerD.v(1788505767);
                    composerD.t();
                    modifierA = modifier2;
                }
                d0 d0VarI118 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI118 = composerD.i();
                Modifier modifierE118 = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion118 = w2.g.INSTANCE;
                function0A = companion118.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI118, companion118.e());
                q3.b(composerA, c0VarI118, companion118.g());
                function2B = companion118.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE118, companion118.f());
                androidx.compose.foundation.layout.v vVar118 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            z9 = z7;
            function6 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1110 = modifier2;
                d3VarF.a(new Function2() { // from class: b0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, modifier1110, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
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
                    if (composerD.R(function5)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((i7 & 64) != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if (i14 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = new Function0() { // from class: b0.b
                                public final Object invoke() {
                                    return g.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                    }
                    if (z7) {
                        composerD.v(1788348907);
                        if ((458752 & i8) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((i8 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 | z11;
                        objO = composerD.O();
                        if (z12) {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: b0.c
                                public final Object invoke(Object obj) {
                                    return g.k(function5, contextMenuState, (e2.e) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierA = i.a(modifier2, (Function1) objO);
                        composerD.t();
                    } else {
                        composerD.v(1788505767);
                        composerD.t();
                        modifierA = modifier2;
                    }
                    d0 d0VarI119 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI119 = composerD.i();
                    Modifier modifierE119 = androidx.compose.ui.c.e(composerD, modifierA);
                    w2.g.Companion companion119 = w2.g.INSTANCE;
                    function0A = companion119.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI119, companion119.e());
                    q3.b(composerA, c0VarI119, companion119.g());
                    function2B = companion119.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE119, companion119.f());
                    androidx.compose.foundation.layout.v vVar119 = androidx.compose.foundation.layout.v.f3649a;
                    function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                    f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                z9 = z7;
                function6 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier1111 = modifier2;
                    d3VarF.a(new Function2() { // from class: b0.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.l(contextMenuState, function0, function1, modifier1111, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if (i14 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: b0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z7) {
                    composerD.v(1788348907);
                    if ((458752 & i8) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z10 | z11;
                    objO = composerD.O();
                    if (z12) {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierA = i.a(modifier2, (Function1) objO);
                    composerD.t();
                } else {
                    composerD.v(1788505767);
                    composerD.t();
                    modifierA = modifier2;
                }
                d0 d0VarI1110 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI1110 = composerD.i();
                Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion1110 = w2.g.INSTANCE;
                function0A = companion1110.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI1110, companion1110.e());
                q3.b(composerA, c0VarI1110, companion1110.g());
                function2B = companion1110.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE1110, companion1110.f());
                androidx.compose.foundation.layout.v vVar1110 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            z9 = z7;
            function6 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1112 = modifier2;
                d3VarF.a(new Function2() { // from class: b0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, modifier1112, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        z7 = z6;
        i14 = i7 & 32;
        if (i14 != 0) {
            if ((196608 & i6) == 0) {
                function5 = function2;
                if (composerD.R(function5)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if (i14 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: b0.b
                            public final Object invoke() {
                                return g.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
                }
                if (z7) {
                    composerD.v(1788348907);
                    if ((458752 & i8) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z10 | z11;
                    objO = composerD.O();
                    if (z12) {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: b0.c
                            public final Object invoke(Object obj) {
                                return g.k(function5, contextMenuState, (e2.e) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierA = i.a(modifier2, (Function1) objO);
                    composerD.t();
                } else {
                    composerD.v(1788505767);
                    composerD.t();
                    modifierA = modifier2;
                }
                d0 d0VarI1111 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI1111 = composerD.i();
                Modifier modifierE1111 = androidx.compose.ui.c.e(composerD, modifierA);
                w2.g.Companion companion1111 = w2.g.INSTANCE;
                function0A = companion1111.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI1111, companion1111.e());
                q3.b(composerA, c0VarI1111, companion1111.g());
                function2B = companion1111.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE1111, companion1111.f());
                androidx.compose.foundation.layout.v vVar1111 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
                f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            z9 = z7;
            function6 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier1113 = modifier2;
                d3VarF.a(new Function2() { // from class: b0.d
                    public final Object invoke(Object obj, Object obj2) {
                        return g.l(contextMenuState, function0, function1, modifier1113, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function5 = function2;
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.R(function3)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i8 |= i16;
        }
        if ((i8 & 599187) != 599186) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i12 != 0) {
                z7 = true;
            }
            if (i14 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = new Function0() { // from class: b0.b
                        public final Object invoke() {
                            return g.j();
                        }
                    };
                    composerD.I(objO2);
                }
                function5 = (Function0) objO2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1877873755, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
            }
            if (z7) {
                composerD.v(1788348907);
                if ((458752 & i8) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i8 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z10 | z11;
                objO = composerD.O();
                if (z12) {
                    objO = new Function1() { // from class: b0.c
                        public final Object invoke(Object obj) {
                            return g.k(function5, contextMenuState, (e2.e) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: b0.c
                        public final Object invoke(Object obj) {
                            return g.k(function5, contextMenuState, (e2.e) obj);
                        }
                    };
                    composerD.I(objO);
                }
                modifierA = i.a(modifier2, (Function1) objO);
                composerD.t();
            } else {
                composerD.v(1788505767);
                composerD.t();
                modifierA = modifier2;
            }
            d0 d0VarI1112 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), true);
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            c0 c0VarI1112 = composerD.i();
            Modifier modifierE1112 = androidx.compose.ui.c.e(composerD, modifierA);
            w2.g.Companion companion1112 = w2.g.INSTANCE;
            function0A = companion1112.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI1112, companion1112.e());
            q3.b(composerA, c0VarI1112, companion1112.g());
            function2B = companion1112.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE1112, companion1112.f());
            androidx.compose.foundation.layout.v vVar1112 = androidx.compose.foundation.layout.v.f3649a;
            function3.invoke(composerD, Integer.valueOf((i8 >> 18) & 14));
            f(contextMenuState, function4, null, function1, composerD, (i8 & 126) | ((i8 << 3) & 7168), 4);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        z9 = z7;
        function6 = function5;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier1114 = modifier2;
            d3VarF.a(new Function2() { // from class: b0.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(contextMenuState, function0, function1, modifier1114, z9, function6, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, ContextMenuState contextMenuState, e2.e eVar) {
        function0.invoke();
        contextMenuState.b(new ContextMenuState.a.Open(eVar.getPackedValue(), null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ContextMenuState contextMenuState, Function0 function0, Function1 function1, Modifier modifier, boolean z6, Function0 function2, Function2 function3, int i6, int i7, Composer composer, int i8) {
        i(contextMenuState, function0, function1, modifier, z6, function2, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
