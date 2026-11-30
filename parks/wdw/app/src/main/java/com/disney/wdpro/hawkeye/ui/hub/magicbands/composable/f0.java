package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.looksery.sdk.touch.Gestures;
import d0.w0;
import g3.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.r0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$c;", "data", "Landroidx/compose/ui/graphics/i0;", "color", "", "l", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$c;JLn1/m;II)V", "Lyv/a$b;", "m", "(Landroidx/compose/ui/e;Lyv/a$b;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandsWithProductsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,382:1\n1282#2,6:383\n1282#2,6:391\n1282#2,6:426\n1282#2,6:475\n1282#2,6:566\n1282#2,6:572\n1282#2,6:582\n113#3:389\n113#3:390\n113#3:423\n113#3:424\n113#3:425\n113#3:470\n113#3:471\n113#3:472\n113#3:473\n113#3:474\n113#3:518\n113#3:519\n113#3:520\n113#3:559\n113#3:560\n113#3:561\n113#3:562\n113#3:563\n113#3:564\n113#3:565\n113#3:578\n113#3:579\n113#3:580\n113#3:581\n168#4,13:397\n168#4,13:410\n99#5:432\n95#5,10:433\n99#5:521\n95#5,10:522\n106#5:591\n106#5:599\n80#6,6:443\n87#6,3:458\n90#6,2:467\n80#6,6:491\n87#6,3:506\n90#6,2:515\n80#6,6:532\n87#6,3:547\n90#6,2:556\n94#6:590\n94#6:594\n94#6:598\n391#7,9:449\n400#7:469\n391#7,9:497\n400#7:517\n391#7,9:538\n400#7:558\n401#7,2:588\n401#7,2:592\n401#7,2:596\n4360#8,6:461\n4360#8,6:509\n4360#8,6:550\n87#9:481\n84#9,9:482\n94#9:595\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n*L\n77#1:383,6\n231#1:391,6\n254#1:426,6\n304#1:475,6\n353#1:566,6\n338#1:572,6\n372#1:582,6\n285#1:389\n286#1:390\n250#1:423\n251#1:424\n252#1:425\n294#1:470\n296#1:471\n297#1:472\n298#1:473\n299#1:474\n318#1:518\n319#1:519\n320#1:520\n330#1:559\n332#1:560\n333#1:561\n348#1:562\n349#1:563\n350#1:564\n351#1:565\n367#1:578\n368#1:579\n369#1:580\n370#1:581\n232#1:397,13\n260#1:410,13\n289#1:432\n289#1:433,10\n324#1:521\n324#1:522,10\n324#1:591\n289#1:599\n289#1:443,6\n289#1:458,3\n289#1:467,2\n303#1:491,6\n303#1:506,3\n303#1:515,2\n324#1:532,6\n324#1:547,3\n324#1:556,2\n324#1:590\n303#1:594\n289#1:598\n289#1:449,9\n289#1:469\n303#1:497,9\n303#1:517\n324#1:538,9\n324#1:558\n324#1:588,2\n303#1:592,2\n289#1:596,2\n289#1:461,6\n303#1:509,6\n324#1:550,6\n303#1:481\n303#1:482,9\n303#1:595\n*E\n"})
public final class f0 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function0<Unit> {
        final /* synthetic */ yv.a.HawkeyeProductUiModel $item;

        a(yv.a.HawkeyeProductUiModel hawkeyeProductUiModel) {
            this.$item = hawkeyeProductUiModel;
        }

