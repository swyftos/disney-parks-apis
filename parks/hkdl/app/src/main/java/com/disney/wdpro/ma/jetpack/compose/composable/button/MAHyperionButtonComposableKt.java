package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.y1;
import b1.b0;
import b1.x;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.google.ar.core.ImageMetadata;
import d3.f0;
import d3.u;
import e0.p;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q3;
import k3.d0;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aw\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001a\u001a\u00020\u0005*\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u000f\u0010$\u001a\u00020\u0005H\u0007¢\u0006\u0004\b$\u0010%¨\u0006'²\u0006\f\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "buttonType", "Lkotlin/Function0;", "", "onClick", "", "isEnabled", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonConfiguration;", "buttonConfiguration", "", "contentDescription", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;", "textConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;", "iconConfiguration", "", "debounceDelay", "Lb1/y;", "elevation", "MAHyperionButtonComposable", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonConfiguration;Ljava/lang/String;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;JLb1/y;Landroidx/compose/runtime/Composer;II)V", "ButtonText", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/e3;", "ButtonIcon", "(Landroidx/compose/foundation/layout/e3;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;Landroidx/compose/runtime/Composer;I)V", "style", "isPressed", "Landroidx/compose/ui/graphics/i0;", "getStrokeColor", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;ZZLandroidx/compose/runtime/Composer;I)J", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonColors;", "getButtonColors", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;ZLandroidx/compose/runtime/Composer;I)Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonColors;", "previewButton", "(Landroidx/compose/runtime/Composer;I)V", "lastClickTime", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionButtonComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,397:1\n1282#2,6:398\n1282#2,6:404\n1282#2,6:410\n1282#2,6:416\n1282#2,6:422\n1282#2,6:467\n1282#2,6:473\n1282#2,6:479\n1282#2,6:490\n1282#2,6:496\n1282#2,6:502\n123#3:428\n113#3:429\n113#3:430\n113#3:485\n113#3:486\n113#3:487\n113#3:488\n113#3:489\n87#4:431\n85#4,8:432\n94#4:511\n80#5,6:440\n87#5,3:455\n90#5,2:464\n94#5:510\n391#6,9:446\n400#6:466\n401#6,2:508\n4360#7,6:458\n85#8:512\n85#8:513\n117#8,2:514\n*S KotlinDebug\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableKt\n*L\n68#1:398,6\n70#1:404,6\n71#1:410,6\n80#1:416,6\n132#1:422,6\n332#1:467,6\n338#1:473,6\n344#1:479,6\n357#1:490,6\n363#1:496,6\n369#1:502,6\n148#1:428\n327#1:429\n328#1:430\n348#1:485\n349#1:486\n350#1:487\n351#1:488\n352#1:489\n326#1:431\n326#1:432,8\n326#1:511\n326#1:440,6\n326#1:455,3\n326#1:464,2\n326#1:510\n326#1:446,9\n326#1:466\n326#1:508,2\n326#1:458,6\n69#1:512\n70#1:513\n70#1:514,2\n*E\n"})
public final class MAHyperionButtonComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ButtonIcon(final e3 e3Var, final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-591080143);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(e3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(mAHyperionButtonIconConfiguration) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-591080143, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.ButtonIcon (MAHyperionButtonComposable.kt:142)");
            }
            if (mAHyperionButtonIconConfiguration == null) {
                composerD.v(497484189);
            } else {
                composerD.v(497484190);
                Modifier.a aVar = Modifier.a;
                MAAssetComposableKt.MAAssetComposable(g3.r(e3Var.b(aVar, y1.e.a.i()), u3.h.h(mAHyperionButtonIconConfiguration.getIconSize())), mAHyperionButtonIconConfiguration.getAssetType(), null, null, composerD, 0, 12);
                j3.a(g3.r(aVar, mAHyperionButtonIconConfiguration.m39getIconSpacingD9Ej5fM()), composerD, 0);
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.m
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.ButtonIcon$lambda$1(e3Var, mAHyperionButtonIconConfiguration, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ButtonIcon$lambda$1(e3 e3Var, MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ButtonIcon(e3Var, mAHyperionButtonIconConfiguration, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void ButtonText(final MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-860521548);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(mAHyperionButtonTextContentConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-860521548, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.ButtonText (MAHyperionButtonComposable.kt:129)");
            }
            Modifier.a aVar = Modifier.a;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.e
                    public final Object invoke(Object obj) {
                        return MAHyperionButtonComposableKt.ButtonText$lambda$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            y5.l(mAHyperionButtonTextContentConfiguration.getText(), u.c(aVar, (Function1) objO), 0L, 0L, (y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mAHyperionButtonTextContentConfiguration.getFontWeight(), mAHyperionButtonTextContentConfiguration.getFontSize(), 0L, mAHyperionButtonTextContentConfiguration.getFontFamily(), null, 20, null), composer2, 0, 0, 65532);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.ButtonText$lambda$1(mAHyperionButtonTextContentConfiguration, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonText$lambda$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonText$lambda$1(MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, int i, Composer composer, int i2) {
        ButtonText(mAHyperionButtonTextContentConfiguration, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MAHyperionButtonComposable(Modifier modifier, final MAHyperionButtonType mAHyperionButtonType, final Function0<Unit> function0, final boolean z, MAHyperionButtonConfiguration mAHyperionButtonConfiguration, String str, final MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, long j, b1.y yVar, Composer composer, final int i, final int i2) {
        int i3;
        MAHyperionButtonConfiguration mAHyperionButtonConfiguration2;
        MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration2;
        Composer composer2;
        final String str2;
        final long j2;
        final MAHyperionButtonConfiguration mAHyperionButtonConfiguration3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration3;
        final b1.y yVar2;
        MAHyperionButtonConfiguration mAHyperionButtonConfiguration4;
        Composer composer3;
        Modifier modifier2;
        b1.y yVarB;
        int i4;
        final String str3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration4;
        final long j3;
        Modifier modifier3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration5;
        b1.y yVar3;
        Intrinsics.checkNotNullParameter(mAHyperionButtonType, "buttonType");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(mAHyperionButtonTextContentConfiguration, "textConfiguration");
        Composer composerD = composer.D(174226452);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(mAHyperionButtonType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.w(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
                int i6 = composerD.changed(mAHyperionButtonConfiguration2) ? 16384 : 8192;
                i3 |= i6;
            } else {
                mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
            }
            i3 |= i6;
        } else {
            mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 |= ImageMetadata.EDGE_MODE;
        } else if ((i & ImageMetadata.EDGE_MODE) == 0) {
            i3 |= composerD.changed(str) ? 131072 : ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerD.changed(mAHyperionButtonTextContentConfiguration) ? ImageMetadata.SHADING_MODE : ImageMetadata.LENS_APERTURE;
        }
        int i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
            mAHyperionButtonIconConfiguration2 = mAHyperionButtonIconConfiguration;
        } else {
            mAHyperionButtonIconConfiguration2 = mAHyperionButtonIconConfiguration;
            if ((i & 12582912) == 0) {
                i3 |= composerD.R(mAHyperionButtonIconConfiguration2) ? 8388608 : 4194304;
            }
        }
        int i9 = i2 & 256;
        if (i9 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i3 |= composerD.A(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ((i2 & 512) == 0 && composerD.changed(yVar)) ? 536870912 : 268435456;
        }
        if (composerD.g((i3 & 306783379) != 306783378, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                Modifier modifier4 = i5 != 0 ? Modifier.a : modifier;
                if ((i2 & 16) != 0) {
                    mAHyperionButtonConfiguration4 = new MAHyperionButtonConfiguration(null, null, 0.0f, 7, null);
                    i3 &= -57345;
                } else {
                    mAHyperionButtonConfiguration4 = mAHyperionButtonConfiguration2;
                }
                int i10 = i3;
                String str4 = i7 != 0 ? null : str;
                MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration6 = i8 != 0 ? null : mAHyperionButtonIconConfiguration2;
                long j4 = i9 != 0 ? 1000L : j;
                if ((i2 & 512) != 0) {
                    composer3 = composerD;
                    yVarB = x.a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, x.l << 15, 31);
                    i4 = i10 & (-1879048193);
                    str3 = str4;
                    mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration6;
                    j3 = j4;
                    modifier2 = modifier4;
                } else {
                    composer3 = composerD;
                    modifier2 = modifier4;
                    yVarB = yVar;
                    i4 = i10;
                    str3 = str4;
                    mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration6;
                    j3 = j4;
                }
            } else {
                composerD.r();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 512) != 0) {
                    i3 &= -1879048193;
                }
                modifier2 = modifier;
                str3 = str;
                yVarB = yVar;
                mAHyperionButtonConfiguration4 = mAHyperionButtonConfiguration2;
                composer3 = composerD;
                mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration2;
                i4 = i3;
                j3 = j;
            }
            composer3.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(174226452, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable (MAHyperionButtonComposable.kt:66)");
            }
            Object objO = composer3.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composer3.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            n3 n3VarA = p.a(mVar, composer3, 6);
            Object objO2 = composer3.O();
            if (objO2 == aVar.a()) {
                objO2 = androidx.compose.runtime.d0.i(0L, (l3) null, 2, (Object) null);
                composer3.I(objO2);
            }
            final o1 o1Var = (o1) objO2;
            boolean z2 = ((234881024 & i4) == 67108864) | ((i4 & 896) == 256);
            Object objO3 = composer3.O();
            if (z2 || objO3 == aVar.a()) {
                objO3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.n
                    public final Object invoke() {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$5$0(j3, function0, o1Var);
                    }
                };
                composer3.I(objO3);
            }
            Function0 function1 = (Function0) objO3;
            if (str3 != null) {
                composer3.v(2060739483);
                boolean z3 = (458752 & i4) == 131072;
                Object objO4 = composer3.O();
                if (z3 || objO4 == aVar.a()) {
                    objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.o
                        public final Object invoke(Object obj) {
                            return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$6$0(str3, (f0) obj);
                        }
                    };
                    composer3.I(objO4);
                }
                Modifier modifierF = u.f(modifier2, false, (Function1) objO4, 1, (Object) null);
                composer3.t();
                modifier3 = modifierF;
            } else {
                composer3.v(-72067108);
                composer3.t();
                modifier3 = modifier2;
            }
            if (mAHyperionButtonType instanceof MAHyperionButtonType.OUTLINED) {
                composer3.v(2060982523);
                int i11 = i4 >> 3;
                yVar3 = yVarB;
                int i12 = (i11 & 896) | 805309440 | (57344 & (i4 >> 15));
                mAHyperionButtonIconConfiguration5 = mAHyperionButtonIconConfiguration4;
                Composer composer4 = composer3;
                b0.g(function1, modifier3, z, mVar, yVar3, mAHyperionButtonConfiguration4.getShape(), new t(mAHyperionButtonConfiguration4.m35getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(n3VarA), z, composer3, i11 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), getButtonColors(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(n3VarA), composer3, i11 & 14), mAHyperionButtonConfiguration4.getContentPadding(), v.e(1994446433, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$7(mAHyperionButtonIconConfiguration4, mAHyperionButtonTextContentConfiguration, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer4, i12, 0);
                composer2 = composer4;
                composer2.t();
                modifier = modifier2;
            } else {
                mAHyperionButtonIconConfiguration5 = mAHyperionButtonIconConfiguration4;
                composer3.v(2061753059);
                int i13 = i4 >> 3;
                modifier = modifier2;
                int i14 = (i13 & 896) | 805309440 | (57344 & (i4 >> 15));
                yVar3 = yVarB;
                Composer composer5 = composer3;
                b0.c(function1, modifier3, z, mVar, yVar3, mAHyperionButtonConfiguration4.getShape(), new t(mAHyperionButtonConfiguration4.m35getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(n3VarA), z, composer3, i13 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), getButtonColors(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(n3VarA), composer3, i13 & 14), mAHyperionButtonConfiguration4.getContentPadding(), v.e(1872617640, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$8(mAHyperionButtonIconConfiguration5, mAHyperionButtonTextContentConfiguration, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer5, i14, 0);
                composer2 = composer5;
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            yVar2 = yVar3;
            mAHyperionButtonConfiguration3 = mAHyperionButtonConfiguration4;
            str2 = str3;
            j2 = j3;
            mAHyperionButtonIconConfiguration3 = mAHyperionButtonIconConfiguration5;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = str;
            j2 = j;
            mAHyperionButtonConfiguration3 = mAHyperionButtonConfiguration2;
            mAHyperionButtonIconConfiguration3 = mAHyperionButtonIconConfiguration2;
            yVar2 = yVar;
        }
        final Modifier modifier5 = modifier;
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$9(modifier5, mAHyperionButtonType, function0, z, mAHyperionButtonConfiguration3, str2, mAHyperionButtonTextContentConfiguration, mAHyperionButtonIconConfiguration3, j2, yVar2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MAHyperionButtonComposable$lambda$1(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final long MAHyperionButtonComposable$lambda$3(o1<Long> o1Var) {
        return ((Number) o1Var.getValue()).longValue();
    }

    private static final void MAHyperionButtonComposable$lambda$4(o1<Long> o1Var, long j) {
        o1Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$5$0(long j, Function0 function0, o1 o1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - MAHyperionButtonComposable$lambda$3(o1Var) >= j) {
            MAHyperionButtonComposable$lambda$4(o1Var, jCurrentTimeMillis);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$6$0(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionButtonComposable$lambda$7(MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, e3 e3Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(e3Var, "$this$OutlinedButton");
        if ((i & 6) == 0) {
            i |= composer.changed(e3Var) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1994446433, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable.<anonymous> (MAHyperionButtonComposable.kt:101)");
            }
            ButtonIcon(e3Var, mAHyperionButtonIconConfiguration, composer, i & 14);
            ButtonText(mAHyperionButtonTextContentConfiguration, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionButtonComposable$lambda$8(MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, e3 e3Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Button");
        if ((i & 6) == 0) {
            i |= composer.changed(e3Var) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1872617640, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable.<anonymous> (MAHyperionButtonComposable.kt:121)");
            }
            ButtonIcon(e3Var, mAHyperionButtonIconConfiguration, composer, i & 14);
            ButtonText(mAHyperionButtonTextContentConfiguration, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$9(Modifier modifier, MAHyperionButtonType mAHyperionButtonType, Function0 function0, boolean z, MAHyperionButtonConfiguration mAHyperionButtonConfiguration, String str, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, long j, b1.y yVar, int i, int i2, Composer composer, int i3) {
        MAHyperionButtonComposable(modifier, mAHyperionButtonType, function0, z, mAHyperionButtonConfiguration, str, mAHyperionButtonTextContentConfiguration, mAHyperionButtonIconConfiguration, j, yVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final MAHyperionButtonColors getButtonColors(MAHyperionButtonType mAHyperionButtonType, boolean z, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(778446229, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.getButtonColors (MAHyperionButtonComposable.kt:271)");
        }
        MAHyperionColorSelectionStates backgroundColorStates = mAHyperionButtonType.getBackgroundColorStates();
        MAHyperionColorSelectionStates contentColorStates = mAHyperionButtonType.getContentColorStates();
        MAHyperionButtonColors mAHyperionButtonColors = new MAHyperionButtonColors(z ? backgroundColorStates.m47getPressed0d7_KjU() : backgroundColorStates.m46getEnabled0d7_KjU(), z ? contentColorStates.m47getPressed0d7_KjU() : contentColorStates.m46getEnabled0d7_KjU(), backgroundColorStates.m45getDisabled0d7_KjU(), contentColorStates.m45getDisabled0d7_KjU(), null);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return mAHyperionButtonColors;
    }

    private static final long getStrokeColor(MAHyperionButtonType mAHyperionButtonType, boolean z, boolean z2, Composer composer, int i) {
        long jM46getEnabled0d7_KjU;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(140528135, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.getStrokeColor (MAHyperionButtonComposable.kt:155)");
        }
        MAHyperionColorSelectionStates strokeColorStates = mAHyperionButtonType.getStrokeColorStates();
        if (z) {
            jM46getEnabled0d7_KjU = strokeColorStates.m47getPressed0d7_KjU();
        } else {
            jM46getEnabled0d7_KjU = z2 ? strokeColorStates.m46getEnabled0d7_KjU() : strokeColorStates.m45getDisabled0d7_KjU();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jM46getEnabled0d7_KjU;
    }

    public static final void previewButton(Composer composer, final int i) {
        Composer composerD = composer.D(-317425239);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-317425239, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.previewButton (MAHyperionButtonComposable.kt:324)");
            }
            Modifier modifierN = o2.n(Modifier.a, u3.h.h(8));
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.r(u3.h.h(16)), y1.e.a.k(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierN);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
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
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            MAHyperionButtonType.PRIMARY primary = MAHyperionButtonType.PRIMARY.INSTANCE;
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            MAHyperionButtonComposable(null, primary, (Function0) objO, true, null, null, new MAHyperionButtonTextContentConfiguration("Primary Button Enabled", null, 0, null, 14, null), null, 0L, null, composerD, 3504, 945);
            Object objO2 = composerD.O();
            if (objO2 == aVar2.a()) {
                objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            MAHyperionButtonComposable(null, primary, (Function0) objO2, false, null, null, new MAHyperionButtonTextContentConfiguration("Primary Button Disabled", null, 0, null, 14, null), null, 0L, null, composerD, 3504, 945);
            MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
            Object objO3 = composerD.O();
            if (objO3 == aVar2.a()) {
                objO3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO3);
            }
            float f = 0;
            MAHyperionButtonComposable(null, secondary, (Function0) objO3, true, null, null, new MAHyperionButtonTextContentConfiguration("Secondary Button Enabled", null, 0, null, 14, null), null, 0L, x.a.b(u3.h.h(f), u3.h.h(f), u3.h.h(f), u3.h.h(f), u3.h.h(f), composerD, (x.l << 15) | 28086, 0), composerD, 3504, 433);
            Object objO4 = composerD.O();
            if (objO4 == aVar2.a()) {
                objO4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO4);
            }
            MAHyperionButtonComposable(null, secondary, (Function0) objO4, false, null, null, new MAHyperionButtonTextContentConfiguration("Secondary Button Disabled", null, 0, null, 14, null), null, 0L, null, composerD, 3504, 945);
            MAHyperionButtonType.TERTIARY tertiary = MAHyperionButtonType.TERTIARY.INSTANCE;
            Object objO5 = composerD.O();
            if (objO5 == aVar2.a()) {
                objO5 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.j
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO5);
            }
            MAHyperionButtonComposable(null, tertiary, (Function0) objO5, true, null, null, new MAHyperionButtonTextContentConfiguration("Tertiary Button Enabled", null, 0, null, 14, null), null, 0L, null, composerD, 3504, 945);
            Object objO6 = composerD.O();
            if (objO6 == aVar2.a()) {
                objO6 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO6);
            }
            MAHyperionButtonComposable(null, tertiary, (Function0) objO6, false, null, null, new MAHyperionButtonTextContentConfiguration("Tertiary Button Disabled", null, 0, null, 14, null), null, 0L, null, composerD, 3504, 945);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.previewButton$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewButton$lambda$1(int i, Composer composer, int i2) {
        previewButton(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
