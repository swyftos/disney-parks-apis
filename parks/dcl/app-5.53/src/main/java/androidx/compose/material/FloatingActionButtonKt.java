package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001al\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a~\u0010\u0016\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Landroidx/compose/material/FloatingActionButtonElevation;", "elevation", "content", "FloatingActionButton-bogVsAg", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FloatingActionButton", "text", "icon", "ExtendedFloatingActionButton-wqdebIU", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material/FloatingActionButtonElevation;Landroidx/compose/runtime/Composer;II)V", "ExtendedFloatingActionButton", "Landroidx/compose/ui/unit/Dp;", "FabSize", "F", "ExtendedFabSize", "ExtendedFabIconPadding", "ExtendedFabTextPadding", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,398:1\n1247#2,6:399\n149#3:405\n149#3:406\n149#3:407\n149#3:408\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n*L\n93#1:399,6\n394#1:405\n395#1:406\n396#1:407\n397#1:408\n*E\n"})
public final class FloatingActionButtonKt {
    private static final float FabSize = Dp.m2752constructorimpl(56);
    private static final float ExtendedFabSize = Dp.m2752constructorimpl(48);
    private static final float ExtendedFabIconPadding = Dp.m2752constructorimpl(12);
    private static final float ExtendedFabTextPadding = Dp.m2752constructorimpl(20);

