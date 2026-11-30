package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aI\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "arrivalWindowTypeOptions", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "indexTabSelected", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onArrivalTimeWindowTypeSelected", "ArrivalWindowFilters", "(Landroidx/compose/ui/e;Ljava/util/List;ILkotlin/jvm/functions/Function1;Ln1/m;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrivalWindowFilters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalWindowFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowFiltersKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:133\n87#3:56\n84#3,9:57\n94#3:146\n80#4,6:66\n87#4,3:81\n90#4,2:90\n80#4,6:106\n87#4,3:121\n90#4,2:130\n94#4:141\n94#4:145\n391#5,9:72\n400#5:92\n391#5,9:112\n400#5:132\n401#5,2:139\n401#5,2:143\n4360#6,6:84\n4360#6,6:124\n113#7:93\n113#7:94\n113#7:95\n70#8:96\n67#8,9:97\n77#8:142\n*S KotlinDebug\n*F\n+ 1 ArrivalWindowFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowFiltersKt\n*L\n26#1:50,6\n42#1:133,6\n29#1:56\n29#1:57,9\n29#1:146\n29#1:66,6\n29#1:81,3\n29#1:90,2\n33#1:106,6\n33#1:121,3\n33#1:130,2\n33#1:141\n29#1:145\n29#1:72,9\n29#1:92\n33#1:112,9\n33#1:132\n33#1:139,2\n29#1:143,2\n29#1:84,6\n33#1:124,6\n35#1:93\n36#1:94\n37#1:95\n33#1:96\n33#1:97,9\n33#1:142\n*E\n"})
public final class ArrivalWindowFiltersKt {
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
    public static final void ArrivalWindowFilters(@Nullable androidx.compose.ui.e eVar, @Nullable List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list, int i, @Nullable Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function1, @Nullable n1.m mVar, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list2;
        int i5;
        final int i6;
        int i7;
        int i8;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function2;
        int i9;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> listEmptyList;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function3;
        w3 w3VarC;
        Object objN;
        n1.m mVarA = mVar.A(1649998394);
        int i10 = i3 & 1;
        if (i10 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                list2 = list;
                i4 |= mVarA.P(list2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    i6 = i;
                    if (mVarA.w(i6)) {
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
                        if (mVarA.P(function2)) {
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
                    if (mVarA.e(z, i4 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                                    public final Object invoke(Object obj) {
                                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                        }
                        ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                            public final Object invoke(Object obj, Object obj2) {
                                return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA, 54), mVarA, 6);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        listEmptyList = list2;
                    }
                    function3 = function2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar4 = eVar3;
                        final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list3 = listEmptyList;
                        final int i12 = i6;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                            public final Object invoke(Object obj, Object obj2) {
                                return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar4, list3, i12, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.e(z, i4 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    listEmptyList = list2;
                }
                function3 = function2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar5 = eVar3;
                    final List list4 = listEmptyList;
                    final int i13 = i6;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar5, list4, i13, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function2)) {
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
                if (mVarA.e(z, i4 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    listEmptyList = list2;
                }
                function3 = function2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar6 = eVar3;
                    final List list5 = listEmptyList;
                    final int i14 = i6;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar6, list5, i14, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.e(z, i4 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                            public final Object invoke(Object obj) {
                                return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                listEmptyList = list2;
            }
            function3 = function2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar7 = eVar3;
                final List list6 = listEmptyList;
                final int i15 = i6;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar7, list6, i15, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(i6)) {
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
                    if (mVarA.P(function2)) {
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
                if (mVarA.e(z, i4 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                    }
                    ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    listEmptyList = list2;
                }
                function3 = function2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar8 = eVar3;
                    final List list7 = listEmptyList;
                    final int i16 = i6;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar8, list7, i16, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.e(z, i4 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                            public final Object invoke(Object obj) {
                                return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                listEmptyList = list2;
            }
            function3 = function2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar9 = eVar3;
                final List list8 = listEmptyList;
                final int i17 = i6;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar9, list8, i17, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function2)) {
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
            if (mVarA.e(z, i4 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                            public final Object invoke(Object obj) {
                                return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
                }
                ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                listEmptyList = list2;
            }
            function3 = function2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar10 = eVar3;
                final List list9 = listEmptyList;
                final int i18 = i6;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar10, list9, i18, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z, i4 & 1)) {
            if (i10 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i11 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i5 != 0) {
                i6 = 0;
            }
            if (i8 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a
                        public final Object invoke(Object obj) {
                            return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function2 = (Function1) objN;
            }
            if (n1.w.P()) {
                n1.w.Y(1649998394, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters (ArrivalWindowFilters.kt:26)");
            }
            ThemeKt.MobileOrderTheme(v1.v.e(2084225060, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b
                public final Object invoke(Object obj, Object obj2) {
                    return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1(eVar3, listEmptyList, i6, function2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
            listEmptyList = list2;
        }
        function3 = function2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar11 = eVar3;
            final List list10 = listEmptyList;
            final int i19 = i6;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c
                public final Object invoke(Object obj, Object obj2) {
                    return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$2(eVar11, list10, i19, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowFilters$lambda$0$0(com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowFilters$lambda$1(androidx.compose.ui.e eVar, List list, int i, final Function1 function1, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2084225060, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFilters.<anonymous> (ArrivalWindowFilters.kt:28)");
            }
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar.g(), mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarI = i3.i(i3.y(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(12), 0.0f, 0.0f, 13, (Object) null), 0.0f, x3.h.h(350), 1, (Object) null), x3.h.h(48));
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarI);
            Function0 function0A2 = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.d
                    public final Object invoke(Object obj) {
                        return ArrivalWindowFiltersKt.ArrivalWindowFilters$lambda$1$0$0$0$0(function1, (com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                    }
                };
                mVar.G(objN);
            }
            ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs(null, list, i, (Function1) objN, mVar, 0, 1);
            mVar.i();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowFilters$lambda$1$0$0$0$0(Function1 function1, com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "id");
        function1.invoke(jVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowFilters$lambda$2(androidx.compose.ui.e eVar, List list, int i, Function1 function1, int i2, int i3, n1.m mVar, int i4) {
        ArrivalWindowFilters(eVar, list, i, function1, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
