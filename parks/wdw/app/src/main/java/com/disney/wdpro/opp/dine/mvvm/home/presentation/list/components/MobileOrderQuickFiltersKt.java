package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "filtersText", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickFilters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "quickFiltersList", "Lkotlin/Function1;", "onToggleFilter", "MobileOrderQuickFilters", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderQuickFiltersPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderQuickFilters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderQuickFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderQuickFiltersKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,38:1\n1282#2,6:39\n1282#2,6:45\n*S KotlinDebug\n*F\n+ 1 MobileOrderQuickFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderQuickFiltersKt\n*L\n15#1:39,6\n17#1:45,6\n*E\n"})
public final class MobileOrderQuickFiltersKt {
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
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderQuickFilters(@Nullable String str, @Nullable Function0<Unit> function0, @Nullable List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list, @Nullable Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        String str2;
        int i3;
        Function0<Unit> function2;
        int i4;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list2;
        int i5;
        int i6;
        int i7;
        boolean z;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function3;
        final String str3;
        final Function0<Unit> function4;
        final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list3;
        w3 w3VarC;
        int i8;
        String str4;
        int i9;
        Function0<Unit> function5;
        List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> listEmptyList;
        Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function6;
        Object objN;
        Object objN2;
        n1.m mVarA = mVar.A(104104811);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= mVarA.P(function2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    list2 = list;
                    if (mVarA.P(list2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (mVarA.P(function1)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                            i8 = i4;
                        } else {
                            i8 = i4;
                            str4 = str2;
                        }
                        if (i11 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function0) objN2;
                            i9 = i6;
                        } else {
                            i9 = i6;
                            function5 = function2;
                        }
                        if (i8 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i9 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                                    public final Object invoke(Object obj) {
                                        return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                        }
                        int i12 = i3 << 6;
                        com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 68);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        str3 = str4;
                        function4 = function5;
                        list3 = listEmptyList;
                        function3 = function6;
                    } else {
                        mVarA.n();
                        function3 = function1;
                        str3 = str2;
                        function4 = function2;
                        list3 = list2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i11 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function0) objN2;
                        i9 = i6;
                    } else {
                        i9 = i6;
                        function5 = function2;
                    }
                    if (i8 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                                public final Object invoke(Object obj) {
                                    return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i13 = i3 << 6;
                    com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 68);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    mVarA.n();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            list2 = list;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i11 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function0) objN2;
                        i9 = i6;
                    } else {
                        i9 = i6;
                        function5 = function2;
                    }
                    if (i8 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                                public final Object invoke(Object obj) {
                                    return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i14 = i3 << 6;
                    com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i14 & 7168) | (57344 & i14) | (i14 & 458752), 68);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    mVarA.n();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i11 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function0) objN2;
                    i9 = i6;
                } else {
                    i9 = i6;
                    function5 = function2;
                }
                if (i8 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i9 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                            public final Object invoke(Object obj) {
                                return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function6 = (Function1) objN;
                } else {
                    function6 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i15 = i3 << 6;
                com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i15 & 7168) | (57344 & i15) | (i15 & 458752), 68);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                mVarA.n();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function0;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                list2 = list;
                if (mVarA.P(list2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i11 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function0) objN2;
                        i9 = i6;
                    } else {
                        i9 = i6;
                        function5 = function2;
                    }
                    if (i8 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i9 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                                public final Object invoke(Object obj) {
                                    return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i16 = i3 << 6;
                    com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i16 & 7168) | (57344 & i16) | (i16 & 458752), 68);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    mVarA.n();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i11 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function0) objN2;
                    i9 = i6;
                } else {
                    i9 = i6;
                    function5 = function2;
                }
                if (i8 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i9 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                            public final Object invoke(Object obj) {
                                return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function6 = (Function1) objN;
                } else {
                    function6 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i17 = i3 << 6;
                com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i17 & 7168) | (57344 & i17) | (i17 & 458752), 68);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                mVarA.n();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (mVarA.P(function1)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i10 != 0) {
                    str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i11 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function0) objN2;
                    i9 = i6;
                } else {
                    i9 = i6;
                    function5 = function2;
                }
                if (i8 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i9 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                            public final Object invoke(Object obj) {
                                return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function6 = (Function1) objN;
                } else {
                    function6 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i18 = i3 << 6;
                com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i18 & 7168) | (57344 & i18) | (i18 & 458752), 68);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                mVarA.n();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i10 != 0) {
                str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                i8 = i4;
            } else {
                i8 = i4;
                str4 = str2;
            }
            if (i11 != 0) {
                objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN2);
                }
                function5 = (Function0) objN2;
                i9 = i6;
            } else {
                i9 = i6;
                function5 = function2;
            }
            if (i8 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i9 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t1
                        public final Object invoke(Object obj) {
                            return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function6 = (Function1) objN;
            } else {
                function6 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
            }
            int i19 = i3 << 6;
            com.disney.wdpro.fnb.commons.compose.ui.components.filters.w.i(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), str4, (l2.d) null, function5, listEmptyList, function6, (String) null, mVarA, ((i3 << 3) & 112) | 6 | (i19 & 7168) | (57344 & i19) | (i19 & 458752), 68);
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str4;
            function4 = function5;
            list3 = listEmptyList;
            function3 = function6;
        } else {
            mVarA.n();
            function3 = function1;
            str3 = str2;
            function4 = function2;
            list3 = list2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderQuickFiltersKt.MobileOrderQuickFilters$lambda$2(str3, function4, list3, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderQuickFilters$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderQuickFilters$lambda$2(String str, Function0 function0, List list, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        MobileOrderQuickFilters(str, function0, list, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderQuickFiltersPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(19746489);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(19746489, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFiltersPreview (MobileOrderQuickFilters.kt:29)");
            }
            MobileOrderQuickFilters("Filters", null, CollectionsKt.listOf(new com.disney.wdpro.fnb.commons.compose.ui.components.filters.n[]{new com.disney.wdpro.fnb.commons.compose.ui.components.filters.n((String) null, "Available Now", false, false, 9, (DefaultConstructorMarker) null), new com.disney.wdpro.fnb.commons.compose.ui.components.filters.n((String) null, "Nearby", false, false, 9, (DefaultConstructorMarker) null)}), null, mVarA, (com.disney.wdpro.fnb.commons.compose.ui.components.filters.n.$stable << 6) | 6, 10);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.r1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderQuickFiltersKt.MobileOrderQuickFiltersPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderQuickFiltersPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderQuickFiltersPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
