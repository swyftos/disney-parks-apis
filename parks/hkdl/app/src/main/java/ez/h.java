package ez;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import c0.w0;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import g3.z2;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import tu.MobileOrderListAppBarModel;
import tu.s;
import u2.d0;
import wu.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0083\u0001\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t28\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lhz/u;", "appBarModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lwu/m;", "filterGroups", "", "primaryButtonText", "Lkotlin/Function0;", "", "onApplyFilters", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "filterToggleGroup", "Lwu/n;", "filterToggle", "onToggleFilter", "f", "(Lhz/u;Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFilterSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,90:1\n1282#2,6:91\n1282#2,6:97\n1282#2,6:180\n1282#2,6:224\n87#3:103\n83#3,10:104\n87#3:142\n84#3,9:143\n87#3:186\n84#3,9:187\n94#3:233\n94#3:237\n94#3:241\n80#4,6:114\n87#4,3:129\n90#4,2:138\n80#4,6:152\n87#4,3:167\n90#4,2:176\n80#4,6:196\n87#4,3:211\n90#4,2:220\n94#4:232\n94#4:236\n94#4:240\n391#5,9:120\n400#5:140\n391#5,9:158\n400#5:178\n391#5,9:202\n400#5:222\n401#5,2:230\n401#5,2:234\n401#5,2:238\n4360#6,6:132\n4360#6,6:170\n4360#6,6:214\n113#7:141\n113#7:179\n113#7:223\n168#8,13:242\n*S KotlinDebug\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n*L\n39#1:91,6\n40#1:97,6\n57#1:180,6\n82#1:224,6\n42#1:103\n42#1:104,10\n44#1:142\n44#1:143,9\n71#1:186\n71#1:187,9\n71#1:233\n44#1:237\n42#1:241\n42#1:114,6\n42#1:129,3\n42#1:138,2\n44#1:152,6\n44#1:167,3\n44#1:176,2\n71#1:196,6\n71#1:211,3\n71#1:220,2\n71#1:232\n44#1:236\n42#1:240\n42#1:120,9\n42#1:140\n44#1:158,9\n44#1:178\n71#1:202,9\n71#1:222\n71#1:230,2\n44#1:234,2\n42#1:238,2\n42#1:132,6\n44#1:170,6\n71#1:214,6\n46#1:141\n55#1:179\n80#1:223\n61#1:242,13\n*E\n"})
public final class h {

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class a implements Function1 {
        public static final a INSTANCE = new a();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(wu.m mVar) {
            return null;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,177:1\n*E\n"})
    public static final class b implements Function1<Integer, Object> {
        final /* synthetic */ Function1 $contentType;
        final /* synthetic */ List $items;

        public b(Function1 function1, List list) {
            this.$contentType = function1;
            this.$items = list;
        }

        public final Object a(int i) {
            return this.$contentType.invoke(this.$items.get(i));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,180:1\n62#2,2:181\n65#2,3:184\n64#2,6:187\n113#3:183\n*S KotlinDebug\n*F\n+ 1 MobileOrderFilterSheet.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/MobileOrderFilterSheetKt\n*L\n63#1:183\n*E\n"})
    public static final class c implements Function4<h0.h, Integer, Composer, Integer, Unit> {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $onToggleFilter$inlined;

        public c(List list, Function2 function2) {
            this.$items = list;
            this.$onToggleFilter$inlined = function2;
        }

        public final void a(h0.h hVar, int i, Composer composer, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (composer.changed(hVar) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= composer.z(i) ? 32 : 16;
            }
            if (!composer.g((i3 & 147) != 146, i3 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            wu.m mVar = (wu.m) this.$items.get(i);
            composer.v(949929874);
            wu.l.h(g3.y(Modifier.a, 0.0f, Intrinsics.areEqual(mVar.d(), az.a.POPULAR.getId()) ? u3.h.h(250) : u3.h.b.c(), 1, (Object) null), mVar, this.$onToggleFilter$inlined, composer, wu.m.$stable << 3, 0);
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((h0.h) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0204  */
    /* JADX WARN: Code duplicated, block: B:110:0x0212  */
    /* JADX WARN: Code duplicated, block: B:113:0x0250  */
    /* JADX WARN: Code duplicated, block: B:114:0x0252  */
    /* JADX WARN: Code duplicated, block: B:117:0x025a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0262  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02db  */
    /* JADX WARN: Code duplicated, block: B:129:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x0308  */
    /* JADX WARN: Code duplicated, block: B:134:0x0332  */
    /* JADX WARN: Code duplicated, block: B:135:0x0334  */
    /* JADX WARN: Code duplicated, block: B:138:0x033b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0343  */
    /* JADX WARN: Code duplicated, block: B:143:0x0373  */
    /* JADX WARN: Code duplicated, block: B:146:0x037e  */
    /* JADX WARN: Code duplicated, block: B:149:0x038d  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x017a  */
    public static final void f(final MobileOrderListAppBarModel mobileOrderListAppBarModel, Modifier modifier, List<wu.m> list, final String str, Function0<Unit> function0, Function2<? super wu.m, ? super n, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        List<wu.m> list2;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        Function2<? super wu.m, ? super n, Unit> function3;
        int i9;
        boolean z;
        Composer composer2;
        final Modifier modifier2;
        final List<wu.m> list3;
        final Function2<? super wu.m, ? super n, Unit> function4;
        final Function0<Unit> function5;
        d3 d3VarF;
        Modifier modifier3;
        final List<wu.m> listEmptyList;
        Function0<Unit> function6;
        final Function2<? super wu.m, ? super n, Unit> function7;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final Function0<Unit> function8;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        boolean z2;
        boolean z3;
        Object objO;
        int i11;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        boolean z4;
        Object objO2;
        Object objO3;
        Object objO4;
        int i12;
        Intrinsics.checkNotNullParameter(mobileOrderListAppBarModel, "appBarModel");
        Intrinsics.checkNotNullParameter(str, "primaryButtonText");
        Composer composerD = composer.D(478703389);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(mobileOrderListAppBarModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                i3 |= composerD.changed(modifier) ? 32 : 16;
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
                if ((i & 3072) == 0) {
                    if (composerD.changed(str)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i3 |= i12;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function1 = function0;
                        if (composerD.R(function1)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                        function3 = function2;
                    } else {
                        function3 = function2;
                        if ((i & 196608) == 0) {
                            if (composerD.R(function3)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i13 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i6 != 0) {
                            objO4 = composerD.O();
                            if (objO4 == Composer.a.a()) {
                                objO4 = new Function0() { // from class: ez.c
                                    public final Object invoke() {
                                        return h.g();
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function6 = (Function0) objO4;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            objO3 = composerD.O();
                            if (objO3 == Composer.a.a()) {
                                objO3 = new Function2() { // from class: ez.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return h.h((wu.m) obj, (n) obj2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            function7 = (Function2) objO3;
                        } else {
                            function7 = function3;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                        }
                        Modifier.a aVar = Modifier.a;
                        androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                        androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                        y1.e.a aVar2 = y1.e.a;
                        d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
                        w2.g.a aVar3 = w2.g.y0;
                        function0A = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarA, aVar3.e());
                        q3.b(composerA, c0VarI, aVar3.g());
                        function2B = aVar3.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar3.f());
                        f0 f0Var = f0.a;
                        s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                        Modifier modifierD = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                        function8 = function6;
                        d0 d0VarA2 = b0.a(iVar.k(), aVar2.g(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD);
                        function0A2 = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA2, aVar3.e());
                        q3.b(composerA2, c0VarI2, aVar3.g());
                        function2B2 = aVar3.b();
                        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, aVar3.f());
                        float f = 16;
                        Modifier modifierA = f0Var.a(o2.p(g3.d(g3.h(aVar, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f), 0.0f, 2, (Object) null), 1.0f, false);
                        boolean zR = composerD.R(listEmptyList);
                        if ((458752 & i3) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | zR;
                        objO = composerD.O();
                        if (z3 || objO == Composer.a.a()) {
                            objO = new Function1() { // from class: ez.e
                                public final Object invoke(Object obj) {
                                    return h.i(listEmptyList, function7, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        Function1 function9 = (Function1) objO;
                        Modifier modifier4 = modifier3;
                        List<wu.m> list4 = listEmptyList;
                        Function2<? super wu.m, ? super n, Unit> function10 = function7;
                        composer2 = composerD;
                        i11 = i3;
                        LazyDslKt.LazyColumn(modifierA, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function9, composer2, 0, 510);
                        Modifier modifierD2 = androidx.compose.foundation.h.d(g3.h(aVar, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                        d0 d0VarA3 = b0.a(iVar.k(), aVar2.g(), composer2, 48);
                        iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                        c0 c0VarI3 = composer2.i();
                        Modifier modifierE3 = androidx.compose.ui.c.e(composer2, modifierD2);
                        function0A3 = aVar3.a();
                        if (composer2.E() == null) {
                            k1.g.d();
                        }
                        composer2.n();
                        if (composer2.C()) {
                            composer2.V(function0A3);
                        } else {
                            composer2.j();
                        }
                        composerA3 = q3.a(composer2);
                        q3.b(composerA3, d0VarA3, aVar3.e());
                        q3.b(composerA3, c0VarI3, aVar3.g());
                        function2B3 = aVar3.b();
                        if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                            composerA3.I(Integer.valueOf(iHashCode3));
                            composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                        }
                        q3.b(composerA3, modifierE3, aVar3.f());
                        Modifier modifierN = o2.n(g3.h(aVar, 0.0f, 1, (Object) null), u3.h.h(f));
                        if ((i11 & 57344) == 16384) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objO2 = composer2.O();
                        if (z4 || objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: ez.f
                                public final Object invoke() {
                                    return h.j(function8);
                                }
                            };
                            composer2.I(objO2);
                        }
                        function1 = function8;
                        uu.h.c(modifierN, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                        composer2.l();
                        composer2.l();
                        composer2.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier4;
                        function4 = function10;
                        list3 = list4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        list3 = list2;
                        function4 = function3;
                    }
                    function5 = function1;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: ez.g
                            public final Object invoke(Object obj, Object obj2) {
                                return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function1 = function0;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i13 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function0() { // from class: ez.c
                                public final Object invoke() {
                                    return h.g();
                                }
                            };
                            composerD.I(objO4);
                        }
                        function6 = (Function0) objO4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function2() { // from class: ez.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.h((wu.m) obj, (n) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function7 = (Function2) objO3;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    Modifier.a aVar4 = Modifier.a;
                    androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
                    y1.e.a aVar5 = y1.e.a;
                    d0 d0VarA4 = b0.a(mVarK2, aVar5.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, aVar4);
                    w2.g.a aVar6 = w2.g.y0;
                    function0A = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA4, aVar6.e());
                    q3.b(composerA, c0VarI4, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE4, aVar6.f());
                    f0 f0Var2 = f0.a;
                    s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                    Modifier modifierD3 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA5 = b0.a(iVar2.k(), aVar5.g(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierD3);
                    function0A2 = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA5, aVar6.e());
                    q3.b(composerA2, c0VarI5, aVar6.g());
                    function2B2 = aVar6.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE5, aVar6.f());
                    float f2 = 16;
                    Modifier modifierA2 = f0Var2.a(o2.p(g3.d(g3.h(aVar4, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f2), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zR2 = composerD.R(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zR2;
                    objO = composerD.O();
                    if (z3) {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Function1 function11 = (Function1) objO;
                    Modifier modifier5 = modifier3;
                    List<wu.m> list5 = listEmptyList;
                    Function2<? super wu.m, ? super n, Unit> function12 = function7;
                    composer2 = composerD;
                    i11 = i3;
                    LazyDslKt.LazyColumn(modifierA2, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function11, composer2, 0, 510);
                    Modifier modifierD4 = androidx.compose.foundation.h.d(g3.h(aVar4, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                    d0 d0VarA6 = b0.a(iVar2.k(), aVar5.g(), composer2, 48);
                    iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                    c0 c0VarI6 = composer2.i();
                    Modifier modifierE6 = androidx.compose.ui.c.e(composer2, modifierD4);
                    function0A3 = aVar6.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A3);
                    } else {
                        composer2.j();
                    }
                    composerA3 = q3.a(composer2);
                    q3.b(composerA3, d0VarA6, aVar6.e());
                    q3.b(composerA3, c0VarI6, aVar6.g());
                    function2B3 = aVar6.b();
                    if (composerA3.C()) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE6, aVar6.f());
                    Modifier modifierN2 = o2.n(g3.h(aVar4, 0.0f, 1, (Object) null), u3.h.h(f2));
                    if ((i11 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO2 = composer2.O();
                    if (z4) {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    }
                    function1 = function8;
                    uu.h.c(modifierN2, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                    composer2.l();
                    composer2.l();
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier5;
                    function4 = function12;
                    list3 = list5;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ez.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            list2 = list;
            if ((i & 3072) == 0) {
                if (composerD.changed(str)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i3 |= i12;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i13 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function0() { // from class: ez.c
                                public final Object invoke() {
                                    return h.g();
                                }
                            };
                            composerD.I(objO4);
                        }
                        function6 = (Function0) objO4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function2() { // from class: ez.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.h((wu.m) obj, (n) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function7 = (Function2) objO3;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    Modifier.a aVar7 = Modifier.a;
                    androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK3 = iVar3.k();
                    y1.e.a aVar8 = y1.e.a;
                    d0 d0VarA7 = b0.a(mVarK3, aVar8.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, aVar7);
                    w2.g.a aVar9 = w2.g.y0;
                    function0A = aVar9.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA7, aVar9.e());
                    q3.b(composerA, c0VarI7, aVar9.g());
                    function2B = aVar9.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE7, aVar9.f());
                    f0 f0Var3 = f0.a;
                    s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                    Modifier modifierD5 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA8 = b0.a(iVar3.k(), aVar8.g(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI8 = composerD.i();
                    Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierD5);
                    function0A2 = aVar9.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA8, aVar9.e());
                    q3.b(composerA2, c0VarI8, aVar9.g());
                    function2B2 = aVar9.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE8, aVar9.f());
                    float f3 = 16;
                    Modifier modifierA3 = f0Var3.a(o2.p(g3.d(g3.h(aVar7, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f3), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zR3 = composerD.R(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zR3;
                    objO = composerD.O();
                    if (z3) {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Function1 function13 = (Function1) objO;
                    Modifier modifier6 = modifier3;
                    List<wu.m> list6 = listEmptyList;
                    Function2<? super wu.m, ? super n, Unit> function14 = function7;
                    composer2 = composerD;
                    i11 = i3;
                    LazyDslKt.LazyColumn(modifierA3, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function13, composer2, 0, 510);
                    Modifier modifierD6 = androidx.compose.foundation.h.d(g3.h(aVar7, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                    d0 d0VarA9 = b0.a(iVar3.k(), aVar8.g(), composer2, 48);
                    iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                    c0 c0VarI9 = composer2.i();
                    Modifier modifierE9 = androidx.compose.ui.c.e(composer2, modifierD6);
                    function0A3 = aVar9.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A3);
                    } else {
                        composer2.j();
                    }
                    composerA3 = q3.a(composer2);
                    q3.b(composerA3, d0VarA9, aVar9.e());
                    q3.b(composerA3, c0VarI9, aVar9.g());
                    function2B3 = aVar9.b();
                    if (composerA3.C()) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE9, aVar9.f());
                    Modifier modifierN3 = o2.n(g3.h(aVar7, 0.0f, 1, (Object) null), u3.h.h(f3));
                    if ((i11 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO2 = composer2.O();
                    if (z4) {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    }
                    function1 = function8;
                    uu.h.c(modifierN3, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                    composer2.l();
                    composer2.l();
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier6;
                    function4 = function14;
                    list3 = list6;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ez.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i13 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function0() { // from class: ez.c
                            public final Object invoke() {
                                return h.g();
                            }
                        };
                        composerD.I(objO4);
                    }
                    function6 = (Function0) objO4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function2() { // from class: ez.d
                            public final Object invoke(Object obj, Object obj2) {
                                return h.h((wu.m) obj, (n) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function7 = (Function2) objO3;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                Modifier.a aVar10 = Modifier.a;
                androidx.compose.foundation.layout.i iVar4 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK4 = iVar4.k();
                y1.e.a aVar11 = y1.e.a;
                d0 d0VarA10 = b0.a(mVarK4, aVar11.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI10 = composerD.i();
                Modifier modifierE10 = androidx.compose.ui.c.e(composerD, aVar10);
                w2.g.a aVar12 = w2.g.y0;
                function0A = aVar12.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA10, aVar12.e());
                q3.b(composerA, c0VarI10, aVar12.g());
                function2B = aVar12.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE10, aVar12.f());
                f0 f0Var4 = f0.a;
                s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                Modifier modifierD7 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA11 = b0.a(iVar4.k(), aVar11.g(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI11 = composerD.i();
                Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierD7);
                function0A2 = aVar12.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA11, aVar12.e());
                q3.b(composerA2, c0VarI11, aVar12.g());
                function2B2 = aVar12.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE11, aVar12.f());
                float f4 = 16;
                Modifier modifierA4 = f0Var4.a(o2.p(g3.d(g3.h(aVar10, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f4), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zR4 = composerD.R(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zR4;
                objO = composerD.O();
                if (z3) {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Function1 function15 = (Function1) objO;
                Modifier modifier7 = modifier3;
                List<wu.m> list7 = listEmptyList;
                Function2<? super wu.m, ? super n, Unit> function16 = function7;
                composer2 = composerD;
                i11 = i3;
                LazyDslKt.LazyColumn(modifierA4, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function15, composer2, 0, 510);
                Modifier modifierD8 = androidx.compose.foundation.h.d(g3.h(aVar10, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                d0 d0VarA12 = b0.a(iVar4.k(), aVar11.g(), composer2, 48);
                iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                c0 c0VarI12 = composer2.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composer2, modifierD8);
                function0A3 = aVar12.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A3);
                } else {
                    composer2.j();
                }
                composerA3 = q3.a(composer2);
                q3.b(composerA3, d0VarA12, aVar12.e());
                q3.b(composerA3, c0VarI12, aVar12.g());
                function2B3 = aVar12.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE12, aVar12.f());
                Modifier modifierN4 = o2.n(g3.h(aVar10, 0.0f, 1, (Object) null), u3.h.h(f4));
                if ((i11 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO2 = composer2.O();
                if (z4) {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                }
                function1 = function8;
                uu.h.c(modifierN4, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                composer2.l();
                composer2.l();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier7;
                function4 = function16;
                list3 = list7;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ez.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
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
            if ((i & 3072) == 0) {
                if (composerD.changed(str)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i3 |= i12;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function3 = function2;
                } else {
                    function3 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i13 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i6 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function0() { // from class: ez.c
                                public final Object invoke() {
                                    return h.g();
                                }
                            };
                            composerD.I(objO4);
                        }
                        function6 = (Function0) objO4;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        objO3 = composerD.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function2() { // from class: ez.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.h((wu.m) obj, (n) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        function7 = (Function2) objO3;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                    }
                    Modifier.a aVar13 = Modifier.a;
                    androidx.compose.foundation.layout.i iVar5 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK5 = iVar5.k();
                    y1.e.a aVar14 = y1.e.a;
                    d0 d0VarA13 = b0.a(mVarK5, aVar14.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI13 = composerD.i();
                    Modifier modifierE13 = androidx.compose.ui.c.e(composerD, aVar13);
                    w2.g.a aVar15 = w2.g.y0;
                    function0A = aVar15.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA13, aVar15.e());
                    q3.b(composerA, c0VarI13, aVar15.g());
                    function2B = aVar15.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE13, aVar15.f());
                    f0 f0Var5 = f0.a;
                    s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                    Modifier modifierD9 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                    function8 = function6;
                    d0 d0VarA14 = b0.a(iVar5.k(), aVar14.g(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI14 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierD9);
                    function0A2 = aVar15.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA14, aVar15.e());
                    q3.b(composerA2, c0VarI14, aVar15.g());
                    function2B2 = aVar15.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE14, aVar15.f());
                    float f5 = 16;
                    Modifier modifierA5 = f0Var5.a(o2.p(g3.d(g3.h(aVar13, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f5), 0.0f, 2, (Object) null), 1.0f, false);
                    boolean zR5 = composerD.R(listEmptyList);
                    if ((458752 & i3) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zR5;
                    objO = composerD.O();
                    if (z3) {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: ez.e
                            public final Object invoke(Object obj) {
                                return h.i(listEmptyList, function7, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Function1 function17 = (Function1) objO;
                    Modifier modifier8 = modifier3;
                    List<wu.m> list8 = listEmptyList;
                    Function2<? super wu.m, ? super n, Unit> function18 = function7;
                    composer2 = composerD;
                    i11 = i3;
                    LazyDslKt.LazyColumn(modifierA5, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function17, composer2, 0, 510);
                    Modifier modifierD10 = androidx.compose.foundation.h.d(g3.h(aVar13, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                    d0 d0VarA15 = b0.a(iVar5.k(), aVar14.g(), composer2, 48);
                    iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                    c0 c0VarI15 = composer2.i();
                    Modifier modifierE15 = androidx.compose.ui.c.e(composer2, modifierD10);
                    function0A3 = aVar15.a();
                    if (composer2.E() == null) {
                        k1.g.d();
                    }
                    composer2.n();
                    if (composer2.C()) {
                        composer2.V(function0A3);
                    } else {
                        composer2.j();
                    }
                    composerA3 = q3.a(composer2);
                    q3.b(composerA3, d0VarA15, aVar15.e());
                    q3.b(composerA3, c0VarI15, aVar15.g());
                    function2B3 = aVar15.b();
                    if (composerA3.C()) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE15, aVar15.f());
                    Modifier modifierN5 = o2.n(g3.h(aVar13, 0.0f, 1, (Object) null), u3.h.h(f5));
                    if ((i11 & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO2 = composer2.O();
                    if (z4) {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: ez.f
                            public final Object invoke() {
                                return h.j(function8);
                            }
                        };
                        composer2.I(objO2);
                    }
                    function1 = function8;
                    uu.h.c(modifierN5, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                    composer2.l();
                    composer2.l();
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier8;
                    function4 = function18;
                    list3 = list8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    list3 = list2;
                    function4 = function3;
                }
                function5 = function1;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ez.g
                        public final Object invoke(Object obj, Object obj2) {
                            return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i13 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function0() { // from class: ez.c
                            public final Object invoke() {
                                return h.g();
                            }
                        };
                        composerD.I(objO4);
                    }
                    function6 = (Function0) objO4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function2() { // from class: ez.d
                            public final Object invoke(Object obj, Object obj2) {
                                return h.h((wu.m) obj, (n) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function7 = (Function2) objO3;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                Modifier.a aVar16 = Modifier.a;
                androidx.compose.foundation.layout.i iVar6 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK6 = iVar6.k();
                y1.e.a aVar17 = y1.e.a;
                d0 d0VarA16 = b0.a(mVarK6, aVar17.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI16 = composerD.i();
                Modifier modifierE16 = androidx.compose.ui.c.e(composerD, aVar16);
                w2.g.a aVar18 = w2.g.y0;
                function0A = aVar18.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA16, aVar18.e());
                q3.b(composerA, c0VarI16, aVar18.g());
                function2B = aVar18.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE16, aVar18.f());
                f0 f0Var6 = f0.a;
                s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                Modifier modifierD11 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA17 = b0.a(iVar6.k(), aVar17.g(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI17 = composerD.i();
                Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierD11);
                function0A2 = aVar18.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA17, aVar18.e());
                q3.b(composerA2, c0VarI17, aVar18.g());
                function2B2 = aVar18.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE17, aVar18.f());
                float f6 = 16;
                Modifier modifierA6 = f0Var6.a(o2.p(g3.d(g3.h(aVar16, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f6), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zR6 = composerD.R(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zR6;
                objO = composerD.O();
                if (z3) {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Function1 function19 = (Function1) objO;
                Modifier modifier9 = modifier3;
                List<wu.m> list9 = listEmptyList;
                Function2<? super wu.m, ? super n, Unit> function110 = function7;
                composer2 = composerD;
                i11 = i3;
                LazyDslKt.LazyColumn(modifierA6, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function19, composer2, 0, 510);
                Modifier modifierD12 = androidx.compose.foundation.h.d(g3.h(aVar16, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                d0 d0VarA18 = b0.a(iVar6.k(), aVar17.g(), composer2, 48);
                iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                c0 c0VarI18 = composer2.i();
                Modifier modifierE18 = androidx.compose.ui.c.e(composer2, modifierD12);
                function0A3 = aVar18.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A3);
                } else {
                    composer2.j();
                }
                composerA3 = q3.a(composer2);
                q3.b(composerA3, d0VarA18, aVar18.e());
                q3.b(composerA3, c0VarI18, aVar18.g());
                function2B3 = aVar18.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE18, aVar18.f());
                Modifier modifierN6 = o2.n(g3.h(aVar16, 0.0f, 1, (Object) null), u3.h.h(f6));
                if ((i11 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO2 = composer2.O();
                if (z4) {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                }
                function1 = function8;
                uu.h.c(modifierN6, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                composer2.l();
                composer2.l();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier9;
                function4 = function110;
                list3 = list9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ez.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        if ((i & 3072) == 0) {
            if (composerD.changed(str)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i3 |= i12;
        }
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (composerD.R(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function3 = function2;
            } else {
                function3 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i13 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i6 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function0() { // from class: ez.c
                            public final Object invoke() {
                                return h.g();
                            }
                        };
                        composerD.I(objO4);
                    }
                    function6 = (Function0) objO4;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function2() { // from class: ez.d
                            public final Object invoke(Object obj, Object obj2) {
                                return h.h((wu.m) obj, (n) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function7 = (Function2) objO3;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
                }
                Modifier.a aVar19 = Modifier.a;
                androidx.compose.foundation.layout.i iVar7 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK7 = iVar7.k();
                y1.e.a aVar110 = y1.e.a;
                d0 d0VarA19 = b0.a(mVarK7, aVar110.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI19 = composerD.i();
                Modifier modifierE19 = androidx.compose.ui.c.e(composerD, aVar19);
                w2.g.a aVar111 = w2.g.y0;
                function0A = aVar111.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA19, aVar111.e());
                q3.b(composerA, c0VarI19, aVar111.g());
                function2B = aVar111.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE19, aVar111.f());
                f0 f0Var7 = f0.a;
                s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
                Modifier modifierD13 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                function8 = function6;
                d0 d0VarA110 = b0.a(iVar7.k(), aVar110.g(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI110 = composerD.i();
                Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierD13);
                function0A2 = aVar111.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA110, aVar111.e());
                q3.b(composerA2, c0VarI110, aVar111.g());
                function2B2 = aVar111.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE110, aVar111.f());
                float f7 = 16;
                Modifier modifierA7 = f0Var7.a(o2.p(g3.d(g3.h(aVar19, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f7), 0.0f, 2, (Object) null), 1.0f, false);
                boolean zR7 = composerD.R(listEmptyList);
                if ((458752 & i3) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zR7;
                objO = composerD.O();
                if (z3) {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: ez.e
                        public final Object invoke(Object obj) {
                            return h.i(listEmptyList, function7, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Function1 function111 = (Function1) objO;
                Modifier modifier10 = modifier3;
                List<wu.m> list10 = listEmptyList;
                Function2<? super wu.m, ? super n, Unit> function112 = function7;
                composer2 = composerD;
                i11 = i3;
                LazyDslKt.LazyColumn(modifierA7, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function111, composer2, 0, 510);
                Modifier modifierD14 = androidx.compose.foundation.h.d(g3.h(aVar19, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
                d0 d0VarA111 = b0.a(iVar7.k(), aVar110.g(), composer2, 48);
                iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
                c0 c0VarI111 = composer2.i();
                Modifier modifierE111 = androidx.compose.ui.c.e(composer2, modifierD14);
                function0A3 = aVar111.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A3);
                } else {
                    composer2.j();
                }
                composerA3 = q3.a(composer2);
                q3.b(composerA3, d0VarA111, aVar111.e());
                q3.b(composerA3, c0VarI111, aVar111.g());
                function2B3 = aVar111.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE111, aVar111.f());
                Modifier modifierN7 = o2.n(g3.h(aVar19, 0.0f, 1, (Object) null), u3.h.h(f7));
                if ((i11 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO2 = composer2.O();
                if (z4) {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: ez.f
                        public final Object invoke() {
                            return h.j(function8);
                        }
                    };
                    composer2.I(objO2);
                }
                function1 = function8;
                uu.h.c(modifierN7, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
                composer2.l();
                composer2.l();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier10;
                function4 = function112;
                list3 = list10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                list3 = list2;
                function4 = function3;
            }
            function5 = function1;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ez.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            function3 = function2;
        } else {
            function3 = function2;
            if ((i & 196608) == 0) {
                if (composerD.R(function3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i13 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier;
            }
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i6 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function0() { // from class: ez.c
                        public final Object invoke() {
                            return h.g();
                        }
                    };
                    composerD.I(objO4);
                }
                function6 = (Function0) objO4;
            } else {
                function6 = function1;
            }
            if (i8 != 0) {
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function2() { // from class: ez.d
                        public final Object invoke(Object obj, Object obj2) {
                            return h.h((wu.m) obj, (n) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                function7 = (Function2) objO3;
            } else {
                function7 = function3;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(478703389, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheet (MobileOrderFilterSheet.kt:40)");
            }
            Modifier.a aVar112 = Modifier.a;
            androidx.compose.foundation.layout.i iVar8 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK8 = iVar8.k();
            y1.e.a aVar113 = y1.e.a;
            d0 d0VarA112 = b0.a(mVarK8, aVar113.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI112 = composerD.i();
            Modifier modifierE112 = androidx.compose.ui.c.e(composerD, aVar112);
            w2.g.a aVar114 = w2.g.y0;
            function0A = aVar114.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA112, aVar114.e());
            q3.b(composerA, c0VarI112, aVar114.g());
            function2B = aVar114.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE112, aVar114.f());
            f0 f0Var8 = f0.a;
            s.g(mobileOrderListAppBarModel, composerD, i3 & 14);
            Modifier modifierD15 = g3.d(g3.h(o2.n(modifier3, u3.h.h(0)), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            function8 = function6;
            d0 d0VarA113 = b0.a(iVar8.k(), aVar113.g(), composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI113 = composerD.i();
            Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierD15);
            function0A2 = aVar114.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA113, aVar114.e());
            q3.b(composerA2, c0VarI113, aVar114.g());
            function2B2 = aVar114.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE113, aVar114.f());
            float f8 = 16;
            Modifier modifierA8 = f0Var8.a(o2.p(g3.d(g3.h(aVar112, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), u3.h.h(f8), 0.0f, 2, (Object) null), 1.0f, false);
            boolean zR8 = composerD.R(listEmptyList);
            if ((458752 & i3) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zR8;
            objO = composerD.O();
            if (z3) {
                objO = new Function1() { // from class: ez.e
                    public final Object invoke(Object obj) {
                        return h.i(listEmptyList, function7, (LazyListScope) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: ez.e
                    public final Object invoke(Object obj) {
                        return h.i(listEmptyList, function7, (LazyListScope) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function113 = (Function1) objO;
            Modifier modifier11 = modifier3;
            List<wu.m> list11 = listEmptyList;
            Function2<? super wu.m, ? super n, Unit> function114 = function7;
            composer2 = composerD;
            i11 = i3;
            LazyDslKt.LazyColumn(modifierA8, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, function113, composer2, 0, 510);
            Modifier modifierD16 = androidx.compose.foundation.h.d(g3.h(aVar112, 0.0f, 1, (Object) null), cv.a.i(), (x1) null, 2, (Object) null);
            d0 d0VarA114 = b0.a(iVar8.k(), aVar113.g(), composer2, 48);
            iHashCode3 = Long.hashCode(k1.g.b(composer2, 0));
            c0 c0VarI114 = composer2.i();
            Modifier modifierE114 = androidx.compose.ui.c.e(composer2, modifierD16);
            function0A3 = aVar114.a();
            if (composer2.E() == null) {
                k1.g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A3);
            } else {
                composer2.j();
            }
            composerA3 = q3.a(composer2);
            q3.b(composerA3, d0VarA114, aVar114.e());
            q3.b(composerA3, c0VarI114, aVar114.g());
            function2B3 = aVar114.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE114, aVar114.f());
            Modifier modifierN8 = o2.n(g3.h(aVar112, 0.0f, 1, (Object) null), u3.h.h(f8));
            if ((i11 & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO2 = composer2.O();
            if (z4) {
                objO2 = new Function0() { // from class: ez.f
                    public final Object invoke() {
                        return h.j(function8);
                    }
                };
                composer2.I(objO2);
            } else {
                objO2 = new Function0() { // from class: ez.f
                    public final Object invoke() {
                        return h.j(function8);
                    }
                };
                composer2.I(objO2);
            }
            function1 = function8;
            uu.h.c(modifierN8, (r2) null, str, 0L, (Function0) objO2, false, false, (z2) null, composer2, ((i11 >> 3) & 896) | 6, 234);
            composer2.l();
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier11;
            function4 = function114;
            list3 = list11;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            list3 = list2;
            function4 = function3;
        }
        function5 = function1;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ez.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(mobileOrderListAppBarModel, modifier2, list3, str, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(wu.m mVar, n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "<unused var>");
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, Function2 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ez.b.INSTANCE.b(), 3, (Object) null);
        lazyListScope.items(list.size(), (Function1) null, new b(a.INSTANCE, list), v.c(802480018, true, new c(list, function2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(MobileOrderListAppBarModel mobileOrderListAppBarModel, Modifier modifier, List list, String str, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        f(mobileOrderListAppBarModel, modifier, list, str, function0, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