        public final void a() {
            Function1<String, Unit> function1B = this.$item.b();
            if (function1B != null) {
                function1B.invoke(this.$item.getXbandId());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandsWithProductsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt$HawkeyeMagicBandsWithProducts$1$1$1$3$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n1#2:383\n*E\n"})
    static final class b implements Function0<Unit> {
        final /* synthetic */ com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts $data;
        final /* synthetic */ qr.a.c $it;

        b(qr.a.c cVar, com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts) {
            this.$it = cVar;
            this.$data = magicBandPlusListWithProducts;
        }

        public final void a() {
            mr.a aVarA = this.$it.a();
            if (aVarA != null) {
                this.$data.b().invoke(aVarA, this.$it.e().getText());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements Function1<g0, Unit> {
        final /* synthetic */ qr.a.c $it;

        c(qr.a.c cVar) {
            this.$it = cVar;
        }

        public final void a(g0 g0Var) {
            Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
            g3.d0.f0(g0Var, this.$it.e().getAccessibilityText() + ". " + this.$it.b().getAccessibilityText());
            g3.d0.q0(g0Var, g3.j.b.a());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class d implements Function1 {
        public static final d INSTANCE = new d();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(yv.a.HawkeyeProductUiModel hawkeyeProductUiModel) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,177:1\n*E\n"})
    public static final class e implements Function1<Integer, Object> {
        final /* synthetic */ Function1 $contentType;
        final /* synthetic */ List $items;

        public e(Function1 function1, List list) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,180:1\n233#2,5:181\n238#2:187\n239#2:189\n241#2:191\n242#2,3:198\n113#3:186\n113#3:188\n113#3:190\n1282#4,6:192\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n*L\n237#1:186\n238#1:188\n239#1:190\n241#1:192,6\n*E\n"})
    public static final class f implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ List $items;

        public f(List list) {
            this.$items = list;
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
                n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            yv.a.HawkeyeProductUiModel hawkeyeProductUiModel = (yv.a.HawkeyeProductUiModel) this.$items.get(i);
            mVar.s(362661539);
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), x3.h.h(f), x3.h.h(f), 0.0f, 8, (Object) null);
            boolean zP = mVar.P(hawkeyeProductUiModel);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new a(hawkeyeProductUiModel);
                mVar.G(objN);
            }
            f0.m(androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null), hawkeyeProductUiModel, mVar, 0, 0);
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class g implements Function1 {
        public static final g INSTANCE = new g();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(qr.a.c cVar) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,177:1\n*E\n"})
    public static final class h implements Function1<Integer, Object> {
        final /* synthetic */ Function1 $contentType;
        final /* synthetic */ List $items;

        public h(Function1 function1, List list) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,180:1\n261#2,3:181\n264#2:185\n265#2:192\n269#2,3:199\n113#3:184\n1282#4,6:186\n1282#4,6:193\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsWithProductsComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsWithProductsComposableKt\n*L\n263#1:184\n264#1:186,6\n265#1:193,6\n*E\n"})
    public static final class i implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts $data$inlined;
        final /* synthetic */ List $items;

        public i(List list, com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts) {
            this.$items = list;
            this.$data$inlined = magicBandPlusListWithProducts;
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
                n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            qr.a.c cVar = (qr.a.c) this.$items.get(i);
            mVar.s(-1928745235);
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(9), 7, (Object) null);
            boolean zP = mVar.P(cVar) | mVar.P(this.$data$inlined);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new b(cVar, this.$data$inlined);
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarR, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            boolean zP2 = mVar.P(cVar);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new c(cVar);
                mVar.G(objN2);
            }
            k.n(g3.u.c(eVarJ, (Function1) objN2), cVar, mVar, 0, 0);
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

    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void l(@Nullable androidx.compose.ui.e eVar, @NotNull final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts, long j, @Nullable n1.m mVar, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        long jD;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final long j2;
        w3 w3VarC;
        int i5;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(magicBandPlusListWithProducts, "data");
        n1.m mVarA = mVar.A(-353328471);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(magicBandPlusListWithProducts) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                jD = j;
                i4 |= mVarA.x(jD) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i5 = i7;
                } else {
                    i5 = i7;
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    jD = k0.d(4294310908L);
                }
                long j3 = jD;
                if (n1.w.P()) {
                    n1.w.Y(-353328471, i4, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProducts (HawkeyeMagicBandsWithProductsComposable.kt:223)");
                }
                v7.c(eVar4, (x1) null, j3, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(1256105189, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.u
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.t(magicBandPlusListWithProducts, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i4 & 14) | 1572864 | (i4 & 896), 58);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                j2 = j3;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                j2 = jD;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.w
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.x(eVar3, magicBandPlusListWithProducts, j2, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        jD = j;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i5 = i7;
            } else {
                i5 = i7;
                eVar4 = eVar2;
            }
            if (i5 != 0) {
                jD = k0.d(4294310908L);
            }
            long j4 = jD;
            if (n1.w.P()) {
                n1.w.Y(-353328471, i4, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProducts (HawkeyeMagicBandsWithProductsComposable.kt:223)");
            }
            v7.c(eVar4, (x1) null, j4, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(1256105189, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.u
                public final Object invoke(Object obj, Object obj2) {
                    return f0.t(magicBandPlusListWithProducts, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i4 & 14) | 1572864 | (i4 & 896), 58);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            j2 = j4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            j2 = jD;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.w
                public final Object invoke(Object obj, Object obj2) {
                    return f0.x(eVar3, magicBandPlusListWithProducts, j2, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(androidx.compose.ui.e eVar, final yv.a.HawkeyeProductUiModel hawkeyeProductUiModel, n1.m mVar, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(-241898990);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(hawkeyeProductUiModel) ? 32 : 16;
        }
        if (mVarA.e((i4 & 19) != 18, i4 & 1)) {
            eVar3 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-241898990, i4, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProductsRow (HawkeyeMagicBandsWithProductsComposable.kt:282)");
            }
            v7.c(eVar3, o0.h.d(x3.h.h(10)), 0L, 0L, (androidx.compose.foundation.t) null, x3.h.h(6), v1.v.e(-2033060522, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.a0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.n(hawkeyeProductUiModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i4 & 14) | 1769472, 28);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.b0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.s(eVar3, hawkeyeProductUiModel, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(final yv.a.HawkeyeProductUiModel hawkeyeProductUiModel, n1.m mVar, int i2) {
        MAHyperionTypography.Companion companion;
        Integer num;
        boolean z;
        Unit unit;
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2033060522, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProductsRow.<anonymous> (HawkeyeMagicBandsWithProductsComposable.kt:288)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            float f2 = 16;
            float f3 = 9;
            MAAssetComposableKt.MAAssetComposable(f2.a.a(p2.q(i3.r(aVar, x3.h.h(90)), x3.h.h(29), x3.h.h(f2), x3.h.h(24), x3.h.h(f3)), hawkeyeProductUiModel.getMbpAssetConfig().getAlpha().getValue()), hawkeyeProductUiModel.getMbpAssetConfig().getMagicBandPlusAsset(), (String) null, (x2.h) null, mVar, 0, 12);
            boolean zP = mVar.P(hawkeyeProductUiModel);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.c0
                    public final Object invoke(Object obj) {
                        return f0.o(hawkeyeProductUiModel, (g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarF);
            Function0 function0A2 = aVar3.a();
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
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            String text = hawkeyeProductUiModel.getMbpDescription().getText();
            MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            float f4 = 8;
            oa.l(text, p2.r(aVar, x3.h.h(f4), x3.h.h(23), x3.h.h(f4), 0.0f, 8, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar, 0, 0, 65532);
            n1.m mVar2 = mVar;
            final yv.a.HawkeyeProductUiModel.CtaMagicBandPlus cta = hawkeyeProductUiModel.getCta();
            if (cta == null) {
                mVar2.s(371287365);
            } else {
                mVar2.s(371287366);
                x2.d0 d0VarB2 = c3.b(jVar.j(), aVar2.l(), mVar2, 48);
                int iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF3 = mVar2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, aVar);
                Function0 function0A3 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A3);
                } else {
                    mVar2.g();
                }
                n1.m mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarB2, aVar3.e());
                z4.b(mVarA3, i0VarF3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE3, aVar3.f());
                MAAssetComposableKt.MAAssetComposable(p2.r(i3.r(aVar, x3.h.h(15)), x3.h.h(6), x3.h.h(f4), 0.0f, 0.0f, 12, (Object) null), cta.getIcon(), (String) null, (x2.h) null, mVar2, 0, 12);
                n1.m mVar3 = mVar2;
                if (cta.a() == null) {
                    mVar3.s(2064416491);
                    mVar3.q();
                    num = 21;
                    companion = companion2;
                    unit = null;
                    z = true;
                } else {
                    mVar3.s(2064416492);
                    j3.e eVar = new j3.e(cta.getCtaText().getText(), (List) null, 2, (DefaultConstructorMarker) null);
                    j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
                    companion = companion2;
                    num = 21;
                    androidx.compose.ui.e eVarQ = p2.q(aVar, x3.h.h(f2), x3.h.h(f4), x3.h.h(f4), x3.h.h(f3));
                    boolean zP2 = mVar3.P(cta);
                    Object objN2 = mVar3.N();
                    if (zP2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.d0
                            public final Object invoke(Object obj) {
                                return f0.p(cta, (g0) obj);
                            }
                        };
                        mVar3.G(objN2);
                    }
                    z = true;
                    androidx.compose.ui.e eVarE4 = g3.u.e(eVarQ, true, (Function1) objN2);
                    boolean zP3 = mVar3.P(cta);
                    Object objN3 = mVar3.N();
                    if (zP3 || objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.e0
                            public final Object invoke(Object obj) {
                                return f0.q(cta, ((Integer) obj).intValue());
                            }
                        };
                        mVar3.G(objN3);
                    }
                    r0.d(eVar, eVarE4, g3Var2, false, 0, 0, (Function1) null, (Function1) objN3, mVar, 0, 120);
                    mVar3 = mVar;
                    Unit unit2 = Unit.INSTANCE;
                    mVar3.q();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    mVar3.s(2065537173);
                    String text2 = cta.getCtaText().getText();
                    j3.g3 g3Var3 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, num, 8, (Object) null);
                    androidx.compose.ui.e eVarQ2 = p2.q(aVar, x3.h.h(f2), x3.h.h(f4), x3.h.h(f4), x3.h.h(f3));
                    boolean zP4 = mVar3.P(cta);
                    Object objN4 = mVar3.N();
                    if (zP4 || objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.v
                            public final Object invoke(Object obj) {
                                return f0.r(cta, (g0) obj);
                            }
                        };
                        mVar3.G(objN4);
                    }
                    oa.l(text2, g3.u.e(eVarQ2, z, (Function1) objN4), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var3, mVar, 0, 0, 65532);
                    mVar2 = mVar;
                    mVar2.q();
                } else {
                    mVar2 = mVar3;
                    mVar2.s(1867709651);
                    mVar2.q();
                }
                mVar2.i();
                Unit unit3 = Unit.INSTANCE;
            }
            mVar2.q();
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(yv.a.HawkeyeProductUiModel hawkeyeProductUiModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, hawkeyeProductUiModel.getMbpDescription().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(yv.a.HawkeyeProductUiModel.CtaMagicBandPlus ctaMagicBandPlus, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, ctaMagicBandPlus.getCtaText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(yv.a.HawkeyeProductUiModel.CtaMagicBandPlus ctaMagicBandPlus, int i2) {
        ctaMagicBandPlus.a().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(yv.a.HawkeyeProductUiModel.CtaMagicBandPlus ctaMagicBandPlus, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, ctaMagicBandPlus.getCtaText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.e eVar, yv.a.HawkeyeProductUiModel hawkeyeProductUiModel, int i2, int i3, n1.m mVar, int i4) {
        m(eVar, hawkeyeProductUiModel, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1256105189, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProducts.<anonymous> (HawkeyeMagicBandsWithProductsComposable.kt:228)");
            }
            b2.e.b bVarG = b2.e.a.g();
            boolean zP = mVar.P(magicBandPlusListWithProducts);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.x
                    public final Object invoke(Object obj) {
                        return f0.u(magicBandPlusListWithProducts, (LazyListScope) obj);
                    }
                };
                mVar.G(objN);
            }
            LazyDslKt.LazyColumn((androidx.compose.ui.e) null, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, bVarG, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar, 196608, 479);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        List<yv.a.HawkeyeProductUiModel> listA = magicBandPlusListWithProducts.a();
        lazyListScope.items(listA.size(), (Function1) null, new e(d.INSTANCE, listA), v1.v.c(802480018, true, new f(listA)));
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1235933104, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.y
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.v(magicBandPlusListWithProducts, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        List<qr.a.c> listC = magicBandPlusListWithProducts.c();
        lazyListScope.items(listC.size(), (Function1) null, new h(g.INSTANCE, listC), v1.v.c(802480018, true, new i(listC, magicBandPlusListWithProducts)));
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.b.INSTANCE.b(), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts, i0.h hVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1235933104, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsWithProducts.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandsWithProductsComposable.kt:245)");
            }
            androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(14), x3.h.h(24), 0.0f, x3.h.h(9), 4, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.z
                    public final Object invoke(Object obj) {
                        return f0.w((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            k.r(g3.u.f(eVarR, false, (Function1) objN, 1, (Object) null), magicBandPlusListWithProducts.getLearnMoreTitle(), mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.e eVar, com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListWithProducts magicBandPlusListWithProducts, long j, int i2, int i3, n1.m mVar, int i4) {
        l(eVar, magicBandPlusListWithProducts, j, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
