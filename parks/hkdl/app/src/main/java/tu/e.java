package tu;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import av.j;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import u2.d0;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aI\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lav/j;", "arrivalWindowTypeOptions", "", "indexTabSelected", "Lkotlin/Function1;", "", "onArrivalTimeWindowTypeSelected", "e", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrivalWindowFilters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalWindowFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowFiltersKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:133\n87#3:56\n84#3,9:57\n94#3:146\n80#4,6:66\n87#4,3:81\n90#4,2:90\n80#4,6:106\n87#4,3:121\n90#4,2:130\n94#4:141\n94#4:145\n391#5,9:72\n400#5:92\n391#5,9:112\n400#5:132\n401#5,2:139\n401#5,2:143\n4360#6,6:84\n4360#6,6:124\n113#7:93\n113#7:94\n113#7:95\n70#8:96\n67#8,9:97\n77#8:142\n*S KotlinDebug\n*F\n+ 1 ArrivalWindowFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowFiltersKt\n*L\n26#1:50,6\n42#1:133,6\n29#1:56\n29#1:57,9\n29#1:146\n29#1:66,6\n29#1:81,3\n29#1:90,2\n33#1:106,6\n33#1:121,3\n33#1:130,2\n33#1:141\n29#1:145\n29#1:72,9\n29#1:92\n33#1:112,9\n33#1:132\n33#1:139,2\n29#1:143,2\n29#1:84,6\n33#1:124,6\n35#1:93\n36#1:94\n37#1:95\n33#1:96\n33#1:97,9\n33#1:142\n*E\n"})
public final class e {
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void e(Modifier modifier, List<j> list, int i, Function1<? super j, Unit> function1, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        List<j> list2;
        int i5;
        final int i6;
        int i7;
        int i8;
        final Function1<? super j, Unit> function2;
        int i9;
        boolean z;
        final Modifier modifier3;
        final List<j> listEmptyList;
        final Function1<? super j, Unit> function3;
        d3 d3VarF;
        Object objO;
        Composer composerD = composer.D(1649998394);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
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
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hz.a
                                    public final Object invoke(Object obj) {
                                        return e.f((j) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        }
                        if (d.P()) {
                            d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                        }
                        Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                            public final Object invoke(Object obj, Object obj2) {
                                return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerD, 54), composerD, 6);
                        if (d.P()) {
                            d.X();
                        }
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        listEmptyList = list2;
                    }
                    function3 = function2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier4 = modifier3;
                        final List<j> list3 = listEmptyList;
                        final int i13 = i6;
                        d3VarF.a(new Function2() { // from class: hz.c
                            public final Object invoke(Object obj, Object obj2) {
                                return e.i(modifier4, list3, i13, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.a
                                public final Object invoke(Object obj) {
                                    return e.f((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    }
                    if (d.P()) {
                        d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                        public final Object invoke(Object obj, Object obj2) {
                            return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    listEmptyList = list2;
                }
                function3 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier5 = modifier3;
                    final List list4 = listEmptyList;
                    final int i14 = i6;
                    d3VarF.a(new Function2() { // from class: hz.c
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(modifier5, list4, i14, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.a
                                public final Object invoke(Object obj) {
                                    return e.f((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    }
                    if (d.P()) {
                        d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                        public final Object invoke(Object obj, Object obj2) {
                            return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    listEmptyList = list2;
                }
                function3 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier6 = modifier3;
                    final List list5 = listEmptyList;
                    final int i15 = i6;
                    d3VarF.a(new Function2() { // from class: hz.c
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(modifier6, list5, i15, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.a
                            public final Object invoke(Object obj) {
                                return e.f((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function1) objO;
                }
                if (d.P()) {
                    d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                listEmptyList = list2;
            }
            function3 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier7 = modifier3;
                final List list6 = listEmptyList;
                final int i16 = i6;
                d3VarF.a(new Function2() { // from class: hz.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(modifier7, list6, i16, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.a
                                public final Object invoke(Object obj) {
                                    return e.f((j) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    }
                    if (d.P()) {
                        d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                        public final Object invoke(Object obj, Object obj2) {
                            return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, 6);
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    listEmptyList = list2;
                }
                function3 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier8 = modifier3;
                    final List list7 = listEmptyList;
                    final int i17 = i6;
                    d3VarF.a(new Function2() { // from class: hz.c
                        public final Object invoke(Object obj, Object obj2) {
                            return e.i(modifier8, list7, i17, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.a
                            public final Object invoke(Object obj) {
                                return e.f((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function1) objO;
                }
                if (d.P()) {
                    d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                listEmptyList = list2;
            }
            function3 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier9 = modifier3;
                final List list8 = listEmptyList;
                final int i18 = i6;
                d3VarF.a(new Function2() { // from class: hz.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(modifier9, list8, i18, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.a
                            public final Object invoke(Object obj) {
                                return e.f((j) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function1) objO;
                }
                if (d.P()) {
                    d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                    public final Object invoke(Object obj, Object obj2) {
                        return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 6);
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                listEmptyList = list2;
            }
            function3 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier10 = modifier3;
                final List list9 = listEmptyList;
                final int i19 = i6;
                d3VarF.a(new Function2() { // from class: hz.c
                    public final Object invoke(Object obj, Object obj2) {
                        return e.i(modifier10, list9, i19, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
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
            if (i11 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i12 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i5 != 0) {
                i6 = 0;
            }
            if (i8 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: hz.a
                        public final Object invoke(Object obj) {
                            return e.f((j) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function2 = (Function1) objO;
            }
            if (d.P()) {
                d.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
            }
            Function0.b(v.e(2084225060, true, new Function2() { // from class: hz.b
                public final Object invoke(Object obj, Object obj2) {
                    return e.g(modifier3, listEmptyList, i6, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, 6);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
            listEmptyList = list2;
        }
        function3 = function2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier11 = modifier3;
            final List list10 = listEmptyList;
            final int i110 = i6;
            d3VarF.a(new Function2() { // from class: hz.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(modifier11, list10, i110, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, List list, int i, final Function1 function1, Composer composer, int i2) {
        if (composer.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(2084225060, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters.<anonymous> (ArrivalWindowFilters.kt:28)");
            }
            y1.e.a aVar = y1.e.a;
            d0 d0VarA = b0.a(i.a.k(), aVar.g(), composer, 48);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifier);
            w2.g.a aVar2 = w2.g.y0;
            kotlin.jvm.functions.Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            Modifier modifierI = g3.i(g3.y(o2.r(Modifier.a, 0.0f, h.h(12), 0.0f, 0.0f, 13, (Object) null), 0.0f, h.h(350), 1, (Object) null), h.h(48));
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composer, 0));
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = c.e(composer, modifierI);
            kotlin.jvm.functions.Function0 function0A2 = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarI, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: hz.d
                    public final Object invoke(Object obj) {
                        return e.h(function1, (j) obj);
                    }
                };
                composer.I(objO);
            }
            h.c(null, list, i, (Function1) objO, composer, 0, 1);
            composer.l();
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "id");
        function1.invoke(jVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, List list, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        e(modifier, list, i, function1, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
