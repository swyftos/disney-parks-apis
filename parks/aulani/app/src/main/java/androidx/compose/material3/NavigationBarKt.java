package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.material3.tokens.NavigationBarVerticalItemTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Fields;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\u001a_\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00142\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0002\u0010\u001f\u001a\u007f\u0010 \u001a\u00020\u00012\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000e2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000e2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u000e2\u0006\u0010\u001a\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0016H\u0003¢\u0006\u0002\u0010&\u001a5\u0010'\u001a\u00020(*\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101\u001aM\u00102\u001a\u00020(*\u00020)2\u0006\u00103\u001a\u00020+2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u00104\u001a\u00020$H\u0002¢\u0006\u0004\b5\u00106\"\u000e\u00107\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u000208X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010<\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010=\"\u0016\u0010>\u001a\u00020\bX\u0080\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b?\u0010@\"\u0016\u0010A\u001a\u00020\bX\u0080\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bB\u0010@\"\u0010\u0010C\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010=\"\u0016\u0010D\u001a\u00020\bX\u0080\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bE\u0010@\"\u0010\u0010F\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010=\"\u0016\u0010G\u001a\u00020\bX\u0080\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bH\u0010@\"\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010M¨\u0006N²\u0006\n\u0010O\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020RX\u008a\u008e\u0002"}, d2 = {"NavigationBar", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "NavigationBar-HsRjFd4", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationBarItem", "selected", "", "onClick", "Lkotlin/Function0;", NavigationBarKt.IconLayoutIdTag, "enabled", NavigationBarKt.LabelLayoutIdTag, "alwaysShowLabel", "colors", "Landroidx/compose/material3/NavigationBarItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/layout/RowScope;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationBarItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "NavigationBarItemLayout", NavigationBarKt.IndicatorRippleLayoutIdTag, NavigationBarKt.IndicatorLayoutIdTag, "alphaAnimationProgress", "", "sizeAnimationProgress", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "animationProgress", "placeLabelAndIcon-zUg2_y0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "IndicatorRippleLayoutIdTag", "", "IndicatorLayoutIdTag", "IconLayoutIdTag", "LabelLayoutIdTag", "NavigationBarHeight", "F", "NavigationBarItemHorizontalPadding", "getNavigationBarItemHorizontalPadding", "()F", "NavigationBarIndicatorToLabelPadding", "getNavigationBarIndicatorToLabelPadding", "IndicatorHorizontalPadding", "IndicatorVerticalPadding", "getIndicatorVerticalPadding", "IndicatorVerticalOffset", "NavigationBarItemToIconMinimumPadding", "getNavigationBarItemToIconMinimumPadding", "LocalNavigationBarOverride", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/NavigationBarOverride;", "getLocalNavigationBarOverride", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "material3", "iconColor", "textColor", "itemWidth", ""}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class NavigationBarKt {
    private static final String IconLayoutIdTag = "icon";
    private static final float IndicatorHorizontalPadding;
    private static final String IndicatorLayoutIdTag = "indicator";
    private static final String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final float IndicatorVerticalPadding;
    private static final String LabelLayoutIdTag = "label";
    private static final float NavigationBarHeight = NavigationBarTokens.INSTANCE.m2254getTallContainerHeightD9Ej5fM();
    private static final float NavigationBarItemHorizontalPadding = Dp.m6317constructorimpl(8);
    private static final float NavigationBarIndicatorToLabelPadding = Dp.m6317constructorimpl(4);
    private static final float IndicatorVerticalOffset = Dp.m6317constructorimpl(12);
    private static final float NavigationBarItemToIconMinimumPadding = Dp.m6317constructorimpl(44);
    private static final ProvidableCompositionLocal<NavigationBarOverride> LocalNavigationBarOverride = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda0
        public final Object invoke() {
            return NavigationBarKt.LocalNavigationBarOverride$lambda$28();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarItem$lambda$16(RowScope rowScope, boolean z, Function0 function0, Function2 function2, Modifier modifier, boolean z2, Function2 function3, boolean z3, NavigationBarItemColors navigationBarItemColors, MutableInteractionSource mutableInteractionSource, int i, int i2, Composer composer, int i3) {
        NavigationBarItem(rowScope, z, function0, function2, modifier, z2, function3, z3, navigationBarItemColors, mutableInteractionSource, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarItemLayout$lambda$23(Function2 function2, Function2 function3, Function2 function4, Function2 function5, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        NavigationBarItemLayout(function2, function3, function4, function5, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBar_HsRjFd4$lambda$1(Modifier modifier, long j, long j2, float f, WindowInsets windowInsets, Function3 function3, int i, int i2, Composer composer, int i3) {
        m784NavigationBarHsRjFd4(modifier, j, j2, f, windowInsets, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x0153  */
    /* JADX WARN: Code duplicated, block: B:111:0x0180  */
    /* JADX WARN: Code duplicated, block: B:113:0x018c  */
    /* JADX WARN: Code duplicated, block: B:116:0x019a  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    /* JADX INFO: renamed from: NavigationBar-HsRjFd4, reason: not valid java name */
    public static final void m784NavigationBarHsRjFd4(Modifier modifier, long j, long j2, float f, WindowInsets windowInsets, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long containerColor;
        long jM304contentColorFor4WTKRHQ;
        float fM766getElevationD9Ej5fM;
        WindowInsets windowInsets2;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4;
        int i4;
        boolean z;
        Modifier modifier3;
        final long j3;
        final long j4;
        final float f2;
        final WindowInsets windowInsets3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        WindowInsets windowInsets4;
        long j5;
        long j6;
        float f3;
        int i5;
        Composer composerStartRestartGroup = composer.startRestartGroup(1054099326);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationBar)N(modifier,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,tonalElevation:c#ui.unit.Dp,windowInsets,content)119@5618L7,*128@5952L15:NavigationBar.kt#uh7d8r");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                containerColor = j;
                int i7 = composerStartRestartGroup.changed(containerColor) ? 32 : 16;
                i3 |= i7;
            } else {
                containerColor = j;
            }
            i3 |= i7;
        } else {
            containerColor = j;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                jM304contentColorFor4WTKRHQ = j2;
                int i8 = composerStartRestartGroup.changed(jM304contentColorFor4WTKRHQ) ? 256 : 128;
                i3 |= i8;
            } else {
                jM304contentColorFor4WTKRHQ = j2;
            }
            i3 |= i8;
        } else {
            jM304contentColorFor4WTKRHQ = j2;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                fM766getElevationD9Ej5fM = f;
                i3 |= composerStartRestartGroup.changed(fM766getElevationD9Ej5fM) ? Fields.CameraDistance : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    windowInsets2 = windowInsets;
                    if (composerStartRestartGroup.changed(windowInsets2)) {
                        i5 = Fields.Clip;
                    }
                    i3 |= i5;
                } else {
                    windowInsets2 = windowInsets;
                }
                i5 = Fields.Shape;
                i3 |= i5;
            } else {
                windowInsets2 = windowInsets;
            }
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    function4 = function3;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i4 = Fields.RenderEffect;
                    } else {
                        i4 = 65536;
                    }
                    i3 |= i4;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "113@5304L14,114@5360L11,116@5518L12");
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i6 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                            i3 &= -897;
                        }
                        if (i9 != 0) {
                            fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            modifier3 = companion;
                            windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                            j5 = containerColor;
                            j6 = jM304contentColorFor4WTKRHQ;
                            f3 = fM766getElevationD9Ej5fM;
                        } else {
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1054099326, i3, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
                        }
                        ProvidableCompositionLocal<NavigationBarOverride> providableCompositionLocal = LocalNavigationBarOverride;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ((NavigationBarOverride) objConsume).NavigationBar(new NavigationBarOverrideScope(modifier3, j5, j6, f3, windowInsets4, function4, null), composerStartRestartGroup, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j3 = j5;
                        j4 = j6;
                        f2 = f3;
                        windowInsets3 = windowInsets4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        modifier3 = modifier2;
                    }
                    j5 = containerColor;
                    j6 = jM304contentColorFor4WTKRHQ;
                    f3 = fM766getElevationD9Ej5fM;
                    windowInsets4 = windowInsets2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1054099326, i3, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
                    }
                    ProvidableCompositionLocal<NavigationBarOverride> providableCompositionLocal2 = LocalNavigationBarOverride;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ((NavigationBarOverride) objConsume2).NavigationBar(new NavigationBarOverrideScope(modifier3, j5, j6, f3, windowInsets4, function4, null), composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j3 = j5;
                    j4 = j6;
                    f2 = f3;
                    windowInsets3 = windowInsets4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    j3 = containerColor;
                    j4 = jM304contentColorFor4WTKRHQ;
                    f2 = fM766getElevationD9Ej5fM;
                    windowInsets3 = windowInsets2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBar_HsRjFd4$lambda$1(modifier4, j3, j4, f2, windowInsets3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function4 = function3;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "113@5304L14,114@5360L11,116@5518L12");
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                        i3 &= -897;
                    }
                    if (i9 != 0) {
                        fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                        windowInsets4 = windowInsets2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                        i3 &= -897;
                    }
                    if (i9 != 0) {
                        fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                        windowInsets4 = windowInsets2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1054099326, i3, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
                }
                ProvidableCompositionLocal<NavigationBarOverride> providableCompositionLocal3 = LocalNavigationBarOverride;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(providableCompositionLocal3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ((NavigationBarOverride) objConsume3).NavigationBar(new NavigationBarOverrideScope(modifier3, j5, j6, f3, windowInsets4, function4, null), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = j5;
                j4 = j6;
                f2 = f3;
                windowInsets3 = windowInsets4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = containerColor;
                j4 = jM304contentColorFor4WTKRHQ;
                f2 = fM766getElevationD9Ej5fM;
                windowInsets3 = windowInsets2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBar_HsRjFd4$lambda$1(modifier5, j3, j4, f2, windowInsets3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        fM766getElevationD9Ej5fM = f;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                windowInsets2 = windowInsets;
                if (composerStartRestartGroup.changed(windowInsets2)) {
                    i5 = Fields.Clip;
                }
                i3 |= i5;
            } else {
                windowInsets2 = windowInsets;
            }
            i5 = Fields.Shape;
            i3 |= i5;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((i2 & 32) != 0) {
            if ((i & 196608) == 0) {
                function4 = function3;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i4 = Fields.RenderEffect;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "113@5304L14,114@5360L11,116@5518L12");
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                        i3 &= -897;
                    }
                    if (i9 != 0) {
                        fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                        windowInsets4 = windowInsets2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                        i3 &= -897;
                    }
                    if (i9 != 0) {
                        fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM304contentColorFor4WTKRHQ;
                        f3 = fM766getElevationD9Ej5fM;
                        windowInsets4 = windowInsets2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1054099326, i3, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
                }
                ProvidableCompositionLocal<NavigationBarOverride> providableCompositionLocal4 = LocalNavigationBarOverride;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(providableCompositionLocal4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ((NavigationBarOverride) objConsume4).NavigationBar(new NavigationBarOverrideScope(modifier3, j5, j6, f3, windowInsets4, function4, null), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = j5;
                j4 = j6;
                f2 = f3;
                windowInsets3 = windowInsets4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = containerColor;
                j4 = jM304contentColorFor4WTKRHQ;
                f2 = fM766getElevationD9Ej5fM;
                windowInsets3 = windowInsets2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier6 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBar_HsRjFd4$lambda$1(modifier6, j3, j4, f2, windowInsets3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        function4 = function3;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "113@5304L14,114@5360L11,116@5518L12");
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                    i3 &= -897;
                }
                if (i9 != 0) {
                    fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    modifier3 = companion;
                    windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    j5 = containerColor;
                    j6 = jM304contentColorFor4WTKRHQ;
                    f3 = fM766getElevationD9Ej5fM;
                } else {
                    modifier3 = companion;
                    j5 = containerColor;
                    j6 = jM304contentColorFor4WTKRHQ;
                    f3 = fM766getElevationD9Ej5fM;
                    windowInsets4 = windowInsets2;
                }
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = NavigationBarDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM304contentColorFor4WTKRHQ = ColorSchemeKt.m304contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6), containerColor);
                    i3 &= -897;
                }
                if (i9 != 0) {
                    fM766getElevationD9Ej5fM = NavigationBarDefaults.INSTANCE.m766getElevationD9Ej5fM();
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    modifier3 = companion;
                    windowInsets4 = NavigationBarDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    j5 = containerColor;
                    j6 = jM304contentColorFor4WTKRHQ;
                    f3 = fM766getElevationD9Ej5fM;
                } else {
                    modifier3 = companion;
                    j5 = containerColor;
                    j6 = jM304contentColorFor4WTKRHQ;
                    f3 = fM766getElevationD9Ej5fM;
                    windowInsets4 = windowInsets2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1054099326, i3, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
            }
            ProvidableCompositionLocal<NavigationBarOverride> providableCompositionLocal5 = LocalNavigationBarOverride;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(providableCompositionLocal5);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ((NavigationBarOverride) objConsume5).NavigationBar(new NavigationBarOverrideScope(modifier3, j5, j6, f3, windowInsets4, function4, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j3 = j5;
            j4 = j6;
            f2 = f3;
            windowInsets3 = windowInsets4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            j3 = containerColor;
            j4 = jM304contentColorFor4WTKRHQ;
            f2 = fM766getElevationD9Ej5fM;
            windowInsets3 = windowInsets2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationBarKt.NavigationBar_HsRjFd4$lambda$1(modifier7, j3, j4, f2, windowInsets3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x0147  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x015f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x018a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x0194  */
    /* JADX WARN: Code duplicated, block: B:131:0x0197  */
    /* JADX WARN: Code duplicated, block: B:132:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:144:0x01da  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:151:0x020f  */
    /* JADX WARN: Code duplicated, block: B:154:0x023e  */
    /* JADX WARN: Code duplicated, block: B:155:0x024d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0290  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:164:0x0341  */
    /* JADX WARN: Code duplicated, block: B:167:0x034d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0351  */
    /* JADX WARN: Code duplicated, block: B:171:0x0376  */
    /* JADX WARN: Code duplicated, block: B:173:0x0384  */
    /* JADX WARN: Code duplicated, block: B:176:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:177:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:180:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:184:0x044e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0456  */
    /* JADX WARN: Code duplicated, block: B:189:0x0496  */
    /* JADX WARN: Code duplicated, block: B:191:0x049e  */
    /* JADX WARN: Code duplicated, block: B:194:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:201:0x050c  */
    /* JADX WARN: Code duplicated, block: B:204:0x051f  */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    public static final void NavigationBarItem(final RowScope rowScope, final boolean z, final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, boolean z2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z3, NavigationBarItemColors navigationBarItemColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        Function2<? super Composer, ? super Integer, Unit> function4;
        final Modifier modifier2;
        int i4;
        boolean z4;
        int i5;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function5;
        char c;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z5;
        final boolean z6;
        final NavigationBarItemColors navigationBarItemColors2;
        final MutableInteractionSource mutableInteractionSource2;
        Composer composer2;
        final boolean z7;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z8;
        NavigationBarItemColors navigationBarItemColorsColors;
        int i13;
        int i14;
        NavigationBarItemColors navigationBarItemColors3;
        boolean z9;
        Function2<? super Composer, ? super Integer, Unit> function7;
        MutableInteractionSource mutableInteractionSource3;
        final FiniteAnimationSpec finiteAnimationSpecValue;
        final NavigationBarItemColors navigationBarItemColors4;
        NavigationBarItemColors navigationBarItemColors5;
        Function2<? super Composer, ? super Integer, Unit> function8;
        ComposableLambda composableLambda;
        Object objRememberedValue;
        final MutableIntState mutableIntState;
        MutableInteractionSource mutableInteractionSource4;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM2748constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        float f;
        final State stateAnimateFloatAsState;
        float f2;
        final State stateAnimateFloatAsState2;
        long jM3198constructorimpl;
        boolean zChanged;
        Object objRememberedValue3;
        boolean zChanged2;
        Object objRememberedValue4;
        boolean zChanged3;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Composer composerStartRestartGroup = composer.startRestartGroup(974293026);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationBarItem)N(selected,onClick,icon,modifier,enabled,label,alwaysShowLabel,colors,interactionSource)209@9556L14,211@9612L618,241@10880L33,255@11322L24,243@10919L3178:NavigationBar.kt#uh7d8r");
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 2) != 0) {
            i3 |= 384;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 3072;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function4) ? Fields.CameraDistance : 1024;
            }
        }
        int i15 = i2 & 8;
        if (i15 == 0) {
            if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? Fields.Clip : Fields.Shape;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = Fields.RenderEffect;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    function5 = function3;
                    if ((i & 1572864) == 0) {
                        c = ' ';
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 1048576;
                        } else {
                            i7 = Fields.BlendMode;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 100663296) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i11 = 536870912;
                            } else {
                                i11 = 268435456;
                            }
                            i3 |= i11;
                        }
                        i12 = i3;
                        if ((i3 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i15 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = z3;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i13 = i12 & (-234881025);
                                } else {
                                    navigationBarItemColorsColors = navigationBarItemColors;
                                    i13 = i12;
                                }
                                int i16 = i13;
                                z3 = z8;
                                i14 = i16;
                                if (i10 != 0) {
                                    Function2<? super Composer, ? super Integer, Unit> function9 = function5;
                                    modifier2 = modifier2;
                                    function7 = function9;
                                    mutableInteractionSource = null;
                                    navigationBarItemColors3 = navigationBarItemColorsColors;
                                    z9 = z4;
                                } else {
                                    navigationBarItemColors3 = navigationBarItemColorsColors;
                                    z9 = z4;
                                    Function2<? super Composer, ? super Integer, Unit> function10 = function5;
                                    modifier2 = modifier2;
                                    function7 = function10;
                                    mutableInteractionSource = mutableInteractionSource;
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 128) != 0) {
                                    i14 = i12 & (-234881025);
                                    function7 = function5;
                                } else {
                                    function7 = function5;
                                    i14 = i12;
                                }
                                z9 = z4;
                                navigationBarItemColors3 = navigationBarItemColors;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(-224963495);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-7257538);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            int i17 = i14;
                            navigationBarItemColors4 = navigationBarItemColors3;
                            boolean z10 = z3;
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(-224036658);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationBarItemColors5 = navigationBarItemColors4;
                                function8 = function7;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-224036657);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                                final boolean z11 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function11 = function7;
                                navigationBarItemColors5 = navigationBarItemColors4;
                                function8 = function11;
                                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i18) {
                                        ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i18 & 3) != 2, i18 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(802208206, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                        }
                                        ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z11), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m3460unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda2;
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableIntState = (MutableIntState) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            boolean z12 = z9;
                            Modifier modifier3 = modifier2;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierWeight$default = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier3, z, mutableInteractionSource4, (Indication) null, z12, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                                    public final Object invoke(Object obj) {
                                        return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default, (Function1) objRememberedValue2);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, true);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                            Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM2748constructorimpl.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationBarItemColors navigationBarItemColors6 = navigationBarItemColors5;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = composerStartRestartGroup.consume(localDensity);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density = (Density) objConsume;
                            jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                            Unit unit = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final MappedInteractionSource mappedInteractionSource = (MappedInteractionSource) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i18) {
                                    ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i18 & 3) != 2, i18 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2082182507, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors6), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                    public final Object invoke() {
                                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            Function0 function12 = (Function0) objRememberedValue4;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                    public final Object invoke() {
                                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationBarItemLayout(composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, composableLambdaRememberComposableLambda, composableLambda, z10, function12, (Function0) objRememberedValue5, composerStartRestartGroup, ((i17 >> 9) & 57344) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z6 = z10;
                            composer2 = composerStartRestartGroup;
                            navigationBarItemColors2 = navigationBarItemColors6;
                            z7 = z12;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier3;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            z6 = z3;
                            navigationBarItemColors2 = navigationBarItemColors;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            z7 = z4;
                            function6 = function5;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    i12 = i3;
                    if ((i3 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i18 = i13;
                            z3 = z8;
                            i14 = i18;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function13 = function5;
                                modifier2 = modifier2;
                                function7 = function13;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function14 = function5;
                                modifier2 = modifier2;
                                function7 = function14;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i19 = i13;
                            z3 = z8;
                            i14 = i19;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function15 = function5;
                                modifier2 = modifier2;
                                function7 = function15;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function16 = function5;
                                modifier2 = modifier2;
                                function7 = function16;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(-224963495);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-7257538);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        int i110 = i14;
                        navigationBarItemColors4 = navigationBarItemColors3;
                        boolean z13 = z3;
                        ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-224036658);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function7;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-224036657);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                            final boolean z14 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function17 = function7;
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function17;
                            ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i111) {
                                    ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i111 & 3) != 2, i111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802208206, i111, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                    }
                                    ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z14), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function17, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m3460unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda6;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableIntState = (MutableIntState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z15 = z9;
                        Modifier modifier4 = modifier2;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierWeight$default2 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier4, z, mutableInteractionSource4, (Indication) null, z15, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default2, (Function1) objRememberedValue2);
                        Alignment center2 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, true);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                        Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM2748constructorimpl.getInserting()) {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationBarItemColors navigationBarItemColors7 = navigationBarItemColors5;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density2 = (Density) objConsume2;
                        jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density2.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density2.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                        Unit unit2 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final MappedInteractionSource mappedInteractionSource2 = (MappedInteractionSource) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i111) {
                                ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i111 & 3) != 2, i111 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2082182507, i111, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource2, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors7), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function18 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationBarItemLayout(composableLambdaRememberComposableLambda7, composableLambdaRememberComposableLambda8, composableLambdaRememberComposableLambda5, composableLambda, z13, function18, (Function0) objRememberedValue5, composerStartRestartGroup, ((i110 >> 9) & 57344) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z13;
                        composer2 = composerStartRestartGroup;
                        navigationBarItemColors2 = navigationBarItemColors7;
                        z7 = z15;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier4;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z6 = z3;
                        navigationBarItemColors2 = navigationBarItemColors;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        z7 = z4;
                        function6 = function5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                function5 = function3;
                c = ' ';
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 536870912;
                        } else {
                            i11 = 268435456;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((i3 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i111 = i13;
                            z3 = z8;
                            i14 = i111;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function19 = function5;
                                modifier2 = modifier2;
                                function7 = function19;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function110 = function5;
                                modifier2 = modifier2;
                                function7 = function110;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i112 = i13;
                            z3 = z8;
                            i14 = i112;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function111 = function5;
                                modifier2 = modifier2;
                                function7 = function111;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function112 = function5;
                                modifier2 = modifier2;
                                function7 = function112;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(-224963495);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-7257538);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        int i113 = i14;
                        navigationBarItemColors4 = navigationBarItemColors3;
                        boolean z16 = z3;
                        ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-224036658);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function7;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-224036657);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                            final boolean z17 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function113 = function7;
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function113;
                            ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i114) {
                                    ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i114 & 3) != 2, i114 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802208206, i114, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                    }
                                    ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z17), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function113, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m3460unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda10;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableIntState = (MutableIntState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z18 = z9;
                        Modifier modifier5 = modifier2;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierWeight$default3 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier5, z, mutableInteractionSource4, (Indication) null, z18, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierOnSizeChanged3 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default3, (Function1) objRememberedValue2);
                        Alignment center3 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, true);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                        Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM2748constructorimpl.getInserting()) {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationBarItemColors navigationBarItemColors8 = navigationBarItemColors5;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density3 = (Density) objConsume3;
                        jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density3.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density3.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                        Unit unit3 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final MappedInteractionSource mappedInteractionSource3 = (MappedInteractionSource) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i114) {
                                ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i114 & 3) != 2, i114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2082182507, i114, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource3, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors8), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function114 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationBarItemLayout(composableLambdaRememberComposableLambda11, composableLambdaRememberComposableLambda12, composableLambdaRememberComposableLambda9, composableLambda, z16, function114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i113 >> 9) & 57344) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z16;
                        composer2 = composerStartRestartGroup;
                        navigationBarItemColors2 = navigationBarItemColors8;
                        z7 = z18;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier5;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z6 = z3;
                        navigationBarItemColors2 = navigationBarItemColors;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        z7 = z4;
                        function6 = function5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i114 = i13;
                        z3 = z8;
                        i14 = i114;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function115 = function5;
                            modifier2 = modifier2;
                            function7 = function115;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function116 = function5;
                            modifier2 = modifier2;
                            function7 = function116;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i115 = i13;
                        z3 = z8;
                        i14 = i115;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function117 = function5;
                            modifier2 = modifier2;
                            function7 = function117;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function118 = function5;
                            modifier2 = modifier2;
                            function7 = function118;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i116 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z19 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z110 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function119 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function119;
                        ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i117) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i117 & 3) != 2, i117 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i117, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z110), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function119, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda14;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z111 = z9;
                    Modifier modifier6 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default4 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier6, z, mutableInteractionSource4, (Indication) null, z111, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged4 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default4, (Function1) objRememberedValue2);
                    Alignment center4 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors9 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density4 = (Density) objConsume4;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density4.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density4.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit4 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource4 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i117) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i117 & 3) != 2, i117 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i117, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource4, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda16 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors9), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function1110 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda15, composableLambdaRememberComposableLambda16, composableLambdaRememberComposableLambda13, composableLambda, z19, function1110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i116 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z19;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors9;
                    z7 = z111;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier6;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z4 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                function5 = function3;
                if ((i & 1572864) == 0) {
                    c = ' ';
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 1048576;
                    } else {
                        i7 = Fields.BlendMode;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 536870912;
                        } else {
                            i11 = 268435456;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((i3 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i117 = i13;
                            z3 = z8;
                            i14 = i117;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function1111 = function5;
                                modifier2 = modifier2;
                                function7 = function1111;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function1112 = function5;
                                modifier2 = modifier2;
                                function7 = function1112;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i118 = i13;
                            z3 = z8;
                            i14 = i118;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function1113 = function5;
                                modifier2 = modifier2;
                                function7 = function1113;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function1114 = function5;
                                modifier2 = modifier2;
                                function7 = function1114;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(-224963495);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-7257538);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        int i119 = i14;
                        navigationBarItemColors4 = navigationBarItemColors3;
                        boolean z112 = z3;
                        ComposableLambda composableLambdaRememberComposableLambda17 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-224036658);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function7;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-224036657);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                            final boolean z113 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function1115 = function7;
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function1115;
                            ComposableLambda composableLambdaRememberComposableLambda18 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i1110) {
                                    ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i1110 & 3) != 2, i1110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802208206, i1110, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                    }
                                    ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z113), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1115, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m3460unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda18;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableIntState = (MutableIntState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z114 = z9;
                        Modifier modifier7 = modifier2;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierWeight$default5 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier7, z, mutableInteractionSource4, (Indication) null, z114, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierOnSizeChanged5 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default5, (Function1) objRememberedValue2);
                        Alignment center5 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, true);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                        Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM2748constructorimpl.getInserting()) {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationBarItemColors navigationBarItemColors10 = navigationBarItemColors5;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density5 = (Density) objConsume5;
                        jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density5.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density5.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                        Unit unit5 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final MappedInteractionSource mappedInteractionSource5 = (MappedInteractionSource) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposableLambda composableLambdaRememberComposableLambda19 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i1110) {
                                ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i1110 & 3) != 2, i1110 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2082182507, i1110, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource5, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda110 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors10), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function1116 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationBarItemLayout(composableLambdaRememberComposableLambda19, composableLambdaRememberComposableLambda110, composableLambdaRememberComposableLambda17, composableLambda, z112, function1116, (Function0) objRememberedValue5, composerStartRestartGroup, ((i119 >> 9) & 57344) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z112;
                        composer2 = composerStartRestartGroup;
                        navigationBarItemColors2 = navigationBarItemColors10;
                        z7 = z114;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier7;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z6 = z3;
                        navigationBarItemColors2 = navigationBarItemColors;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        z7 = z4;
                        function6 = function5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i1110 = i13;
                        z3 = z8;
                        i14 = i1110;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1117 = function5;
                            modifier2 = modifier2;
                            function7 = function1117;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function1118 = function5;
                            modifier2 = modifier2;
                            function7 = function1118;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i1111 = i13;
                        z3 = z8;
                        i14 = i1111;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1119 = function5;
                            modifier2 = modifier2;
                            function7 = function1119;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function11110 = function5;
                            modifier2 = modifier2;
                            function7 = function11110;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i1112 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z115 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda111 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z116 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function11111 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function11111;
                        ComposableLambda composableLambdaRememberComposableLambda112 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i1113) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i1113 & 3) != 2, i1113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i1113, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z116), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda112;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z117 = z9;
                    Modifier modifier8 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default6 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier8, z, mutableInteractionSource4, (Indication) null, z117, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged6 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default6, (Function1) objRememberedValue2);
                    Alignment center6 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors11 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity6 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density6 = (Density) objConsume6;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density6.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density6.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit6 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource6 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda113 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i1113) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i1113 & 3) != 2, i1113 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i1113, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource6, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda114 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors11), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function11112 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda113, composableLambdaRememberComposableLambda114, composableLambdaRememberComposableLambda111, composableLambda, z115, function11112, (Function0) objRememberedValue5, composerStartRestartGroup, ((i1112 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z115;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors11;
                    z7 = z117;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier8;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            function5 = function3;
            c = ' ';
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i1113 = i13;
                        z3 = z8;
                        i14 = i1113;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function11113 = function5;
                            modifier2 = modifier2;
                            function7 = function11113;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function11114 = function5;
                            modifier2 = modifier2;
                            function7 = function11114;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i1114 = i13;
                        z3 = z8;
                        i14 = i1114;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function11115 = function5;
                            modifier2 = modifier2;
                            function7 = function11115;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function11116 = function5;
                            modifier2 = modifier2;
                            function7 = function11116;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i1115 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z118 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda115 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z119 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function11117 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function11117;
                        ComposableLambda composableLambdaRememberComposableLambda116 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i1116) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i1116 & 3) != 2, i1116 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i1116, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z119), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11117, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda116;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z1110 = z9;
                    Modifier modifier9 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default7 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier9, z, mutableInteractionSource4, (Indication) null, z1110, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged7 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default7, (Function1) objRememberedValue2);
                    Alignment center7 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center7, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors12 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity7 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density7 = (Density) objConsume7;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density7.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density7.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit7 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource7 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda117 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i1116) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i1116 & 3) != 2, i1116 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i1116, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource7, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda118 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors12), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function11118 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda117, composableLambdaRememberComposableLambda118, composableLambdaRememberComposableLambda115, composableLambda, z118, function11118, (Function0) objRememberedValue5, composerStartRestartGroup, ((i1115 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z118;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors12;
                    z7 = z1110;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier9;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i1116 = i13;
                    z3 = z8;
                    i14 = i1116;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function11119 = function5;
                        modifier2 = modifier2;
                        function7 = function11119;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function111110 = function5;
                        modifier2 = modifier2;
                        function7 = function111110;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i1117 = i13;
                    z3 = z8;
                    i14 = i1117;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function111111 = function5;
                        modifier2 = modifier2;
                        function7 = function111111;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function111112 = function5;
                        modifier2 = modifier2;
                        function7 = function111112;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(-224963495);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-7257538);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                int i1118 = i14;
                navigationBarItemColors4 = navigationBarItemColors3;
                boolean z1111 = z3;
                ComposableLambda composableLambdaRememberComposableLambda119 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-224036658);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function7;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-224036657);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                    final boolean z1112 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function111113 = function7;
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function111113;
                    ComposableLambda composableLambdaRememberComposableLambda1110 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i1119) {
                            ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i1119 & 3) != 2, i1119 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802208206, i1119, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                            }
                            ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z1112), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111113, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m3460unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1110;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z1113 = z9;
                Modifier modifier10 = modifier2;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierWeight$default8 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier10, z, mutableInteractionSource4, (Indication) null, z1113, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged8 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default8, (Function1) objRememberedValue2);
                Alignment center8 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center8, true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationBarItemColors navigationBarItemColors13 = navigationBarItemColors5;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity8 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density8 = (Density) objConsume8;
                jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density8.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density8.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                Unit unit8 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MappedInteractionSource mappedInteractionSource8 = (MappedInteractionSource) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposableLambda composableLambdaRememberComposableLambda1111 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i1119) {
                        ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                        if (!composer3.shouldExecute((i1119 & 3) != 2, i1119 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2082182507, i1119, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource8, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda1112 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors13), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function111114 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationBarItemLayout(composableLambdaRememberComposableLambda1111, composableLambdaRememberComposableLambda1112, composableLambdaRememberComposableLambda119, composableLambda, z1111, function111114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i1118 >> 9) & 57344) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z1111;
                composer2 = composerStartRestartGroup;
                navigationBarItemColors2 = navigationBarItemColors13;
                z7 = z1113;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier10;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z3;
                navigationBarItemColors2 = navigationBarItemColors;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                z7 = z4;
                function6 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = Fields.RenderEffect;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                function5 = function3;
                if ((i & 1572864) == 0) {
                    c = ' ';
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 1048576;
                    } else {
                        i7 = Fields.BlendMode;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 100663296) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 536870912;
                        } else {
                            i11 = 268435456;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((i3 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i1119 = i13;
                            z3 = z8;
                            i14 = i1119;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function111115 = function5;
                                modifier2 = modifier2;
                                function7 = function111115;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function111116 = function5;
                                modifier2 = modifier2;
                                function7 = function111116;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z8 = true;
                            } else {
                                z8 = z3;
                            }
                            if ((i2 & 128) != 0) {
                                navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i13 = i12 & (-234881025);
                            } else {
                                navigationBarItemColorsColors = navigationBarItemColors;
                                i13 = i12;
                            }
                            int i11110 = i13;
                            z3 = z8;
                            i14 = i11110;
                            if (i10 != 0) {
                                Function2<? super Composer, ? super Integer, Unit> function111117 = function5;
                                modifier2 = modifier2;
                                function7 = function111117;
                                mutableInteractionSource = null;
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                            } else {
                                navigationBarItemColors3 = navigationBarItemColorsColors;
                                z9 = z4;
                                Function2<? super Composer, ? super Integer, Unit> function111118 = function5;
                                modifier2 = modifier2;
                                function7 = function111118;
                                mutableInteractionSource = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(-224963495);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-7257538);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        int i11111 = i14;
                        navigationBarItemColors4 = navigationBarItemColors3;
                        boolean z1114 = z3;
                        ComposableLambda composableLambdaRememberComposableLambda1113 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-224036658);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function7;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-224036657);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                            final boolean z1115 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function111119 = function7;
                            navigationBarItemColors5 = navigationBarItemColors4;
                            function8 = function111119;
                            ComposableLambda composableLambdaRememberComposableLambda1114 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11112) {
                                    ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i11112 & 3) != 2, i11112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802208206, i11112, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                    }
                                    ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z1115), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111119, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m3460unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda1114;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableIntState = (MutableIntState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z1116 = z9;
                        Modifier modifier11 = modifier2;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierWeight$default9 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier11, z, mutableInteractionSource4, (Indication) null, z1116, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierOnSizeChanged9 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default9, (Function1) objRememberedValue2);
                        Alignment center9 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center9, true);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                        Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM2748constructorimpl.getInserting()) {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationBarItemColors navigationBarItemColors14 = navigationBarItemColors5;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity9 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume9 = composerStartRestartGroup.consume(localDensity9);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density9 = (Density) objConsume9;
                        jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density9.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density9.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                        Unit unit9 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final MappedInteractionSource mappedInteractionSource9 = (MappedInteractionSource) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposableLambda composableLambdaRememberComposableLambda1115 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11112) {
                                ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i11112 & 3) != 2, i11112 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2082182507, i11112, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource9, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda1116 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors14), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        } else {
                            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function1111110 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationBarItemLayout(composableLambdaRememberComposableLambda1115, composableLambdaRememberComposableLambda1116, composableLambdaRememberComposableLambda1113, composableLambda, z1114, function1111110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11111 >> 9) & 57344) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z1114;
                        composer2 = composerStartRestartGroup;
                        navigationBarItemColors2 = navigationBarItemColors14;
                        z7 = z1116;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier11;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z6 = z3;
                        navigationBarItemColors2 = navigationBarItemColors;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        z7 = z4;
                        function6 = function5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i11112 = i13;
                        z3 = z8;
                        i14 = i11112;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1111111 = function5;
                            modifier2 = modifier2;
                            function7 = function1111111;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function1111112 = function5;
                            modifier2 = modifier2;
                            function7 = function1111112;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i11113 = i13;
                        z3 = z8;
                        i14 = i11113;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1111113 = function5;
                            modifier2 = modifier2;
                            function7 = function1111113;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function1111114 = function5;
                            modifier2 = modifier2;
                            function7 = function1111114;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i11114 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z1117 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda1117 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z1118 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1111115 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function1111115;
                        ComposableLambda composableLambdaRememberComposableLambda1118 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11115) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i11115 & 3) != 2, i11115 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i11115, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z1118), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111115, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda1118;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z1119 = z9;
                    Modifier modifier12 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default10 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier12, z, mutableInteractionSource4, (Indication) null, z1119, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged10 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default10, (Function1) objRememberedValue2);
                    Alignment center10 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(center10, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors15 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity10 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume10 = composerStartRestartGroup.consume(localDensity10);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density10 = (Density) objConsume10;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density10.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density10.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit10 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource10 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda1119 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11115) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i11115 & 3) != 2, i11115 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i11115, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource10, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda11110 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors15), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function1111116 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda1119, composableLambdaRememberComposableLambda11110, composableLambdaRememberComposableLambda1117, composableLambda, z1117, function1111116, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11114 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z1117;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors15;
                    z7 = z1119;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier12;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            function5 = function3;
            c = ' ';
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i11115 = i13;
                        z3 = z8;
                        i14 = i11115;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1111117 = function5;
                            modifier2 = modifier2;
                            function7 = function1111117;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function1111118 = function5;
                            modifier2 = modifier2;
                            function7 = function1111118;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i11116 = i13;
                        z3 = z8;
                        i14 = i11116;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function1111119 = function5;
                            modifier2 = modifier2;
                            function7 = function1111119;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function11111110 = function5;
                            modifier2 = modifier2;
                            function7 = function11111110;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i11117 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z11110 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda11111 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z11111 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function11111111;
                        ComposableLambda composableLambdaRememberComposableLambda11112 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11118) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i11118 & 3) != 2, i11118 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i11118, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z11111), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111111, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda11112;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z11112 = z9;
                    Modifier modifier13 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default11 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier13, z, mutableInteractionSource4, (Indication) null, z11112, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged11 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default11, (Function1) objRememberedValue2);
                    Alignment center11 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center11, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors16 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity11 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11 = composerStartRestartGroup.consume(localDensity11);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density11 = (Density) objConsume11;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density11.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density11.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit11 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource11 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda11113 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11118) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i11118 & 3) != 2, i11118 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i11118, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource11, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda11114 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors16), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function11111112 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda11113, composableLambdaRememberComposableLambda11114, composableLambdaRememberComposableLambda11111, composableLambda, z11110, function11111112, (Function0) objRememberedValue5, composerStartRestartGroup, ((i11117 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z11110;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors16;
                    z7 = z11112;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier13;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i11118 = i13;
                    z3 = z8;
                    i14 = i11118;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function11111113 = function5;
                        modifier2 = modifier2;
                        function7 = function11111113;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function11111114 = function5;
                        modifier2 = modifier2;
                        function7 = function11111114;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i11119 = i13;
                    z3 = z8;
                    i14 = i11119;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function11111115 = function5;
                        modifier2 = modifier2;
                        function7 = function11111115;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function11111116 = function5;
                        modifier2 = modifier2;
                        function7 = function11111116;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(-224963495);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-7257538);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                int i111110 = i14;
                navigationBarItemColors4 = navigationBarItemColors3;
                boolean z11113 = z3;
                ComposableLambda composableLambdaRememberComposableLambda11115 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-224036658);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function7;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-224036657);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                    final boolean z11114 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function11111117 = function7;
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function11111117;
                    ComposableLambda composableLambdaRememberComposableLambda11116 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i111111) {
                            ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i111111 & 3) != 2, i111111 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802208206, i111111, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                            }
                            ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z11114), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111117, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m3460unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda11116;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z11115 = z9;
                Modifier modifier14 = modifier2;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierWeight$default12 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier14, z, mutableInteractionSource4, (Indication) null, z11115, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged12 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default12, (Function1) objRememberedValue2);
                Alignment center12 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center12, true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationBarItemColors navigationBarItemColors17 = navigationBarItemColors5;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity12 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localDensity12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density12 = (Density) objConsume12;
                jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density12.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density12.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                Unit unit12 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MappedInteractionSource mappedInteractionSource12 = (MappedInteractionSource) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposableLambda composableLambdaRememberComposableLambda11117 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i111111) {
                        ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                        if (!composer3.shouldExecute((i111111 & 3) != 2, i111111 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2082182507, i111111, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource12, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda11118 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors17), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function11111118 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationBarItemLayout(composableLambdaRememberComposableLambda11117, composableLambdaRememberComposableLambda11118, composableLambdaRememberComposableLambda11115, composableLambda, z11113, function11111118, (Function0) objRememberedValue5, composerStartRestartGroup, ((i111110 >> 9) & 57344) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z11113;
                composer2 = composerStartRestartGroup;
                navigationBarItemColors2 = navigationBarItemColors17;
                z7 = z11115;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier14;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z3;
                navigationBarItemColors2 = navigationBarItemColors;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                z7 = z4;
                function6 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z4 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            function5 = function3;
            if ((i & 1572864) == 0) {
                c = ' ';
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 1048576;
                } else {
                    i7 = Fields.BlendMode;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i & 100663296) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((i3 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i111111 = i13;
                        z3 = z8;
                        i14 = i111111;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function11111119 = function5;
                            modifier2 = modifier2;
                            function7 = function11111119;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function111111110 = function5;
                            modifier2 = modifier2;
                            function7 = function111111110;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z8 = true;
                        } else {
                            z8 = z3;
                        }
                        if ((i2 & 128) != 0) {
                            navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i13 = i12 & (-234881025);
                        } else {
                            navigationBarItemColorsColors = navigationBarItemColors;
                            i13 = i12;
                        }
                        int i111112 = i13;
                        z3 = z8;
                        i14 = i111112;
                        if (i10 != 0) {
                            Function2<? super Composer, ? super Integer, Unit> function111111111 = function5;
                            modifier2 = modifier2;
                            function7 = function111111111;
                            mutableInteractionSource = null;
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                        } else {
                            navigationBarItemColors3 = navigationBarItemColorsColors;
                            z9 = z4;
                            Function2<? super Composer, ? super Integer, Unit> function111111112 = function5;
                            modifier2 = modifier2;
                            function7 = function111111112;
                            mutableInteractionSource = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(-224963495);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-7257538);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    int i111113 = i14;
                    navigationBarItemColors4 = navigationBarItemColors3;
                    boolean z11116 = z3;
                    ComposableLambda composableLambdaRememberComposableLambda11119 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-224036658);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function7;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224036657);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                        final boolean z11117 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function111111113 = function7;
                        navigationBarItemColors5 = navigationBarItemColors4;
                        function8 = function111111113;
                        ComposableLambda composableLambdaRememberComposableLambda111110 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i111114) {
                                ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                                if (!composer3.shouldExecute((i111114 & 3) != 2, i111114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802208206, i111114, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                                }
                                ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z11117), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111111113, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m3460unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111110;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z11118 = z9;
                    Modifier modifier15 = modifier2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierWeight$default13 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier15, z, mutableInteractionSource4, (Indication) null, z11118, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged13 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default13, (Function1) objRememberedValue2);
                    Alignment center13 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(center13, true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationBarItemColors navigationBarItemColors18 = navigationBarItemColors5;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity13 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume13 = composerStartRestartGroup.consume(localDensity13);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density13 = (Density) objConsume13;
                    jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density13.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density13.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                    Unit unit13 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MappedInteractionSource mappedInteractionSource13 = (MappedInteractionSource) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposableLambda composableLambdaRememberComposableLambda111111 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i111114) {
                            ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i111114 & 3) != 2, i111114 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2082182507, i111114, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource13, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda111112 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors18), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function111111114 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationBarItemLayout(composableLambdaRememberComposableLambda111111, composableLambdaRememberComposableLambda111112, composableLambdaRememberComposableLambda11119, composableLambda, z11116, function111111114, (Function0) objRememberedValue5, composerStartRestartGroup, ((i111113 >> 9) & 57344) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z11116;
                    composer2 = composerStartRestartGroup;
                    navigationBarItemColors2 = navigationBarItemColors18;
                    z7 = z11118;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier15;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z3;
                    navigationBarItemColors2 = navigationBarItemColors;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    z7 = z4;
                    function6 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i111114 = i13;
                    z3 = z8;
                    i14 = i111114;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function111111115 = function5;
                        modifier2 = modifier2;
                        function7 = function111111115;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function111111116 = function5;
                        modifier2 = modifier2;
                        function7 = function111111116;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i111115 = i13;
                    z3 = z8;
                    i14 = i111115;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function111111117 = function5;
                        modifier2 = modifier2;
                        function7 = function111111117;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function111111118 = function5;
                        modifier2 = modifier2;
                        function7 = function111111118;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(-224963495);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-7257538);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                int i111116 = i14;
                navigationBarItemColors4 = navigationBarItemColors3;
                boolean z11119 = z3;
                ComposableLambda composableLambdaRememberComposableLambda111113 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-224036658);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function7;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-224036657);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                    final boolean z111110 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function111111119 = function7;
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function111111119;
                    ComposableLambda composableLambdaRememberComposableLambda111114 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i111117) {
                            ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i111117 & 3) != 2, i111117 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802208206, i111117, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                            }
                            ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z111110), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111111119, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m3460unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda111114;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z111111 = z9;
                Modifier modifier16 = modifier2;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierWeight$default14 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier16, z, mutableInteractionSource4, (Indication) null, z111111, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged14 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default14, (Function1) objRememberedValue2);
                Alignment center14 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(center14, true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationBarItemColors navigationBarItemColors19 = navigationBarItemColors5;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity14 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume14 = composerStartRestartGroup.consume(localDensity14);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density14 = (Density) objConsume14;
                jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density14.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density14.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                Unit unit14 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MappedInteractionSource mappedInteractionSource14 = (MappedInteractionSource) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposableLambda composableLambdaRememberComposableLambda111115 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i111117) {
                        ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                        if (!composer3.shouldExecute((i111117 & 3) != 2, i111117 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2082182507, i111117, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource14, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda111116 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors19), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function1111111110 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationBarItemLayout(composableLambdaRememberComposableLambda111115, composableLambdaRememberComposableLambda111116, composableLambdaRememberComposableLambda111113, composableLambda, z11119, function1111111110, (Function0) objRememberedValue5, composerStartRestartGroup, ((i111116 >> 9) & 57344) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z11119;
                composer2 = composerStartRestartGroup;
                navigationBarItemColors2 = navigationBarItemColors19;
                z7 = z111111;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier16;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z3;
                navigationBarItemColors2 = navigationBarItemColors;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                z7 = z4;
                function6 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function5 = function3;
        c = ' ';
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((i & 100663296) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationBarItemColors)) ? 33554432 : 67108864;
        }
        i10 = i2 & 256;
        if (i10 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i3 |= i11;
            }
            i12 = i3;
            if ((i3 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i111117 = i13;
                    z3 = z8;
                    i14 = i111117;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function1111111111 = function5;
                        modifier2 = modifier2;
                        function7 = function1111111111;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function1111111112 = function5;
                        modifier2 = modifier2;
                        function7 = function1111111112;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if ((i2 & 128) != 0) {
                        navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i13 = i12 & (-234881025);
                    } else {
                        navigationBarItemColorsColors = navigationBarItemColors;
                        i13 = i12;
                    }
                    int i111118 = i13;
                    z3 = z8;
                    i14 = i111118;
                    if (i10 != 0) {
                        Function2<? super Composer, ? super Integer, Unit> function1111111113 = function5;
                        modifier2 = modifier2;
                        function7 = function1111111113;
                        mutableInteractionSource = null;
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                    } else {
                        navigationBarItemColors3 = navigationBarItemColorsColors;
                        z9 = z4;
                        Function2<? super Composer, ? super Integer, Unit> function1111111114 = function5;
                        modifier2 = modifier2;
                        function7 = function1111111114;
                        mutableInteractionSource = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(-224963495);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-7257538);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                int i111119 = i14;
                navigationBarItemColors4 = navigationBarItemColors3;
                boolean z111112 = z3;
                ComposableLambda composableLambdaRememberComposableLambda111117 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-224036658);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function7;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-224036657);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                    final boolean z111113 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111115 = function7;
                    navigationBarItemColors5 = navigationBarItemColors4;
                    function8 = function1111111115;
                    ComposableLambda composableLambdaRememberComposableLambda111118 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i1111110) {
                            ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                            if (!composer3.shouldExecute((i1111110 & 3) != 2, i1111110 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(802208206, i1111110, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                            }
                            ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z111113), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111111115, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m3460unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda111118;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z111114 = z9;
                Modifier modifier17 = modifier2;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierWeight$default15 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier17, z, mutableInteractionSource4, (Indication) null, z111114, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged15 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default15, (Function1) objRememberedValue2);
                Alignment center15 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center15, true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged15);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationBarItemColors navigationBarItemColors110 = navigationBarItemColors5;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity15 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume15 = composerStartRestartGroup.consume(localDensity15);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density15 = (Density) objConsume15;
                jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density15.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density15.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
                Unit unit15 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MappedInteractionSource mappedInteractionSource15 = (MappedInteractionSource) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposableLambda composableLambdaRememberComposableLambda111119 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i1111110) {
                        ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                        if (!composer3.shouldExecute((i1111110 & 3) != 2, i1111110 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2082182507, i1111110, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource15, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda1111110 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors110), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function1111111116 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationBarItemLayout(composableLambdaRememberComposableLambda111119, composableLambdaRememberComposableLambda1111110, composableLambdaRememberComposableLambda111117, composableLambda, z111112, function1111111116, (Function0) objRememberedValue5, composerStartRestartGroup, ((i111119 >> 9) & 57344) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z111112;
                composer2 = composerStartRestartGroup;
                navigationBarItemColors2 = navigationBarItemColors110;
                z7 = z111114;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier17;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z3;
                navigationBarItemColors2 = navigationBarItemColors;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                z7 = z4;
                function6 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 805306368;
        i12 = i3;
        if ((i3 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i12 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "203@9226L8");
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if ((i2 & 128) != 0) {
                    navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i13 = i12 & (-234881025);
                } else {
                    navigationBarItemColorsColors = navigationBarItemColors;
                    i13 = i12;
                }
                int i1111110 = i13;
                z3 = z8;
                i14 = i1111110;
                if (i10 != 0) {
                    Function2<? super Composer, ? super Integer, Unit> function1111111117 = function5;
                    modifier2 = modifier2;
                    function7 = function1111111117;
                    mutableInteractionSource = null;
                    navigationBarItemColors3 = navigationBarItemColorsColors;
                    z9 = z4;
                } else {
                    navigationBarItemColors3 = navigationBarItemColorsColors;
                    z9 = z4;
                    Function2<? super Composer, ? super Integer, Unit> function1111111118 = function5;
                    modifier2 = modifier2;
                    function7 = function1111111118;
                    mutableInteractionSource = mutableInteractionSource;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if ((i2 & 128) != 0) {
                    navigationBarItemColorsColors = NavigationBarItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i13 = i12 & (-234881025);
                } else {
                    navigationBarItemColorsColors = navigationBarItemColors;
                    i13 = i12;
                }
                int i1111111 = i13;
                z3 = z8;
                i14 = i1111111;
                if (i10 != 0) {
                    Function2<? super Composer, ? super Integer, Unit> function1111111119 = function5;
                    modifier2 = modifier2;
                    function7 = function1111111119;
                    mutableInteractionSource = null;
                    navigationBarItemColors3 = navigationBarItemColorsColors;
                    z9 = z4;
                } else {
                    navigationBarItemColors3 = navigationBarItemColorsColors;
                    z9 = z4;
                    Function2<? super Composer, ? super Integer, Unit> function11111111110 = function5;
                    modifier2 = modifier2;
                    function7 = function11111111110;
                    mutableInteractionSource = mutableInteractionSource;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974293026, i14, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
            }
            if (mutableInteractionSource == null) {
                composerStartRestartGroup.startReplaceGroup(-224963495);
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9378L39");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7256887, "CC(remember):NavigationBar.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
            } else {
                composerStartRestartGroup.startReplaceGroup(-7257538);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource3 = mutableInteractionSource;
            }
            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
            int i1111112 = i14;
            navigationBarItemColors4 = navigationBarItemColors3;
            boolean z111115 = z3;
            ComposableLambda composableLambdaRememberComposableLambda1111111 = ComposableLambdaKt.rememberComposableLambda(-876637252, true, new NavigationBarKt$NavigationBarItem$styledIcon$1(navigationBarItemColors4, z, z9, finiteAnimationSpecValue, function7, z3, function4), composerStartRestartGroup, 54);
            if (function7 == null) {
                composerStartRestartGroup.startReplaceGroup(-224036658);
                composerStartRestartGroup.endReplaceGroup();
                navigationBarItemColors5 = navigationBarItemColors4;
                function8 = function7;
                composableLambda = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(-224036657);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*226@10326L521");
                final boolean z111116 = z9;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111 = function7;
                navigationBarItemColors5 = navigationBarItemColors4;
                function8 = function11111111111;
                ComposableLambda composableLambdaRememberComposableLambda1111112 = ComposableLambdaKt.rememberComposableLambda(802208206, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i1111113) {
                        ComposerKt.sourceInformation(composer3, "C227@10390L5,229@10449L198,233@10664L169:NavigationBar.kt#uh7d8r");
                        if (!composer3.shouldExecute((i1111113 & 3) != 2, i1111113 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802208206, i1111113, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
                        }
                        ProvideContentColorTextStyleKt.m1713ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.animateColorAsState-euL9pac(navigationBarItemColors4.m778textColorWaAFU9c$material3(z, z111116), finiteAnimationSpecValue, (String) null, (Function1) null, composer3, 0, 12)), TypographyKt.getValue(NavigationBarTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111111111, composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    private static final long invoke$lambda$0(State<Color> state) {
                        return state.getValue().m3460unboximpl();
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda1111112;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7208829, "CC(remember):NavigationBar.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableIntState = (MutableIntState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z111117 = z9;
            Modifier modifier18 = modifier2;
            mutableInteractionSource4 = mutableInteractionSource3;
            Modifier modifierWeight$default16 = RowScope.weight$default(rowScope, SizeKt.defaultMinSize-VpY3zN4$default(SelectableKt.selectable-O2vRcR0(modifier18, z, mutableInteractionSource4, (Indication) null, z111117, Role.m5480boximpl(Role.INSTANCE.m5494getTabo7Vup1c()), function1), 0.0f, NavigationBarHeight, 1, (Object) null), 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7194694, "CC(remember):NavigationBar.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return NavigationBarKt.NavigationBarItem$lambda$8$lambda$7(mutableIntState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierOnSizeChanged16 = OnRemeasuredModifierKt.onSizeChanged(modifierWeight$default16, (Function1) objRememberedValue2);
            Alignment center16 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center16, true);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
            Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM2748constructorimpl.getInserting()) {
                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1565191211, "C263@11734L7,260@11504L252,269@12046L7,266@11819L249,275@12351L7,281@12645L128,288@12988L273,296@13310L404,313@13979L32,314@14049L31,307@13724L367:NavigationBar.kt#uh7d8r");
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            NavigationBarItemColors navigationBarItemColors111 = navigationBarItemColors5;
            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 0, 28);
            ProvidableCompositionLocal<Density> localDensity16 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume16 = composerStartRestartGroup.consume(localDensity16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density16 = (Density) objConsume16;
            jM3198constructorimpl = Offset.m3198constructorimpl((((long) Float.floatToRawIntBits((NavigationBarItem$lambda$5(mutableIntState) - density16.mo4846roundToPx0680j_4(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM())) / 2)) << c) | (4294967295L & ((long) Float.floatToRawIntBits(density16.mo4852toPx0680j_4(IndicatorVerticalOffset)))));
            Unit unit16 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196471708, "CC(remember):NavigationBar.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM3198constructorimpl);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new MappedInteractionSource((InteractionSource) mutableInteractionSource4, jM3198constructorimpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MappedInteractionSource mappedInteractionSource16 = (MappedInteractionSource) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposableLambda composableLambdaRememberComposableLambda1111113 = ComposableLambdaKt.rememberComposableLambda(-2082182507, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i1111113) {
                    ComposerKt.sourceInformation(composer3, "C291@13152L5,289@13006L241:NavigationBar.kt#uh7d8r");
                    if (!composer3.shouldExecute((i1111113 & 3) != 2, i1111113 & 1)) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2082182507, i1111113, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
                    }
                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.getValue(NavigationBarTokens.INSTANCE.getItemActiveIndicatorShape(), composer3, 6)), mappedInteractionSource16, RippleKt.m960rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda1111114 = ComposableLambdaKt.rememberComposableLambda(-799524251, true, new NavigationBarKt$NavigationBarItem$2$indicator$1(stateAnimateFloatAsState, navigationBarItemColors111), composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196514300, "CC(remember):NavigationBar.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$12$lambda$11(stateAnimateFloatAsState));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function0 function11111111112 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1196516539, "CC(remember):NavigationBar.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return Float.valueOf(NavigationBarKt.NavigationBarItem$lambda$15$lambda$14$lambda$13(stateAnimateFloatAsState2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NavigationBarItemLayout(composableLambdaRememberComposableLambda1111113, composableLambdaRememberComposableLambda1111114, composableLambdaRememberComposableLambda1111111, composableLambda, z111115, function11111111112, (Function0) objRememberedValue5, composerStartRestartGroup, ((i1111112 >> 9) & 57344) | 438);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z111115;
            composer2 = composerStartRestartGroup;
            navigationBarItemColors2 = navigationBarItemColors111;
            z7 = z111117;
            mutableInteractionSource2 = mutableInteractionSource;
            modifier2 = modifier18;
            function6 = function8;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z6 = z3;
            navigationBarItemColors2 = navigationBarItemColors;
            mutableInteractionSource2 = mutableInteractionSource;
            composer2 = composerStartRestartGroup;
            z7 = z4;
            function6 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationBarKt.NavigationBarItem$lambda$16(rowScope, z, function0, function2, modifier2, z7, function6, z6, navigationBarItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int NavigationBarItem$lambda$5(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarItem$lambda$8$lambda$7(MutableIntState mutableIntState, IntSize intSize) {
        mutableIntState.setIntValue((int) (intSize.m6492unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float NavigationBarItem$lambda$15$lambda$12$lambda$11(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float NavigationBarItem$lambda$15$lambda$14$lambda$13(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final void NavigationBarItemLayout(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final boolean z, final Function0<Float> function0, final Function0<Float> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1019541078);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationBarItemLayout)N(indicatorRipple,indicator,icon,label,alwaysShowLabel,alphaAnimationProgress,sizeAnimationProgress)572@25349L1844,554@24828L2365:NavigationBar.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? Fields.Clip : Fields.Shape;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? Fields.RenderEffect : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : Fields.BlendMode;
        }
        if (!composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1019541078, i2, -1, "androidx.compose.material3.NavigationBarItemLayout (NavigationBar.kt:553)");
            }
            Modifier modifierBadgeBounds = BadgeKt.badgeBounds(Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -526403586, "CC(remember):NavigationBar.kt#9igjgp");
            int i3 = 57344 & i2;
            boolean z2 = ((3670016 & i2) == 1048576) | ((i2 & 7168) == 2048) | (i3 == 16384);
            MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) throws KotlinNothingValueException {
                        Placeable placeableMo4897measureBRTryo0;
                        Measurable measurable;
                        float fCoerceAtLeast = RangesKt.coerceAtLeast(((Number) function1.invoke()).floatValue(), 0.0f);
                        long jM6260copyZbe2FdA$default = Constraints.m6260copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        List<? extends Measurable> list2 = list;
                        int size = list2.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            Measurable measurable2 = list.get(i4);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "icon")) {
                                Placeable placeableMo4897measureBRTryo1 = measurable2.mo4897measureBRTryo0(jM6260copyZbe2FdA$default);
                                float f = 2;
                                int width = placeableMo4897measureBRTryo1.getWidth() + measureScope.mo4846roundToPx0680j_4(Dp.m6317constructorimpl(NavigationBarKt.IndicatorHorizontalPadding * f));
                                int iRoundToInt = MathKt.roundToInt(width * fCoerceAtLeast);
                                int height = placeableMo4897measureBRTryo1.getHeight() + measureScope.mo4846roundToPx0680j_4(Dp.m6317constructorimpl(NavigationBarKt.getIndicatorVerticalPadding() * f));
                                int size2 = list2.size();
                                for (int i5 = 0; i5 < size2; i5++) {
                                    Measurable measurable3 = list.get(i5);
                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "indicatorRipple")) {
                                        Placeable placeableMo4897measureBRTryo2 = measurable3.mo4897measureBRTryo0(Constraints.INSTANCE.m6280fixedJhjzzOo(width, height));
                                        int size3 = list2.size();
                                        int i6 = 0;
                                        while (true) {
                                            placeableMo4897measureBRTryo0 = null;
                                            if (i6 >= size3) {
                                                measurable = null;
                                                break;
                                            }
                                            measurable = list.get(i6);
                                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "indicator")) {
                                                break;
                                            }
                                            i6++;
                                        }
                                        Measurable measurable4 = measurable;
                                        Placeable placeableMo4897measureBRTryo3 = measurable4 != null ? measurable4.mo4897measureBRTryo0(Constraints.INSTANCE.m6280fixedJhjzzOo(iRoundToInt, height)) : null;
                                        if (function5 != null) {
                                            int size4 = list2.size();
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < size4) {
                                                    Measurable measurable5 = list.get(i7);
                                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable5), "label")) {
                                                        placeableMo4897measureBRTryo0 = measurable5.mo4897measureBRTryo0(jM6260copyZbe2FdA$default);
                                                        break;
                                                    }
                                                    i7++;
                                                } else {
                                                    ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                                                    throw new KotlinNothingValueException();
                                                }
                                            }
                                        }
                                        if (function5 == null) {
                                            return NavigationBarKt.m787placeIconX9ElhV4(measureScope, placeableMo4897measureBRTryo1, placeableMo4897measureBRTryo2, placeableMo4897measureBRTryo3, j);
                                        }
                                        Intrinsics.checkNotNull(placeableMo4897measureBRTryo0);
                                        return NavigationBarKt.m788placeLabelAndIconzUg2_y0(measureScope, placeableMo4897measureBRTryo0, placeableMo4897measureBRTryo1, placeableMo4897measureBRTryo2, placeableMo4897measureBRTryo3, j, z, fCoerceAtLeast);
                                    }
                                }
                                ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                                throw new KotlinNothingValueException();
                            }
                        }
                        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBadgeBounds);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
            Updater.m2755setimpl(composerM2748constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM2748constructorimpl.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -660603938, "C557@24911L17,558@24941L11,560@24966L50:NavigationBar.kt#uh7d8r");
            function2.invoke(composerStartRestartGroup, Integer.valueOf(i4 & 14));
            function3.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 3) & 14));
            Modifier modifierLayoutId = LayoutIdKt.layoutId(Modifier.INSTANCE, IconLayoutIdTag);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLayoutId);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composerStartRestartGroup);
            Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1252746358, "C560@25008L6:NavigationBar.kt#uh7d8r");
            function4.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 6) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (function5 != null) {
                composerStartRestartGroup.startReplaceGroup(-660471321);
                ComposerKt.sourceInformation(composerStartRestartGroup, "564@25142L109,563@25067L250");
                Modifier modifierLayoutId2 = LayoutIdKt.layoutId(Modifier.INSTANCE, LabelLayoutIdTag);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1641265262, "CC(remember):NavigationBar.kt#9igjgp");
                boolean z3 = (i3 == 16384) | ((i4 & 458752) == 131072);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj) {
                            return NavigationBarKt.NavigationBarItemLayout$lambda$22$lambda$20$lambda$19(z, function0, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId2, (Function1) objRememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierGraphicsLayer);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2748constructorimpl3 = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM2748constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM2748constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM2748constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m2755setimpl(composerM2748constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 874979034, "C568@25292L7:NavigationBar.kt#uh7d8r");
                function5.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 9) & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-660200319);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationBarKt.NavigationBarItemLayout$lambda$23(function2, function3, function4, function5, z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationBarItemLayout$lambda$22$lambda$20$lambda$19(boolean z, Function0 function0, GraphicsLayerScope graphicsLayerScope) {
        graphicsLayerScope.setAlpha(z ? 1.0f : ((Number) function0.invoke()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeIcon-X9ElhV4, reason: not valid java name */
    public static final MeasureResult m787placeIconX9ElhV4(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, long j) {
        int iM6270getMaxWidthimpl;
        if (Constraints.m6270getMaxWidthimpl(j) == Integer.MAX_VALUE) {
            iM6270getMaxWidthimpl = placeable.getWidth() + (measureScope.mo4846roundToPx0680j_4(NavigationBarItemToIconMinimumPadding) * 2);
        } else {
            iM6270getMaxWidthimpl = Constraints.m6270getMaxWidthimpl(j);
        }
        final int i = iM6270getMaxWidthimpl;
        final int iM6286constrainHeightK40F9xA = ConstraintsKt.m6286constrainHeightK40F9xA(j, measureScope.mo4846roundToPx0680j_4(NavigationBarHeight));
        final int width = (i - placeable.getWidth()) / 2;
        final int height = (iM6286constrainHeightK40F9xA - placeable.getHeight()) / 2;
        final int width2 = (i - placeable2.getWidth()) / 2;
        final int height2 = (iM6286constrainHeightK40F9xA - placeable2.getHeight()) / 2;
        return MeasureScope.layout$default(measureScope, i, iM6286constrainHeightK40F9xA, null, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return NavigationBarKt.placeIcon_X9ElhV4$lambda$25(placeable3, placeable, width, height, placeable2, width2, height2, i, iM6286constrainHeightK40F9xA, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit placeIcon_X9ElhV4$lambda$25(Placeable placeable, Placeable placeable2, int i, int i2, Placeable placeable3, int i3, int i4, int i5, int i6, Placeable.PlacementScope placementScope) {
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (i5 - placeable.getWidth()) / 2, (i6 - placeable.getHeight()) / 2, 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i, i2, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i3, i4, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeLabelAndIcon-zUg2_y0, reason: not valid java name */
    public static final MeasureResult m788placeLabelAndIconzUg2_y0(final MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j, final boolean z, final float f) {
        int iM6270getMaxWidthimpl;
        float height = placeable2.getHeight();
        float f2 = IndicatorVerticalPadding;
        float f3 = height + measureScope.mo4852toPx0680j_4(f2);
        float f4 = NavigationBarIndicatorToLabelPadding;
        float f5 = f3 + measureScope.mo4852toPx0680j_4(f4) + placeable.getHeight();
        float f6 = 2;
        final float fCoerceAtLeast = RangesKt.coerceAtLeast((Constraints.m6271getMinHeightimpl(j) - f5) / f6, measureScope.mo4852toPx0680j_4(f2));
        float f7 = f5 + (fCoerceAtLeast * f6);
        final float height2 = ((z ? fCoerceAtLeast : (f7 - placeable2.getHeight()) / f6) - fCoerceAtLeast) * (1 - f);
        final float height3 = placeable2.getHeight() + fCoerceAtLeast + measureScope.mo4852toPx0680j_4(f2) + measureScope.mo4852toPx0680j_4(f4);
        if (Constraints.m6270getMaxWidthimpl(j) == Integer.MAX_VALUE) {
            iM6270getMaxWidthimpl = placeable2.getWidth() + (measureScope.mo4846roundToPx0680j_4(NavigationBarItemToIconMinimumPadding) * 2);
        } else {
            iM6270getMaxWidthimpl = Constraints.m6270getMaxWidthimpl(j);
        }
        final int i = iM6270getMaxWidthimpl;
        final int width = (i - placeable.getWidth()) / 2;
        final int width2 = (i - placeable2.getWidth()) / 2;
        final int width3 = (i - placeable3.getWidth()) / 2;
        final float f8 = fCoerceAtLeast - measureScope.mo4852toPx0680j_4(f2);
        return MeasureScope.layout$default(measureScope, i, MathKt.roundToInt(f7), null, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return NavigationBarKt.placeLabelAndIcon_zUg2_y0$lambda$27(placeable4, z, f, placeable, width, height3, height2, placeable2, width2, fCoerceAtLeast, placeable3, width3, f8, i, measureScope, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit placeLabelAndIcon_zUg2_y0$lambda$27(Placeable placeable, boolean z, float f, Placeable placeable2, int i, float f2, float f3, Placeable placeable3, int i2, float f4, Placeable placeable4, int i3, float f5, int i4, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (i4 - placeable.getWidth()) / 2, MathKt.roundToInt((f4 - measureScope.mo4846roundToPx0680j_4(IndicatorVerticalPadding)) + f3), 0.0f, 4, null);
        }
        if (z || f != 0.0f) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i, MathKt.roundToInt(f2 + f3), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i2, MathKt.roundToInt(f4 + f3), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i3, MathKt.roundToInt(f5 + f3), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    static {
        float f = 2;
        IndicatorHorizontalPadding = Dp.m6317constructorimpl(Dp.m6317constructorimpl(NavigationBarVerticalItemTokens.INSTANCE.m2256getActiveIndicatorWidthD9Ej5fM() - NavigationBarVerticalItemTokens.INSTANCE.m2258getIconSizeD9Ej5fM()) / f);
        IndicatorVerticalPadding = Dp.m6317constructorimpl(Dp.m6317constructorimpl(NavigationBarVerticalItemTokens.INSTANCE.m2255getActiveIndicatorHeightD9Ej5fM() - NavigationBarVerticalItemTokens.INSTANCE.m2258getIconSizeD9Ej5fM()) / f);
    }

    public static final float getNavigationBarItemHorizontalPadding() {
        return NavigationBarItemHorizontalPadding;
    }

    public static final float getNavigationBarIndicatorToLabelPadding() {
        return NavigationBarIndicatorToLabelPadding;
    }

    public static final float getIndicatorVerticalPadding() {
        return IndicatorVerticalPadding;
    }

    public static final float getNavigationBarItemToIconMinimumPadding() {
        return NavigationBarItemToIconMinimumPadding;
    }

    public static final ProvidableCompositionLocal<NavigationBarOverride> getLocalNavigationBarOverride() {
        return LocalNavigationBarOverride;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationBarOverride LocalNavigationBarOverride$lambda$28() {
        return DefaultNavigationBarOverride.INSTANCE;
    }
}
