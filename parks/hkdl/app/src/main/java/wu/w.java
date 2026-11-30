package wu;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import b1.y5;
import c0.w0;
import com.google.android.gms.vision.barcode.Barcode;
import g3.z2;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "ctaFilters", "Li2/d;", "iconFilterPainter", "Lkotlin/Function0;", "", "onClickFilters", "", "Lwu/n;", "visibleFilters", "Lkotlin/Function1;", "onToggleFilter", "accessibilityTypeFilter", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Li2/d;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickFiltersRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickFiltersRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/QuickFiltersRowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,119:1\n1282#2,6:120\n1282#2,6:126\n1282#2,6:171\n1282#2,6:177\n1282#2,6:222\n1282#2,6:232\n1282#2,6:238\n113#3:132\n113#3:170\n113#3:220\n113#3:221\n99#4:133\n96#4,9:134\n99#4:183\n96#4,9:184\n106#4:231\n106#4:247\n80#5,6:143\n87#5,3:158\n90#5,2:167\n80#5,6:193\n87#5,3:208\n90#5,2:217\n94#5:230\n94#5:246\n391#6,9:149\n400#6:169\n391#6,9:199\n400#6:219\n401#6,2:228\n401#6,2:244\n4360#7,6:161\n4360#7,6:211\n204#8,13:248\n*S KotlinDebug\n*F\n+ 1 QuickFiltersRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/QuickFiltersRowKt\n*L\n51#1:120,6\n53#1:126,6\n66#1:171,6\n69#1:177,6\n86#1:222,6\n90#1:232,6\n94#1:238,6\n59#1:132\n65#1:170\n78#1:220\n85#1:221\n56#1:133\n56#1:134,9\n63#1:183\n63#1:184,9\n63#1:231\n56#1:247\n56#1:143,6\n56#1:158,3\n56#1:167,2\n63#1:193,6\n63#1:208,3\n63#1:217,2\n63#1:230\n56#1:246\n56#1:149,9\n56#1:169\n63#1:199,9\n63#1:219\n63#1:228,2\n56#1:244,2\n56#1:161,6\n63#1:211,6\n95#1:248,13\n*E\n"})
public final class w {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function1<FilterToggleModel, Unit> {
        final /* synthetic */ Function1<FilterToggleModel, Unit> $onClickEvent;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super FilterToggleModel, Unit> function1) {
            this.$onClickEvent = function1;
        }

