package com.disney.wdpro.ma.jetpack.compose.composable.loader;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderElapsedTimeConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderTextStyleConfiguration;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import g3.g0;
import g3.u;
import j3.g3;
import j3.o0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.h;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\r\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;", "config", "", "MALoaderComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "textStyleConfiguration", "MALoaderContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;Ln1/m;I)V", "PreviewLoader", "(Ln1/m;I)V", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALoaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALoaderComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/MALoaderComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,133:1\n1282#2,6:134\n1282#2,6:140\n1282#2,6:146\n1282#2,6:193\n87#3:152\n84#3,9:153\n94#3:203\n80#4,6:162\n87#4,3:177\n90#4,2:186\n94#4:202\n391#5,9:168\n400#5:188\n401#5,2:200\n4360#6,6:180\n113#7:189\n113#7:190\n113#7:191\n113#7:199\n1#8:192\n85#9:204\n117#9,2:205\n*S KotlinDebug\n*F\n+ 1 MALoaderComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/MALoaderComposableKt\n*L\n66#1:134,6\n69#1:140,6\n94#1:146,6\n106#1:193,6\n94#1:152\n94#1:153,9\n94#1:203\n94#1:162,6\n94#1:177,3\n94#1:186,2\n94#1:202\n94#1:168,9\n94#1:188\n94#1:200,2\n94#1:180,6\n97#1:189\n98#1:190\n99#1:191\n109#1:199\n66#1:204\n66#1:205,2\n*E\n"})
public final class MALoaderComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderCompose from disney-support-library instead, with any elapsed-time message rendered in a sibling Text (EXOPT-1188).", replaceWith = @ReplaceWith(expression = "VistaRadialLoaderCompose(model, loaderReportingModel, isAnimating, modifier)", imports = {"com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose"}))
    public static final void MALoaderComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MALoaderConfig mALoaderConfig, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(mALoaderConfig, "config");
        m mVarA = mVar.A(-1006902881);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mALoaderConfig) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-1006902881, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderComposable (MALoaderComposable.kt:63)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(mALoaderConfig.getText(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2 b2Var = (b2) objN;
            MALoaderElapsedTimeConfig elapsedTimeConfig = mALoaderConfig.getElapsedTimeConfig();
            if (elapsedTimeConfig == null) {
                mVarA.s(-591949489);
            } else {
                mVarA.s(-591949488);
                Unit unit = Unit.INSTANCE;
                boolean zP = mVarA.P(elapsedTimeConfig);
                Object objN2 = mVarA.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new MALoaderComposableKt$MALoaderComposable$1$1$1(elapsedTimeConfig, b2Var, null);
                    mVarA.G(objN2);
                }
                z0.g(unit, (Function2) objN2, mVarA, 6);
            }
            mVarA.q();
            androidx.compose.ui.e eVar4 = eVar3;
            MALoaderContentComposable(p2.r(eVar3, 0.0f, mALoaderConfig.m252getTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), mALoaderConfig.getAssetType(), MALoaderComposable$lambda$1(b2Var), mALoaderConfig.getTextStyleConfiguration(), mVarA, 0);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.a
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.MALoaderComposable$lambda$4(eVar2, mALoaderConfig, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextWithAccessibility MALoaderComposable$lambda$1(b2<TextWithAccessibility> b2Var) {
        return (TextWithAccessibility) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MALoaderComposable$lambda$4(androidx.compose.ui.e eVar, MALoaderConfig mALoaderConfig, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MALoaderComposable(eVar, mALoaderConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void MALoaderContentComposable(final androidx.compose.ui.e eVar, final MAAssetType mAAssetType, final TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration2;
        String text;
        m mVarA = mVar.A(2027502789);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(textWithAccessibility) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
            i2 |= mVarA.changed(mALoaderTextStyleConfiguration2) ? 2048 : 1024;
        } else {
            mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(2027502789, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderContentComposable (MALoaderComposable.kt:92)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.b
                    public final Object invoke(Object obj) {
                        return MALoaderComposableKt.MALoaderContentComposable$lambda$0$0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = u.e(eVar, true, (Function1) objN);
            j.m mVarK = j.a.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            float f = 56;
            MAAssetComposableKt.MAAssetComposable(g0Var.b(i3.i(i3.w(p2.r(aVar4, 0.0f, 0.0f, 0.0f, x3.h.h(20), 7, (Object) null), x3.h.h(f)), x3.h.h(f)), aVar2.g()), mAAssetType, null, null, mVarA, i2 & 112, 12);
            if (textWithAccessibility == null || (text = textWithAccessibility.getText()) == null || text.length() <= 0) {
                text = null;
            }
            if (text == null) {
                mVarA.s(1448077385);
            } else {
                mVarA.s(1448077386);
                boolean zP = mVarA.P(textWithAccessibility);
                Object objN2 = mVarA.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.c
                        public final Object invoke(Object obj) {
                            return MALoaderComposableKt.MALoaderContentComposable$lambda$1$1$0$0(textWithAccessibility, (g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                oa.l(text, g0Var.b(p2.r(u.f(aVar4, false, (Function1) objN2, 1, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(24), 7, (Object) null), aVar2.g()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mALoaderTextStyleConfiguration2.getFontWeight(), mALoaderTextStyleConfiguration2.getFontSize(), mALoaderTextStyleConfiguration2.m257getColor0d7_KjU(), null, null, 24, null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVarA, 0, 0, 65532);
                mVarA = mVarA;
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.d
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.MALoaderContentComposable$lambda$2(eVar, mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MALoaderContentComposable$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MALoaderContentComposable$lambda$1$1$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MALoaderContentComposable$lambda$2(androidx.compose.ui.e eVar, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        MALoaderContentComposable(eVar, mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewLoader(@Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        m mVarA = mVar.A(-973370302);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-973370302, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.PreviewLoader (MALoaderComposable.kt:123)");
            }
            MALoaderComposable(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), new MALoaderConfig(null, new TextWithAccessibility("Finding Experiences...", (String) null, 2, (DefaultConstructorMarker) null), null, null, 0.0f, 29, null), mVarA, 6, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.e
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.PreviewLoader$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLoader$lambda$0(int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        PreviewLoader(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
