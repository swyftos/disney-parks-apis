package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import c1.oa;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import d0.w0;
import java.util.List;
import java.util.Map;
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
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "ctaFilters", "Ll2/d;", "iconFilterPainter", "Lkotlin/Function0;", "", "onClickFilters", "", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "visibleFilters", "Lkotlin/Function1;", "onToggleFilter", "accessibilityTypeFilter", "i", "(Landroidx/compose/ui/e;Ljava/lang/String;Ll2/d;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    static final class c implements Function1<g3.g0, Unit> {
        final /* synthetic */ String $accessibilityTypeFilter;
        final /* synthetic */ FilterToggleModel $filterToggleModel;
        final /* synthetic */ int $index;

        c(String str, FilterToggleModel filterToggleModel, int i) {
            this.$accessibilityTypeFilter = str;
            this.$filterToggleModel = filterToggleModel;
            this.$index = i;
        }

        public final void a(g3.g0 g0Var) {
            Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
            g3.d0.f0(g0Var, this.$accessibilityTypeFilter + " \"" + this.$filterToggleModel.getText() + "\"");
            g3.d0.q0(g0Var, g3.j.b.a());
            g3.d0.c0(g0Var, new g3.c(0, 0, this.$index, 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g3.g0) obj);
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
    public static final class f implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ String $accessibilityTypeFilter$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onToggleFilter$inlined;

        public f(List list, Function1 function1, String str) {
            this.$items = list;
            this.$onToggleFilter$inlined = function1;
            this.$accessibilityTypeFilter$inlined = str;
        }

        public final void a(i0.h hVar, int i, n1.m mVar, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= mVar.w(i) ? 32 : 16;
            }
            if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            FilterToggleModel filterToggleModel = (FilterToggleModel) this.$items.get(i);
            mVar.s(-686000579);
            boolean zChanged = mVar.changed(this.$onToggleFilter$inlined);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new d(this.$onToggleFilter$inlined);
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zChanged2 = ((((i3 & 112) ^ 48) > 32 && mVar.w(i)) || (i3 & 48) == 32) | mVar.changed(this.$accessibilityTypeFilter$inlined) | mVar.changed(filterToggleModel);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new c(this.$accessibilityTypeFilter$inlined, filterToggleModel, i);
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN2, 1, (Object) null);
            if (filterToggleModel.getRetainState()) {
                mVar.s(-685516732);
                boolean zChanged3 = mVar.changed(function1);
                Object objN3 = mVar.N();
                if (zChanged3 || objN3 == n1.m.a.a()) {
                    objN3 = new a(function1);
                    mVar.G(objN3);
                }
                com.disney.wdpro.fnb.commons.compose.ui.components.filters.d.d(eVarF, null, filterToggleModel, 0, 0, (Function1) objN3, mVar, 0, 26);
                mVar.q();
            } else {
                mVar.s(-685277381);
                boolean zChanged4 = mVar.changed(function1);
                Object objN4 = mVar.N();
                if (zChanged4 || objN4 == n1.m.a.a()) {
                    objN4 = new b(function1);
                    mVar.G(objN4);
                }
                d0.g(eVarF, null, filterToggleModel, 0, 0, (Function1) objN4, mVar, 0, 26);
                mVar.q();
            }
            l3.a(i3.w(aVar, x3.h.h(8)), mVar, 6);
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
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
    public static final void i(@Nullable androidx.compose.ui.e eVar, @Nullable String str, @Nullable l2.d dVar, @Nullable Function0<Unit> function0, @Nullable List<FilterToggleModel> list, @Nullable Function1<? super FilterToggleModel, Unit> function1, @Nullable String str2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        l2.d dVar2;
        int i4;
        Function0<Unit> function2;
        int i5;
        int i6;
        List<FilterToggleModel> listEmptyList;
        int i7;
        int i8;
        int i9;
        boolean z;
        n1.m mVar2;
        final String str3;
        final Function1<? super FilterToggleModel, Unit> function3;
        final String str4;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function4;
        final List<FilterToggleModel> list2;
        final l2.d dVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        String str5;
        l2.d dVarC;
        Function0<Unit> function5;
        Function1<? super FilterToggleModel, Unit> function6;
        final List<FilterToggleModel> list3;
        final Function0<Unit> function7;
        l2.d dVar4;
        final Function1<? super FilterToggleModel, Unit> function8;
        int i10;
        String strA;
        Object objN;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final String strB;
        boolean z2;
        Object objN3;
        boolean zChanged;
        Object objN4;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        final String str6;
        int i11;
        Object objN5;
        n1.m.a aVar;
        boolean zP;
        Object objN6;
        boolean z3;
        boolean z4;
        Object objN7;
        int i12;
        n1.m mVarA3 = mVar.A(540767433);
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA3.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 == 0) {
            if ((i & 48) == 0) {
                i3 |= mVarA3.changed(str) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    dVar2 = dVar;
                    int i15 = mVarA3.P(dVar2) ? 256 : 128;
                    i3 |= i15;
                } else {
                    dVar2 = dVar;
                }
                i3 |= i15;
            } else {
                dVar2 = dVar;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function2 = function0;
                    if (mVarA3.P(function2)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        listEmptyList = list;
                        if (mVarA3.P(listEmptyList)) {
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
                        if (mVarA3.P(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0 || !mVarA3.changed(str2)) {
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
                    if (mVarA3.e(z, i3 & 1)) {
                        mVarA3.Q();
                        if ((i & 1) != 0 || mVarA3.p()) {
                            if (i13 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i14 != 0) {
                                str5 = "Filters";
                            } else {
                                str5 = str;
                            }
                            if ((i2 & 4) != 0) {
                                dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                                i3 &= -897;
                            } else {
                                dVarC = dVar2;
                            }
                            if (i4 != 0) {
                                objN2 = mVarA3.N();
                                if (objN2 == n1.m.a.a()) {
                                    objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                        public final Object invoke() {
                                            return w.j();
                                        }
                                    };
                                    mVarA3.G(objN2);
                                }
                                function5 = (Function0) objN2;
                            } else {
                                function5 = function2;
                            }
                            if (i6 != 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (i8 != 0) {
                                objN = mVarA3.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                        public final Object invoke(Object obj) {
                                            return w.k((FilterToggleModel) obj);
                                        }
                                    };
                                    mVarA3.G(objN);
                                }
                                function6 = (Function1) objN;
                            } else {
                                function6 = function1;
                            }
                            if ((i2 & 64) != 0) {
                                strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                            mVarA3.H();
                            if (n1.w.P()) {
                                n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                            }
                            float f2 = 4;
                            androidx.compose.ui.e eVarO = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f2));
                            b2.e.a aVar2 = b2.e.a;
                            b2.e.c cVarI = aVar2.i();
                            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                            androidx.compose.ui.e eVar5 = eVar4;
                            x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA3, 48);
                            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                            n1.i0 i0VarF = mVarA3.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarO);
                            z2.g.a aVar3 = z2.g.k0;
                            function0A = aVar3.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A);
                            } else {
                                mVarA3.g();
                            }
                            mVarA = z4.a(mVarA3);
                            z4.b(mVarA, d0VarB, aVar3.e());
                            z4.b(mVarA, i0VarF, aVar3.g());
                            function2B = aVar3.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar3.f());
                            g3 g3Var = g3.a;
                            strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                            androidx.compose.ui.e eVarR = p2.r(aVar4, 0.0f, 0.0f, x3.h.h(f2), 0.0f, 11, (Object) null);
                            if ((i10 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objN3 = mVarA3.N();
                            if (z2 || objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                                    public final Object invoke() {
                                        return w.l(function7);
                                    }
                                };
                                mVarA3.G(objN3);
                            }
                            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                            zChanged = mVarA3.changed(strB);
                            objN4 = mVarA3.N();
                            if (zChanged || objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                                    public final Object invoke(Object obj) {
                                        return w.m(strB, (g3.g0) obj);
                                    }
                                };
                                mVarA3.G(objN4);
                            }
                            androidx.compose.ui.e eVarE2 = g3.u.e(eVarJ, true, (Function1) objN4);
                            x2.d0 d0VarB2 = c3.b(jVar.j(), aVar2.i(), mVarA3, 48);
                            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                            n1.i0 i0VarF2 = mVarA3.f();
                            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarE2);
                            function0A2 = aVar3.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A2);
                            } else {
                                mVarA3.g();
                            }
                            mVarA2 = z4.a(mVarA3);
                            z4.b(mVarA2, d0VarB2, aVar3.e());
                            z4.b(mVarA2, i0VarF2, aVar3.g());
                            function2B2 = aVar3.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE3, aVar3.f());
                            str6 = strA;
                            i11 = i10;
                            d1.c(dVar4, (String) null, i3.r(aVar4, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                            l2.d dVar5 = dVar4;
                            j3.e eVar6 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                            j3.g3 g3VarJ = n3.g3.j();
                            androidx.compose.ui.e eVarP = p2.p(aVar4, x3.h.h(8), 0.0f, 2, (Object) null);
                            objN5 = mVarA3.N();
                            aVar = n1.m.a;
                            if (objN5 == aVar.a()) {
                                objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                                    public final Object invoke(Object obj) {
                                        return w.n((g3.g0) obj);
                                    }
                                };
                                mVarA3.G(objN5);
                            }
                            oa.m(eVar6, g3.u.c(eVarP, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ, mVarA3, 0, 12582912, 131068);
                            mVarA3.i();
                            zP = mVarA3.P(list3);
                            objN6 = mVarA3.N();
                            if (zP || objN6 == aVar.a()) {
                                objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                                    public final Object invoke(Object obj) {
                                        return w.o(list3, (g3.g0) obj);
                                    }
                                };
                                mVarA3.G(objN6);
                            }
                            boolean z5 = true;
                            androidx.compose.ui.e eVarF = g3.u.f(aVar4, false, (Function1) objN6, 1, (Object) null);
                            boolean zP2 = mVarA3.P(list3);
                            if ((458752 & i11) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            boolean z6 = zP2 | z3;
                            if ((((3670016 & i11) ^ 1572864) > 1048576 || !mVarA3.changed(str6)) && (i11 & 1572864) != 1048576) {
                            }
                            z4 = z6 | z5;
                            objN7 = mVarA3.N();
                            if (z4 || objN7 == aVar.a()) {
                                objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                                    public final Object invoke(Object obj) {
                                        return w.p(list3, function8, str6, (LazyListScope) obj);
                                    }
                                };
                                mVarA3.G(objN7);
                            }
                            LazyDslKt.LazyRow(eVarF, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                            mVar2 = mVarA3;
                            mVar2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function4 = function7;
                            str3 = str5;
                            list2 = list3;
                            function3 = function8;
                            dVar3 = dVar5;
                            str4 = str6;
                            eVar3 = eVar5;
                        } else {
                            mVarA3.n();
                            if ((i2 & 4) != 0) {
                                i3 &= -897;
                            }
                            if ((i2 & 64) != 0) {
                                i3 &= -3670017;
                            }
                            function8 = function1;
                            eVar4 = eVar2;
                            dVar4 = dVar2;
                            str5 = str;
                            i10 = i3;
                            list3 = listEmptyList;
                            function7 = function2;
                        }
                        strA = str2;
                        mVarA3.H();
                        if (n1.w.P()) {
                            n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                        }
                        float f3 = 4;
                        androidx.compose.ui.e eVarO2 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f3));
                        b2.e.a aVar5 = b2.e.a;
                        b2.e.c cVarI2 = aVar5.i();
                        androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                        androidx.compose.ui.e eVar7 = eVar4;
                        x2.d0 d0VarB3 = c3.b(jVar2.j(), cVarI2, mVarA3, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF3 = mVarA3.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarO2);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarB3, aVar6.e());
                        z4.b(mVarA, i0VarF3, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE4, aVar6.f());
                        g3 g3Var2 = g3.a;
                        strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                        androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarR2 = p2.r(aVar7, 0.0f, 0.0f, x3.h.h(f3), 0.0f, 11, (Object) null);
                        if ((i10 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN3 = mVarA3.N();
                        if (z2) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                                public final Object invoke() {
                                    return w.l(function7);
                                }
                            };
                            mVarA3.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                                public final Object invoke() {
                                    return w.l(function7);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarR2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                        zChanged = mVarA3.changed(strB);
                        objN4 = mVarA3.N();
                        if (zChanged) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                                public final Object invoke(Object obj) {
                                    return w.m(strB, (g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                                public final Object invoke(Object obj) {
                                    return w.m(strB, (g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        androidx.compose.ui.e eVarE5 = g3.u.e(eVarJ2, true, (Function1) objN4);
                        x2.d0 d0VarB4 = c3.b(jVar2.j(), aVar5.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF4 = mVarA3.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarE5);
                        function0A2 = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB4, aVar6.e());
                        z4.b(mVarA2, i0VarF4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar6.f());
                        str6 = strA;
                        i11 = i10;
                        d1.c(dVar4, (String) null, i3.r(aVar7, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                        l2.d dVar6 = dVar4;
                        j3.e eVar8 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                        j3.g3 g3VarJ2 = n3.g3.j();
                        androidx.compose.ui.e eVarP2 = p2.p(aVar7, x3.h.h(8), 0.0f, 2, (Object) null);
                        objN5 = mVarA3.N();
                        aVar = n1.m.a;
                        if (objN5 == aVar.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                                public final Object invoke(Object obj) {
                                    return w.n((g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        oa.m(eVar8, g3.u.c(eVarP2, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ2, mVarA3, 0, 12582912, 131068);
                        mVarA3.i();
                        zP = mVarA3.P(list3);
                        objN6 = mVarA3.N();
                        if (zP) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                                public final Object invoke(Object obj) {
                                    return w.o(list3, (g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN6);
                        } else {
                            objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                                public final Object invoke(Object obj) {
                                    return w.o(list3, (g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        boolean z7 = true;
                        androidx.compose.ui.e eVarF2 = g3.u.f(aVar7, false, (Function1) objN6, 1, (Object) null);
                        boolean zP3 = mVarA3.P(list3);
                        if ((458752 & i11) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z8 = zP3 | z3;
                        z7 = ((3670016 & i11) ^ 1572864) > 1048576 ? false : false;
                        z4 = z8 | z7;
                        objN7 = mVarA3.N();
                        if (z4) {
                            objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                                public final Object invoke(Object obj) {
                                    return w.p(list3, function8, str6, (LazyListScope) obj);
                                }
                            };
                            mVarA3.G(objN7);
                        } else {
                            objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                                public final Object invoke(Object obj) {
                                    return w.p(list3, function8, str6, (LazyListScope) obj);
                                }
                            };
                            mVarA3.G(objN7);
                        }
                        LazyDslKt.LazyRow(eVarF2, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                        mVar2 = mVarA3;
                        mVar2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function4 = function7;
                        str3 = str5;
                        list2 = list3;
                        function3 = function8;
                        dVar3 = dVar6;
                        str4 = str6;
                        eVar3 = eVar7;
                    } else {
                        mVar2 = mVarA3;
                        mVar2.n();
                        str3 = str;
                        function3 = function1;
                        str4 = str2;
                        eVar3 = eVar2;
                        function4 = function2;
                        list2 = listEmptyList;
                        dVar3 = dVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                            public final Object invoke(Object obj, Object obj2) {
                                return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA3.P(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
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
                if (mVarA3.e(z, i3 & 1)) {
                    mVarA3.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f4 = 4;
                    androidx.compose.ui.e eVarO3 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f4));
                    b2.e.a aVar8 = b2.e.a;
                    b2.e.c cVarI3 = aVar8.i();
                    androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.ui.e eVar9 = eVar4;
                    x2.d0 d0VarB5 = c3.b(jVar3.j(), cVarI3, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF5 = mVarA3.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarO3);
                    z2.g.a aVar9 = z2.g.k0;
                    function0A = aVar9.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarB5, aVar9.e());
                    z4.b(mVarA, i0VarF5, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar9.f());
                    g3 g3Var3 = g3.a;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                    androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarR3 = p2.r(aVar10, 0.0f, 0.0f, x3.h.h(f4), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN3 = mVarA3.N();
                    if (z2) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ3 = androidx.compose.foundation.z.j(eVarR3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    zChanged = mVarA3.changed(strB);
                    objN4 = mVarA3.N();
                    if (zChanged) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.e eVarE8 = g3.u.e(eVarJ3, true, (Function1) objN4);
                    x2.d0 d0VarB6 = c3.b(jVar3.j(), aVar8.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF6 = mVarA3.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarE8);
                    function0A2 = aVar9.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB6, aVar9.e());
                    z4.b(mVarA2, i0VarF6, aVar9.g());
                    function2B2 = aVar9.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE9, aVar9.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, i3.r(aVar10, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                    l2.d dVar7 = dVar4;
                    j3.e eVar10 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    j3.g3 g3VarJ3 = n3.g3.j();
                    androidx.compose.ui.e eVarP3 = p2.p(aVar10, x3.h.h(8), 0.0f, 2, (Object) null);
                    objN5 = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN5 == aVar.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                            public final Object invoke(Object obj) {
                                return w.n((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    oa.m(eVar10, g3.u.c(eVarP3, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ3, mVarA3, 0, 12582912, 131068);
                    mVarA3.i();
                    zP = mVarA3.P(list3);
                    objN6 = mVarA3.N();
                    if (zP) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    boolean z9 = true;
                    androidx.compose.ui.e eVarF3 = g3.u.f(aVar10, false, (Function1) objN6, 1, (Object) null);
                    boolean zP4 = mVarA3.P(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z10 = zP4 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z10 | z9;
                    objN7 = mVarA3.N();
                    if (z4) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    } else {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    LazyDslKt.LazyRow(eVarF3, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                    mVar2 = mVarA3;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar7;
                    str4 = str6;
                    eVar3 = eVar9;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    eVar3 = eVar2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA3.P(listEmptyList)) {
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
                    if (mVarA3.P(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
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
                if (mVarA3.e(z, i3 & 1)) {
                    mVarA3.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f5 = 4;
                    androidx.compose.ui.e eVarO4 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f5));
                    b2.e.a aVar11 = b2.e.a;
                    b2.e.c cVarI4 = aVar11.i();
                    androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.ui.e eVar11 = eVar4;
                    x2.d0 d0VarB7 = c3.b(jVar4.j(), cVarI4, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF7 = mVarA3.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarO4);
                    z2.g.a aVar12 = z2.g.k0;
                    function0A = aVar12.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarB7, aVar12.e());
                    z4.b(mVarA, i0VarF7, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE10, aVar12.f());
                    g3 g3Var4 = g3.a;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                    androidx.compose.ui.e.a aVar13 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarR4 = p2.r(aVar13, 0.0f, 0.0f, x3.h.h(f5), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN3 = mVarA3.N();
                    if (z2) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ4 = androidx.compose.foundation.z.j(eVarR4, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    zChanged = mVarA3.changed(strB);
                    objN4 = mVarA3.N();
                    if (zChanged) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.e eVarE11 = g3.u.e(eVarJ4, true, (Function1) objN4);
                    x2.d0 d0VarB8 = c3.b(jVar4.j(), aVar11.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF8 = mVarA3.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarE11);
                    function0A2 = aVar12.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB8, aVar12.e());
                    z4.b(mVarA2, i0VarF8, aVar12.g());
                    function2B2 = aVar12.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar12.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, i3.r(aVar13, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                    l2.d dVar8 = dVar4;
                    j3.e eVar12 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    j3.g3 g3VarJ4 = n3.g3.j();
                    androidx.compose.ui.e eVarP4 = p2.p(aVar13, x3.h.h(8), 0.0f, 2, (Object) null);
                    objN5 = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN5 == aVar.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                            public final Object invoke(Object obj) {
                                return w.n((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    oa.m(eVar12, g3.u.c(eVarP4, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ4, mVarA3, 0, 12582912, 131068);
                    mVarA3.i();
                    zP = mVarA3.P(list3);
                    objN6 = mVarA3.N();
                    if (zP) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    boolean z11 = true;
                    androidx.compose.ui.e eVarF4 = g3.u.f(aVar13, false, (Function1) objN6, 1, (Object) null);
                    boolean zP5 = mVarA3.P(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z12 = zP5 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z12 | z11;
                    objN7 = mVarA3.N();
                    if (z4) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    } else {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    LazyDslKt.LazyRow(eVarF4, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                    mVar2 = mVarA3;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar8;
                    str4 = str6;
                    eVar3 = eVar11;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    eVar3 = eVar2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA3.P(function1)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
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
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f6 = 4;
                androidx.compose.ui.e eVarO5 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f6));
                b2.e.a aVar14 = b2.e.a;
                b2.e.c cVarI5 = aVar14.i();
                androidx.compose.foundation.layout.j jVar5 = androidx.compose.foundation.layout.j.a;
                androidx.compose.ui.e eVar13 = eVar4;
                x2.d0 d0VarB9 = c3.b(jVar5.j(), cVarI5, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF9 = mVarA3.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarO5);
                z2.g.a aVar15 = z2.g.k0;
                function0A = aVar15.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB9, aVar15.e());
                z4.b(mVarA, i0VarF9, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE13, aVar15.f());
                g3 g3Var5 = g3.a;
                strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                androidx.compose.ui.e.a aVar16 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarR5 = p2.r(aVar16, 0.0f, 0.0f, x3.h.h(f6), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN3 = mVarA3.N();
                if (z2) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.e eVarJ5 = androidx.compose.foundation.z.j(eVarR5, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                zChanged = mVarA3.changed(strB);
                objN4 = mVarA3.N();
                if (zChanged) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                }
                androidx.compose.ui.e eVarE14 = g3.u.e(eVarJ5, true, (Function1) objN4);
                x2.d0 d0VarB10 = c3.b(jVar5.j(), aVar14.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF10 = mVarA3.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarE14);
                function0A2 = aVar15.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB10, aVar15.e());
                z4.b(mVarA2, i0VarF10, aVar15.g());
                function2B2 = aVar15.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE15, aVar15.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, i3.r(aVar16, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                l2.d dVar9 = dVar4;
                j3.e eVar14 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                j3.g3 g3VarJ5 = n3.g3.j();
                androidx.compose.ui.e eVarP5 = p2.p(aVar16, x3.h.h(8), 0.0f, 2, (Object) null);
                objN5 = mVarA3.N();
                aVar = n1.m.a;
                if (objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                        public final Object invoke(Object obj) {
                            return w.n((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                oa.m(eVar14, g3.u.c(eVarP5, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ5, mVarA3, 0, 12582912, 131068);
                mVarA3.i();
                zP = mVarA3.P(list3);
                objN6 = mVarA3.N();
                if (zP) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                } else {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                }
                boolean z13 = true;
                androidx.compose.ui.e eVarF5 = g3.u.f(aVar16, false, (Function1) objN6, 1, (Object) null);
                boolean zP6 = mVarA3.P(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = zP6 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z14 | z13;
                objN7 = mVarA3.N();
                if (z4) {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                } else {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                }
                LazyDslKt.LazyRow(eVarF5, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                mVar2 = mVarA3;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar9;
                str4 = str6;
                eVar3 = eVar13;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                str3 = str;
                function3 = function1;
                str4 = str2;
                eVar3 = eVar2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                dVar2 = dVar;
                if (mVarA3.P(dVar2)) {
                }
                i3 |= i15;
            } else {
                dVar2 = dVar;
            }
            i3 |= i15;
        } else {
            dVar2 = dVar;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function2 = function0;
                if (mVarA3.P(function2)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    listEmptyList = list;
                    if (mVarA3.P(listEmptyList)) {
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
                    if (mVarA3.P(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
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
                if (mVarA3.e(z, i3 & 1)) {
                    mVarA3.Q();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i14 != 0) {
                            str5 = "Filters";
                        } else {
                            str5 = str;
                        }
                        if ((i2 & 4) != 0) {
                            dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                            i3 &= -897;
                        } else {
                            dVarC = dVar2;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                    public final Object invoke() {
                                        return w.j();
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function5 = (Function0) objN2;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (i8 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                    public final Object invoke(Object obj) {
                                        return w.k((FilterToggleModel) obj);
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function6 = (Function1) objN;
                        } else {
                            function6 = function1;
                        }
                        if ((i2 & 64) != 0) {
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                    }
                    float f7 = 4;
                    androidx.compose.ui.e eVarO6 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f7));
                    b2.e.a aVar17 = b2.e.a;
                    b2.e.c cVarI6 = aVar17.i();
                    androidx.compose.foundation.layout.j jVar6 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.ui.e eVar15 = eVar4;
                    x2.d0 d0VarB11 = c3.b(jVar6.j(), cVarI6, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF11 = mVarA3.f();
                    androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarO6);
                    z2.g.a aVar18 = z2.g.k0;
                    function0A = aVar18.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarB11, aVar18.e());
                    z4.b(mVarA, i0VarF11, aVar18.g());
                    function2B = aVar18.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE16, aVar18.f());
                    g3 g3Var6 = g3.a;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                    androidx.compose.ui.e.a aVar19 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarR6 = p2.r(aVar19, 0.0f, 0.0f, x3.h.h(f7), 0.0f, 11, (Object) null);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN3 = mVarA3.N();
                    if (z2) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                            public final Object invoke() {
                                return w.l(function7);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.e eVarJ6 = androidx.compose.foundation.z.j(eVarR6, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                    zChanged = mVarA3.changed(strB);
                    objN4 = mVarA3.N();
                    if (zChanged) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                            public final Object invoke(Object obj) {
                                return w.m(strB, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.e eVarE17 = g3.u.e(eVarJ6, true, (Function1) objN4);
                    x2.d0 d0VarB12 = c3.b(jVar6.j(), aVar17.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF12 = mVarA3.f();
                    androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA3, eVarE17);
                    function0A2 = aVar18.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB12, aVar18.e());
                    z4.b(mVarA2, i0VarF12, aVar18.g());
                    function2B2 = aVar18.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE18, aVar18.f());
                    str6 = strA;
                    i11 = i10;
                    d1.c(dVar4, (String) null, i3.r(aVar19, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                    l2.d dVar10 = dVar4;
                    j3.e eVar16 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                    j3.g3 g3VarJ6 = n3.g3.j();
                    androidx.compose.ui.e eVarP6 = p2.p(aVar19, x3.h.h(8), 0.0f, 2, (Object) null);
                    objN5 = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN5 == aVar.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                            public final Object invoke(Object obj) {
                                return w.n((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    oa.m(eVar16, g3.u.c(eVarP6, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ6, mVarA3, 0, 12582912, 131068);
                    mVarA3.i();
                    zP = mVarA3.P(list3);
                    objN6 = mVarA3.N();
                    if (zP) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                            public final Object invoke(Object obj) {
                                return w.o(list3, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    boolean z15 = true;
                    androidx.compose.ui.e eVarF6 = g3.u.f(aVar19, false, (Function1) objN6, 1, (Object) null);
                    boolean zP7 = mVarA3.P(list3);
                    if ((458752 & i11) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z16 = zP7 | z3;
                    if (((3670016 & i11) ^ 1572864) > 1048576) {
                    }
                    z4 = z16 | z15;
                    objN7 = mVarA3.N();
                    if (z4) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    } else {
                        objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                            public final Object invoke(Object obj) {
                                return w.p(list3, function8, str6, (LazyListScope) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    LazyDslKt.LazyRow(eVarF6, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                    mVar2 = mVarA3;
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function4 = function7;
                    str3 = str5;
                    list2 = list3;
                    function3 = function8;
                    dVar3 = dVar10;
                    str4 = str6;
                    eVar3 = eVar15;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    str3 = str;
                    function3 = function1;
                    str4 = str2;
                    eVar3 = eVar2;
                    function4 = function2;
                    list2 = listEmptyList;
                    dVar3 = dVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                        public final Object invoke(Object obj, Object obj2) {
                            return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA3.P(function1)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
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
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f8 = 4;
                androidx.compose.ui.e eVarO7 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f8));
                b2.e.a aVar110 = b2.e.a;
                b2.e.c cVarI7 = aVar110.i();
                androidx.compose.foundation.layout.j jVar7 = androidx.compose.foundation.layout.j.a;
                androidx.compose.ui.e eVar17 = eVar4;
                x2.d0 d0VarB13 = c3.b(jVar7.j(), cVarI7, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF13 = mVarA3.f();
                androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA3, eVarO7);
                z2.g.a aVar111 = z2.g.k0;
                function0A = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB13, aVar111.e());
                z4.b(mVarA, i0VarF13, aVar111.g());
                function2B = aVar111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE19, aVar111.f());
                g3 g3Var7 = g3.a;
                strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                androidx.compose.ui.e.a aVar112 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarR7 = p2.r(aVar112, 0.0f, 0.0f, x3.h.h(f8), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN3 = mVarA3.N();
                if (z2) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.e eVarJ7 = androidx.compose.foundation.z.j(eVarR7, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                zChanged = mVarA3.changed(strB);
                objN4 = mVarA3.N();
                if (zChanged) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                }
                androidx.compose.ui.e eVarE110 = g3.u.e(eVarJ7, true, (Function1) objN4);
                x2.d0 d0VarB14 = c3.b(jVar7.j(), aVar110.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF14 = mVarA3.f();
                androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA3, eVarE110);
                function0A2 = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB14, aVar111.e());
                z4.b(mVarA2, i0VarF14, aVar111.g());
                function2B2 = aVar111.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE111, aVar111.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, i3.r(aVar112, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                l2.d dVar11 = dVar4;
                j3.e eVar18 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                j3.g3 g3VarJ7 = n3.g3.j();
                androidx.compose.ui.e eVarP7 = p2.p(aVar112, x3.h.h(8), 0.0f, 2, (Object) null);
                objN5 = mVarA3.N();
                aVar = n1.m.a;
                if (objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                        public final Object invoke(Object obj) {
                            return w.n((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                oa.m(eVar18, g3.u.c(eVarP7, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ7, mVarA3, 0, 12582912, 131068);
                mVarA3.i();
                zP = mVarA3.P(list3);
                objN6 = mVarA3.N();
                if (zP) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                } else {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                }
                boolean z17 = true;
                androidx.compose.ui.e eVarF7 = g3.u.f(aVar112, false, (Function1) objN6, 1, (Object) null);
                boolean zP8 = mVarA3.P(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z18 = zP8 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z18 | z17;
                objN7 = mVarA3.N();
                if (z4) {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                } else {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                }
                LazyDslKt.LazyRow(eVarF7, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                mVar2 = mVarA3;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar11;
                str4 = str6;
                eVar3 = eVar17;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                str3 = str;
                function3 = function1;
                str4 = str2;
                eVar3 = eVar2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA3.P(listEmptyList)) {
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
                if (mVarA3.P(function1)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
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
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i14 != 0) {
                        str5 = "Filters";
                    } else {
                        str5 = str;
                    }
                    if ((i2 & 4) != 0) {
                        dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                        i3 &= -897;
                    } else {
                        dVarC = dVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                                public final Object invoke() {
                                    return w.j();
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function5 = (Function0) objN2;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (i8 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                                public final Object invoke(Object obj) {
                                    return w.k((FilterToggleModel) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function6 = (Function1) objN;
                    } else {
                        function6 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
                }
                float f9 = 4;
                androidx.compose.ui.e eVarO8 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f9));
                b2.e.a aVar113 = b2.e.a;
                b2.e.c cVarI8 = aVar113.i();
                androidx.compose.foundation.layout.j jVar8 = androidx.compose.foundation.layout.j.a;
                androidx.compose.ui.e eVar19 = eVar4;
                x2.d0 d0VarB15 = c3.b(jVar8.j(), cVarI8, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF15 = mVarA3.f();
                androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA3, eVarO8);
                z2.g.a aVar114 = z2.g.k0;
                function0A = aVar114.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB15, aVar114.e());
                z4.b(mVarA, i0VarF15, aVar114.g());
                function2B = aVar114.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE112, aVar114.f());
                g3 g3Var8 = g3.a;
                strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
                androidx.compose.ui.e.a aVar115 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarR8 = p2.r(aVar115, 0.0f, 0.0f, x3.h.h(f9), 0.0f, 11, (Object) null);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN3 = mVarA3.N();
                if (z2) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                        public final Object invoke() {
                            return w.l(function7);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.e eVarJ8 = androidx.compose.foundation.z.j(eVarR8, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
                zChanged = mVarA3.changed(strB);
                objN4 = mVarA3.N();
                if (zChanged) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                        public final Object invoke(Object obj) {
                            return w.m(strB, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN4);
                }
                androidx.compose.ui.e eVarE113 = g3.u.e(eVarJ8, true, (Function1) objN4);
                x2.d0 d0VarB16 = c3.b(jVar8.j(), aVar113.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF16 = mVarA3.f();
                androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA3, eVarE113);
                function0A2 = aVar114.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB16, aVar114.e());
                z4.b(mVarA2, i0VarF16, aVar114.g());
                function2B2 = aVar114.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE114, aVar114.f());
                str6 = strA;
                i11 = i10;
                d1.c(dVar4, (String) null, i3.r(aVar115, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
                l2.d dVar12 = dVar4;
                j3.e eVar110 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
                j3.g3 g3VarJ8 = n3.g3.j();
                androidx.compose.ui.e eVarP8 = p2.p(aVar115, x3.h.h(8), 0.0f, 2, (Object) null);
                objN5 = mVarA3.N();
                aVar = n1.m.a;
                if (objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                        public final Object invoke(Object obj) {
                            return w.n((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                oa.m(eVar110, g3.u.c(eVarP8, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ8, mVarA3, 0, 12582912, 131068);
                mVarA3.i();
                zP = mVarA3.P(list3);
                objN6 = mVarA3.N();
                if (zP) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                } else {
                    objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                        public final Object invoke(Object obj) {
                            return w.o(list3, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                }
                boolean z19 = true;
                androidx.compose.ui.e eVarF8 = g3.u.f(aVar115, false, (Function1) objN6, 1, (Object) null);
                boolean zP9 = mVarA3.P(list3);
                if ((458752 & i11) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z110 = zP9 | z3;
                if (((3670016 & i11) ^ 1572864) > 1048576) {
                }
                z4 = z110 | z19;
                objN7 = mVarA3.N();
                if (z4) {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                } else {
                    objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                        public final Object invoke(Object obj) {
                            return w.p(list3, function8, str6, (LazyListScope) obj);
                        }
                    };
                    mVarA3.G(objN7);
                }
                LazyDslKt.LazyRow(eVarF8, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
                mVar2 = mVarA3;
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function4 = function7;
                str3 = str5;
                list2 = list3;
                function3 = function8;
                dVar3 = dVar12;
                str4 = str6;
                eVar3 = eVar19;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                str3 = str;
                function3 = function1;
                str4 = str2;
                eVar3 = eVar2;
                function4 = function2;
                list2 = listEmptyList;
                dVar3 = dVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (mVarA3.P(function1)) {
                i9 = 131072;
            } else {
                i9 = Streams.DEFAULT_BUFFER_SIZE;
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
        if (mVarA3.e(z, i3 & 1)) {
            mVarA3.Q();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i14 != 0) {
                    str5 = "Filters";
                } else {
                    str5 = str;
                }
                if ((i2 & 4) != 0) {
                    dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                    i3 &= -897;
                } else {
                    dVarC = dVar2;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                            public final Object invoke() {
                                return w.j();
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function5 = (Function0) objN2;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (i8 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                            public final Object invoke(Object obj) {
                                return w.k((FilterToggleModel) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function6 = (Function1) objN;
                } else {
                    function6 = function1;
                }
                if ((i2 & 64) != 0) {
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i14 != 0) {
                    str5 = "Filters";
                } else {
                    str5 = str;
                }
                if ((i2 & 4) != 0) {
                    dVarC = e3.d.c(com.disney.wdpro.fnb.commons.d.ic_filter_items, mVarA3, 0);
                    i3 &= -897;
                } else {
                    dVarC = dVar2;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.o
                            public final Object invoke() {
                                return w.j();
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function5 = (Function0) objN2;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (i8 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.p
                            public final Object invoke(Object obj) {
                                return w.k((FilterToggleModel) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function6 = (Function1) objN;
                } else {
                    function6 = function1;
                }
                if ((i2 & 64) != 0) {
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_quick_filters, mVarA3, 0);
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
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(540767433, i10, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.QuickFiltersRow (QuickFiltersRow.kt:54)");
            }
            float f10 = 4;
            androidx.compose.ui.e eVarO9 = p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(f10));
            b2.e.a aVar116 = b2.e.a;
            b2.e.c cVarI9 = aVar116.i();
            androidx.compose.foundation.layout.j jVar9 = androidx.compose.foundation.layout.j.a;
            androidx.compose.ui.e eVar111 = eVar4;
            x2.d0 d0VarB17 = c3.b(jVar9.j(), cVarI9, mVarA3, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF17 = mVarA3.f();
            androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA3, eVarO9);
            z2.g.a aVar117 = z2.g.k0;
            function0A = aVar117.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarB17, aVar117.e());
            z4.b(mVarA, i0VarF17, aVar117.g());
            function2B = aVar117.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE115, aVar117.f());
            g3 g3Var9 = g3.a;
            strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_home_quick_filters_sheet, new Object[]{str5}, mVarA3, 0);
            androidx.compose.ui.e.a aVar118 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR9 = p2.r(aVar118, 0.0f, 0.0f, x3.h.h(f10), 0.0f, 11, (Object) null);
            if ((i10 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN3 = mVarA3.N();
            if (z2) {
                objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                    public final Object invoke() {
                        return w.l(function7);
                    }
                };
                mVarA3.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.q
                    public final Object invoke() {
                        return w.l(function7);
                    }
                };
                mVarA3.G(objN3);
            }
            androidx.compose.ui.e eVarJ9 = androidx.compose.foundation.z.j(eVarR9, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null);
            zChanged = mVarA3.changed(strB);
            objN4 = mVarA3.N();
            if (zChanged) {
                objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                    public final Object invoke(Object obj) {
                        return w.m(strB, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.r
                    public final Object invoke(Object obj) {
                        return w.m(strB, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN4);
            }
            androidx.compose.ui.e eVarE116 = g3.u.e(eVarJ9, true, (Function1) objN4);
            x2.d0 d0VarB18 = c3.b(jVar9.j(), aVar116.i(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF18 = mVarA3.f();
            androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA3, eVarE116);
            function0A2 = aVar117.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarB18, aVar117.e());
            z4.b(mVarA2, i0VarF18, aVar117.g());
            function2B2 = aVar117.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE117, aVar117.f());
            str6 = strA;
            i11 = i10;
            d1.c(dVar4, (String) null, i3.r(aVar118, x3.h.h(12)), (b2.e) null, x2.h.a.e(), 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, n3.a.d(), 0, 2, (Object) null), mVarA3, ((i10 >> 6) & 14) | 1597872, 40);
            l2.d dVar13 = dVar4;
            j3.e eVar112 = new j3.e(str5, (List) null, 2, (DefaultConstructorMarker) null);
            j3.g3 g3VarJ9 = n3.g3.j();
            androidx.compose.ui.e eVarP9 = p2.p(aVar118, x3.h.h(8), 0.0f, 2, (Object) null);
            objN5 = mVarA3.N();
            aVar = n1.m.a;
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.s
                    public final Object invoke(Object obj) {
                        return w.n((g3.g0) obj);
                    }
                };
                mVarA3.G(objN5);
            }
            oa.m(eVar112, g3.u.c(eVarP9, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3VarJ9, mVarA3, 0, 12582912, 131068);
            mVarA3.i();
            zP = mVarA3.P(list3);
            objN6 = mVarA3.N();
            if (zP) {
                objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                    public final Object invoke(Object obj) {
                        return w.o(list3, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN6);
            } else {
                objN6 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.t
                    public final Object invoke(Object obj) {
                        return w.o(list3, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN6);
            }
            boolean z111 = true;
            androidx.compose.ui.e eVarF9 = g3.u.f(aVar118, false, (Function1) objN6, 1, (Object) null);
            boolean zP10 = mVarA3.P(list3);
            if ((458752 & i11) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z112 = zP10 | z3;
            if (((3670016 & i11) ^ 1572864) > 1048576) {
            }
            z4 = z112 | z111;
            objN7 = mVarA3.N();
            if (z4) {
                objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                    public final Object invoke(Object obj) {
                        return w.p(list3, function8, str6, (LazyListScope) obj);
                    }
                };
                mVarA3.G(objN7);
            } else {
                objN7 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.u
                    public final Object invoke(Object obj) {
                        return w.p(list3, function8, str6, (LazyListScope) obj);
                    }
                };
                mVarA3.G(objN7);
            }
            LazyDslKt.LazyRow(eVarF9, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVarA3, 0, 510);
            mVar2 = mVarA3;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function4 = function7;
            str3 = str5;
            list2 = list3;
            function3 = function8;
            dVar3 = dVar13;
            str4 = str6;
            eVar3 = eVar111;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            str3 = str;
            function3 = function1;
            str4 = str2;
            eVar3 = eVar2;
            function4 = function2;
            list2 = listEmptyList;
            dVar3 = dVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.v
                public final Object invoke(Object obj, Object obj2) {
                    return w.q(eVar3, str3, dVar3, function4, list2, function3, str4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit m(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.b0(g0Var, new g3.b(1, list.size()));
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(List list, Function1 function1, String str, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        lazyListScope.items(list.size(), (Function1) null, new e(list), v1.v.c(2039820996, true, new f(list, function1, str)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.e eVar, String str, l2.d dVar, Function0 function0, List list, Function1 function1, String str2, int i, int i2, n1.m mVar, int i3) {
        i(eVar, str, dVar, function0, list, function1, str2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