        public final void a(FilterToggleModel filterToggleModel) {
            Intrinsics.checkNotNullParameter(filterToggleModel, "it");
            this.$onClickEvent.invoke(filterToggleModel);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((FilterToggleModel) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements Function1<FilterToggleModel, Unit> {
        final /* synthetic */ Function1<FilterToggleModel, Unit> $onClickEvent;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super FilterToggleModel, Unit> function1) {
            this.$onClickEvent = function1;
        }

        public final void a(FilterToggleModel filterToggleModel) {
            Intrinsics.checkNotNullParameter(filterToggleModel, "it");
            this.$onClickEvent.invoke(filterToggleModel);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((FilterToggleModel) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements Function1<d3.f0, Unit> {
        final /* synthetic */ String $accessibilityTypeFilter;
        final /* synthetic */ FilterToggleModel $filterToggleModel;
        final /* synthetic */ int $index;

        c(String str, FilterToggleModel filterToggleModel, int i) {
            this.$accessibilityTypeFilter = str;
            this.$filterToggleModel = filterToggleModel;
            this.$index = i;
        }

        public final void a(d3.f0 f0Var) {
            Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
            d3.d0.d0(f0Var, this.$accessibilityTypeFilter + " \"" + this.$filterToggleModel.getText() + "\"");
            d3.d0.m0(f0Var, d3.j.b.a());
            d3.d0.a0(f0Var, new d3.c(0, 0, this.$index, 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((d3.f0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements Function1<FilterToggleModel, Unit> {
        final /* synthetic */ Function1<FilterToggleModel, Unit> $onToggleFilter;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super FilterToggleModel, Unit> function1) {
            this.$onToggleFilter = function1;
        }

        public final void a(FilterToggleModel filterToggleModel) {
            Intrinsics.checkNotNullParameter(filterToggleModel, "model");
            this.$onToggleFilter.invoke(filterToggleModel);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((FilterToggleModel) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,213:1\n207#2:214\n*E\n"})
    public static final class e implements Function1<Integer, Object> {
        final /* synthetic */ List $items;

        public e(List list) {
            this.$items = list;
        }

        public final Object a(int i) {
            this.$items.get(i);
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 QuickFiltersRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/QuickFiltersRowKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,216:1\n96#2:217\n99#2:224\n104#2,5:231\n109#2,5:242\n115#2:253\n116#2:255\n1282#3,6:218\n1282#3,6:225\n1282#3,6:236\n1282#3,6:247\n113#4:254\n*S KotlinDebug\n*F\n+ 1 QuickFiltersRow.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/QuickFiltersRowKt\n*L\n96#1:218,6\n99#1:225,6\n108#1:236,6\n113#1:247,6\n115#1:254\n*E\n"})
    public static final class f implements Function4<h0.h, Integer, Composer, Integer, Unit> {
        final /* synthetic */ String $accessibilityTypeFilter$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onToggleFilter$inlined;

        public f(List list, Function1 function1, String str) {
            this.$items = list;
            this.$onToggleFilter$inlined = function1;
            this.$accessibilityTypeFilter$inlined = str;
        }

        public final void a(h0.h hVar, int i, Composer composer, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = i2 | (composer.changed(hVar) ? 4 : 2);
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
                androidx.compose.runtime.d.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            FilterToggleModel filterToggleModel = (FilterToggleModel) this.$items.get(i);
            composer.v(-686000579);
            boolean zChanged = composer.changed(this.$onToggleFilter$inlined);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new d(this.$onToggleFilter$inlined);
                composer.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Modifier.a aVar = Modifier.a;
            boolean zChanged2 = ((((i3 & 112) ^ 48) > 32 && composer.z(i)) || (i3 & 48) == 32) | composer.changed(this.$accessibilityTypeFilter$inlined) | composer.changed(filterToggleModel);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new c(this.$accessibilityTypeFilter$inlined, filterToggleModel, i);
                composer.I(objO2);
            }
            Modifier modifierF = d3.u.f(aVar, false, (Function1) objO2, 1, (Object) null);
            if (filterToggleModel.getRetainState()) {
                composer.v(-685516732);
                boolean zChanged3 = composer.changed(function1);
                Object objO3 = composer.O();
                if (zChanged3 || objO3 == Composer.a.a()) {
                    objO3 = new a(function1);
                    composer.I(objO3);
                }
                wu.d.d(modifierF, null, filterToggleModel, 0, 0, (Function1) objO3, composer, 0, 26);
                composer.t();
            } else {
                composer.v(-685277381);
                boolean zChanged4 = composer.changed(function1);
                Object objO4 = composer.O();
                if (zChanged4 || objO4 == Composer.a.a()) {
                    objO4 = new b(function1);
                    composer.I(objO4);
                }
                d0.g(modifierF, null, filterToggleModel, 0, 0, (Function1) objO4, composer, 0, 26);
                composer.t();
            }
            j3.a(g3.w(aVar, u3.h.h(8)), composer, 6);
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

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0127  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:111:0x014a  */
    /* JADX WARN: Code duplicated, block: B:113:0x014d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x015f  */
    /* JADX WARN: Code duplicated, block: B:119:0x016a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0170  */
    /* JADX WARN: Code duplicated, block: B:123:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0190  */
    /* JADX WARN: Code duplicated, block: B:129:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:136:0x020d  */
    /* JADX WARN: Code duplicated, block: B:138:0x021b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0259  */
    /* JADX WARN: Code duplicated, block: B:142:0x025b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0262  */
    /* JADX WARN: Code duplicated, block: B:147:0x026a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0290  */
    /* JADX WARN: Code duplicated, block: B:152:0x0298  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:164:0x030d  */
    /* JADX WARN: Code duplicated, block: B:167:0x038c  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:172:0x03da  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:176:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:179:0x0402  */
    /* JADX WARN: Code duplicated, block: B:181:0x0408  */
    /* JADX WARN: Code duplicated, block: B:187:0x0416  */
    /* JADX WARN: Code duplicated, block: B:189:0x041c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0447  */
    /* JADX WARN: Code duplicated, block: B:194:0x0454  */
    /* JADX WARN: Code duplicated, block: B:197:0x0468  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    public static final void i(Modifier modifier, String str, i2.d dVar, Function0<Unit> function0, List<FilterToggleModel> list, Function1<? super FilterToggleModel, Unit> function1, String str2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        i2.d dVar2;
        int i4;
        Function0<Unit> function2;
        int i5;
        int i6;
        List<FilterToggleModel> listEmptyList;
        int i7;
        int i8;
        int i9;
        boolean z;
        Composer composer2;
        final String str3;
        final Function1<? super FilterToggleModel, Unit> function3;
        final String str4;
        final Modifier modifier3;
        final Function0<Unit> function4;
        final List<FilterToggleModel> list2;
        final i2.d dVar3;
        d3 d3VarF;
        Modifier modifier4;
        String str5;
        i2.d dVarC;
        Function0<Unit> function5;
        Function1<? super FilterToggleModel, Unit> function6;
        final List<FilterToggleModel> list3;
        final Function0<Unit> function7;
        i2.d dVar4;
        final Function1<? super FilterToggleModel, Unit> function8;
        int i10;
        String strA;
        Object objO;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final String strB;
        boolean z2;
        Object objO3;
        boolean zChanged;
        Object objO4;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        final String str6;
        int i11;
        Object objO5;
        Composer.a aVar;
        boolean zR;
        Object objO6;
        boolean z3;
        boolean z4;
        Object objO7;
        int i12;
        int i13;
        Composer composerD = composer.D(540767433);
        int i14 = i2 & 1;
        if (i14 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i15 = i2 & 2;
        if (i15 == 0) {
            if ((i & 48) == 0) {
                i3 |= composerD.changed(str) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    dVar2 = dVar;
                    if (composerD.R(dVar2)) {
                        i13 = 256;
                    }
                    i3 |= i13;
                } else {
                    dVar2 = dVar;
                }
                i13 = Barcode.ITF;
                i3 |= i13;
            } else {
                dVar2 = dVar;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function2 = function0;
                    if (composerD.R(function2)) {
                        i5 = Barcode.PDF417;
                    } else {
                        i5 = Barcode.UPC_E;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        listEmptyList = list;
                        if (composerD.R(listEmptyList)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0 || !composerD.changed(str2)) {
                            i12 = 524288;
                        } else {
                            i12 = 1048576;
                        }
                        i3 |= i12;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i14 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i15 != 0) {
                                str5 = "Filters";
                            } else {
                                str5 = str;
                            }
                            if ((i2 & 4) != 0) {
                                dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                                i3 &= -897;
                            } else {
                                dVarC = dVar2;
                            }
                            if (i4 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.a.a()) {
                                    objO2 = new Function0() { // from class: wu.o
                                        public final Object invoke() {
                                            return w.j();
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function0) objO2;
                            } else {
                                function5 = function2;
                            }
                            if (i6 != 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (i8 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: wu.p
                                        public final Object invoke(Object obj) {
                                            return w.k((FilterToggleModel) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function1;
                            }
                            if ((i2 & 64) != 0) {
                                strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                                int i16 = i3 & (-3670017);
                                list3 = listEmptyList;
                                function7 = function5;
                                dVar4 = dVarC;
                                function8 = function6;
                                i10 = i16;
                            } else {
                                int i17 = i3;
                                list3 = listEmptyList;
                                function7 = function5;
                                dVar4 = dVarC;
                                function8 = function6;
                                i10 = i17;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                            }
                            float f2 = 4;
                            Modifier modifierO = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f2));
                            y1.e.a aVar2 = y1.e.a;
                            y1.e.c cVarI = aVar2.i();
                            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                            Modifier modifier5 = modifier4;
                            u2.d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
                            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                            k1.c0 c0VarI = composerD.i();
                            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierO);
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
                            q3.b(composerA, d0VarB, aVar3.e());
                            q3.b(composerA, c0VarI, aVar3.g());
                            function2B = aVar3.b();
                            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE, aVar3.f());
                            f3 f3Var = f3.a;
                            strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                            Modifier.a aVar4 = Modifier.a;
                            Modifier modifierR = o2.r(aVar4, 0.0f, 0.0f, u3.h.h(f2), 0.0f, 11, (Object) null);
                            if ((i10 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO3 = composerD.O();
                            if (z2 || objO3 == Composer.a.a()) {
                                objO3 = new Function0() { // from class: wu.q
                                    public final Object invoke() {
                                        return w.l(function7);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            Modifier modifierJ = androidx.compose.foundation.z.j(modifierR, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                            zChanged = composerD.changed(strB);
                            objO4 = composerD.O();
                            if (zChanged || objO4 == Composer.a.a()) {
                                objO4 = new Function1() { // from class: wu.r
                                    public final Object invoke(Object obj) {
                                        return w.m(strB, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Modifier modifierE2 = d3.u.e(modifierJ, true, (Function1) objO4);
                            u2.d0 d0VarB2 = b3.b(iVar.j(), aVar2.i(), composerD, 48);
                            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                            k1.c0 c0VarI2 = composerD.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierE2);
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
                            q3.b(composerA2, d0VarB2, aVar3.e());
                            q3.b(composerA2, c0VarI2, aVar3.g());
                            function2B2 = aVar3.b();
                            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            }
                            q3.b(composerA2, modifierE3, aVar3.f());
                            str6 = strA;
                            i11 = i10;
                            d1.c(dVar4, (String) null, g3.r(aVar4, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                            i2.d dVar5 = dVar4;
                            g3.e eVar = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                            z2 z2VarC = k3.z2.c();
                            Modifier modifierP = o2.p(aVar4, u3.h.h(8), 0.0f, 2, (Object) null);
                            objO5 = composerD.O();
                            aVar = Composer.a;
                            if (objO5 == aVar.a()) {
                                objO5 = new Function1() { // from class: wu.s
                                    public final Object invoke(Object obj) {
                                        return w.n((d3.f0) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            y5.m(eVar, d3.u.c(modifierP, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC, composerD, 0, 12582912, 131068);
                            composerD.l();
                            zR = composerD.R(list3);
                            objO6 = composerD.O();
                            if (zR || objO6 == aVar.a()) {
                                objO6 = new Function1() { // from class: wu.t
                                    public final Object invoke(Object obj) {
                                        return w.o(list3, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            boolean z5 = true;
                            Modifier modifierF = d3.u.f(aVar4, false, (Function1) objO6, 1, (Object) null);
                            boolean zR2 = composerD.R(list3);
                            if ((458752 & i11) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            boolean z6 = zR2 | z3;
                            if ((((3670016 & i11) ^ 1572864) > 1048576 || !composerD.changed(str6)) && (i11 & 1572864) != 1048576) {
                            }
                            z4 = z6 | z5;
                            objO7 = composerD.O();
                            if (z4 || objO7 == aVar.a()) {
                                objO7 = new Function1() { // from class: wu.u
                                    public final Object invoke(Object obj) {
                                        return w.p(list3, function8, str6, (LazyListScope) obj);
                                    }
                                };
                                composerD.I(objO7);
                            }
                            LazyDslKt.LazyRow(modifierF, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                            composer2 = composerD;
                            composer2.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function4 = function7;
                            str3 = str5;
                            list2 = list3;
                            function3 = function8;
                            dVar3 = dVar5;
                            str4 = str6;
                            modifier3 = modifier5;
                        } else {
                            composerD.r();
                            if ((i2 & 4) != 0) {
                                i3 &= -897;
                            }
                            if ((i2 & 64) != 0) {
                                i3 &= -3670017;
                            }
                            function8 = function1;
                            modifier4 = modifier2;
                            dVar4 = dVar2;
                            str5 = str;
                            i10 = i3;
                            list3 = listEmptyList;
                            function7 = function2;
                        }
                        strA = str2;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                        }
                        float f3 = 4;
                        Modifier modifierO2 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f3));
                        y1.e.a aVar5 = y1.e.a;
                        y1.e.c cVarI2 = aVar5.i();
                        androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                        Modifier modifier6 = modifier4;
                        u2.d0 d0VarB3 = b3.b(iVar2.j(), cVarI2, composerD, 48);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI3 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierO2);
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
                        q3.b(composerA, d0VarB3, aVar6.e());
                        q3.b(composerA, c0VarI3, aVar6.g());
                        function2B = aVar6.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE4, aVar6.f());
                        f3 f3Var2 = f3.a;
                        strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                        Modifier.a aVar7 = Modifier.a;
                        Modifier modifierR2 = o2.r(aVar7, 0.0f, 0.0f, u3.h.h(f3), 0.0f, 11, (Object) null);
                        if ((i10 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO3 = composerD.O();
                        if (z2) {
                            objO3 = new Function0() { // from class: wu.q
                                public final Object invoke() {
                                    return w.l(function7);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: wu.q
                                public final Object invoke() {
                                    return w.l(function7);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Modifier modifierJ2 = androidx.compose.foundation.z.j(modifierR2, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                        zChanged = composerD.changed(strB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new Function1() { // from class: wu.r
                                public final Object invoke(Object obj) {
                                    return w.m(strB, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: wu.r
                                public final Object invoke(Object obj) {
                                    return w.m(strB, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Modifier modifierE5 = d3.u.e(modifierJ2, true, (Function1) objO4);
                        u2.d0 d0VarB4 = b3.b(iVar2.j(), aVar5.i(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierE5);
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
                        q3.b(composerA2, d0VarB4, aVar6.e());
                        q3.b(composerA2, c0VarI4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE6, aVar6.f());
                        str6 = strA;
                        i11 = i10;
                        d1.c(dVar4, (String) null, g3.r(aVar7, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                        i2.d dVar6 = dVar4;
                        g3.e eVar2 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                        z2 z2VarC2 = k3.z2.c();
                        Modifier modifierP2 = o2.p(aVar7, u3.h.h(8), 0.0f, 2, (Object) null);
                        objO5 = composerD.O();
                        aVar = Composer.a;
                        if (objO5 == aVar.a()) {
                            objO5 = new Function1() { // from class: wu.s
                                public final Object invoke(Object obj) {
                                    return w.n((d3.f0) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        y5.m(eVar2, d3.u.c(modifierP2, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC2, composerD, 0, 12582912, 131068);
                        composerD.l();
                        zR = composerD.R(list3);
                        objO6 = composerD.O();
                        if (zR) {
                            objO6 = new Function1() { // from class: wu.t
                                public final Object invoke(Object obj) {
                                    return w.o(list3, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO6);
                        } else {
                            objO6 = new Function1() { // from class: wu.t
                                public final Object invoke(Object obj) {
                                    return w.o(list3, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        boolean z7 = true;
                        Modifier modifierF2 = d3.u.f(aVar7, false, (Function1) objO6, 1, (Object) null);
                        boolean zR3 = composerD.R(list3);
                        if ((458752 & i11) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z8 = zR3 | z3;
                        z7 = ((3670016 & i11) ^ 1572864) > 1048576 ? false : false;
                        z4 = z8 | z7;
                        objO7 = composerD.O();
                        if (z4) {
                            objO7 = new Function1() { // from class: wu.u
                                public final Object invoke(Object obj) {
                                    return w.p(list3, function8, str6, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO7);
                        } else {
                            objO7 = new Function1() { // from class: wu.u
                                public final Object invoke(Object obj) {
                                    return w.p(list3, function8, str6, (LazyListScope) obj);
                                }
                            };
                            composerD.I(objO7);
                        }
                        LazyDslKt.LazyRow(modifierF2, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                        composer2 = composerD;
                        composer2.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function4 = function7;
                        str3 = str5;
                        list2 = list3;
                        function3 = function8;
                        dVar3 = dVar6;
                        str4 = str6;
                        modifier3 = modifier6;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str3 = str;
                        function3 = function1;
                        str4 = str2;
                        modifier3 = modifier2;
                        function4 = function2;
                        list2 = listEmptyList;
                        dVar3 = dVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: wu.v
                            public final Object invoke(Object obj, Object obj2) {
                                return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                listEmptyList = list;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i12 = 524288;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i18 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i18;
                        } else {
                            int i19 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i19;
                            strA = str2;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i110 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i110;
                        } else {
                            int i111 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i111;
                            strA = str2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f4 = 4;
                    Modifier modifierO3 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f4));
                    y1.e.a aVar8 = y1.e.a;
                    y1.e.c cVarI3 = aVar8.i();
                    androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                    Modifier modifier7 = modifier4;
                    u2.d0 d0VarB5 = b3.b(iVar3.j(), cVarI3, composerD, 48);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierO3);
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
                    q3.b(composerA, d0VarB5, aVar9.e());
                    q3.b(composerA, c0VarI5, aVar9.g());
                    function2B = aVar9.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE7, aVar9.f());
                    f3 f3Var3 = f3.a;
                    strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                    Modifier.a aVar10 = Modifier.a;
                    Modifier modifierR3 = o2.r(aVar10, 0.0f, 0.0f, u3.h.h(f4), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO3 = composerD.O();
                    if (z2) {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierJ3 = androidx.compose.foundation.z.j(modifierR3, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                    zChanged = composerD.changed(strB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierE8 = d3.u.e(modifierJ3, true, (Function1) objO4);
                    u2.d0 d0VarB6 = b3.b(iVar3.j(), aVar8.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI6 = composerD.i();
                    Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierE8);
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
                    q3.b(composerA2, d0VarB6, aVar9.e());
                    q3.b(composerA2, c0VarI6, aVar9.g());
                    function2B2 = aVar9.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE9, aVar9.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, g3.r(aVar10, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                    i2.d dVar7 = dVar4;
                    g3.e eVar3 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    z2 z2VarC3 = k3.z2.c();
                    Modifier modifierP3 = o2.p(aVar10, u3.h.h(8), 0.0f, 2, (Object) null);
                    objO5 = composerD.O();
                    aVar = Composer.a;
                    if (objO5 == aVar.a()) {
                        objO5 = new Function1() { // from class: wu.s
                            public final Object invoke(Object obj) {
                                return w.n((d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    y5.m(eVar3, d3.u.c(modifierP3, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC3, composerD, 0, 12582912, 131068);
                    composerD.l();
                    zR = composerD.R(list3);
                    objO6 = composerD.O();
                    if (zR) {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    boolean z9 = true;
                    Modifier modifierF3 = d3.u.f(aVar10, false, (Function1) objO6, 1, (Object) null);
                    boolean zR4 = composerD.R(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z10 = zR4 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z10 | z9;
                    objO7 = composerD.O();
                    if (z4) {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    }
                    LazyDslKt.LazyRow(modifierF3, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                    composer2 = composerD;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar7;
                    str4 = str6;
                    modifier3 = modifier7;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    modifier3 = modifier2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function2 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    listEmptyList = list;
                    if (composerD.R(listEmptyList)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i12 = 524288;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i112 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i112;
                        } else {
                            int i113 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i113;
                            strA = str2;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i114 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i114;
                        } else {
                            int i115 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i115;
                            strA = str2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f5 = 4;
                    Modifier modifierO4 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f5));
                    y1.e.a aVar11 = y1.e.a;
                    y1.e.c cVarI4 = aVar11.i();
                    androidx.compose.foundation.layout.i iVar4 = androidx.compose.foundation.layout.i.a;
                    Modifier modifier8 = modifier4;
                    u2.d0 d0VarB7 = b3.b(iVar4.j(), cVarI4, composerD, 48);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierO4);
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
                    q3.b(composerA, d0VarB7, aVar12.e());
                    q3.b(composerA, c0VarI7, aVar12.g());
                    function2B = aVar12.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE10, aVar12.f());
                    f3 f3Var4 = f3.a;
                    strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                    Modifier.a aVar13 = Modifier.a;
                    Modifier modifierR4 = o2.r(aVar13, 0.0f, 0.0f, u3.h.h(f5), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO3 = composerD.O();
                    if (z2) {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierJ4 = androidx.compose.foundation.z.j(modifierR4, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                    zChanged = composerD.changed(strB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierE11 = d3.u.e(modifierJ4, true, (Function1) objO4);
                    u2.d0 d0VarB8 = b3.b(iVar4.j(), aVar11.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI8 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierE11);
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
                    q3.b(composerA2, d0VarB8, aVar12.e());
                    q3.b(composerA2, c0VarI8, aVar12.g());
                    function2B2 = aVar12.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE12, aVar12.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, g3.r(aVar13, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                    i2.d dVar8 = dVar4;
                    g3.e eVar4 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    z2 z2VarC4 = k3.z2.c();
                    Modifier modifierP4 = o2.p(aVar13, u3.h.h(8), 0.0f, 2, (Object) null);
                    objO5 = composerD.O();
                    aVar = Composer.a;
                    if (objO5 == aVar.a()) {
                        objO5 = new Function1() { // from class: wu.s
                            public final Object invoke(Object obj) {
                                return w.n((d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    y5.m(eVar4, d3.u.c(modifierP4, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC4, composerD, 0, 12582912, 131068);
                    composerD.l();
                    zR = composerD.R(list3);
                    objO6 = composerD.O();
                    if (zR) {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    boolean z11 = true;
                    Modifier modifierF4 = d3.u.f(aVar13, false, (Function1) objO6, 1, (Object) null);
                    boolean zR5 = composerD.R(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z12 = zR5 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z12 | z11;
                    objO7 = composerD.O();
                    if (z4) {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    }
                    LazyDslKt.LazyRow(modifierF4, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                    composer2 = composerD;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar8;
                    str4 = str6;
                    modifier3 = modifier8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    modifier3 = modifier2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            listEmptyList = list;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function1)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i12 = 524288;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i116 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i116;
                    } else {
                        int i117 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i117;
                        strA = str2;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i118 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i118;
                    } else {
                        int i119 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i119;
                        strA = str2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f6 = 4;
                Modifier modifierO5 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f6));
                y1.e.a aVar14 = y1.e.a;
                y1.e.c cVarI5 = aVar14.i();
                androidx.compose.foundation.layout.i iVar5 = androidx.compose.foundation.layout.i.a;
                Modifier modifier9 = modifier4;
                u2.d0 d0VarB9 = b3.b(iVar5.j(), cVarI5, composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI9 = composerD.i();
                Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierO5);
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
                q3.b(composerA, d0VarB9, aVar15.e());
                q3.b(composerA, c0VarI9, aVar15.g());
                function2B = aVar15.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE13, aVar15.f());
                f3 f3Var5 = f3.a;
                strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                Modifier.a aVar16 = Modifier.a;
                Modifier modifierR5 = o2.r(aVar16, 0.0f, 0.0f, u3.h.h(f6), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO3 = composerD.O();
                if (z2) {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierJ5 = androidx.compose.foundation.z.j(modifierR5, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                zChanged = composerD.changed(strB);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierE14 = d3.u.e(modifierJ5, true, (Function1) objO4);
                u2.d0 d0VarB10 = b3.b(iVar5.j(), aVar14.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI10 = composerD.i();
                Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierE14);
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
                q3.b(composerA2, d0VarB10, aVar15.e());
                q3.b(composerA2, c0VarI10, aVar15.g());
                function2B2 = aVar15.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE15, aVar15.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, g3.r(aVar16, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                i2.d dVar9 = dVar4;
                g3.e eVar5 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                z2 z2VarC5 = k3.z2.c();
                Modifier modifierP5 = o2.p(aVar16, u3.h.h(8), 0.0f, 2, (Object) null);
                objO5 = composerD.O();
                aVar = Composer.a;
                if (objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: wu.s
                        public final Object invoke(Object obj) {
                            return w.n((d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                y5.m(eVar5, d3.u.c(modifierP5, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC5, composerD, 0, 12582912, 131068);
                composerD.l();
                zR = composerD.R(list3);
                objO6 = composerD.O();
                if (zR) {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                boolean z13 = true;
                Modifier modifierF5 = d3.u.f(aVar16, false, (Function1) objO6, 1, (Object) null);
                boolean zR6 = composerD.R(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = zR6 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z14 | z13;
                objO7 = composerD.O();
                if (z4) {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                LazyDslKt.LazyRow(modifierF5, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                composer2 = composerD;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar9;
                str4 = str6;
                modifier3 = modifier9;
            } else {
                composer2 = composerD;
                composer2.r();
                str3 = str;
                function3 = function1;
                str4 = str2;
                modifier3 = modifier2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                dVar2 = dVar;
                if (composerD.R(dVar2)) {
                    i13 = 256;
                }
                i3 |= i13;
            } else {
                dVar2 = dVar;
            }
            i13 = Barcode.ITF;
            i3 |= i13;
        } else {
            dVar2 = dVar;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function2 = function0;
                if (composerD.R(function2)) {
                    i5 = Barcode.PDF417;
                } else {
                    i5 = Barcode.UPC_E;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    listEmptyList = list;
                    if (composerD.R(listEmptyList)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i12 = 524288;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i1110 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i1110;
                        } else {
                            int i1111 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i1111;
                            strA = str2;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i15 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: wu.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function0) objO2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                            int i1112 = i3 & (-3670017);
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i1112;
                        } else {
                            int i1113 = i3;
                            list3 = listEmptyList;
                            function7 = function5;
                            dVar4 = dVarC;
                            function8 = function6;
                            i10 = i1113;
                            strA = str2;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f7 = 4;
                    Modifier modifierO6 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f7));
                    y1.e.a aVar17 = y1.e.a;
                    y1.e.c cVarI6 = aVar17.i();
                    androidx.compose.foundation.layout.i iVar6 = androidx.compose.foundation.layout.i.a;
                    Modifier modifier10 = modifier4;
                    u2.d0 d0VarB11 = b3.b(iVar6.j(), cVarI6, composerD, 48);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI11 = composerD.i();
                    Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierO6);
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
                    q3.b(composerA, d0VarB11, aVar18.e());
                    q3.b(composerA, c0VarI11, aVar18.g());
                    function2B = aVar18.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE16, aVar18.f());
                    f3 f3Var6 = f3.a;
                    strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                    Modifier.a aVar19 = Modifier.a;
                    Modifier modifierR6 = o2.r(aVar19, 0.0f, 0.0f, u3.h.h(f7), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO3 = composerD.O();
                    if (z2) {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierJ6 = androidx.compose.foundation.z.j(modifierR6, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                    zChanged = composerD.changed(strB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: wu.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierE17 = d3.u.e(modifierJ6, true, (Function1) objO4);
                    u2.d0 d0VarB12 = b3.b(iVar6.j(), aVar17.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI12 = composerD.i();
                    Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierE17);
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
                    q3.b(composerA2, d0VarB12, aVar18.e());
                    q3.b(composerA2, c0VarI12, aVar18.g());
                    function2B2 = aVar18.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE18, aVar18.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, g3.r(aVar19, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                    i2.d dVar10 = dVar4;
                    g3.e eVar6 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    z2 z2VarC6 = k3.z2.c();
                    Modifier modifierP6 = o2.p(aVar19, u3.h.h(8), 0.0f, 2, (Object) null);
                    objO5 = composerD.O();
                    aVar = Composer.a;
                    if (objO5 == aVar.a()) {
                        objO5 = new Function1() { // from class: wu.s
                            public final Object invoke(Object obj) {
                                return w.n((d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    y5.m(eVar6, d3.u.c(modifierP6, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC6, composerD, 0, 12582912, 131068);
                    composerD.l();
                    zR = composerD.R(list3);
                    objO6 = composerD.O();
                    if (zR) {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: wu.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    boolean z15 = true;
                    Modifier modifierF6 = d3.u.f(aVar19, false, (Function1) objO6, 1, (Object) null);
                    boolean zR7 = composerD.R(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z16 = zR7 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z16 | z15;
                    objO7 = composerD.O();
                    if (z4) {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        objO7 = new Function1() { // from class: wu.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        composerD.I(objO7);
                    }
                    LazyDslKt.LazyRow(modifierF6, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                    composer2 = composerD;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar10;
                    str4 = str6;
                    modifier3 = modifier10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    modifier3 = modifier2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            listEmptyList = list;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function1)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i12 = 524288;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i1114 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1114;
                    } else {
                        int i1115 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1115;
                        strA = str2;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i1116 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1116;
                    } else {
                        int i1117 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1117;
                        strA = str2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f8 = 4;
                Modifier modifierO7 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f8));
                y1.e.a aVar110 = y1.e.a;
                y1.e.c cVarI7 = aVar110.i();
                androidx.compose.foundation.layout.i iVar7 = androidx.compose.foundation.layout.i.a;
                Modifier modifier11 = modifier4;
                u2.d0 d0VarB13 = b3.b(iVar7.j(), cVarI7, composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI13 = composerD.i();
                Modifier modifierE19 = androidx.compose.ui.c.e(composerD, modifierO7);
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
                q3.b(composerA, d0VarB13, aVar111.e());
                q3.b(composerA, c0VarI13, aVar111.g());
                function2B = aVar111.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE19, aVar111.f());
                f3 f3Var7 = f3.a;
                strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                Modifier.a aVar112 = Modifier.a;
                Modifier modifierR7 = o2.r(aVar112, 0.0f, 0.0f, u3.h.h(f8), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO3 = composerD.O();
                if (z2) {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierJ7 = androidx.compose.foundation.z.j(modifierR7, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                zChanged = composerD.changed(strB);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierE110 = d3.u.e(modifierJ7, true, (Function1) objO4);
                u2.d0 d0VarB14 = b3.b(iVar7.j(), aVar110.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI14 = composerD.i();
                Modifier modifierE111 = androidx.compose.ui.c.e(composerD, modifierE110);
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
                q3.b(composerA2, d0VarB14, aVar111.e());
                q3.b(composerA2, c0VarI14, aVar111.g());
                function2B2 = aVar111.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE111, aVar111.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, g3.r(aVar112, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                i2.d dVar11 = dVar4;
                g3.e eVar7 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                z2 z2VarC7 = k3.z2.c();
                Modifier modifierP7 = o2.p(aVar112, u3.h.h(8), 0.0f, 2, (Object) null);
                objO5 = composerD.O();
                aVar = Composer.a;
                if (objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: wu.s
                        public final Object invoke(Object obj) {
                            return w.n((d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                y5.m(eVar7, d3.u.c(modifierP7, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC7, composerD, 0, 12582912, 131068);
                composerD.l();
                zR = composerD.R(list3);
                objO6 = composerD.O();
                if (zR) {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                boolean z17 = true;
                Modifier modifierF7 = d3.u.f(aVar112, false, (Function1) objO6, 1, (Object) null);
                boolean zR8 = composerD.R(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z18 = zR8 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z18 | z17;
                objO7 = composerD.O();
                if (z4) {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                LazyDslKt.LazyRow(modifierF7, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                composer2 = composerD;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar11;
                str4 = str6;
                modifier3 = modifier11;
            } else {
                composer2 = composerD;
                composer2.r();
                str3 = str;
                function3 = function1;
                str4 = str2;
                modifier3 = modifier2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                listEmptyList = list;
                if (composerD.R(listEmptyList)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function1)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i12 = 524288;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i1118 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1118;
                    } else {
                        int i1119 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i1119;
                        strA = str2;
                    }
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i15 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: wu.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                        int i11110 = i3 & (-3670017);
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i11110;
                    } else {
                        int i11111 = i3;
                        list3 = listEmptyList;
                        function7 = function5;
                        dVar4 = dVarC;
                        function8 = function6;
                        i10 = i11111;
                        strA = str2;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f9 = 4;
                Modifier modifierO8 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f9));
                y1.e.a aVar113 = y1.e.a;
                y1.e.c cVarI8 = aVar113.i();
                androidx.compose.foundation.layout.i iVar8 = androidx.compose.foundation.layout.i.a;
                Modifier modifier12 = modifier4;
                u2.d0 d0VarB15 = b3.b(iVar8.j(), cVarI8, composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI15 = composerD.i();
                Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierO8);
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
                q3.b(composerA, d0VarB15, aVar114.e());
                q3.b(composerA, c0VarI15, aVar114.g());
                function2B = aVar114.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE112, aVar114.f());
                f3 f3Var8 = f3.a;
                strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
                Modifier.a aVar115 = Modifier.a;
                Modifier modifierR8 = o2.r(aVar115, 0.0f, 0.0f, u3.h.h(f9), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO3 = composerD.O();
                if (z2) {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierJ8 = androidx.compose.foundation.z.j(modifierR8, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                zChanged = composerD.changed(strB);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: wu.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierE113 = d3.u.e(modifierJ8, true, (Function1) objO4);
                u2.d0 d0VarB16 = b3.b(iVar8.j(), aVar113.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI16 = composerD.i();
                Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierE113);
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
                q3.b(composerA2, d0VarB16, aVar114.e());
                q3.b(composerA2, c0VarI16, aVar114.g());
                function2B2 = aVar114.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE114, aVar114.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, g3.r(aVar115, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
                i2.d dVar12 = dVar4;
                g3.e eVar8 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                z2 z2VarC8 = k3.z2.c();
                Modifier modifierP8 = o2.p(aVar115, u3.h.h(8), 0.0f, 2, (Object) null);
                objO5 = composerD.O();
                aVar = Composer.a;
                if (objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: wu.s
                        public final Object invoke(Object obj) {
                            return w.n((d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                y5.m(eVar8, d3.u.c(modifierP8, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC8, composerD, 0, 12582912, 131068);
                composerD.l();
                zR = composerD.R(list3);
                objO6 = composerD.O();
                if (zR) {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function1() { // from class: wu.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                boolean z19 = true;
                Modifier modifierF8 = d3.u.f(aVar115, false, (Function1) objO6, 1, (Object) null);
                boolean zR9 = composerD.R(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z110 = zR9 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z110 | z19;
                objO7 = composerD.O();
                if (z4) {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    objO7 = new Function1() { // from class: wu.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                LazyDslKt.LazyRow(modifierF8, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
                composer2 = composerD;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar12;
                str4 = str6;
                modifier3 = modifier12;
            } else {
                composer2 = composerD;
                composer2.r();
                str3 = str;
                function3 = function1;
                str4 = str2;
                modifier3 = modifier2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        listEmptyList = list;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerD.R(function1)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i3 |= i9;
        }
        if ((i & 1572864) != 0) {
            if ((i2 & 64) == 0) {
                i12 = 524288;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i15 != 0) {
                    str5 = "Filters";
                } else {
                    str5 = str;
                }
                if ((i2 & 4) != 0) {
                    dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                    i3 &= -897;
                } else {
                    dVarC = dVar2;
                }
                if (i4 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: wu.o
                            public final Object invoke() {
                                return w.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: wu.p
                            public final Object invoke(Object obj) {
                                return w.k((FilterToggleModel) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function1;
                }
                if ((i2 & 64) != 0) {
                    strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                    int i11112 = i3 & (-3670017);
                    list3 = listEmptyList;
                    function7 = function5;
                    dVar4 = dVarC;
                    function8 = function6;
                    i10 = i11112;
                } else {
                    int i11113 = i3;
                    list3 = listEmptyList;
                    function7 = function5;
                    dVar4 = dVarC;
                    function8 = function6;
                    i10 = i11113;
                    strA = str2;
                }
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i15 != 0) {
                    str5 = "Filters";
                } else {
                    str5 = str;
                }
                if ((i2 & 4) != 0) {
                    dVarC = b3.d.c(pu.b.ic_filter_items, composerD, 0);
                    i3 &= -897;
                } else {
                    dVarC = dVar2;
                }
                if (i4 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: wu.o
                            public final Object invoke() {
                                return w.j();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function0) objO2;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: wu.p
                            public final Object invoke(Object obj) {
                                return w.k((FilterToggleModel) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function1;
                }
                if ((i2 & 64) != 0) {
                    strA = b3.h.a(pu.f.mobile_order_home_quick_filters_quick_filters, composerD, 0);
                    int i11114 = i3 & (-3670017);
                    list3 = listEmptyList;
                    function7 = function5;
                    dVar4 = dVarC;
                    function8 = function6;
                    i10 = i11114;
                } else {
                    int i11115 = i3;
                    list3 = listEmptyList;
                    function7 = function5;
                    dVar4 = dVarC;
                    function8 = function6;
                    i10 = i11115;
                    strA = str2;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
            }
            float f10 = 4;
            Modifier modifierO9 = o2.o(g3.h(modifier4, 0.0f, 1, (Object) null), u3.h.h(16), u3.h.h(f10));
            y1.e.a aVar116 = y1.e.a;
            y1.e.c cVarI9 = aVar116.i();
            androidx.compose.foundation.layout.i iVar9 = androidx.compose.foundation.layout.i.a;
            Modifier modifier13 = modifier4;
            u2.d0 d0VarB17 = b3.b(iVar9.j(), cVarI9, composerD, 48);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI17 = composerD.i();
            Modifier modifierE115 = androidx.compose.ui.c.e(composerD, modifierO9);
            w2.g.a aVar117 = w2.g.y0;
            function0A = aVar117.a();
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
            q3.b(composerA, d0VarB17, aVar117.e());
            q3.b(composerA, c0VarI17, aVar117.g());
            function2B = aVar117.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE115, aVar117.f());
            f3 f3Var9 = f3.a;
            strB = b3.h.b(pu.f.mobile_order_home_quick_filters_sheet, new Object[]{str5}, composerD, 0);
            Modifier.a aVar118 = Modifier.a;
            Modifier modifierR9 = o2.r(aVar118, 0.0f, 0.0f, u3.h.h(f10), 0.0f, 11, (Object) null);
            if ((i10 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO3 = composerD.O();
            if (z2) {
                objO3 = new Function0() { // from class: wu.q
                    public final Object invoke() {
                        return w.l(function7);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: wu.q
                    public final Object invoke() {
                        return w.l(function7);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierJ9 = androidx.compose.foundation.z.j(modifierR9, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
            zChanged = composerD.changed(strB);
            objO4 = composerD.O();
            if (zChanged) {
                objO4 = new Function1() { // from class: wu.r
                    public final Object invoke(Object obj) {
                        return w.m(strB, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: wu.r
                    public final Object invoke(Object obj) {
                        return w.m(strB, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierE116 = d3.u.e(modifierJ9, true, (Function1) objO4);
            u2.d0 d0VarB18 = b3.b(iVar9.j(), aVar116.i(), composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI18 = composerD.i();
            Modifier modifierE117 = androidx.compose.ui.c.e(composerD, modifierE116);
            function0A2 = aVar117.a();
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
            q3.b(composerA2, d0VarB18, aVar117.e());
            q3.b(composerA2, c0VarI18, aVar117.g());
            function2B2 = aVar117.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE117, aVar117.f());
            str6 = strA;
            i11 = i10;
            d1.c(dVar4, (String) null, g3.r(aVar118, u3.h.h(12)), (y1.e) null, u2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, k3.a.c(), 0, 2, (Object) null), composerD, ((i10 >> 6) & 14) | 1597872, 40);
            i2.d dVar13 = dVar4;
            g3.e eVar9 = new g3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
            z2 z2VarC9 = k3.z2.c();
            Modifier modifierP9 = o2.p(aVar118, u3.h.h(8), 0.0f, 2, (Object) null);
            objO5 = composerD.O();
            aVar = Composer.a;
            if (objO5 == aVar.a()) {
                objO5 = new Function1() { // from class: wu.s
                    public final Object invoke(Object obj) {
                        return w.n((d3.f0) obj);
                    }
                };
                composerD.I(objO5);
            }
            y5.m(eVar9, d3.u.c(modifierP9, (Function1) objO5), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2VarC9, composerD, 0, 12582912, 131068);
            composerD.l();
            zR = composerD.R(list3);
            objO6 = composerD.O();
            if (zR) {
                objO6 = new Function1() { // from class: wu.t
                    public final Object invoke(Object obj) {
                        return w.o(list3, (d3.f0) obj);
                    }
                };
                composerD.I(objO6);
            } else {
                objO6 = new Function1() { // from class: wu.t
                    public final Object invoke(Object obj) {
                        return w.o(list3, (d3.f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            boolean z111 = true;
            Modifier modifierF9 = d3.u.f(aVar118, false, (Function1) objO6, 1, (Object) null);
            boolean zR10 = composerD.R(list3);
            if ((458752 & i11) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z112 = zR10 | z3;
            if (((3670016 & i11) ^ 1572864) > 1048576) {
            }
            z4 = z112 | z111;
            objO7 = composerD.O();
            if (z4) {
                objO7 = new Function1() { // from class: wu.u
                    public final Object invoke(Object obj) {
                        return w.p(list3, function8, str6, (LazyListScope) obj);
                    }
                };
                composerD.I(objO7);
            } else {
                objO7 = new Function1() { // from class: wu.u
                    public final Object invoke(Object obj) {
                        return w.p(list3, function8, str6, (LazyListScope) obj);
                    }
                };
                composerD.I(objO7);
            }
            LazyDslKt.LazyRow(modifierF9, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO7, composerD, 0, 510);
            composer2 = composerD;
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function4 = function7;
            str3 = str5;
            list2 = list3;
            function3 = function8;
            dVar3 = dVar13;
            str4 = str6;
            modifier3 = modifier13;
        } else {
            composer2 = composerD;
            composer2.r();
            str3 = str;
            function3 = function1;
            str4 = str2;
            modifier3 = modifier2;
            function4 = function2;
            list2 = listEmptyList;
            dVar3 = dVar2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wu.v
                public final Object invoke(Object obj, Object obj2) {
                    return w.q(modifier3, str3, dVar3, function4, list2, function3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.Z(f0Var, new d3.b(1, list.size()));
        d3.d0.m0(f0Var, d3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(List list, Function1 function1, String str, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        lazyListScope.items(list.size(), (Function1) null, new e(list), s1.v.c(2039820996, true, new f(list, function1, str)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, String str, i2.d dVar, Function0 function0, List list, Function1 function1, String str2, int i, int i2, Composer composer, int i3) {
        i(modifier, str, dVar, function0, list, function1, str2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
