package tu;

import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import av.i;
import av.j;
import av.k;
import cv.a;
import java.util.List;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aI\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lav/j;", "options", "", "indexTabSelected", "Lkotlin/Function1;", "", "onTabOptionClicked", "c", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrivalWindowTypeToggle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalWindowTypeToggle.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowTypeToggleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,51:1\n1282#2,6:52\n113#3:58\n*S KotlinDebug\n*F\n+ 1 ArrivalWindowTypeToggle.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowTypeToggleKt\n*L\n23#1:52,6\n35#1:58\n*E\n"})
public final class h {
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148  */
    /* JADX WARN: Code duplicated, block: B:77:0x0157  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void c(Modifier modifier, List<j> list, int i, Function1<? super j, Unit> function1, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        List<j> list2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function1<? super j, Unit> function2;
        int i9;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final List<j> list3;
        final int i11;
        final Function1<? super j, Unit> function3;
        d3 d3VarF;
        Modifier modifier4;
        List<j> listEmptyList;
        int i12;
        Function1<? super j, Unit> function4;
        Object objO;
        Composer composerD = composer.D(788980062);
        int i13 = i3 & 1;
        if (i13 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                list2 = list;
                i4 |= composerD.R(list2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    i6 = i;
                    if (composerD.z(i6)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 8;
                if (i8 != 0) {
                    if ((i2 & 3072) == 0) {
                        function2 = function1;
                        if (composerD.R(function2)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i4 & 1)) {
                        if (i13 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i14 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i5 != 0) {
                            i12 = 0;
                        } else {
                            i12 = i6;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hz.f
                                    public final Object invoke(Object obj) {
                                        return h.d((j) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function4 = (Function1) objO;
                        } else {
                            function4 = function2;
                        }
                        if (d.P()) {
                            d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                        }
                        k.a aVar = k.a.LEFT;
                        k kVar = new k(aVar, 0L, 2, (DefaultConstructorMarker) null);
                        long jT = a.t();
                        i0.a aVar2 = i0.b;
                        long j = aVar2.j();
                        k.a aVar3 = k.a.RIGHT;
                        int i15 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                        composer2 = composerD;
                        Modifier modifier5 = modifier4;
                        i.g(modifier5, listEmptyList, i12, function4, kVar, j, jT, new k(aVar3, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar2.j(), new k(aVar, 0L, 2, (DefaultConstructorMarker) null), new k(aVar3, 0L, 2, (DefaultConstructorMarker) null), composer2, i15, 6, 0);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier5;
                        list3 = listEmptyList;
                        i11 = i12;
                        function3 = function4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier3 = modifier2;
                        list3 = list2;
                        i11 = i6;
                        function3 = function2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hz.g
                            public final Object invoke(Object obj, Object obj2) {
                                return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 3072;
                function2 = function1;
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i4 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i12 = 0;
                    } else {
                        i12 = i6;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.f
                                public final Object invoke(Object obj) {
                                    return h.d((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function4 = (Function1) objO;
                    } else {
                        function4 = function2;
                    }
                    if (d.P()) {
                        d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    k.a aVar4 = k.a.LEFT;
                    k kVar2 = new k(aVar4, 0L, 2, (DefaultConstructorMarker) null);
                    long jT2 = a.t();
                    i0.a aVar5 = i0.b;
                    long j2 = aVar5.j();
                    k.a aVar6 = k.a.RIGHT;
                    int i16 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    composer2 = composerD;
                    Modifier modifier6 = modifier4;
                    i.g(modifier6, listEmptyList, i12, function4, kVar2, j2, jT2, new k(aVar6, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar5.j(), new k(aVar4, 0L, 2, (DefaultConstructorMarker) null), new k(aVar6, 0L, 2, (DefaultConstructorMarker) null), composer2, i16, 6, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier6;
                    list3 = listEmptyList;
                    i11 = i12;
                    function3 = function4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    list3 = list2;
                    i11 = i6;
                    function3 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 384;
            i6 = i;
            i8 = i3 & 8;
            if (i8 != 0) {
                if ((i2 & 3072) == 0) {
                    function2 = function1;
                    if (composerD.R(function2)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i4 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i12 = 0;
                    } else {
                        i12 = i6;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.f
                                public final Object invoke(Object obj) {
                                    return h.d((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function4 = (Function1) objO;
                    } else {
                        function4 = function2;
                    }
                    if (d.P()) {
                        d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    k.a aVar7 = k.a.LEFT;
                    k kVar3 = new k(aVar7, 0L, 2, (DefaultConstructorMarker) null);
                    long jT3 = a.t();
                    i0.a aVar8 = i0.b;
                    long j3 = aVar8.j();
                    k.a aVar9 = k.a.RIGHT;
                    int i17 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    composer2 = composerD;
                    Modifier modifier7 = modifier4;
                    i.g(modifier7, listEmptyList, i12, function4, kVar3, j3, jT3, new k(aVar9, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar8.j(), new k(aVar7, 0L, 2, (DefaultConstructorMarker) null), new k(aVar9, 0L, 2, (DefaultConstructorMarker) null), composer2, i17, 6, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier7;
                    list3 = listEmptyList;
                    i11 = i12;
                    function3 = function4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    list3 = list2;
                    i11 = i6;
                    function3 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function2 = function1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i12 = 0;
                } else {
                    i12 = i6;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.f
                            public final Object invoke(Object obj) {
                                return h.d((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function4 = (Function1) objO;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                k.a aVar10 = k.a.LEFT;
                k kVar4 = new k(aVar10, 0L, 2, (DefaultConstructorMarker) null);
                long jT4 = a.t();
                i0.a aVar11 = i0.b;
                long j4 = aVar11.j();
                k.a aVar12 = k.a.RIGHT;
                int i18 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                composer2 = composerD;
                Modifier modifier8 = modifier4;
                i.g(modifier8, listEmptyList, i12, function4, kVar4, j4, jT4, new k(aVar12, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar11.j(), new k(aVar10, 0L, 2, (DefaultConstructorMarker) null), new k(aVar12, 0L, 2, (DefaultConstructorMarker) null), composer2, i18, 6, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier8;
                list3 = listEmptyList;
                i11 = i12;
                function3 = function4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                list3 = list2;
                i11 = i6;
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        list2 = list;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                i6 = i;
                if (composerD.z(i6)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i4 |= i7;
            }
            i8 = i3 & 8;
            if (i8 != 0) {
                if ((i2 & 3072) == 0) {
                    function2 = function1;
                    if (composerD.R(function2)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i4 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i12 = 0;
                    } else {
                        i12 = i6;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.f
                                public final Object invoke(Object obj) {
                                    return h.d((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function4 = (Function1) objO;
                    } else {
                        function4 = function2;
                    }
                    if (d.P()) {
                        d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    k.a aVar13 = k.a.LEFT;
                    k kVar5 = new k(aVar13, 0L, 2, (DefaultConstructorMarker) null);
                    long jT5 = a.t();
                    i0.a aVar14 = i0.b;
                    long j5 = aVar14.j();
                    k.a aVar15 = k.a.RIGHT;
                    int i19 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    composer2 = composerD;
                    Modifier modifier9 = modifier4;
                    i.g(modifier9, listEmptyList, i12, function4, kVar5, j5, jT5, new k(aVar15, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar14.j(), new k(aVar13, 0L, 2, (DefaultConstructorMarker) null), new k(aVar15, 0L, 2, (DefaultConstructorMarker) null), composer2, i19, 6, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier9;
                    list3 = listEmptyList;
                    i11 = i12;
                    function3 = function4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    list3 = list2;
                    i11 = i6;
                    function3 = function2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function2 = function1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i12 = 0;
                } else {
                    i12 = i6;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.f
                            public final Object invoke(Object obj) {
                                return h.d((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function4 = (Function1) objO;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                k.a aVar16 = k.a.LEFT;
                k kVar6 = new k(aVar16, 0L, 2, (DefaultConstructorMarker) null);
                long jT6 = a.t();
                i0.a aVar17 = i0.b;
                long j6 = aVar17.j();
                k.a aVar18 = k.a.RIGHT;
                int i110 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                composer2 = composerD;
                Modifier modifier10 = modifier4;
                i.g(modifier10, listEmptyList, i12, function4, kVar6, j6, jT6, new k(aVar18, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar17.j(), new k(aVar16, 0L, 2, (DefaultConstructorMarker) null), new k(aVar18, 0L, 2, (DefaultConstructorMarker) null), composer2, i110, 6, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier10;
                list3 = listEmptyList;
                i11 = i12;
                function3 = function4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                list3 = list2;
                i11 = i6;
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i6 = i;
        i8 = i3 & 8;
        if (i8 != 0) {
            if ((i2 & 3072) == 0) {
                function2 = function1;
                if (composerD.R(function2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i12 = 0;
                } else {
                    i12 = i6;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.f
                            public final Object invoke(Object obj) {
                                return h.d((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function4 = (Function1) objO;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                k.a aVar19 = k.a.LEFT;
                k kVar7 = new k(aVar19, 0L, 2, (DefaultConstructorMarker) null);
                long jT7 = a.t();
                i0.a aVar110 = i0.b;
                long j7 = aVar110.j();
                k.a aVar111 = k.a.RIGHT;
                int i111 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                composer2 = composerD;
                Modifier modifier11 = modifier4;
                i.g(modifier11, listEmptyList, i12, function4, kVar7, j7, jT7, new k(aVar111, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar110.j(), new k(aVar19, 0L, 2, (DefaultConstructorMarker) null), new k(aVar111, 0L, 2, (DefaultConstructorMarker) null), composer2, i111, 6, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier11;
                list3 = listEmptyList;
                i11 = i12;
                function3 = function4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                list3 = list2;
                i11 = i6;
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function2 = function1;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i13 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i14 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i5 != 0) {
                i12 = 0;
            } else {
                i12 = i6;
            }
            if (i8 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: hz.f
                        public final Object invoke(Object obj) {
                            return h.d((j) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function4 = (Function1) objO;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
            }
            k.a aVar112 = k.a.LEFT;
            k kVar8 = new k(aVar112, 0L, 2, (DefaultConstructorMarker) null);
            long jT8 = a.t();
            i0.a aVar113 = i0.b;
            long j8 = aVar113.j();
            k.a aVar114 = k.a.RIGHT;
            int i112 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
            composer2 = composerD;
            Modifier modifier12 = modifier4;
            i.g(modifier12, listEmptyList, i12, function4, kVar8, j8, jT8, new k(aVar114, 0L, 2, (DefaultConstructorMarker) null), a.c(), u.a(u3.h.h(2), a.c()), aVar113.j(), new k(aVar112, 0L, 2, (DefaultConstructorMarker) null), new k(aVar114, 0L, 2, (DefaultConstructorMarker) null), composer2, i112, 6, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier12;
            list3 = listEmptyList;
            i11 = i12;
            function3 = function4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            list3 = list2;
            i11 = i6;
            function3 = function2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hz.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.e(modifier3, list3, i11, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, List list, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        c(modifier, list, i, function1, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
