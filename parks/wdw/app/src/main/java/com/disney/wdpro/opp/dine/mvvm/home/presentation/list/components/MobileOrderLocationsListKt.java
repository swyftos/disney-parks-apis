package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a»\u0001\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\n2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u000e2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "filtersText", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickFilters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "quickFiltersList", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "mobileOrderListSections", "Lkotlin/Function2;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onLocationImageClicked", "Lkotlin/Function1;", "onLocationCardClicked", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "onArrivalWindowClicked", "onToggleFilter", "Leq/n;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSectionClicked", "MobileOrderLocationsList", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLocationsList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLocationsList.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationsListKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1282#2,6:55\n1282#2,6:61\n87#3:67\n83#3,10:68\n94#3:111\n80#4,6:78\n87#4,3:93\n90#4,2:102\n94#4:110\n391#5,9:84\n400#5:104\n401#5,2:108\n4360#6,6:96\n113#7:105\n1869#8,2:106\n*S KotlinDebug\n*F\n+ 1 MobileOrderLocationsList.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationsListKt\n*L\n23#1:55,6\n29#1:61,6\n33#1:67\n33#1:68,10\n33#1:111\n33#1:78,6\n33#1:93,3\n33#1:102,2\n33#1:110\n33#1:84,9\n33#1:104\n33#1:108,2\n33#1:96,6\n34#1:105\n41#1:106,2\n*E\n"})
public final class MobileOrderLocationsListKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0173  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00af  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0127  */
    /* JADX WARN: Code duplicated, block: B:90:0x0133  */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0163  */
    /* JADX WARN: Code duplicated, block: B:98:0x0168  */
    public static final void MobileOrderLocationsList(@NotNull final String str, @Nullable Function0<Unit> function0, @NotNull final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list, @NotNull final List<MobileOrderListSectionModel> list2, @NotNull final Function2<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, ? super Integer, Unit> function2, @NotNull final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, Unit> function1, @NotNull final Function2<? super MobileOrderLocationCardModel, ? super Integer, Unit> function3, @Nullable Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function4, @NotNull final Function2<? super eq.n, ? super Boolean, Unit> function5, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function6;
        int i4;
        Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function7;
        int i5;
        boolean z;
        final Function0<Unit> function8;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function9;
        w3 w3VarC;
        final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, Unit> function10;
        Object objN;
        Object objN2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(str, "filtersText");
        Intrinsics.checkNotNullParameter(list, "quickFiltersList");
        Intrinsics.checkNotNullParameter(list2, "mobileOrderListSections");
        Intrinsics.checkNotNullParameter(function2, "onLocationImageClicked");
        Intrinsics.checkNotNullParameter(function1, "onLocationCardClicked");
        Intrinsics.checkNotNullParameter(function3, "onArrivalWindowClicked");
        Intrinsics.checkNotNullParameter(function5, "onSectionClicked");
        n1.m mVarA = mVar.A(-463117012);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                function6 = function0;
                i3 |= mVarA.P(function6) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (mVarA.P(list)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i3 |= i11;
            }
            if ((i & 3072) == 0) {
                if (mVarA.P(list2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i3 |= i10;
            }
            if ((i & 24576) == 0) {
                if (mVarA.P(function2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if (mVarA.P(function1)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((1572864 & i) == 0) {
                if (mVarA.P(function3)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                if ((i & 100663296) == 0) {
                    if (mVarA.P(function5)) {
                        i6 = 67108864;
                    } else {
                        i6 = 33554432;
                    }
                    i3 |= i6;
                }
                if ((i3 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i12 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i4 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o1
                                public final Object invoke(Object obj) {
                                    return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function10 = (Function1) objN;
                    } else {
                        function10 = function7;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-463117012, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsList (MobileOrderLocationsList.kt:30)");
                    }
                    function8 = function6;
                    ThemeKt.MobileOrderTheme(v1.v.e(-2128190846, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p1
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$2(str, function8, list, function10, list2, function2, function1, function3, function5, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, 6);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function10;
                } else {
                    mVarA.n();
                    function8 = function6;
                    function9 = function7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q1
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$3(str, function8, list, list2, function2, function1, function3, function9, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            function7 = function4;
            if ((i & 100663296) == 0) {
                if (mVarA.P(function5)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i3 |= i6;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i12 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o1
                            public final Object invoke(Object obj) {
                                return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function10 = (Function1) objN;
                } else {
                    function10 = function7;
                }
                if (n1.w.P()) {
                    n1.w.Y(-463117012, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsList (MobileOrderLocationsList.kt:30)");
                }
                function8 = function6;
                ThemeKt.MobileOrderTheme(v1.v.e(-2128190846, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$2(str, function8, list, function10, list2, function2, function1, function3, function5, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function10;
            } else {
                mVarA.n();
                function8 = function6;
                function9 = function7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$3(str, function8, list, list2, function2, function1, function3, function9, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function6 = function0;
        if ((i & 384) == 0) {
            if (mVarA.P(list)) {
                i11 = 256;
            } else {
                i11 = 128;
            }
            i3 |= i11;
        }
        if ((i & 3072) == 0) {
            if (mVarA.P(list2)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i3 |= i10;
        }
        if ((i & 24576) == 0) {
            if (mVarA.P(function2)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        }
        if ((196608 & i) == 0) {
            if (mVarA.P(function1)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i3 |= i8;
        }
        if ((1572864 & i) == 0) {
            if (mVarA.P(function3)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i3 |= i7;
        }
        i4 = i2 & 128;
        if (i4 != 0) {
            if ((12582912 & i) == 0) {
                function7 = function4;
                if (mVarA.P(function7)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if ((i & 100663296) == 0) {
                if (mVarA.P(function5)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i3 |= i6;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i12 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o1
                            public final Object invoke(Object obj) {
                                return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function10 = (Function1) objN;
                } else {
                    function10 = function7;
                }
                if (n1.w.P()) {
                    n1.w.Y(-463117012, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsList (MobileOrderLocationsList.kt:30)");
                }
                function8 = function6;
                ThemeKt.MobileOrderTheme(v1.v.e(-2128190846, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$2(str, function8, list, function10, list2, function2, function1, function3, function5, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function10;
            } else {
                mVarA.n();
                function8 = function6;
                function9 = function7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$3(str, function8, list, list2, function2, function1, function3, function9, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        function7 = function4;
        if ((i & 100663296) == 0) {
            if (mVarA.P(function5)) {
                i6 = 67108864;
            } else {
                i6 = 33554432;
            }
            i3 |= i6;
        }
        if ((i3 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i12 != 0) {
                objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN2);
                }
                function6 = (Function0) objN2;
            }
            if (i4 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o1
                        public final Object invoke(Object obj) {
                            return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function10 = (Function1) objN;
            } else {
                function10 = function7;
            }
            if (n1.w.P()) {
                n1.w.Y(-463117012, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsList (MobileOrderLocationsList.kt:30)");
            }
            function8 = function6;
            ThemeKt.MobileOrderTheme(v1.v.e(-2128190846, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$2(str, function8, list, function10, list2, function2, function1, function3, function5, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
            function9 = function10;
        } else {
            mVarA.n();
            function8 = function6;
            function9 = function7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationsListKt.MobileOrderLocationsList$lambda$3(str, function8, list, list2, function2, function1, function3, function9, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationsList$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationsList$lambda$2(String str, Function0 function0, List list, Function1 function1, List list2, Function2 function2, Function1 function3, Function2 function4, Function2 function5, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2128190846, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsList.<anonymous> (MobileOrderLocationsList.kt:32)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            l3.a(i3.i(aVar, x3.h.h(12)), mVar2, 6);
            MobileOrderQuickFiltersKt.MobileOrderQuickFilters(str, function0, list, function1, mVar2, 0, 0);
            mVar2.s(487279040);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                MobileOrderListSectionModel mobileOrderListSectionModel = (MobileOrderListSectionModel) it.next();
                MobileOrderListSectionKt.MobileOrderListSection(mobileOrderListSectionModel.getHeaderModel(), mobileOrderListSectionModel.getLocations(), mobileOrderListSectionModel.getEmptyListMessage(), function2, function3, function4, function5, mVar2, eq.n.$stable);
                mVar2 = mVar;
            }
            mVar.q();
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
    public static final Unit MobileOrderLocationsList$lambda$3(String str, Function0 function0, List list, List list2, Function2 function2, Function1 function1, Function2 function3, Function1 function4, Function2 function5, int i, int i2, n1.m mVar, int i3) {
        MobileOrderLocationsList(str, function0, list, list2, function2, function1, function3, function4, function5, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
