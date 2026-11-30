package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aI\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "options", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "indexTabSelected", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onTabOptionClicked", "ArrivalWindowTypeTabs", "(Landroidx/compose/ui/e;Ljava/util/List;ILkotlin/jvm/functions/Function1;Ln1/m;II)V", "ArrivalWindowTypeTogglePreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrivalWindowTypeToggle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalWindowTypeToggle.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowTypeToggleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,51:1\n1282#2,6:52\n113#3:58\n*S KotlinDebug\n*F\n+ 1 ArrivalWindowTypeToggle.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/ArrivalWindowTypeToggleKt\n*L\n23#1:52,6\n35#1:58\n*E\n"})
public final class ArrivalWindowTypeToggleKt {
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
    public static final void ArrivalWindowTypeTabs(@Nullable androidx.compose.ui.e eVar, @Nullable List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list, int i, @Nullable Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function1, @Nullable n1.m mVar, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function2;
        int i9;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list3;
        final int i10;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> listEmptyList;
        int i11;
        Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> function4;
        Object objN;
        n1.m mVarA = mVar.A(788980062);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        int i13 = i3 & 2;
        if (i13 == 0) {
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
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i5 != 0) {
                            i11 = 0;
                        } else {
                            i11 = i6;
                        }
                        if (i8 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                                    public final Object invoke(Object obj) {
                                        return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function4 = (Function1) objN;
                        } else {
                            function4 = function2;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                        }
                        com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                        com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar, 0L, 2, (DefaultConstructorMarker) null);
                        long jC = nq.a.C();
                        androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                        long jK = aVar2.k();
                        com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar3 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                        int i14 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                        mVar2 = mVarA;
                        androidx.compose.ui.e eVar5 = eVar4;
                        com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar5, listEmptyList, i11, function4, kVar, jK, jC, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar3, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar2.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar3, 0L, 2, (DefaultConstructorMarker) null), mVar2, i14, 6, 0);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar5;
                        list3 = listEmptyList;
                        i10 = i11;
                        function3 = function4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        list3 = list2;
                        i10 = i6;
                        function3 = function2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                            public final Object invoke(Object obj, Object obj2) {
                                return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i11 = 0;
                    } else {
                        i11 = i6;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function4 = (Function1) objN;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar4 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar2 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar4, 0L, 2, (DefaultConstructorMarker) null);
                    long jC2 = nq.a.C();
                    androidx.compose.ui.graphics.i0.a aVar5 = androidx.compose.ui.graphics.i0.b;
                    long jK2 = aVar5.k();
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar6 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                    int i15 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar6 = eVar4;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar6, listEmptyList, i11, function4, kVar2, jK2, jC2, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar6, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar5.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar4, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar6, 0L, 2, (DefaultConstructorMarker) null), mVar2, i15, 6, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar6;
                    list3 = listEmptyList;
                    i10 = i11;
                    function3 = function4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    list3 = list2;
                    i10 = i6;
                    function3 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i11 = 0;
                    } else {
                        i11 = i6;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function4 = (Function1) objN;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar7 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar3 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar7, 0L, 2, (DefaultConstructorMarker) null);
                    long jC3 = nq.a.C();
                    androidx.compose.ui.graphics.i0.a aVar8 = androidx.compose.ui.graphics.i0.b;
                    long jK3 = aVar8.k();
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar9 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                    int i16 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar7 = eVar4;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar7, listEmptyList, i11, function4, kVar3, jK3, jC3, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar9, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar8.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar7, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar9, 0L, 2, (DefaultConstructorMarker) null), mVar2, i16, 6, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar7;
                    list3 = listEmptyList;
                    i10 = i11;
                    function3 = function4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    list3 = list2;
                    i10 = i6;
                    function3 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i11 = 0;
                } else {
                    i11 = i6;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                            public final Object invoke(Object obj) {
                                return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function4 = (Function1) objN;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar10 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar4 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar10, 0L, 2, (DefaultConstructorMarker) null);
                long jC4 = nq.a.C();
                androidx.compose.ui.graphics.i0.a aVar11 = androidx.compose.ui.graphics.i0.b;
                long jK4 = aVar11.k();
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar12 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                int i17 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                mVar2 = mVarA;
                androidx.compose.ui.e eVar8 = eVar4;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar8, listEmptyList, i11, function4, kVar4, jK4, jC4, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar12, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar11.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar10, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar12, 0L, 2, (DefaultConstructorMarker) null), mVar2, i17, 6, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar8;
                list3 = listEmptyList;
                i10 = i11;
                function3 = function4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                list3 = list2;
                i10 = i6;
                function3 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i5 != 0) {
                        i11 = 0;
                    } else {
                        i11 = i6;
                    }
                    if (i8 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                                public final Object invoke(Object obj) {
                                    return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function4 = (Function1) objN;
                    } else {
                        function4 = function2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                    }
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar13 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar5 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar13, 0L, 2, (DefaultConstructorMarker) null);
                    long jC5 = nq.a.C();
                    androidx.compose.ui.graphics.i0.a aVar14 = androidx.compose.ui.graphics.i0.b;
                    long jK5 = aVar14.k();
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar15 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                    int i18 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                    mVar2 = mVarA;
                    androidx.compose.ui.e eVar9 = eVar4;
                    com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar9, listEmptyList, i11, function4, kVar5, jK5, jC5, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar15, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar14.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar13, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar15, 0L, 2, (DefaultConstructorMarker) null), mVar2, i18, 6, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar9;
                    list3 = listEmptyList;
                    i10 = i11;
                    function3 = function4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    list3 = list2;
                    i10 = i6;
                    function3 = function2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                        public final Object invoke(Object obj, Object obj2) {
                            return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i11 = 0;
                } else {
                    i11 = i6;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                            public final Object invoke(Object obj) {
                                return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function4 = (Function1) objN;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar16 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar6 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar16, 0L, 2, (DefaultConstructorMarker) null);
                long jC6 = nq.a.C();
                androidx.compose.ui.graphics.i0.a aVar17 = androidx.compose.ui.graphics.i0.b;
                long jK6 = aVar17.k();
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar18 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                int i19 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                mVar2 = mVarA;
                androidx.compose.ui.e eVar10 = eVar4;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar10, listEmptyList, i11, function4, kVar6, jK6, jC6, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar18, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar17.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar16, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar18, 0L, 2, (DefaultConstructorMarker) null), mVar2, i19, 6, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar10;
                list3 = listEmptyList;
                i10 = i11;
                function3 = function4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                list3 = list2;
                i10 = i6;
                function3 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i5 != 0) {
                    i11 = 0;
                } else {
                    i11 = i6;
                }
                if (i8 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                            public final Object invoke(Object obj) {
                                return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function4 = (Function1) objN;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
                }
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar19 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar7 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar19, 0L, 2, (DefaultConstructorMarker) null);
                long jC7 = nq.a.C();
                androidx.compose.ui.graphics.i0.a aVar110 = androidx.compose.ui.graphics.i0.b;
                long jK7 = aVar110.k();
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar111 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
                int i110 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
                mVar2 = mVarA;
                androidx.compose.ui.e eVar11 = eVar4;
                com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar11, listEmptyList, i11, function4, kVar7, jK7, jC7, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar111, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar110.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar19, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar111, 0L, 2, (DefaultConstructorMarker) null), mVar2, i110, 6, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar11;
                list3 = listEmptyList;
                i10 = i11;
                function3 = function4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                list3 = list2;
                i10 = i6;
                function3 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                    public final Object invoke(Object obj, Object obj2) {
                        return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (i12 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i13 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i5 != 0) {
                i11 = 0;
            } else {
                i11 = i6;
            }
            if (i8 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f
                        public final Object invoke(Object obj) {
                            return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function4 = (Function1) objN;
            } else {
                function4 = function2;
            }
            if (n1.w.P()) {
                n1.w.Y(788980062, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTabs (ArrivalWindowTypeToggle.kt:23)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar112 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.LEFT;
            com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k kVar8 = new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar112, 0L, 2, (DefaultConstructorMarker) null);
            long jC8 = nq.a.C();
            androidx.compose.ui.graphics.i0.a aVar113 = androidx.compose.ui.graphics.i0.b;
            long jK8 = aVar113.k();
            com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a aVar114 = com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k.a.RIGHT;
            int i111 = (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | (i4 & 7168);
            mVar2 = mVarA;
            androidx.compose.ui.e eVar12 = eVar4;
            com.disney.wdpro.fnb.commons.compose.ui.components.tabs.i.g(eVar12, listEmptyList, i11, function4, kVar8, jK8, jC8, new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar114, 0L, 2, (DefaultConstructorMarker) null), nq.a.d(), androidx.compose.foundation.u.a(x3.h.h(2), nq.a.d()), aVar113.k(), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar112, 0L, 2, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.k(aVar114, 0L, 2, (DefaultConstructorMarker) null), mVar2, i111, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar12;
            list3 = listEmptyList;
            i10 = i11;
            function3 = function4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            list3 = list2;
            i10 = i6;
            function3 = function2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g
                public final Object invoke(Object obj, Object obj2) {
                    return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTabs$lambda$1(eVar3, list3, i10, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowTypeTabs$lambda$0$0(com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowTypeTabs$lambda$1(androidx.compose.ui.e eVar, List list, int i, Function1 function1, int i2, int i3, n1.m mVar, int i4) {
        ArrivalWindowTypeTabs(eVar, list, i, function1, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void ArrivalWindowTypeTogglePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1901081689);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1901081689, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowTypeTogglePreview (ArrivalWindowTypeToggle.kt:43)");
            }
            ArrivalWindowTypeTabs(null, CollectionsKt.listOf(new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j[]{new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j("1", "As Soon As Possible"), new com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j("2", "Schedule for Later")}), 0, null, mVarA, com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j.$stable << 3, 13);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.e
                public final Object invoke(Object obj, Object obj2) {
                    return ArrivalWindowTypeToggleKt.ArrivalWindowTypeTogglePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalWindowTypeTogglePreview$lambda$0(int i, n1.m mVar, int i2) {
        ArrivalWindowTypeTogglePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