    /* JADX WARN: Code duplicated, block: B:112:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:127:0x017d  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:144:0x0249  */
    /* JADX WARN: Code duplicated, block: B:147:0x0259  */
    /* JADX WARN: Code duplicated, block: B:150:0x026c  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX INFO: renamed from: FloatingActionButton-bogVsAg, reason: not valid java name */
    public static final void m790FloatingActionButtonbogVsAg(final Function0<Unit> function0, Modifier modifier, MutableInteractionSource mutableInteractionSource, Shape shape, long j, long j2, FloatingActionButtonElevation floatingActionButtonElevation, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        int i4;
        MutableInteractionSource mutableInteractionSource2;
        int i5;
        Shape shape2;
        long j3;
        final long jM745contentColorForek8zF_U;
        int i6;
        boolean z;
        Composer composer2;
        final MutableInteractionSource mutableInteractionSource3;
        final Shape shape3;
        final long j4;
        final long j5;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        final Modifier modifier2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
        Shape shapeCopy;
        long jM729getSecondary0d7_KjU;
        Composer composer3;
        FloatingActionButtonElevation floatingActionButtonElevationM786elevationxZ9QkE;
        Shape shape4;
        long j6;
        boolean z2;
        int i7;
        MutableInteractionSource mutableInteractionSource4;
        Object objRememberedValue;
        int i8;
        Composer composerStartRestartGroup = composer.startRestartGroup(1028985328);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i & 6) == 0) {
                i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i5 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        shape2 = shape;
                        int i10 = composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                        i3 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        j3 = j;
                        int i11 = composerStartRestartGroup.changed(j3) ? 16384 : 8192;
                        i3 |= i11;
                    } else {
                        j3 = j;
                    }
                    i3 |= i11;
                } else {
                    j3 = j;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        jM745contentColorForek8zF_U = j2;
                        int i12 = composerStartRestartGroup.changed(jM745contentColorForek8zF_U) ? 131072 : 65536;
                        i3 |= i12;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    i3 |= i12;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0 || !composerStartRestartGroup.changed(floatingActionButtonElevation)) {
                        i8 = 524288;
                    } else {
                        i8 = 1048576;
                    }
                    i3 |= i8;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i6 = 8388608;
                    } else {
                        i6 = 4194304;
                    }
                    i3 |= i6;
                }
                if ((4793491 & i3) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 8) != 0) {
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                            i3 &= -7169;
                        } else {
                            shapeCopy = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                            i3 &= -57345;
                        } else {
                            jM729getSecondary0d7_KjU = j3;
                        }
                        if ((i2 & 32) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i3 &= -3670017;
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                        }
                        shape4 = shapeCopy;
                        j6 = jM729getSecondary0d7_KjU;
                        z2 = false;
                        i7 = 1028985328;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                        }
                        modifier3 = modifier;
                        composer3 = composerStartRestartGroup;
                        shape4 = shape2;
                        j6 = j3;
                        z2 = false;
                        i7 = 1028985328;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i7, i3, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composer3.startReplaceGroup(-1991740377);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(628486320);
                        composer3.endReplaceGroup();
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    modifier = modifier3;
                    long j7 = jM745contentColorForek8zF_U;
                    SurfaceKt.m834SurfaceLPr_se0(function1, SemanticsModifierKt.semantics$default(modifier3, z2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), false, shape4, j6, j7, null, floatingActionButtonElevationM786elevationxZ9QkE.elevation(mutableInteractionSource4, composer3, (i3 >> 15) & 112).getValue().getValue(), mutableInteractionSource4, ComposableLambdaKt.rememberComposableLambda(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i13) {
                            if (!composer4.shouldExecute((i13 & 3) != 2, i13 & 1)) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1972871863, i13, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
                            }
                            ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(jM745contentColorForek8zF_U)));
                            final Function2<Composer, Integer, Unit> function3 = function2;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i14) {
                                    if (!composer5.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1867794295, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                                    }
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer5, 6).getButton();
                                    final Function2<Composer, Integer, Unit> function4 = function3;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer6, int i15) {
                                            if (composer6.shouldExecute((i15 & 3) != 2, i15 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1567914264, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                                                }
                                                Modifier modifierM357defaultMinSizeVpY3zN4 = SizeKt.m357defaultMinSizeVpY3zN4(Modifier.INSTANCE, FloatingActionButtonKt.FabSize, FloatingActionButtonKt.FabSize);
                                                Alignment center = Alignment.INSTANCE.getCenter();
                                                Function2<Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer6, modifierM357defaultMinSizeVpY3zN4);
                                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion.getConstructor();
                                                if (composer6.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer6.startReusableNode();
                                                if (composer6.getInserting()) {
                                                    composer6.createNode(constructor);
                                                } else {
                                                    composer6.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer6);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                function5.invoke(composer6, 0);
                                                composer6.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer6.skipToGroupEnd();
                                        }
                                    }, composer5, 54), composer5, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, (i3 & 14) | 805306368 | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 68);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                    composer2 = composer3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape3 = shape4;
                    j4 = j6;
                    j5 = j7;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape3 = shape2;
                    j4 = j3;
                    j5 = jM745contentColorForek8zF_U;
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i13) {
                            FloatingActionButtonKt.m790FloatingActionButtonbogVsAg(function0, modifier2, mutableInteractionSource3, shape3, j4, j5, floatingActionButtonElevation2, function2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    j3 = j;
                    if (composerStartRestartGroup.changed(j3)) {
                    }
                    i3 |= i11;
                } else {
                    j3 = j;
                }
                i3 |= i11;
            } else {
                j3 = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    jM745contentColorForek8zF_U = j2;
                    if (composerStartRestartGroup.changed(jM745contentColorForek8zF_U)) {
                    }
                    i3 |= i12;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                i3 |= i12;
            } else {
                jM745contentColorForek8zF_U = j2;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i8 = 524288;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i3 |= i6;
            }
            if ((4793491 & i3) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 8) != 0) {
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        i3 &= -7169;
                    } else {
                        shapeCopy = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        i3 &= -57345;
                    } else {
                        jM729getSecondary0d7_KjU = j3;
                    }
                    if ((i2 & 32) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i3 &= -3670017;
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                    }
                    shape4 = shapeCopy;
                    j6 = jM729getSecondary0d7_KjU;
                    z2 = false;
                    i7 = 1028985328;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 8) != 0) {
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        i3 &= -7169;
                    } else {
                        shapeCopy = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        i3 &= -57345;
                    } else {
                        jM729getSecondary0d7_KjU = j3;
                    }
                    if ((i2 & 32) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i3 &= -3670017;
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                    }
                    shape4 = shapeCopy;
                    j6 = jM729getSecondary0d7_KjU;
                    z2 = false;
                    i7 = 1028985328;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i7, i3, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mutableInteractionSource2 == null) {
                    composer3.startReplaceGroup(-1991740377);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(628486320);
                    composer3.endReplaceGroup();
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                modifier = modifier3;
                long j8 = jM745contentColorForek8zF_U;
                SurfaceKt.m834SurfaceLPr_se0(function1, SemanticsModifierKt.semantics$default(modifier3, z2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), false, shape4, j6, j8, null, floatingActionButtonElevationM786elevationxZ9QkE.elevation(mutableInteractionSource4, composer3, (i3 >> 15) & 112).getValue().getValue(), mutableInteractionSource4, ComposableLambdaKt.rememberComposableLambda(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i13) {
                        if (!composer4.shouldExecute((i13 & 3) != 2, i13 & 1)) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1972871863, i13, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
                        }
                        ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(jM745contentColorForek8zF_U)));
                        final Function2<? super Composer, ? super Integer, Unit> function3 = function2;
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer5, int i14) {
                                if (!composer5.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1867794295, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                                }
                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composer5, 6).getButton();
                                final Function2<? super Composer, ? super Integer, Unit> function4 = function3;
                                TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer6, int i15) {
                                        if (composer6.shouldExecute((i15 & 3) != 2, i15 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1567914264, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                                            }
                                            Modifier modifierM357defaultMinSizeVpY3zN4 = SizeKt.m357defaultMinSizeVpY3zN4(Modifier.INSTANCE, FloatingActionButtonKt.FabSize, FloatingActionButtonKt.FabSize);
                                            Alignment center = Alignment.INSTANCE.getCenter();
                                            Function2<Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer6, modifierM357defaultMinSizeVpY3zN4);
                                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion.getConstructor();
                                            if (composer6.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer6.startReusableNode();
                                            if (composer6.getInserting()) {
                                                composer6.createNode(constructor);
                                            } else {
                                                composer6.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer6);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            function5.invoke(composer6, 0);
                                            composer6.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer6.skipToGroupEnd();
                                    }
                                }, composer5, 54), composer5, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, (i3 & 14) | 805306368 | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 68);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                composer2 = composer3;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape3 = shape4;
                j4 = j6;
                j5 = j8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape3 = shape2;
                j4 = j3;
                j5 = jM745contentColorForek8zF_U;
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            modifier2 = modifier;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i13) {
                        FloatingActionButtonKt.m790FloatingActionButtonbogVsAg(function0, modifier2, mutableInteractionSource3, shape3, j4, j5, floatingActionButtonElevation2, function2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i5 = KeyResolver23.KEY_LENGTH;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    j3 = j;
                    if (composerStartRestartGroup.changed(j3)) {
                    }
                    i3 |= i11;
                } else {
                    j3 = j;
                }
                i3 |= i11;
            } else {
                j3 = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    jM745contentColorForek8zF_U = j2;
                    if (composerStartRestartGroup.changed(jM745contentColorForek8zF_U)) {
                    }
                    i3 |= i12;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                i3 |= i12;
            } else {
                jM745contentColorForek8zF_U = j2;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i8 = 524288;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i3 |= i6;
            }
            if ((4793491 & i3) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 8) != 0) {
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        i3 &= -7169;
                    } else {
                        shapeCopy = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        i3 &= -57345;
                    } else {
                        jM729getSecondary0d7_KjU = j3;
                    }
                    if ((i2 & 32) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i3 &= -3670017;
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                    }
                    shape4 = shapeCopy;
                    j6 = jM729getSecondary0d7_KjU;
                    z2 = false;
                    i7 = 1028985328;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 8) != 0) {
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        i3 &= -7169;
                    } else {
                        shapeCopy = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        i3 &= -57345;
                    } else {
                        jM729getSecondary0d7_KjU = j3;
                    }
                    if ((i2 & 32) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i3 &= -3670017;
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                    }
                    shape4 = shapeCopy;
                    j6 = jM729getSecondary0d7_KjU;
                    z2 = false;
                    i7 = 1028985328;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i7, i3, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                }
                if (mutableInteractionSource2 == null) {
                    composer3.startReplaceGroup(-1991740377);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(628486320);
                    composer3.endReplaceGroup();
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                modifier = modifier3;
                long j9 = jM745contentColorForek8zF_U;
                SurfaceKt.m834SurfaceLPr_se0(function1, SemanticsModifierKt.semantics$default(modifier3, z2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), false, shape4, j6, j9, null, floatingActionButtonElevationM786elevationxZ9QkE.elevation(mutableInteractionSource4, composer3, (i3 >> 15) & 112).getValue().getValue(), mutableInteractionSource4, ComposableLambdaKt.rememberComposableLambda(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i13) {
                        if (!composer4.shouldExecute((i13 & 3) != 2, i13 & 1)) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1972871863, i13, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
                        }
                        ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(jM745contentColorForek8zF_U)));
                        final Function2<? super Composer, ? super Integer, Unit> function3 = function2;
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer5, int i14) {
                                if (!composer5.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1867794295, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                                }
                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composer5, 6).getButton();
                                final Function2<? super Composer, ? super Integer, Unit> function4 = function3;
                                TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer6, int i15) {
                                        if (composer6.shouldExecute((i15 & 3) != 2, i15 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1567914264, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                                            }
                                            Modifier modifierM357defaultMinSizeVpY3zN4 = SizeKt.m357defaultMinSizeVpY3zN4(Modifier.INSTANCE, FloatingActionButtonKt.FabSize, FloatingActionButtonKt.FabSize);
                                            Alignment center = Alignment.INSTANCE.getCenter();
                                            Function2<Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer6, modifierM357defaultMinSizeVpY3zN4);
                                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion.getConstructor();
                                            if (composer6.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer6.startReusableNode();
                                            if (composer6.getInserting()) {
                                                composer6.createNode(constructor);
                                            } else {
                                                composer6.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer6);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            function5.invoke(composer6, 0);
                                            composer6.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer6.skipToGroupEnd();
                                    }
                                }, composer5, 54), composer5, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, (i3 & 14) | 805306368 | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 68);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                composer2 = composer3;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape3 = shape4;
                j4 = j6;
                j5 = j9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape3 = shape2;
                j4 = j3;
                j5 = jM745contentColorForek8zF_U;
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            modifier2 = modifier;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i13) {
                        FloatingActionButtonKt.m790FloatingActionButtonbogVsAg(function0, modifier2, mutableInteractionSource3, shape3, j4, j5, floatingActionButtonElevation2, function2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            i3 |= i10;
        } else {
            shape2 = shape;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j3 = j;
                if (composerStartRestartGroup.changed(j3)) {
                }
                i3 |= i11;
            } else {
                j3 = j;
            }
            i3 |= i11;
        } else {
            j3 = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                jM745contentColorForek8zF_U = j2;
                if (composerStartRestartGroup.changed(jM745contentColorForek8zF_U)) {
                }
                i3 |= i12;
            } else {
                jM745contentColorForek8zF_U = j2;
            }
            i3 |= i12;
        } else {
            jM745contentColorForek8zF_U = j2;
        }
        if ((i & 1572864) != 0) {
            if ((i2 & 64) == 0) {
                i8 = 524288;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i3 |= i6;
        }
        if ((4793491 & i3) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    mutableInteractionSource2 = null;
                }
                if ((i2 & 8) != 0) {
                    shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    i3 &= -7169;
                } else {
                    shapeCopy = shape2;
                }
                if ((i2 & 16) != 0) {
                    jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    i3 &= -57345;
                } else {
                    jM729getSecondary0d7_KjU = j3;
                }
                if ((i2 & 32) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    composer3 = composerStartRestartGroup;
                    i3 &= -3670017;
                } else {
                    composer3 = composerStartRestartGroup;
                    floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                }
                shape4 = shapeCopy;
                j6 = jM729getSecondary0d7_KjU;
                z2 = false;
                i7 = 1028985328;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    mutableInteractionSource2 = null;
                }
                if ((i2 & 8) != 0) {
                    shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    i3 &= -7169;
                } else {
                    shapeCopy = shape2;
                }
                if ((i2 & 16) != 0) {
                    jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    i3 &= -57345;
                } else {
                    jM729getSecondary0d7_KjU = j3;
                }
                if ((i2 & 32) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    composer3 = composerStartRestartGroup;
                    i3 &= -3670017;
                } else {
                    composer3 = composerStartRestartGroup;
                    floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation;
                }
                shape4 = shapeCopy;
                j6 = jM729getSecondary0d7_KjU;
                z2 = false;
                i7 = 1028985328;
            }
            composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(i7, i3, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
            }
            if (mutableInteractionSource2 == null) {
                composer3.startReplaceGroup(-1991740377);
                objRememberedValue = composer3.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer3.updateRememberedValue(objRememberedValue);
                }
                mutableInteractionSource4 = (MutableInteractionSource) objRememberedValue;
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(628486320);
                composer3.endReplaceGroup();
                mutableInteractionSource4 = mutableInteractionSource2;
            }
            modifier = modifier3;
            long j10 = jM745contentColorForek8zF_U;
            SurfaceKt.m834SurfaceLPr_se0(function1, SemanticsModifierKt.semantics$default(modifier3, z2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SemanticsPropertyReceiver) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                }
            }, 1, null), false, shape4, j6, j10, null, floatingActionButtonElevationM786elevationxZ9QkE.elevation(mutableInteractionSource4, composer3, (i3 >> 15) & 112).getValue().getValue(), mutableInteractionSource4, ComposableLambdaKt.rememberComposableLambda(1972871863, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i13) {
                    if (!composer4.shouldExecute((i13 & 3) != 2, i13 & 1)) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1972871863, i13, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
                    }
                    ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(jM745contentColorForek8zF_U)));
                    final Function2<? super Composer, ? super Integer, Unit> function3 = function2;
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1867794295, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer5, int i14) {
                            if (!composer5.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1867794295, i14, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
                            }
                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer5, 6).getButton();
                            final Function2<? super Composer, ? super Integer, Unit> function4 = function3;
                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-1567914264, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt.FloatingActionButton.2.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer6, int i15) {
                                    if (composer6.shouldExecute((i15 & 3) != 2, i15 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1567914264, i15, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
                                        }
                                        Modifier modifierM357defaultMinSizeVpY3zN4 = SizeKt.m357defaultMinSizeVpY3zN4(Modifier.INSTANCE, FloatingActionButtonKt.FabSize, FloatingActionButtonKt.FabSize);
                                        Alignment center = Alignment.INSTANCE.getCenter();
                                        Function2<Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer6.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer6, modifierM357defaultMinSizeVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                                        if (composer6.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer6.startReusableNode();
                                        if (composer6.getInserting()) {
                                            composer6.createNode(constructor);
                                        } else {
                                            composer6.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer6);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        function5.invoke(composer6, 0);
                                        composer6.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer6.skipToGroupEnd();
                                }
                            }, composer5, 54), composer5, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, (i3 & 14) | 805306368 | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 68);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
            composer2 = composer3;
            mutableInteractionSource3 = mutableInteractionSource2;
            shape3 = shape4;
            j4 = j6;
            j5 = j10;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            mutableInteractionSource3 = mutableInteractionSource2;
            shape3 = shape2;
            j4 = j3;
            j5 = jM745contentColorForek8zF_U;
            floatingActionButtonElevation2 = floatingActionButtonElevation;
        }
        modifier2 = modifier;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i13) {
                    FloatingActionButtonKt.m790FloatingActionButtonbogVsAg(function0, modifier2, mutableInteractionSource3, shape3, j4, j5, floatingActionButtonElevation2, function2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010d  */
    /* JADX WARN: Code duplicated, block: B:101:0x010f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0118  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:123:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x0168  */
    /* JADX WARN: Code duplicated, block: B:132:0x016d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:139:0x019f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x024c  */
    /* JADX WARN: Code duplicated, block: B:153:0x025e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0274  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fe  */
    /* JADX INFO: renamed from: ExtendedFloatingActionButton-wqdebIU, reason: not valid java name */
    public static final void m789ExtendedFloatingActionButtonwqdebIU(final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, MutableInteractionSource mutableInteractionSource, Shape shape, long j, long j2, FloatingActionButtonElevation floatingActionButtonElevation, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        Modifier modifier2;
        int i4;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        int i5;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        Shape shapeCopy;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        boolean z;
        final Modifier modifier3;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        final MutableInteractionSource mutableInteractionSource3;
        final Shape shape2;
        final long j3;
        final long j4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i8;
        long jM729getSecondary0d7_KjU;
        long jM745contentColorForek8zF_U;
        Composer composer3;
        FloatingActionButtonElevation floatingActionButtonElevationM786elevationxZ9QkE;
        long j5;
        long j6;
        int i9;
        int i10;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1555720195);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? KeyResolver23.KEY_LENGTH : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function3;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            shapeCopy = shape;
                            int i12 = composerStartRestartGroup.changed(shapeCopy) ? 131072 : 65536;
                            i3 |= i12;
                        } else {
                            shapeCopy = shape;
                        }
                        i3 |= i12;
                    } else {
                        shapeCopy = shape;
                    }
                    if ((1572864 & i) != 0) {
                        if ((i2 & 64) == 0 || !composerStartRestartGroup.changed(j)) {
                            i10 = 524288;
                        } else {
                            i10 = 1048576;
                        }
                        i3 |= i10;
                    }
                    if ((i & 12582912) != 0) {
                        if ((i2 & 128) == 0 || !composerStartRestartGroup.changed(j2)) {
                            i9 = 4194304;
                        } else {
                            i9 = 8388608;
                        }
                        i3 |= i9;
                    }
                    if ((100663296 & i) == 0) {
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                            floatingActionButtonElevation2 = floatingActionButtonElevation;
                            int i13 = composerStartRestartGroup.changed(floatingActionButtonElevation2) ? 67108864 : 33554432;
                            i3 |= i13;
                        } else {
                            floatingActionButtonElevation2 = floatingActionButtonElevation;
                        }
                        i3 |= i13;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function4 = null;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource2 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                                shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                            }
                            if ((i2 & 64) != 0) {
                                i8 = i3 & (-3670017);
                                jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                            } else {
                                i8 = i3;
                                jM729getSecondary0d7_KjU = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                composer3 = composerStartRestartGroup;
                                i8 &= -234881025;
                                floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                            } else {
                                composer3 = composerStartRestartGroup;
                                floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                            }
                            j5 = jM745contentColorForek8zF_U;
                            j6 = jM729getSecondary0d7_KjU;
                            i3 = i8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                i3 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                i3 &= -234881025;
                            }
                            j6 = j;
                            j5 = j2;
                            composer3 = composerStartRestartGroup;
                            mutableInteractionSource2 = mutableInteractionSource2;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        Shape shape3 = shapeCopy;
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                        }
                        float f = ExtendedFabSize;
                        int i14 = i3 >> 6;
                        m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f, f, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape3, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i15) {
                                if (composer4.shouldExecute((i15 & 3) != 2, i15 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1418981691, i15, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                    }
                                    float f2 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f2, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Function2<Composer, Integer, Unit> function6 = function4;
                                    Function2<Composer, Integer, Unit> function7 = function2;
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                    if (composer4.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                        composer4.createNode(constructor);
                                    } else {
                                        composer4.useNode();
                                    }
                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    if (function6 != null) {
                                        composer4.startReplaceGroup(-565217870);
                                        function6.invoke(composer4, 0);
                                        SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                        composer4.endReplaceGroup();
                                    } else {
                                        composer4.startReplaceGroup(-565120809);
                                        composer4.endReplaceGroup();
                                    }
                                    function7.invoke(composer4, 0);
                                    composer4.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer4.skipToGroupEnd();
                            }
                        }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        composer2 = composer3;
                        function5 = function4;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        shape2 = shape3;
                        j3 = j6;
                        j4 = j5;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        composer2 = composerStartRestartGroup;
                        function5 = function4;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        shape2 = shapeCopy;
                        j3 = j;
                        j4 = j2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i15) {
                                FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        shapeCopy = shape;
                        if (composerStartRestartGroup.changed(shapeCopy)) {
                        }
                        i3 |= i12;
                    } else {
                        shapeCopy = shape;
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                if ((1572864 & i) != 0) {
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i9 = 4194304;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((100663296 & i) == 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                        }
                        i3 |= i13;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                if ((i3 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    }
                    Shape shape4 = shapeCopy;
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f2 = ExtendedFabSize;
                    int i15 = i3 >> 6;
                    m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f2, f2, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape4, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i16) {
                            if (composer4.shouldExecute((i16 & 3) != 2, i16 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1418981691, i16, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f3 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f3, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                Function2<Composer, Integer, Unit> function6 = function4;
                                Function2<Composer, Integer, Unit> function7 = function2;
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                if (composer4.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                if (function6 != null) {
                                    composer4.startReplaceGroup(-565217870);
                                    function6.invoke(composer4, 0);
                                    SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(-565120809);
                                    composer4.endReplaceGroup();
                                }
                                function7.invoke(composer4, 0);
                                composer4.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shape4;
                    j3 = j6;
                    j4 = j5;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    composer2 = composerStartRestartGroup;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shapeCopy;
                    j3 = j;
                    j4 = j2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i16) {
                            FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function3;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        shapeCopy = shape;
                        if (composerStartRestartGroup.changed(shapeCopy)) {
                        }
                        i3 |= i12;
                    } else {
                        shapeCopy = shape;
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                if ((1572864 & i) != 0) {
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i9 = 4194304;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((100663296 & i) == 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                        }
                        i3 |= i13;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                if ((i3 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    }
                    Shape shape5 = shapeCopy;
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f3 = ExtendedFabSize;
                    int i16 = i3 >> 6;
                    m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f3, f3, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape5, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i17) {
                            if (composer4.shouldExecute((i17 & 3) != 2, i17 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1418981691, i17, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f4 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f4, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                Function2<Composer, Integer, Unit> function6 = function4;
                                Function2<Composer, Integer, Unit> function7 = function2;
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                if (composer4.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                if (function6 != null) {
                                    composer4.startReplaceGroup(-565217870);
                                    function6.invoke(composer4, 0);
                                    SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(-565120809);
                                    composer4.endReplaceGroup();
                                }
                                function7.invoke(composer4, 0);
                                composer4.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shape5;
                    j3 = j6;
                    j4 = j5;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    composer2 = composerStartRestartGroup;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shapeCopy;
                    j3 = j;
                    j4 = j2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i17) {
                            FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shapeCopy = shape;
                    if (composerStartRestartGroup.changed(shapeCopy)) {
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                i3 |= i12;
            } else {
                shapeCopy = shape;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i9 = 4194304;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i3 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                }
                Shape shape6 = shapeCopy;
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f4 = ExtendedFabSize;
                int i17 = i3 >> 6;
                m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f4, f4, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape6, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i18) {
                        if (composer4.shouldExecute((i18 & 3) != 2, i18 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1418981691, i18, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f5 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f5, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Function2<Composer, Integer, Unit> function6 = function4;
                            Function2<Composer, Integer, Unit> function7 = function2;
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                            if (composer4.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            if (function6 != null) {
                                composer4.startReplaceGroup(-565217870);
                                function6.invoke(composer4, 0);
                                SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-565120809);
                                composer4.endReplaceGroup();
                            }
                            function7.invoke(composer4, 0);
                            composer4.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17) | (i17 & 3670016), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shape6;
                j3 = j6;
                j4 = j5;
                floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                composer2 = composerStartRestartGroup;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shapeCopy;
                j3 = j;
                j4 = j2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i18) {
                        FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function3;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        shapeCopy = shape;
                        if (composerStartRestartGroup.changed(shapeCopy)) {
                        }
                        i3 |= i12;
                    } else {
                        shapeCopy = shape;
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                if ((1572864 & i) != 0) {
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    i3 |= i10;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i9 = 4194304;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((100663296 & i) == 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                        }
                        i3 |= i13;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                if ((i3 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource2 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                            shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                        }
                        if ((i2 & 64) != 0) {
                            i8 = i3 & (-3670017);
                            jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                        } else {
                            i8 = i3;
                            jM729getSecondary0d7_KjU = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            composer3 = composerStartRestartGroup;
                            i8 &= -234881025;
                            floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                        } else {
                            composer3 = composerStartRestartGroup;
                            floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                        }
                        j5 = jM745contentColorForek8zF_U;
                        j6 = jM729getSecondary0d7_KjU;
                        i3 = i8;
                    }
                    Shape shape7 = shapeCopy;
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                    }
                    float f5 = ExtendedFabSize;
                    int i18 = i3 >> 6;
                    m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f5, f5, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape7, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i19) {
                            if (composer4.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1418981691, i19, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                                }
                                float f6 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f6, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                Function2<Composer, Integer, Unit> function6 = function4;
                                Function2<Composer, Integer, Unit> function7 = function2;
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                if (composer4.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                if (function6 != null) {
                                    composer4.startReplaceGroup(-565217870);
                                    function6.invoke(composer4, 0);
                                    SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(-565120809);
                                    composer4.endReplaceGroup();
                                }
                                function7.invoke(composer4, 0);
                                composer4.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (i18 & 3670016), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    composer2 = composer3;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shape7;
                    j3 = j6;
                    j4 = j5;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    composer2 = composerStartRestartGroup;
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    shape2 = shapeCopy;
                    j3 = j;
                    j4 = j2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i19) {
                            FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shapeCopy = shape;
                    if (composerStartRestartGroup.changed(shapeCopy)) {
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                i3 |= i12;
            } else {
                shapeCopy = shape;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i9 = 4194304;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i3 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                }
                Shape shape8 = shapeCopy;
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f6 = ExtendedFabSize;
                int i19 = i3 >> 6;
                m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f6, f6, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape8, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i110) {
                        if (composer4.shouldExecute((i110 & 3) != 2, i110 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1418981691, i110, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f7 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f7, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Function2<Composer, Integer, Unit> function6 = function4;
                            Function2<Composer, Integer, Unit> function7 = function2;
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                            if (composer4.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            if (function6 != null) {
                                composer4.startReplaceGroup(-565217870);
                                function6.invoke(composer4, 0);
                                SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-565120809);
                                composer4.endReplaceGroup();
                            }
                            function7.invoke(composer4, 0);
                            composer4.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shape8;
                j3 = j6;
                j4 = j5;
                floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                composer2 = composerStartRestartGroup;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shapeCopy;
                j3 = j;
                j4 = j2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i110) {
                        FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function3;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shapeCopy = shape;
                    if (composerStartRestartGroup.changed(shapeCopy)) {
                    }
                    i3 |= i12;
                } else {
                    shapeCopy = shape;
                }
                i3 |= i12;
            } else {
                shapeCopy = shape;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                i3 |= i10;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i9 = 4194304;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                    }
                    i3 |= i13;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i3 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                    }
                    if ((i2 & 64) != 0) {
                        i8 = i3 & (-3670017);
                        jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                    } else {
                        i8 = i3;
                        jM729getSecondary0d7_KjU = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        composer3 = composerStartRestartGroup;
                        i8 &= -234881025;
                        floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                    } else {
                        composer3 = composerStartRestartGroup;
                        floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                    }
                    j5 = jM745contentColorForek8zF_U;
                    j6 = jM729getSecondary0d7_KjU;
                    i3 = i8;
                }
                Shape shape9 = shapeCopy;
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                }
                float f7 = ExtendedFabSize;
                int i110 = i3 >> 6;
                m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f7, f7, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape9, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i111) {
                        if (composer4.shouldExecute((i111 & 3) != 2, i111 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1418981691, i111, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                            }
                            float f8 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f8, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Function2<Composer, Integer, Unit> function6 = function4;
                            Function2<Composer, Integer, Unit> function7 = function2;
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                            if (composer4.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            if (function6 != null) {
                                composer4.startReplaceGroup(-565217870);
                                function6.invoke(composer4, 0);
                                SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-565120809);
                                composer4.endReplaceGroup();
                            }
                            function7.invoke(composer4, 0);
                            composer4.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer4.skipToGroupEnd();
                    }
                }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i110 & 896) | (i110 & 7168) | (57344 & i110) | (458752 & i110) | (i110 & 3670016), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                composer2 = composer3;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shape9;
                j3 = j6;
                j4 = j5;
                floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                composer2 = composerStartRestartGroup;
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource2;
                shape2 = shapeCopy;
                j3 = j;
                j4 = j2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i111) {
                        FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                shapeCopy = shape;
                if (composerStartRestartGroup.changed(shapeCopy)) {
                }
                i3 |= i12;
            } else {
                shapeCopy = shape;
            }
            i3 |= i12;
        } else {
            shapeCopy = shape;
        }
        if ((1572864 & i) != 0) {
            if ((i2 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            i3 |= i10;
        }
        if ((i & 12582912) != 0) {
            if ((i2 & 128) == 0) {
                i9 = 4194304;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
                if (composerStartRestartGroup.changed(floatingActionButtonElevation2)) {
                }
                i3 |= i13;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i3 |= i13;
        } else {
            floatingActionButtonElevation2 = floatingActionButtonElevation;
        }
        if ((i3 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                }
                if ((i2 & 64) != 0) {
                    i8 = i3 & (-3670017);
                    jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                } else {
                    i8 = i3;
                    jM729getSecondary0d7_KjU = j;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                    i8 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    composer3 = composerStartRestartGroup;
                    i8 &= -234881025;
                    floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                } else {
                    composer3 = composerStartRestartGroup;
                    floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                }
                j5 = jM745contentColorForek8zF_U;
                j6 = jM729getSecondary0d7_KjU;
                i3 = i8;
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shapeCopy = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
                }
                if ((i2 & 64) != 0) {
                    i8 = i3 & (-3670017);
                    jM729getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m729getSecondary0d7_KjU();
                } else {
                    i8 = i3;
                    jM729getSecondary0d7_KjU = j;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM729getSecondary0d7_KjU, composerStartRestartGroup, (i8 >> 18) & 14);
                    i8 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    composer3 = composerStartRestartGroup;
                    i8 &= -234881025;
                    floatingActionButtonElevationM786elevationxZ9QkE = FloatingActionButtonDefaults.INSTANCE.m786elevationxZ9QkE(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 24576, 15);
                } else {
                    composer3 = composerStartRestartGroup;
                    floatingActionButtonElevationM786elevationxZ9QkE = floatingActionButtonElevation2;
                }
                j5 = jM745contentColorForek8zF_U;
                j6 = jM729getSecondary0d7_KjU;
                i3 = i8;
            }
            Shape shape10 = shapeCopy;
            composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1555720195, i3, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
            }
            float f8 = ExtendedFabSize;
            int i111 = i3 >> 6;
            m790FloatingActionButtonbogVsAg(function1, SizeKt.m366sizeInqDBjuR0$default(modifier2, f8, f8, 0.0f, 0.0f, 12, null), mutableInteractionSource2, shape10, j6, j5, floatingActionButtonElevationM786elevationxZ9QkE, ComposableLambdaKt.rememberComposableLambda(1418981691, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i112) {
                    if (composer4.shouldExecute((i112 & 3) != 2, i112 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1418981691, i112, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
                        }
                        float f9 = function4 == null ? FloatingActionButtonKt.ExtendedFabTextPadding : FloatingActionButtonKt.ExtendedFabIconPadding;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(companion, f9, 0.0f, FloatingActionButtonKt.ExtendedFabTextPadding, 0.0f, 10, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Function2<Composer, Integer, Unit> function6 = function4;
                        Function2<Composer, Integer, Unit> function7 = function2;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM349paddingqDBjuR0$default);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                        if (composer4.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer4);
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        if (function6 != null) {
                            composer4.startReplaceGroup(-565217870);
                            function6.invoke(composer4, 0);
                            SpacerKt.Spacer(SizeKt.m367width3ABfNKs(companion, FloatingActionButtonKt.ExtendedFabIconPadding), composer4, 6);
                            composer4.endReplaceGroup();
                        } else {
                            composer4.startReplaceGroup(-565120809);
                            composer4.endReplaceGroup();
                        }
                        function7.invoke(composer4, 0);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer4.skipToGroupEnd();
                }
            }, composer3, 54), composer3, 12582912 | ((i3 >> 3) & 14) | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            composer2 = composer3;
            function5 = function4;
            mutableInteractionSource3 = mutableInteractionSource2;
            shape2 = shape10;
            j3 = j6;
            j4 = j5;
            floatingActionButtonElevation2 = floatingActionButtonElevationM786elevationxZ9QkE;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            composer2 = composerStartRestartGroup;
            function5 = function4;
            mutableInteractionSource3 = mutableInteractionSource2;
            shape2 = shapeCopy;
            j3 = j;
            j4 = j2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i112) {
                    FloatingActionButtonKt.m789ExtendedFloatingActionButtonwqdebIU(function2, function0, modifier3, function5, mutableInteractionSource3, shape2, j3, j4, floatingActionButtonElevation2, composer4, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
