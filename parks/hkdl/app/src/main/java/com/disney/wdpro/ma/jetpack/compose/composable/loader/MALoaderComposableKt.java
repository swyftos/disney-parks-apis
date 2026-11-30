package com.disney.wdpro.ma.jetpack.compose.composable.loader;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderElapsedTimeConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.loader.data.MALoaderTextStyleConfiguration;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.ar.core.ImageMetadata;
import d3.f0;
import d3.u;
import g3.i0;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q0;
import k1.q3;
import k3.l;
import k3.y;
import k3.z;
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
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a/\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"MALoaderComposable", "", "modifier", "Landroidx/compose/ui/Modifier;", "config", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderConfig;Landroidx/compose/runtime/Composer;II)V", "MALoaderContentComposable", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textStyleConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderTextStyleConfiguration;Landroidx/compose/runtime/Composer;I)V", "PreviewLoader", "(Landroidx/compose/runtime/Composer;I)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALoaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALoaderComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/MALoaderComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,133:1\n1282#2,6:134\n1282#2,6:140\n1282#2,6:146\n1282#2,6:193\n87#3:152\n84#3,9:153\n94#3:203\n80#4,6:162\n87#4,3:177\n90#4,2:186\n94#4:202\n391#5,9:168\n400#5:188\n401#5,2:200\n4360#6,6:180\n113#7:189\n113#7:190\n113#7:191\n113#7:199\n1#8:192\n85#9:204\n117#9,2:205\n*S KotlinDebug\n*F\n+ 1 MALoaderComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/loader/MALoaderComposableKt\n*L\n66#1:134,6\n69#1:140,6\n94#1:146,6\n106#1:193,6\n94#1:152\n94#1:153,9\n94#1:203\n94#1:162,6\n94#1:177,3\n94#1:186,2\n94#1:202\n94#1:168,9\n94#1:188\n94#1:200,2\n94#1:180,6\n97#1:189\n98#1:190\n99#1:191\n109#1:199\n66#1:204\n66#1:205,2\n*E\n"})
public final class MALoaderComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderCompose from disney-support-library instead, with any elapsed-time message rendered in a sibling Text (EXOPT-1188).", replaceWith = @ReplaceWith(expression = "VistaRadialLoaderCompose(model, loaderReportingModel, isAnimating, modifier)", imports = {"com.disney.wdpro.support.radial_spinner.compose.VistaRadialLoaderCompose"}))
    public static final void MALoaderComposable(Modifier modifier, final MALoaderConfig mALoaderConfig, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        final Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(mALoaderConfig, "config");
        Composer composerD = composer.D(-1006902881);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(mALoaderConfig) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1006902881, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderComposable (MALoaderComposable.kt:63)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(mALoaderConfig.getText(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1 o1Var = (o1) objO;
            MALoaderElapsedTimeConfig elapsedTimeConfig = mALoaderConfig.getElapsedTimeConfig();
            if (elapsedTimeConfig == null) {
                composerD.v(-591949489);
            } else {
                composerD.v(-591949488);
                Unit unit = Unit.INSTANCE;
                boolean zR = composerD.R(elapsedTimeConfig);
                Object objO2 = composerD.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new MALoaderComposableKt$MALoaderComposable$1$1$1(elapsedTimeConfig, o1Var, null);
                    composerD.I(objO2);
                }
                q0.g(unit, (Function2) objO2, composerD, 6);
            }
            composerD.t();
            Modifier modifier4 = modifier3;
            MALoaderContentComposable(o2.r(modifier3, 0.0f, mALoaderConfig.m58getTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null), mALoaderConfig.getAssetType(), MALoaderComposable$lambda$1(o1Var), mALoaderConfig.getTextStyleConfiguration(), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier4;
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.a
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.MALoaderComposable$lambda$4(modifier2, mALoaderConfig, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextWithAccessibility MALoaderComposable$lambda$1(o1<TextWithAccessibility> o1Var) {
        return (TextWithAccessibility) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MALoaderComposable$lambda$4(Modifier modifier, MALoaderConfig mALoaderConfig, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MALoaderComposable(modifier, mALoaderConfig, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void MALoaderContentComposable(final Modifier modifier, final MAAssetType mAAssetType, final TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration2;
        String text;
        Composer composerD = composer.D(2027502789);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(textWithAccessibility) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
            i2 |= composerD.changed(mALoaderTextStyleConfiguration2) ? 2048 : 1024;
        } else {
            mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2027502789, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.MALoaderContentComposable (MALoaderComposable.kt:92)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.b
                    public final Object invoke(Object obj) {
                        return MALoaderComposableKt.MALoaderContentComposable$lambda$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(modifier, true, (Function1) objO);
            i.m mVarK = i.a.k();
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier.a aVar4 = Modifier.a;
            float f = 56;
            MAAssetComposableKt.MAAssetComposable(f0Var.b(g3.i(g3.w(o2.r(aVar4, 0.0f, 0.0f, 0.0f, h.h(20), 7, (Object) null), h.h(f)), h.h(f)), aVar2.g()), mAAssetType, null, null, composerD, i2 & 112, 12);
            if (textWithAccessibility == null || (text = textWithAccessibility.getText()) == null || text.length() <= 0) {
                text = null;
            }
            if (text == null) {
                composerD.v(1448077385);
            } else {
                composerD.v(1448077386);
                boolean zR = composerD.R(textWithAccessibility);
                Object objO2 = composerD.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.c
                        public final Object invoke(Object obj) {
                            return MALoaderComposableKt.MALoaderContentComposable$lambda$1$1$0$0(textWithAccessibility, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                y5.l(text, f0Var.b(o2.r(u.f(aVar4, false, (Function1) objO2, 1, (Object) null), 0.0f, 0.0f, 0.0f, h.h(24), 7, (Object) null), aVar2.g()), 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2.c(MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mALoaderTextStyleConfiguration2.getFontWeight(), mALoaderTextStyleConfiguration2.getFontSize(), mALoaderTextStyleConfiguration2.m63getColor0d7_KjU(), null, null, 24, null), 0L, 0L, (k3.d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (g2.g) null, j.b.a(), 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16744447, (Object) null), composerD, 0, 0, 65532);
                composerD = composerD;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.d
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.MALoaderContentComposable$lambda$2(modifier, mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MALoaderContentComposable$lambda$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MALoaderContentComposable$lambda$1$1$0$0(TextWithAccessibility textWithAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MALoaderContentComposable$lambda$2(Modifier modifier, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        MALoaderContentComposable(modifier, mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewLoader(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(-973370302);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-973370302, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.loader.PreviewLoader (MALoaderComposable.kt:123)");
            }
            MALoaderComposable(g3.f(Modifier.a, 0.0f, 1, (Object) null), new MALoaderConfig(null, new TextWithAccessibility("Finding Experiences...", (String) null, 2, (DefaultConstructorMarker) null), null, null, 0.0f, 29, null), composerD, 6, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.loader.e
                public final Object invoke(Object obj, Object obj2) {
                    return MALoaderComposableKt.PreviewLoader$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLoader$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewLoader(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
