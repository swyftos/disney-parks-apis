package tu;

import androidx.compose.foundation.h;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import java.util.List;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wu.n;
import wu.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "filtersText", "Lkotlin/Function0;", "", "onClickFilters", "", "Lwu/n;", "quickFiltersList", "Lkotlin/Function1;", "onToggleFilter", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderQuickFilters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderQuickFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderQuickFiltersKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,38:1\n1282#2,6:39\n1282#2,6:45\n*S KotlinDebug\n*F\n+ 1 MobileOrderQuickFilters.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderQuickFiltersKt\n*L\n15#1:39,6\n17#1:45,6\n*E\n"})
public final class q0 {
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
    public static final void d(String str, Function0<Unit> function0, List<n> list, Function1<? super n, Unit> function1, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        Function0<Unit> function2;
        int i4;
        List<n> list2;
        int i5;
        int i6;
        int i7;
        boolean z;
        final Function1<? super n, Unit> function3;
        final String str3;
        final Function0<Unit> function4;
        final List<n> list3;
        d3 d3VarF;
        int i8;
        String str4;
        int i9;
        Function0<Unit> function5;
        List<n> listEmptyList;
        Function1<? super n, Unit> function6;
        Object objO;
        Object objO2;
        Composer composerD = composer.D(104104811);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= composerD.R(function2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    list2 = list;
                    if (composerD.R(list2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (composerD.R(function1)) {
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
                    if (composerD.g(z, i3 & 1)) {
                        if (i11 != 0) {
                            str4 = "";
                            i8 = i4;
                        } else {
                            i8 = i4;
                            str4 = str2;
                        }
                        if (i12 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: hz.n0
                                    public final Object invoke() {
                                        return q0.e();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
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
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: hz.o0
                                    public final Object invoke(Object obj) {
                                        return q0.f((n) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if (d.P()) {
                            d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                        }
                        int i13 = i3 << 6;
                        w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 68);
                        if (d.P()) {
                            d.X();
                        }
                        str3 = str4;
                        function4 = function5;
                        list3 = listEmptyList;
                        function3 = function6;
                    } else {
                        composerD.r();
                        function3 = function1;
                        str3 = str2;
                        function4 = function2;
                        list3 = list2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: hz.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.g(z, i3 & 1)) {
                    if (i11 != 0) {
                        str4 = "";
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i12 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: hz.n0
                                public final Object invoke() {
                                    return q0.e();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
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
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.o0
                                public final Object invoke(Object obj) {
                                    return q0.f((n) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if (d.P()) {
                        d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i14 = i3 << 6;
                    w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i14 & 7168) | (57344 & i14) | (i14 & 458752), 68);
                    if (d.P()) {
                        d.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    composerD.r();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            list2 = list;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerD.R(function1)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i11 != 0) {
                        str4 = "";
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i12 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: hz.n0
                                public final Object invoke() {
                                    return q0.e();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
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
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.o0
                                public final Object invoke(Object obj) {
                                    return q0.f((n) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if (d.P()) {
                        d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i15 = i3 << 6;
                    w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i15 & 7168) | (57344 & i15) | (i15 & 458752), 68);
                    if (d.P()) {
                        d.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    composerD.r();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z, i3 & 1)) {
                if (i11 != 0) {
                    str4 = "";
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i12 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: hz.n0
                            public final Object invoke() {
                                return q0.e();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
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
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.o0
                            public final Object invoke(Object obj) {
                                return q0.f((n) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function1;
                }
                if (d.P()) {
                    d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i16 = i3 << 6;
                w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i16 & 7168) | (57344 & i16) | (i16 & 458752), 68);
                if (d.P()) {
                    d.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                composerD.r();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.R(list2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerD.R(function1)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i11 != 0) {
                        str4 = "";
                        i8 = i4;
                    } else {
                        i8 = i4;
                        str4 = str2;
                    }
                    if (i12 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: hz.n0
                                public final Object invoke() {
                                    return q0.e();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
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
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: hz.o0
                                public final Object invoke(Object obj) {
                                    return q0.f((n) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if (d.P()) {
                        d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                    }
                    int i17 = i3 << 6;
                    w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i17 & 7168) | (57344 & i17) | (i17 & 458752), 68);
                    if (d.P()) {
                        d.X();
                    }
                    str3 = str4;
                    function4 = function5;
                    list3 = listEmptyList;
                    function3 = function6;
                } else {
                    composerD.r();
                    function3 = function1;
                    str3 = str2;
                    function4 = function2;
                    list3 = list2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: hz.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.g(z, i3 & 1)) {
                if (i11 != 0) {
                    str4 = "";
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i12 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: hz.n0
                            public final Object invoke() {
                                return q0.e();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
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
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.o0
                            public final Object invoke(Object obj) {
                                return q0.f((n) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function1;
                }
                if (d.P()) {
                    d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i18 = i3 << 6;
                w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i18 & 7168) | (57344 & i18) | (i18 & 458752), 68);
                if (d.P()) {
                    d.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                composerD.r();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (composerD.R(function1)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i11 != 0) {
                    str4 = "";
                    i8 = i4;
                } else {
                    i8 = i4;
                    str4 = str2;
                }
                if (i12 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: hz.n0
                            public final Object invoke() {
                                return q0.e();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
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
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: hz.o0
                            public final Object invoke(Object obj) {
                                return q0.f((n) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function1;
                }
                if (d.P()) {
                    d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
                }
                int i19 = i3 << 6;
                w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i19 & 7168) | (57344 & i19) | (i19 & 458752), 68);
                if (d.P()) {
                    d.X();
                }
                str3 = str4;
                function4 = function5;
                list3 = listEmptyList;
                function3 = function6;
            } else {
                composerD.r();
                function3 = function1;
                str3 = str2;
                function4 = function2;
                list3 = list2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: hz.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z, i3 & 1)) {
            if (i11 != 0) {
                str4 = "";
                i8 = i4;
            } else {
                i8 = i4;
                str4 = str2;
            }
            if (i12 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: hz.n0
                        public final Object invoke() {
                            return q0.e();
                        }
                    };
                    composerD.I(objO2);
                }
                function5 = (Function0) objO2;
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
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: hz.o0
                        public final Object invoke(Object obj) {
                            return q0.f((n) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function6 = (Function1) objO;
            } else {
                function6 = function1;
            }
            if (d.P()) {
                d.Y(104104811, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderQuickFilters (MobileOrderQuickFilters.kt:17)");
            }
            int i110 = i3 << 6;
            w.i(h.d(Modifier.a, i0.b.j(), (x1) null, 2, (Object) null), str4, (i2.d) null, function5, listEmptyList, function6, (String) null, composerD, ((i3 << 3) & 112) | 6 | (i110 & 7168) | (57344 & i110) | (i110 & 458752), 68);
            if (d.P()) {
                d.X();
            }
            str3 = str4;
            function4 = function5;
            list3 = listEmptyList;
            function3 = function6;
        } else {
            composerD.r();
            function3 = function1;
            str3 = str2;
            function4 = function2;
            list3 = list2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hz.p0
                public final Object invoke(Object obj, Object obj2) {
                    return q0.g(str3, function4, list3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, Function0 function0, List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        d(str, function0, list, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
