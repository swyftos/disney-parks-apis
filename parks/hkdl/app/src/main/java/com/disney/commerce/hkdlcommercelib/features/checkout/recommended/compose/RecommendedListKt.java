package com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import c0.w0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedListKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedListDisplayModel;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.u;
import g1.af;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import s1.v;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"RecommendedList", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "recommendedListDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedListDisplayModel;", "onClickRecommendedItem", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", MethodChannelParams.ID, "onClickPlusButton", "onClickSelectButton", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedListDisplayModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PreviewRecommendedList", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRecommendedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendedList.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/recommended/compose/RecommendedListKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,166:1\n75#2:167\n113#3:168\n113#3:169\n113#3:170\n113#3:171\n113#3:180\n113#3:218\n113#3:225\n52#4:172\n52#4,7:173\n87#5:181\n84#5,9:182\n94#5:235\n80#6,6:191\n87#6,3:206\n90#6,2:215\n94#6:234\n391#7,9:197\n400#7:217\n401#7,2:232\n4360#8,6:209\n1282#9,6:219\n1282#9,6:226\n1282#9,6:236\n1282#9,6:242\n1282#9,6:248\n1282#9,6:254\n1282#9,6:260\n1282#9,6:266\n*S KotlinDebug\n*F\n+ 1 RecommendedList.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/recommended/compose/RecommendedListKt\n*L\n43#1:167\n44#1:168\n48#1:169\n49#1:170\n50#1:171\n60#1:180\n65#1:218\n80#1:225\n53#1:172\n54#1:173,7\n57#1:181\n57#1:182,9\n57#1:235\n57#1:191,6\n57#1:206,3\n57#1:215,2\n57#1:234\n57#1:197,9\n57#1:217\n57#1:232,2\n57#1:209,6\n67#1:219,6\n87#1:226,6\n159#1:236,6\n161#1:242,6\n163#1:248,6\n100#1:254,6\n97#1:260,6\n94#1:266,6\n*E\n"})
public final class RecommendedListKt {
    public static final void PreviewRecommendedList(Composer composer, final int i) {
        Composer composerD = composer.D(-1619541689);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1619541689, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.PreviewRecommendedList (RecommendedList.kt:110)");
            }
            Modifier.a aVar = Modifier.a;
            RecommendedListDisplayModel recommendedListDisplayModel = new RecommendedListDisplayModel(0, "Enhance your meal", null, CollectionsKt.listOf(new RecommendedItemDisplayModel[]{new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", Integer.valueOf(R.drawable.ic_plus_blue), null, false, null, 96, null), new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", Integer.valueOf(R.drawable.ic_plus_blue), null, false, null, 96, null), new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", Integer.valueOf(R.drawable.ic_plus_blue), null, false, null, 96, null), new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", Integer.valueOf(R.drawable.ic_plus_blue), null, false, null, 96, null), new RecommendedItemDisplayModel("Recommended preview", "chart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundae chart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaechart House-made Gelato Sundaea", "HK$129.00", "https://placehold.co/100x140", Integer.valueOf(R.drawable.ic_plus_blue), null, false, null, 96, null)}), 5, null);
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function1() { // from class: ok.o
                    public final Object invoke(Object obj) {
                        return RecommendedListKt.PreviewRecommendedList$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar2.a()) {
                objO2 = new Function1() { // from class: ok.q
                    public final Object invoke(Object obj) {
                        return RecommendedListKt.PreviewRecommendedList$lambda$1$0((String) obj);
                    }
                };
                composerD.I(objO2);
            }
            Function1 function2 = (Function1) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar2.a()) {
                objO3 = new Function1() { // from class: ok.r
                    public final Object invoke(Object obj) {
                        return RecommendedListKt.PreviewRecommendedList$lambda$2$0((String) obj);
                    }
                };
                composerD.I(objO3);
            }
            RecommendedList(aVar, recommendedListDisplayModel, function1, function2, (Function1) objO3, composerD, 28038);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok.s
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedListKt.PreviewRecommendedList$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRecommendedList$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRecommendedList$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRecommendedList$lambda$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRecommendedList$lambda$3(int i, Composer composer, int i2) {
        PreviewRecommendedList(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final void RecommendedList(final Modifier modifier, final RecommendedListDisplayModel recommendedListDisplayModel, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(recommendedListDisplayModel, "recommendedListDisplayModel");
        Intrinsics.checkNotNullParameter(function1, "onClickRecommendedItem");
        Intrinsics.checkNotNullParameter(function2, "onClickPlusButton");
        Intrinsics.checkNotNullParameter(function3, "onClickSelectButton");
        Composer composerD = composer.D(-397683327);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(recommendedListDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function3) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (d.P()) {
                d.Y(-397683327, i2, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedList (RecommendedList.kt:40)");
            }
            LazyListState lazyListStateC = b.c(0, 0, composerD, 0, 3);
            float fH = h.h(((Configuration) composerD.p(AndroidCompositionLocals_androidKt.f())).screenWidthDp);
            float f = 16;
            float fH2 = h.h(f);
            float fH3 = h.h(f);
            float fH4 = h.h(8);
            final float fH5 = h.h(h.h(h.h(h.h(fH - fH2) - fH3) - fH4) / 2.5f);
            int i3 = i2;
            Modifier modifierR = o2.r(androidx.compose.foundation.h.d(modifier, a.a(recommendedListDisplayModel.getBackgroundColorRes(), composerD, 0), (x1) null, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, h.h(f), BitmapDescriptorFactory.HUE_RED, h.h(f), 5, (Object) null);
            i iVar = i.a;
            d0 d0VarA = b0.a(iVar.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierH = g3.h(o2.p(aVar2, h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            boolean zR = composerD.R(recommendedListDisplayModel);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ok.x
                    public final Object invoke(Object obj) {
                        return RecommendedListKt.RecommendedList$lambda$0$0$0(recommendedListDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifierH, false, (Function1) objO, 1, (Object) null);
            boolean z = false;
            af.g(recommendedListDisplayModel.getTitle(), modifierF, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.c(), m.b(new k[]{s.b(R.font.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.f()), w.f(20), 0, false, 3, 0, (Function1) null, (z2) null, composerD, 1597440, 24624, 242472);
            j3.a(g3.r(aVar2, h.h(12)), composerD, 6);
            Modifier modifierH2 = g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            r2 r2VarI = o2.i(fH2, BitmapDescriptorFactory.HUE_RED, fH3, BitmapDescriptorFactory.HUE_RED, 10, (Object) null);
            i.f fVarR = iVar.r(fH4);
            boolean zR2 = composerD.R(recommendedListDisplayModel) | composerD.x(fH5) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            if ((57344 & i3) == 16384) {
                z = true;
            }
            boolean z2 = zR2 | z;
            Object objO2 = composerD.O();
            if (z2 || objO2 == Composer.a.a()) {
                Function1 function4 = new Function1() { // from class: ok.y
                    public final Object invoke(Object obj) {
                        return RecommendedListKt.RecommendedList$lambda$0$1$0(recommendedListDisplayModel, fH5, function1, function2, function3, (LazyListScope) obj);
                    }
                };
                composerD.I(function4);
                objO2 = function4;
            }
            LazyDslKt.LazyRow(modifierH2, lazyListStateC, r2VarI, false, fVarR, (e.c) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO2, composerD, 24966, 488);
            composerD = composerD;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok.p
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedListKt.RecommendedList$lambda$1(modifier, recommendedListDisplayModel, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$0$0(RecommendedListDisplayModel recommendedListDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = recommendedListDisplayModel.getTitleContentDescription();
        if (titleContentDescription == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$1$0(final RecommendedListDisplayModel recommendedListDisplayModel, final float f, final Function1 function1, final Function1 function2, final Function1 function3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        LazyListScope.items$default(lazyListScope, recommendedListDisplayModel.getRecommendedItemDisplayModelList().size(), (Function1) null, (Function1) null, v.c(-135029813, true, new Function4() { // from class: ok.w
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return RecommendedListKt.RecommendedList$lambda$0$1$0$0(recommendedListDisplayModel, f, function1, function2, function3, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$1$0$0(RecommendedListDisplayModel recommendedListDisplayModel, float f, final Function1 function1, final Function1 function2, final Function1 function3, h0.h hVar, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= composer.z(i) ? 32 : 16;
        }
        if (composer.g((i2 & 145) != 144, i2 & 1)) {
            if (d.P()) {
                d.Y(-135029813, i2, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.recommended.compose.RecommendedList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecommendedList.kt:88)");
            }
            RecommendedItemDisplayModel recommendedItemDisplayModel = (RecommendedItemDisplayModel) CollectionsKt.getOrNull(recommendedListDisplayModel.getRecommendedItemDisplayModelList(), i);
            if (recommendedItemDisplayModel == null) {
                composer.v(1711320991);
                composer.t();
            } else {
                composer.v(1711320992);
                Modifier modifierW = g3.w(Modifier.a, f);
                boolean zChanged = composer.changed(function1);
                Object objO = composer.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ok.t
                        public final Object invoke(Object obj) {
                            return RecommendedListKt.RecommendedList$lambda$0$1$0$0$0$0$0(function1, (String) obj);
                        }
                    };
                    composer.I(objO);
                }
                Function1 function4 = (Function1) objO;
                boolean zChanged2 = composer.changed(function2);
                Object objO2 = composer.O();
                if (zChanged2 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: ok.u
                        public final Object invoke(Object obj) {
                            return RecommendedListKt.RecommendedList$lambda$0$1$0$0$0$1$0(function2, (String) obj);
                        }
                    };
                    composer.I(objO2);
                }
                Function1 function5 = (Function1) objO2;
                boolean zChanged3 = composer.changed(function3);
                Object objO3 = composer.O();
                if (zChanged3 || objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: ok.v
                        public final Object invoke(Object obj) {
                            return RecommendedListKt.RecommendedList$lambda$0$1$0$0$0$2$0(function3, (String) obj);
                        }
                    };
                    composer.I(objO3);
                }
                RecommendedItemKt.RecommendedItem(modifierW, recommendedItemDisplayModel, function4, function5, (Function1) objO3, composer, 0);
                composer.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$1$0$0$0$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$1$0$0$0$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$0$1$0$0$0$2$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedList$lambda$1(Modifier modifier, RecommendedListDisplayModel recommendedListDisplayModel, Function1 function1, Function1 function2, Function1 function3, int i, Composer composer, int i2) {
        RecommendedList(modifier, recommendedListDisplayModel, function1, function2, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
