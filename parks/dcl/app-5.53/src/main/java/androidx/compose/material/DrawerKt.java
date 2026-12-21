package androidx.compose.material;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$sam$androidx_compose_ui_input_pointer_PointerInputEventHandler$0;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0089\u0001\u0010\u001c\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"\u001a>\u0010)\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\u0006\u0010&\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010,\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+\"\u0014\u0010-\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+\"\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062²\u0006\f\u00101\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/DrawerValue;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/DrawerState;", "rememberDrawerState", "(Landroidx/compose/material/DrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/DrawerState;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Lkotlin/ExtensionFunctionType;", "drawerContent", "Landroidx/compose/ui/Modifier;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/Shape;", "drawerShape", "Landroidx/compose/ui/unit/Dp;", "drawerElevation", "Landroidx/compose/ui/graphics/Color;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", "ModalDrawer-Gs3lGvM", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/DrawerState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ModalDrawer", "", "a", "b", "pos", "calculateFraction", "(FFF)F", "open", "onClose", "fraction", "color", "Scrim-Bx497Mc", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "Scrim", "EndDrawerPadding", "F", "DrawerPositionalThreshold", "DrawerVelocityThreshold", "Landroidx/compose/animation/core/TweenSpec;", "AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "alpha", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,842:1\n1247#2,6:843\n1247#2,6:850\n1247#2,3:863\n1250#2,3:867\n1247#2,3:877\n1250#2,3:881\n1247#2,6:901\n1247#2,6:907\n1247#2,6:913\n1247#2,6:919\n1247#2,6:925\n1247#2,6:931\n75#3:849\n557#4:856\n554#4,6:857\n557#4:870\n554#4,6:871\n555#5:866\n555#5:880\n71#6,16:884\n696#7:900\n85#8:937\n149#9:938\n149#9:939\n149#9:940\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n*L\n396#1:843,6\n419#1:850,6\n467#1:863,3\n467#1:867,3\n594#1:877,3\n594#1:881,3\n737#1:901,6\n738#1:907,6\n749#1:913,6\n760#1:919,6\n761#1:925,6\n772#1:931,6\n415#1:849\n467#1:856\n467#1:857,6\n594#1:870\n594#1:871,6\n467#1:866\n594#1:880\n727#1:884,16\n731#1:900\n733#1:937\n775#1:938\n776#1:939\n777#1:940\n*E\n"})
public final class DrawerKt {
    private static final float DrawerPositionalThreshold;
    private static final float EndDrawerPadding;
    private static final float DrawerVelocityThreshold = Dp.m2752constructorimpl(400);
    private static final TweenSpec<Float> AnimationSpec = new TweenSpec<>(KeyResolver23.KEY_LENGTH, 0, null, 6, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final float calculateFraction(float f, float f2, float f3) {
        float f4 = (f3 - f) / (f2 - f);
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            return 1.0f;
        }
        return f4;
    }

    public static final DrawerState rememberDrawerState(final DrawerValue drawerValue, final Function1<? super DrawerValue, Boolean> function1, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            function1 = new Function1<DrawerValue, Boolean>() { // from class: androidx.compose.material.DrawerKt.rememberDrawerState.1
                public final Boolean invoke(DrawerValue drawerValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1435874229, i, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:394)");
        }
        Object[] objArr = new Object[0];
        Saver<DrawerState, DrawerValue> Saver = DrawerState.INSTANCE.Saver(function1);
        boolean z = ((((i & 14) ^ 6) > 4 && composer.changed(drawerValue)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer.changed(function1)) || (i & 48) == 32);
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0<DrawerState>() { // from class: androidx.compose.material.DrawerKt$rememberDrawerState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final DrawerState m775invoke() {
                    return new DrawerState(drawerValue, function1);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        DrawerState drawerState = (DrawerState) RememberSaveableKt.rememberSaveable(objArr, Saver, null, (Function0) objRememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return drawerState;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0111  */
    /* JADX WARN: Code duplicated, block: B:105:0x0115  */
    /* JADX WARN: Code duplicated, block: B:107:0x011d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0120  */
    /* JADX WARN: Code duplicated, block: B:112:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0138  */
    /* JADX WARN: Code duplicated, block: B:118:0x014c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0186  */
    /* JADX WARN: Code duplicated, block: B:139:0x0189  */
    /* JADX WARN: Code duplicated, block: B:142:0x018f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0199  */
    /* JADX WARN: Code duplicated, block: B:145:0x019c  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01da  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:171:0x020f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0251  */
    /* JADX WARN: Code duplicated, block: B:176:0x0264  */
    /* JADX WARN: Code duplicated, block: B:179:0x0278  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    /* JADX INFO: renamed from: ModalDrawer-Gs3lGvM, reason: not valid java name */
    public static final void m765ModalDrawerGs3lGvM(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, DrawerState drawerState, boolean z, Shape shape, float f, long j, long j2, long j3, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        DrawerState drawerState2;
        int i4;
        boolean z2;
        int i5;
        Shape shape2;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        boolean z3;
        final Modifier modifier3;
        final DrawerState drawerState3;
        final boolean z4;
        final Shape shape3;
        final float f3;
        final long j4;
        final long j5;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        DrawerState drawerStateRememberDrawerState;
        Shape shape4;
        float fM764getElevationD9Ej5fM;
        long backgroundColor;
        long jM745contentColorForek8zF_U;
        final long scrimColor;
        final DrawerState drawerState4;
        final Shape shape5;
        final float f4;
        final long j7;
        final long j8;
        final boolean z5;
        Object objRememberedValue;
        int i10;
        int i11;
        int i12;
        Composer composerStartRestartGroup = composer.startRestartGroup(1305806945);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    drawerState2 = drawerState;
                    int i14 = composerStartRestartGroup.changed(drawerState2) ? KeyResolver23.KEY_LENGTH : 128;
                    i3 |= i14;
                } else {
                    drawerState2 = drawerState;
                }
                i3 |= i14;
            } else {
                drawerState2 = drawerState;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        shape2 = shape;
                        int i15 = composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                        i3 |= i15;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            i12 = i3;
                            int i16 = composerStartRestartGroup.changed(j) ? 1048576 : 524288;
                            i8 = i12 | i16;
                        } else {
                            i12 = i3;
                        }
                        i8 = i12 | i16;
                    } else {
                        i8 = i3;
                    }
                    if ((i & 12582912) != 0) {
                        if ((i2 & 128) == 0 || !composerStartRestartGroup.changed(j2)) {
                            i11 = 4194304;
                        } else {
                            i11 = 8388608;
                        }
                        i8 |= i11;
                    }
                    if ((100663296 & i) != 0) {
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(j3)) {
                            i10 = 33554432;
                        } else {
                            i10 = 67108864;
                        }
                        i8 |= i10;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i9 = 536870912;
                            } else {
                                i9 = 268435456;
                            }
                            i8 |= i9;
                        }
                        if ((306783379 & i8) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            drawerState3 = drawerState2;
                            z4 = z2;
                            shape3 = shape2;
                            f3 = f2;
                            j4 = j;
                            j5 = j2;
                            j6 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i13 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i2 & 4) != 0) {
                                    drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                    i8 &= -897;
                                } else {
                                    drawerStateRememberDrawerState = drawerState2;
                                }
                                if (i4 != 0) {
                                    z2 = true;
                                }
                                if ((i2 & 16) != 0) {
                                    shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i8 &= -57345;
                                } else {
                                    shape4 = shape2;
                                }
                                if (i6 != 0) {
                                    fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                                } else {
                                    fM764getElevationD9Ej5fM = f2;
                                }
                                if ((i2 & 64) != 0) {
                                    backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                    i8 &= -3670017;
                                } else {
                                    backgroundColor = j;
                                }
                                if ((i2 & 128) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                    i8 &= -29360129;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                    i8 &= -234881025;
                                } else {
                                    scrimColor = j3;
                                }
                                drawerState4 = drawerStateRememberDrawerState;
                                shape5 = shape4;
                                f4 = fM764getElevationD9Ej5fM;
                                j7 = backgroundColor;
                                j8 = jM745contentColorForek8zF_U;
                                z5 = z2;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 4) != 0) {
                                    i8 &= -897;
                                }
                                if ((i2 & 16) != 0) {
                                    i8 &= -57345;
                                }
                                if ((i2 & 64) != 0) {
                                    i8 &= -3670017;
                                }
                                if ((i2 & 128) != 0) {
                                    i8 &= -29360129;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    i8 &= -234881025;
                                }
                                j7 = j;
                                j8 = j2;
                                scrimColor = j3;
                                modifier4 = modifier2;
                                drawerState4 = drawerState2;
                                z5 = z2;
                                shape5 = shape2;
                                f4 = f2;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(3);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                                    BoxWithConstraintsScope boxWithConstraintsScope2;
                                    int i18;
                                    if ((i17 & 6) == 0) {
                                        boxWithConstraintsScope2 = boxWithConstraintsScope;
                                        i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                                    } else {
                                        boxWithConstraintsScope2 = boxWithConstraintsScope;
                                        i18 = i17;
                                    }
                                    if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                                    }
                                    long constraints = boxWithConstraintsScope2.getConstraints();
                                    if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                        throw new IllegalStateException("Drawer shouldn't have infinite width");
                                    }
                                    final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                                    final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                    boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                                    final DrawerState drawerState5 = drawerState4;
                                    Object objRememberedValue2 = composer2.rememberedValue();
                                    final float f6 = 0.0f;
                                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m768invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m768invoke() {
                                                drawerState5.setDensity$material_release(density);
                                                final float f7 = f5;
                                                final float f8 = f6;
                                                AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                        draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                        draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                                    }
                                                }), null, 2, null);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                                    boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                    final DrawerState drawerState6 = drawerState4;
                                    final boolean z7 = z5;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    long j9 = scrimColor;
                                    Shape shape6 = shape5;
                                    long j10 = j7;
                                    long j11 = j8;
                                    float f7 = f4;
                                    Function2<Composer, Integer, Unit> function4 = function2;
                                    final Function3<ColumnScope, Composer, Integer, Unit> function5 = function3;
                                    Alignment.Companion companion2 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                    if (composer2.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor);
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                    if (composer2.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                                    Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                                    function4.invoke(composer2, 0);
                                    composer2.endNode();
                                    boolean zIsOpen = drawerState6.isOpen();
                                    boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope2);
                                    Object objRememberedValue3 = composer2.rememberedValue();
                                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m769invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m769invoke() {
                                                if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                                }
                                            }

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                            /* JADX INFO: compiled from: Drawer.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ DrawerState $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = drawerState;
                                                }

                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new AnonymousClass1(this.$drawerState, continuation);
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object obj) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    int i = this.label;
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(obj);
                                                        DrawerState drawerState = this.$drawerState;
                                                        this.label = 1;
                                                        if (drawerState.close(this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.throwOnFailure(obj);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    Function0 function0 = (Function0) objRememberedValue3;
                                    boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                                    Object objRememberedValue4 = composer2.rememberedValue();
                                    if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        final float f8 = 0.0f;
                                        objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                            public final Float m770invoke() {
                                                return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue4);
                                    }
                                    DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                                    final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                                    Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                    Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                                    boolean zChanged4 = composer2.changed(drawerState6);
                                    Object objRememberedValue5 = composer2.rememberedValue();
                                    if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                            }

                                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                            public final long m771invokeBjo55l4(Density density3) {
                                                return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue5);
                                    }
                                    Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                                    boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope2);
                                    Object objRememberedValue6 = composer2.rememberedValue();
                                    if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((SemanticsPropertyReceiver) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                                if (drawerState6.isOpen()) {
                                                    final DrawerState drawerState7 = drawerState6;
                                                    final CoroutineScope coroutineScope3 = coroutineScope2;
                                                    SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                        public final Boolean m772invoke() {
                                                            if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                                BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                            }
                                                            return Boolean.TRUE;
                                                        }

                                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                        /* JADX INFO: compiled from: Drawer.kt */
                                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                        static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                            final /* synthetic */ DrawerState $drawerState;
                                                            int label;

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                                super(2, continuation);
                                                                this.$drawerState = drawerState;
                                                            }

                                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                                return new C00311(this.$drawerState, continuation);
                                                            }

                                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                            }

                                                            public final Object invokeSuspend(Object obj) {
                                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                int i = this.label;
                                                                if (i == 0) {
                                                                    ResultKt.throwOnFailure(obj);
                                                                    DrawerState drawerState = this.$drawerState;
                                                                    this.label = 1;
                                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                } else {
                                                                    if (i != 1) {
                                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                    }
                                                                    ResultKt.throwOnFailure(obj);
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }
                                                    }, 1, null);
                                                }
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue6);
                                    }
                                    SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i19) {
                                            if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                                }
                                                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor3);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                                    composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                                    composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                                function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 1572864, 16);
                                    composer2.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier4;
                            drawerState3 = drawerState4;
                            z4 = z5;
                            j6 = scrimColor;
                            shape3 = shape5;
                            j4 = j7;
                            j5 = j8;
                            f3 = f4;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i17) {
                                    DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i8 |= 805306368;
                    if ((306783379 & i8) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        drawerState3 = drawerState2;
                        z4 = z2;
                        shape3 = shape2;
                        f3 = f2;
                        j4 = j;
                        j5 = j2;
                        j6 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                                BoxWithConstraintsScope boxWithConstraintsScope2;
                                int i18;
                                if ((i17 & 6) == 0) {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                                } else {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17;
                                }
                                if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                                }
                                long constraints = boxWithConstraintsScope2.getConstraints();
                                if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                    throw new IllegalStateException("Drawer shouldn't have infinite width");
                                }
                                final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                                final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                                final DrawerState drawerState5 = drawerState4;
                                Object objRememberedValue2 = composer2.rememberedValue();
                                final float f6 = 0.0f;
                                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m768invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m768invoke() {
                                            drawerState5.setDensity$material_release(density);
                                            final float f7 = f5;
                                            final float f8 = f6;
                                            AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                    draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                    draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                                }
                                            }), null, 2, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                                boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                final DrawerState drawerState6 = drawerState4;
                                final boolean z7 = z5;
                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                long j9 = scrimColor;
                                Shape shape6 = shape5;
                                long j10 = j7;
                                long j11 = j8;
                                float f7 = f4;
                                Function2<Composer, Integer, Unit> function4 = function2;
                                final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                                function4.invoke(composer2, 0);
                                composer2.endNode();
                                boolean zIsOpen = drawerState6.isOpen();
                                boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope3);
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m769invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m769invoke() {
                                            if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                            }
                                        }

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: Drawer.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ DrawerState $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = drawerState;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$drawerState, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object obj) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int i = this.label;
                                                if (i == 0) {
                                                    ResultKt.throwOnFailure(obj);
                                                    DrawerState drawerState = this.$drawerState;
                                                    this.label = 1;
                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                } else {
                                                    if (i != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    ResultKt.throwOnFailure(obj);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                Function0 function0 = (Function0) objRememberedValue3;
                                boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                                Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    final float f8 = 0.0f;
                                    objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                        public final Float m770invoke() {
                                            return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                                final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                                Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                                boolean zChanged4 = composer2.changed(drawerState6);
                                Object objRememberedValue5 = composer2.rememberedValue();
                                if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                        }

                                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                        public final long m771invokeBjo55l4(Density density3) {
                                            return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue5);
                                }
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                                boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope3);
                                Object objRememberedValue6 = composer2.rememberedValue();
                                if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((SemanticsPropertyReceiver) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                            if (drawerState6.isOpen()) {
                                                final DrawerState drawerState7 = drawerState6;
                                                final CoroutineScope coroutineScope4 = coroutineScope3;
                                                SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                    public final Boolean m772invoke() {
                                                        if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                            BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }

                                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: Drawer.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ DrawerState $drawerState;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                            super(2, continuation);
                                                            this.$drawerState = drawerState;
                                                        }

                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new C00311(this.$drawerState, continuation);
                                                        }

                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                DrawerState drawerState = this.$drawerState;
                                                                this.label = 1;
                                                                if (drawerState.close(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue6);
                                }
                                SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i19) {
                                        if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                            }
                                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor3);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                                composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                                composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                            function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 1572864, 16);
                                composer2.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        drawerState3 = drawerState4;
                        z4 = z5;
                        j6 = scrimColor;
                        shape3 = shape5;
                        j4 = j7;
                        j5 = j8;
                        f3 = f4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i17) {
                                DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 196608;
                f2 = f;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        i12 = i3;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i8 = i12 | i16;
                    } else {
                        i12 = i3;
                    }
                    i8 = i12 | i16;
                } else {
                    i8 = i3;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i11 = 4194304;
                    } else {
                        i11 = 4194304;
                    }
                    i8 |= i11;
                }
                if ((100663296 & i) != 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i10 = 33554432;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 536870912;
                        } else {
                            i9 = 268435456;
                        }
                        i8 |= i9;
                    }
                    if ((306783379 & i8) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        drawerState3 = drawerState2;
                        z4 = z2;
                        shape3 = shape2;
                        f3 = f2;
                        j4 = j;
                        j5 = j2;
                        j6 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                                BoxWithConstraintsScope boxWithConstraintsScope2;
                                int i18;
                                if ((i17 & 6) == 0) {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                                } else {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17;
                                }
                                if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                                }
                                long constraints = boxWithConstraintsScope2.getConstraints();
                                if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                    throw new IllegalStateException("Drawer shouldn't have infinite width");
                                }
                                final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                                final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                                final DrawerState drawerState5 = drawerState4;
                                Object objRememberedValue2 = composer2.rememberedValue();
                                final float f6 = 0.0f;
                                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m768invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m768invoke() {
                                            drawerState5.setDensity$material_release(density);
                                            final float f7 = f5;
                                            final float f8 = f6;
                                            AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                    draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                    draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                                }
                                            }), null, 2, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                                boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                final DrawerState drawerState6 = drawerState4;
                                final boolean z7 = z5;
                                final CoroutineScope coroutineScope4 = coroutineScope3;
                                long j9 = scrimColor;
                                Shape shape6 = shape5;
                                long j10 = j7;
                                long j11 = j8;
                                float f7 = f4;
                                Function2<Composer, Integer, Unit> function4 = function2;
                                final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                                function4.invoke(composer2, 0);
                                composer2.endNode();
                                boolean zIsOpen = drawerState6.isOpen();
                                boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope4);
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m769invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m769invoke() {
                                            if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                            }
                                        }

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: Drawer.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ DrawerState $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = drawerState;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$drawerState, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object obj) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int i = this.label;
                                                if (i == 0) {
                                                    ResultKt.throwOnFailure(obj);
                                                    DrawerState drawerState = this.$drawerState;
                                                    this.label = 1;
                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                } else {
                                                    if (i != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    ResultKt.throwOnFailure(obj);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                Function0 function0 = (Function0) objRememberedValue3;
                                boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                                Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    final float f8 = 0.0f;
                                    objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                        public final Float m770invoke() {
                                            return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                                final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                                Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                                boolean zChanged4 = composer2.changed(drawerState6);
                                Object objRememberedValue5 = composer2.rememberedValue();
                                if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                        }

                                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                        public final long m771invokeBjo55l4(Density density3) {
                                            return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue5);
                                }
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                                boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope4);
                                Object objRememberedValue6 = composer2.rememberedValue();
                                if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((SemanticsPropertyReceiver) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                            if (drawerState6.isOpen()) {
                                                final DrawerState drawerState7 = drawerState6;
                                                final CoroutineScope coroutineScope5 = coroutineScope4;
                                                SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                    public final Boolean m772invoke() {
                                                        if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }

                                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: Drawer.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ DrawerState $drawerState;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                            super(2, continuation);
                                                            this.$drawerState = drawerState;
                                                        }

                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new C00311(this.$drawerState, continuation);
                                                        }

                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                DrawerState drawerState = this.$drawerState;
                                                                this.label = 1;
                                                                if (drawerState.close(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue6);
                                }
                                SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i19) {
                                        if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                            }
                                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor3);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                                composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                                composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                            function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 1572864, 16);
                                composer2.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        drawerState3 = drawerState4;
                        z4 = z5;
                        j6 = scrimColor;
                        shape3 = shape5;
                        j4 = j7;
                        j5 = j8;
                        f3 = f4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i17) {
                                DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope5 = coroutineScope4;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope5);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope5);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope6 = coroutineScope5;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope6, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        i12 = i3;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i8 = i12 | i16;
                    } else {
                        i12 = i3;
                    }
                    i8 = i12 | i16;
                } else {
                    i8 = i3;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i11 = 4194304;
                    } else {
                        i11 = 4194304;
                    }
                    i8 |= i11;
                }
                if ((100663296 & i) != 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i10 = 33554432;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 536870912;
                        } else {
                            i9 = 268435456;
                        }
                        i8 |= i9;
                    }
                    if ((306783379 & i8) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        drawerState3 = drawerState2;
                        z4 = z2;
                        shape3 = shape2;
                        f3 = f2;
                        j4 = j;
                        j5 = j2;
                        j6 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final CoroutineScope coroutineScope5 = (CoroutineScope) objRememberedValue;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                                BoxWithConstraintsScope boxWithConstraintsScope2;
                                int i18;
                                if ((i17 & 6) == 0) {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                                } else {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17;
                                }
                                if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                                }
                                long constraints = boxWithConstraintsScope2.getConstraints();
                                if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                    throw new IllegalStateException("Drawer shouldn't have infinite width");
                                }
                                final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                                final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                                final DrawerState drawerState5 = drawerState4;
                                Object objRememberedValue2 = composer2.rememberedValue();
                                final float f6 = 0.0f;
                                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m768invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m768invoke() {
                                            drawerState5.setDensity$material_release(density);
                                            final float f7 = f5;
                                            final float f8 = f6;
                                            AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                    draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                    draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                                }
                                            }), null, 2, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                                boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                final DrawerState drawerState6 = drawerState4;
                                final boolean z7 = z5;
                                final CoroutineScope coroutineScope6 = coroutineScope5;
                                long j9 = scrimColor;
                                Shape shape6 = shape5;
                                long j10 = j7;
                                long j11 = j8;
                                float f7 = f4;
                                Function2<Composer, Integer, Unit> function4 = function2;
                                final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                                function4.invoke(composer2, 0);
                                composer2.endNode();
                                boolean zIsOpen = drawerState6.isOpen();
                                boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope6);
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m769invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m769invoke() {
                                            if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt.launch$default(coroutineScope6, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                            }
                                        }

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: Drawer.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ DrawerState $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = drawerState;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$drawerState, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object obj) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int i = this.label;
                                                if (i == 0) {
                                                    ResultKt.throwOnFailure(obj);
                                                    DrawerState drawerState = this.$drawerState;
                                                    this.label = 1;
                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                } else {
                                                    if (i != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    ResultKt.throwOnFailure(obj);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                Function0 function0 = (Function0) objRememberedValue3;
                                boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                                Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    final float f8 = 0.0f;
                                    objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                        public final Float m770invoke() {
                                            return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                                final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                                Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                                boolean zChanged4 = composer2.changed(drawerState6);
                                Object objRememberedValue5 = composer2.rememberedValue();
                                if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                        }

                                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                        public final long m771invokeBjo55l4(Density density3) {
                                            return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue5);
                                }
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                                boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope6);
                                Object objRememberedValue6 = composer2.rememberedValue();
                                if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((SemanticsPropertyReceiver) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                            if (drawerState6.isOpen()) {
                                                final DrawerState drawerState7 = drawerState6;
                                                final CoroutineScope coroutineScope7 = coroutineScope6;
                                                SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                    public final Boolean m772invoke() {
                                                        if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                            BuildersKt.launch$default(coroutineScope7, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }

                                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: Drawer.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ DrawerState $drawerState;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                            super(2, continuation);
                                                            this.$drawerState = drawerState;
                                                        }

                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new C00311(this.$drawerState, continuation);
                                                        }

                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                DrawerState drawerState = this.$drawerState;
                                                                this.label = 1;
                                                                if (drawerState.close(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue6);
                                }
                                SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i19) {
                                        if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                            }
                                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor3);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                                composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                                composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                            function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 1572864, 16);
                                composer2.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        drawerState3 = drawerState4;
                        z4 = z5;
                        j6 = scrimColor;
                        shape3 = shape5;
                        j4 = j7;
                        j5 = j8;
                        f3 = f4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i17) {
                                DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope6 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope7 = coroutineScope6;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope7);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope7, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope7);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope8 = coroutineScope7;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope8, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 196608;
            f2 = f;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    i12 = i3;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i8 = i12 | i16;
                } else {
                    i12 = i3;
                }
                i8 = i12 | i16;
            } else {
                i8 = i3;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i11 = 4194304;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i10 = 33554432;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i8 |= i9;
                }
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope7 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope8 = coroutineScope7;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope8);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope8, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope8);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope9 = coroutineScope8;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope9, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((306783379 & i8) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                drawerState3 = drawerState2;
                z4 = z2;
                shape3 = shape2;
                f3 = f2;
                j4 = j;
                j5 = j2;
                j6 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope8 = (CoroutineScope) objRememberedValue;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                        BoxWithConstraintsScope boxWithConstraintsScope2;
                        int i18;
                        if ((i17 & 6) == 0) {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                        } else {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17;
                        }
                        if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                        }
                        long constraints = boxWithConstraintsScope2.getConstraints();
                        if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                        final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                        final DrawerState drawerState5 = drawerState4;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        final float f6 = 0.0f;
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m768invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m768invoke() {
                                    drawerState5.setDensity$material_release(density);
                                    final float f7 = f5;
                                    final float f8 = f6;
                                    AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                            draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                            draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                        boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                        final DrawerState drawerState6 = drawerState4;
                        final boolean z7 = z5;
                        final CoroutineScope coroutineScope9 = coroutineScope8;
                        long j9 = scrimColor;
                        Shape shape6 = shape5;
                        long j10 = j7;
                        long j11 = j8;
                        float f7 = f4;
                        Function2<Composer, Integer, Unit> function4 = function2;
                        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                        function4.invoke(composer2, 0);
                        composer2.endNode();
                        boolean zIsOpen = drawerState6.isOpen();
                        boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope9);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m769invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m769invoke() {
                                    if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt.launch$default(coroutineScope9, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                    }
                                }

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Drawer.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ DrawerState $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = drawerState;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$drawerState, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            DrawerState drawerState = this.$drawerState;
                                            this.label = 1;
                                            if (drawerState.close(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final float f8 = 0.0f;
                            objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Float m770invoke() {
                                    return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                        final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                        boolean zChanged4 = composer2.changed(drawerState6);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m771invokeBjo55l4(Density density3) {
                                    return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                        boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope9);
                        Object objRememberedValue6 = composer2.rememberedValue();
                        if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((SemanticsPropertyReceiver) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                    if (drawerState6.isOpen()) {
                                        final DrawerState drawerState7 = drawerState6;
                                        final CoroutineScope coroutineScope10 = coroutineScope9;
                                        SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                            public final Boolean m772invoke() {
                                                if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt.launch$default(coroutineScope10, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                }
                                                return Boolean.TRUE;
                                            }

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: Drawer.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                            static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ DrawerState $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = drawerState;
                                                }

                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new C00311(this.$drawerState, continuation);
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object obj) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    int i = this.label;
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(obj);
                                                        DrawerState drawerState = this.$drawerState;
                                                        this.label = 1;
                                                        if (drawerState.close(this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.throwOnFailure(obj);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }, 1, null);
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i19) {
                                if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                    }
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor3);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                    function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                drawerState3 = drawerState4;
                z4 = z5;
                j6 = scrimColor;
                shape3 = shape5;
                j4 = j7;
                j5 = j8;
                f3 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i17) {
                        DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                drawerState2 = drawerState;
                if (composerStartRestartGroup.changed(drawerState2)) {
                }
                i3 |= i14;
            } else {
                drawerState2 = drawerState;
            }
            i3 |= i14;
        } else {
            drawerState2 = drawerState;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i15;
                } else {
                    shape2 = shape;
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        i12 = i3;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i8 = i12 | i16;
                    } else {
                        i12 = i3;
                    }
                    i8 = i12 | i16;
                } else {
                    i8 = i3;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i11 = 4194304;
                    } else {
                        i11 = 4194304;
                    }
                    i8 |= i11;
                }
                if ((100663296 & i) != 0) {
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i10 = 33554432;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 536870912;
                        } else {
                            i9 = 268435456;
                        }
                        i8 |= i9;
                    }
                    if ((306783379 & i8) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        drawerState3 = drawerState2;
                        z4 = z2;
                        shape3 = shape2;
                        f3 = f2;
                        j4 = j;
                        j5 = j2;
                        j6 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                                i8 &= -897;
                            } else {
                                drawerStateRememberDrawerState = drawerState2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i8 &= -57345;
                            } else {
                                shape4 = shape2;
                            }
                            if (i6 != 0) {
                                fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                            } else {
                                fM764getElevationD9Ej5fM = f2;
                            }
                            if ((i2 & 64) != 0) {
                                backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                                i8 &= -3670017;
                            } else {
                                backgroundColor = j;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                                i8 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                i8 &= -234881025;
                            } else {
                                scrimColor = j3;
                            }
                            drawerState4 = drawerStateRememberDrawerState;
                            shape5 = shape4;
                            f4 = fM764getElevationD9Ej5fM;
                            j7 = backgroundColor;
                            j8 = jM745contentColorForek8zF_U;
                            z5 = z2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final CoroutineScope coroutineScope9 = (CoroutineScope) objRememberedValue;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                                BoxWithConstraintsScope boxWithConstraintsScope2;
                                int i18;
                                if ((i17 & 6) == 0) {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                                } else {
                                    boxWithConstraintsScope2 = boxWithConstraintsScope;
                                    i18 = i17;
                                }
                                if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                                }
                                long constraints = boxWithConstraintsScope2.getConstraints();
                                if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                    throw new IllegalStateException("Drawer shouldn't have infinite width");
                                }
                                final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                                final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                                final DrawerState drawerState5 = drawerState4;
                                Object objRememberedValue2 = composer2.rememberedValue();
                                final float f6 = 0.0f;
                                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m768invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m768invoke() {
                                            drawerState5.setDensity$material_release(density);
                                            final float f7 = f5;
                                            final float f8 = f6;
                                            AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                    draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                    draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                                }
                                            }), null, 2, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                                boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                final DrawerState drawerState6 = drawerState4;
                                final boolean z7 = z5;
                                final CoroutineScope coroutineScope10 = coroutineScope9;
                                long j9 = scrimColor;
                                Shape shape6 = shape5;
                                long j10 = j7;
                                long j11 = j8;
                                float f7 = f4;
                                Function2<Composer, Integer, Unit> function4 = function2;
                                final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                                if (composer2.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                                Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                                function4.invoke(composer2, 0);
                                composer2.endNode();
                                boolean zIsOpen = drawerState6.isOpen();
                                boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope10);
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m769invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m769invoke() {
                                            if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt.launch$default(coroutineScope10, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                            }
                                        }

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: Drawer.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ DrawerState $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = drawerState;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$drawerState, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object obj) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int i = this.label;
                                                if (i == 0) {
                                                    ResultKt.throwOnFailure(obj);
                                                    DrawerState drawerState = this.$drawerState;
                                                    this.label = 1;
                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                } else {
                                                    if (i != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    ResultKt.throwOnFailure(obj);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                Function0 function0 = (Function0) objRememberedValue3;
                                boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                                Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    final float f8 = 0.0f;
                                    objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                        public final Float m770invoke() {
                                            return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                                final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                                Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                                boolean zChanged4 = composer2.changed(drawerState6);
                                Object objRememberedValue5 = composer2.rememberedValue();
                                if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                        }

                                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                        public final long m771invokeBjo55l4(Density density3) {
                                            return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue5);
                                }
                                Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                                boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope10);
                                Object objRememberedValue6 = composer2.rememberedValue();
                                if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((SemanticsPropertyReceiver) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                            if (drawerState6.isOpen()) {
                                                final DrawerState drawerState7 = drawerState6;
                                                final CoroutineScope coroutineScope11 = coroutineScope10;
                                                SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                    public final Boolean m772invoke() {
                                                        if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                            BuildersKt.launch$default(coroutineScope11, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }

                                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: Drawer.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ DrawerState $drawerState;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                            super(2, continuation);
                                                            this.$drawerState = drawerState;
                                                        }

                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new C00311(this.$drawerState, continuation);
                                                        }

                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                DrawerState drawerState = this.$drawerState;
                                                                this.label = 1;
                                                                if (drawerState.close(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue6);
                                }
                                SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i19) {
                                        if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                            }
                                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor3);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                                composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                                composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                            function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 1572864, 16);
                                composer2.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        drawerState3 = drawerState4;
                        z4 = z5;
                        j6 = scrimColor;
                        shape3 = shape5;
                        j4 = j7;
                        j5 = j8;
                        f3 = f4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i17) {
                                DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope10 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope11 = coroutineScope10;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope11);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope11, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope11);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope12 = coroutineScope11;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope12, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 196608;
            f2 = f;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    i12 = i3;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i8 = i12 | i16;
                } else {
                    i12 = i3;
                }
                i8 = i12 | i16;
            } else {
                i8 = i3;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i11 = 4194304;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i10 = 33554432;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i8 |= i9;
                }
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope11 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope12 = coroutineScope11;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope12);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope12, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope12);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope13 = coroutineScope12;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope13, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((306783379 & i8) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                drawerState3 = drawerState2;
                z4 = z2;
                shape3 = shape2;
                f3 = f2;
                j4 = j;
                j5 = j2;
                j6 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope12 = (CoroutineScope) objRememberedValue;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                        BoxWithConstraintsScope boxWithConstraintsScope2;
                        int i18;
                        if ((i17 & 6) == 0) {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                        } else {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17;
                        }
                        if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                        }
                        long constraints = boxWithConstraintsScope2.getConstraints();
                        if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                        final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                        final DrawerState drawerState5 = drawerState4;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        final float f6 = 0.0f;
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m768invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m768invoke() {
                                    drawerState5.setDensity$material_release(density);
                                    final float f7 = f5;
                                    final float f8 = f6;
                                    AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                            draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                            draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                        boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                        final DrawerState drawerState6 = drawerState4;
                        final boolean z7 = z5;
                        final CoroutineScope coroutineScope13 = coroutineScope12;
                        long j9 = scrimColor;
                        Shape shape6 = shape5;
                        long j10 = j7;
                        long j11 = j8;
                        float f7 = f4;
                        Function2<Composer, Integer, Unit> function4 = function2;
                        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                        function4.invoke(composer2, 0);
                        composer2.endNode();
                        boolean zIsOpen = drawerState6.isOpen();
                        boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope13);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m769invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m769invoke() {
                                    if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt.launch$default(coroutineScope13, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                    }
                                }

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Drawer.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ DrawerState $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = drawerState;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$drawerState, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            DrawerState drawerState = this.$drawerState;
                                            this.label = 1;
                                            if (drawerState.close(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final float f8 = 0.0f;
                            objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Float m770invoke() {
                                    return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                        final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                        boolean zChanged4 = composer2.changed(drawerState6);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m771invokeBjo55l4(Density density3) {
                                    return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                        boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope13);
                        Object objRememberedValue6 = composer2.rememberedValue();
                        if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((SemanticsPropertyReceiver) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                    if (drawerState6.isOpen()) {
                                        final DrawerState drawerState7 = drawerState6;
                                        final CoroutineScope coroutineScope14 = coroutineScope13;
                                        SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                            public final Boolean m772invoke() {
                                                if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt.launch$default(coroutineScope14, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                }
                                                return Boolean.TRUE;
                                            }

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: Drawer.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                            static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ DrawerState $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = drawerState;
                                                }

                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new C00311(this.$drawerState, continuation);
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object obj) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    int i = this.label;
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(obj);
                                                        DrawerState drawerState = this.$drawerState;
                                                        this.label = 1;
                                                        if (drawerState.close(this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.throwOnFailure(obj);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }, 1, null);
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i19) {
                                if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                    }
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor3);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                    function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                drawerState3 = drawerState4;
                z4 = z5;
                j6 = scrimColor;
                shape3 = shape5;
                j4 = j7;
                j5 = j8;
                f3 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i17) {
                        DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i15;
            } else {
                shape2 = shape;
            }
            i3 |= i15;
        } else {
            shape2 = shape;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (composerStartRestartGroup.changed(f2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    i12 = i3;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i8 = i12 | i16;
                } else {
                    i12 = i3;
                }
                i8 = i12 | i16;
            } else {
                i8 = i3;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i11 = 4194304;
                } else {
                    i11 = 4194304;
                }
                i8 |= i11;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i10 = 33554432;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i8 |= i9;
                }
                if ((306783379 & i8) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    drawerState3 = drawerState2;
                    z4 = z2;
                    shape3 = shape2;
                    f3 = f2;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                            i8 &= -897;
                        } else {
                            drawerStateRememberDrawerState = drawerState2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 16) != 0) {
                            shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i8 &= -57345;
                        } else {
                            shape4 = shape2;
                        }
                        if (i6 != 0) {
                            fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                        } else {
                            fM764getElevationD9Ej5fM = f2;
                        }
                        if ((i2 & 64) != 0) {
                            backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                            i8 &= -3670017;
                        } else {
                            backgroundColor = j;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                            i8 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                            i8 &= -234881025;
                        } else {
                            scrimColor = j3;
                        }
                        drawerState4 = drawerStateRememberDrawerState;
                        shape5 = shape4;
                        f4 = fM764getElevationD9Ej5fM;
                        j7 = backgroundColor;
                        j8 = jM745contentColorForek8zF_U;
                        z5 = z2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope13 = (CoroutineScope) objRememberedValue;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                            BoxWithConstraintsScope boxWithConstraintsScope2;
                            int i18;
                            if ((i17 & 6) == 0) {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                            } else {
                                boxWithConstraintsScope2 = boxWithConstraintsScope;
                                i18 = i17;
                            }
                            if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                            }
                            long constraints = boxWithConstraintsScope2.getConstraints();
                            if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                            final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                            final DrawerState drawerState5 = drawerState4;
                            Object objRememberedValue2 = composer2.rememberedValue();
                            final float f6 = 0.0f;
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m768invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m768invoke() {
                                        drawerState5.setDensity$material_release(density);
                                        final float f7 = f5;
                                        final float f8 = f6;
                                        AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                                draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                                draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                            boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                            final DrawerState drawerState6 = drawerState4;
                            final boolean z7 = z5;
                            final CoroutineScope coroutineScope14 = coroutineScope13;
                            long j9 = scrimColor;
                            Shape shape6 = shape5;
                            long j10 = j7;
                            long j11 = j8;
                            float f7 = f4;
                            Function2<Composer, Integer, Unit> function4 = function2;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                            Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                            function4.invoke(composer2, 0);
                            composer2.endNode();
                            boolean zIsOpen = drawerState6.isOpen();
                            boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope14);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m769invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m769invoke() {
                                        if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt.launch$default(coroutineScope14, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                        }
                                    }

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: Drawer.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ DrawerState $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = drawerState;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$drawerState, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object obj) {
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int i = this.label;
                                            if (i == 0) {
                                                ResultKt.throwOnFailure(obj);
                                                DrawerState drawerState = this.$drawerState;
                                                this.label = 1;
                                                if (drawerState.close(this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                ResultKt.throwOnFailure(obj);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function0 = (Function0) objRememberedValue3;
                            boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                final float f8 = 0.0f;
                                objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Float m770invoke() {
                                        return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                            Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                            Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                            boolean zChanged4 = composer2.changed(drawerState6);
                            Object objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m771invokeBjo55l4(Density density3) {
                                        return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                            boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope14);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((SemanticsPropertyReceiver) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                        if (drawerState6.isOpen()) {
                                            final DrawerState drawerState7 = drawerState6;
                                            final CoroutineScope coroutineScope15 = coroutineScope14;
                                            SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m772invoke() {
                                                    if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt.launch$default(coroutineScope15, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                    }
                                                    return Boolean.TRUE;
                                                }

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Drawer.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ DrawerState $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = drawerState;
                                                    }

                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C00311(this.$drawerState, continuation);
                                                    }

                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            DrawerState drawerState = this.$drawerState;
                                                            this.label = 1;
                                                            if (drawerState.close(this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }, 1, null);
                                        }
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                        }
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor3);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                        function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    drawerState3 = drawerState4;
                    z4 = z5;
                    j6 = scrimColor;
                    shape3 = shape5;
                    j4 = j7;
                    j5 = j8;
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i17) {
                            DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((306783379 & i8) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                drawerState3 = drawerState2;
                z4 = z2;
                shape3 = shape2;
                f3 = f2;
                j4 = j;
                j5 = j2;
                j6 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope14 = (CoroutineScope) objRememberedValue;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                        BoxWithConstraintsScope boxWithConstraintsScope2;
                        int i18;
                        if ((i17 & 6) == 0) {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                        } else {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17;
                        }
                        if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                        }
                        long constraints = boxWithConstraintsScope2.getConstraints();
                        if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                        final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                        final DrawerState drawerState5 = drawerState4;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        final float f6 = 0.0f;
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m768invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m768invoke() {
                                    drawerState5.setDensity$material_release(density);
                                    final float f7 = f5;
                                    final float f8 = f6;
                                    AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                            draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                            draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                        boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                        final DrawerState drawerState6 = drawerState4;
                        final boolean z7 = z5;
                        final CoroutineScope coroutineScope15 = coroutineScope14;
                        long j9 = scrimColor;
                        Shape shape6 = shape5;
                        long j10 = j7;
                        long j11 = j8;
                        float f7 = f4;
                        Function2<Composer, Integer, Unit> function4 = function2;
                        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                        function4.invoke(composer2, 0);
                        composer2.endNode();
                        boolean zIsOpen = drawerState6.isOpen();
                        boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope15);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m769invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m769invoke() {
                                    if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt.launch$default(coroutineScope15, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                    }
                                }

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Drawer.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ DrawerState $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = drawerState;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$drawerState, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            DrawerState drawerState = this.$drawerState;
                                            this.label = 1;
                                            if (drawerState.close(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final float f8 = 0.0f;
                            objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Float m770invoke() {
                                    return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                        final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                        boolean zChanged4 = composer2.changed(drawerState6);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m771invokeBjo55l4(Density density3) {
                                    return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                        boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope15);
                        Object objRememberedValue6 = composer2.rememberedValue();
                        if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((SemanticsPropertyReceiver) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                    if (drawerState6.isOpen()) {
                                        final DrawerState drawerState7 = drawerState6;
                                        final CoroutineScope coroutineScope16 = coroutineScope15;
                                        SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                            public final Boolean m772invoke() {
                                                if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt.launch$default(coroutineScope16, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                }
                                                return Boolean.TRUE;
                                            }

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: Drawer.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                            static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ DrawerState $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = drawerState;
                                                }

                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new C00311(this.$drawerState, continuation);
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object obj) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    int i = this.label;
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(obj);
                                                        DrawerState drawerState = this.$drawerState;
                                                        this.label = 1;
                                                        if (drawerState.close(this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.throwOnFailure(obj);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }, 1, null);
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i19) {
                                if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                    }
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor3);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                    function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                drawerState3 = drawerState4;
                z4 = z5;
                j6 = scrimColor;
                shape3 = shape5;
                j4 = j7;
                j5 = j8;
                f3 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i17) {
                        DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 196608;
        f2 = f;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                i12 = i3;
                if (composerStartRestartGroup.changed(j)) {
                }
                i8 = i12 | i16;
            } else {
                i12 = i3;
            }
            i8 = i12 | i16;
        } else {
            i8 = i3;
        }
        if ((i & 12582912) != 0) {
            if ((i2 & 128) == 0) {
                i11 = 4194304;
            } else {
                i11 = 4194304;
            }
            i8 |= i11;
        }
        if ((100663296 & i) != 0) {
            if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                i10 = 33554432;
            } else {
                i10 = 33554432;
            }
            i8 |= i10;
        }
        if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i8 |= i9;
            }
            if ((306783379 & i8) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                drawerState3 = drawerState2;
                z4 = z2;
                shape3 = shape2;
                f3 = f2;
                j4 = j;
                j5 = j2;
                j6 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                        i8 &= -897;
                    } else {
                        drawerStateRememberDrawerState = drawerState2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i8 &= -57345;
                    } else {
                        shape4 = shape2;
                    }
                    if (i6 != 0) {
                        fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                    } else {
                        fM764getElevationD9Ej5fM = f2;
                    }
                    if ((i2 & 64) != 0) {
                        backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                        i8 &= -3670017;
                    } else {
                        backgroundColor = j;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                        i8 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                        i8 &= -234881025;
                    } else {
                        scrimColor = j3;
                    }
                    drawerState4 = drawerStateRememberDrawerState;
                    shape5 = shape4;
                    f4 = fM764getElevationD9Ej5fM;
                    j7 = backgroundColor;
                    j8 = jM745contentColorForek8zF_U;
                    z5 = z2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope15 = (CoroutineScope) objRememberedValue;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                        BoxWithConstraintsScope boxWithConstraintsScope2;
                        int i18;
                        if ((i17 & 6) == 0) {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                        } else {
                            boxWithConstraintsScope2 = boxWithConstraintsScope;
                            i18 = i17;
                        }
                        if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                        }
                        long constraints = boxWithConstraintsScope2.getConstraints();
                        if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                        final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                        final DrawerState drawerState5 = drawerState4;
                        Object objRememberedValue2 = composer2.rememberedValue();
                        final float f6 = 0.0f;
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m768invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m768invoke() {
                                    drawerState5.setDensity$material_release(density);
                                    final float f7 = f5;
                                    final float f8 = f6;
                                    AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                            draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                            draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                        boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                        final DrawerState drawerState6 = drawerState4;
                        final boolean z7 = z5;
                        final CoroutineScope coroutineScope16 = coroutineScope15;
                        long j9 = scrimColor;
                        Shape shape6 = shape5;
                        long j10 = j7;
                        long j11 = j8;
                        float f7 = f4;
                        Function2<Composer, Integer, Unit> function4 = function2;
                        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                        Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                        function4.invoke(composer2, 0);
                        composer2.endNode();
                        boolean zIsOpen = drawerState6.isOpen();
                        boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope16);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m769invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m769invoke() {
                                    if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt.launch$default(coroutineScope16, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                    }
                                }

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Drawer.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ DrawerState $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = drawerState;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$drawerState, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            DrawerState drawerState = this.$drawerState;
                                            this.label = 1;
                                            if (drawerState.close(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final float f8 = 0.0f;
                            objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Float m770invoke() {
                                    return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                        final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                        boolean zChanged4 = composer2.changed(drawerState6);
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m771invokeBjo55l4(Density density3) {
                                    return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                        boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope16);
                        Object objRememberedValue6 = composer2.rememberedValue();
                        if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((SemanticsPropertyReceiver) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                    if (drawerState6.isOpen()) {
                                        final DrawerState drawerState7 = drawerState6;
                                        final CoroutineScope coroutineScope17 = coroutineScope16;
                                        SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                            public final Boolean m772invoke() {
                                                if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt.launch$default(coroutineScope17, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                                }
                                                return Boolean.TRUE;
                                            }

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: Drawer.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                            static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ DrawerState $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = drawerState;
                                                }

                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new C00311(this.$drawerState, continuation);
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object obj) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    int i = this.label;
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(obj);
                                                        DrawerState drawerState = this.$drawerState;
                                                        this.label = 1;
                                                        if (drawerState.close(this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                    } else {
                                                        if (i != 1) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        }
                                                        ResultKt.throwOnFailure(obj);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }, 1, null);
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i19) {
                                if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                    }
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor3);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                    function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                drawerState3 = drawerState4;
                z4 = z5;
                j6 = scrimColor;
                shape3 = shape5;
                j4 = j7;
                j5 = j8;
                f3 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i17) {
                        DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((306783379 & i8) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i8 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            drawerState3 = drawerState2;
            z4 = z2;
            shape3 = shape2;
            f3 = f2;
            j4 = j;
            j5 = j2;
            j6 = j3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                    i8 &= -897;
                } else {
                    drawerStateRememberDrawerState = drawerState2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i8 &= -57345;
                } else {
                    shape4 = shape2;
                }
                if (i6 != 0) {
                    fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                } else {
                    fM764getElevationD9Ej5fM = f2;
                }
                if ((i2 & 64) != 0) {
                    backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                    i8 &= -3670017;
                } else {
                    backgroundColor = j;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                    i8 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                    i8 &= -234881025;
                } else {
                    scrimColor = j3;
                }
                drawerState4 = drawerStateRememberDrawerState;
                shape5 = shape4;
                f4 = fM764getElevationD9Ej5fM;
                j7 = backgroundColor;
                j8 = jM745contentColorForek8zF_U;
                z5 = z2;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    drawerStateRememberDrawerState = rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
                    i8 &= -897;
                } else {
                    drawerStateRememberDrawerState = drawerState2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    shape4 = DrawerDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i8 &= -57345;
                } else {
                    shape4 = shape2;
                }
                if (i6 != 0) {
                    fM764getElevationD9Ej5fM = DrawerDefaults.INSTANCE.m764getElevationD9Ej5fM();
                } else {
                    fM764getElevationD9Ej5fM = f2;
                }
                if ((i2 & 64) != 0) {
                    backgroundColor = DrawerDefaults.INSTANCE.getBackgroundColor(composerStartRestartGroup, 6);
                    i8 &= -3670017;
                } else {
                    backgroundColor = j;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(backgroundColor, composerStartRestartGroup, (i8 >> 18) & 14);
                    i8 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                    i8 &= -234881025;
                } else {
                    scrimColor = j3;
                }
                drawerState4 = drawerStateRememberDrawerState;
                shape5 = shape4;
                f4 = fM764getElevationD9Ej5fM;
                j7 = backgroundColor;
                j8 = jM745contentColorForek8zF_U;
                z5 = z2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1305806945, i8, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:465)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope16 = (CoroutineScope) objRememberedValue;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i17) {
                    BoxWithConstraintsScope boxWithConstraintsScope2;
                    int i18;
                    if ((i17 & 6) == 0) {
                        boxWithConstraintsScope2 = boxWithConstraintsScope;
                        i18 = i17 | (composer2.changed(boxWithConstraintsScope2) ? 4 : 2);
                    } else {
                        boxWithConstraintsScope2 = boxWithConstraintsScope;
                        i18 = i17;
                    }
                    if (!composer2.shouldExecute((i18 & 19) != 18, i18 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(816674999, i18, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:468)");
                    }
                    long constraints = boxWithConstraintsScope2.getConstraints();
                    if (!Constraints.m2730getHasBoundedWidthimpl(constraints)) {
                        throw new IllegalStateException("Drawer shouldn't have infinite width");
                    }
                    final float f5 = -Constraints.m2734getMaxWidthimpl(constraints);
                    final Density density = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                    boolean zChanged = composer2.changed(drawerState4) | composer2.changed(density) | composer2.changed(f5);
                    final DrawerState drawerState5 = drawerState4;
                    Object objRememberedValue2 = composer2.rememberedValue();
                    final float f6 = 0.0f;
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m768invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m768invoke() {
                                drawerState5.setDensity$material_release(density);
                                final float f7 = f5;
                                final float f8 = f6;
                                AnchoredDraggableState.updateAnchors$default(drawerState5.getAnchoredDraggableState$material_release(), AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((DraggableAnchorsConfig<DrawerValue>) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(DraggableAnchorsConfig<DrawerValue> draggableAnchorsConfig) {
                                        draggableAnchorsConfig.at(DrawerValue.Closed, f7);
                                        draggableAnchorsConfig.at(DrawerValue.Open, f8);
                                    }
                                }), null, 2, null);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    EffectsKt.SideEffect((Function0) objRememberedValue2, composer2, 0);
                    boolean z6 = composer2.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(companion, drawerState4.getAnchoredDraggableState$material_release(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                    final DrawerState drawerState6 = drawerState4;
                    final boolean z7 = z5;
                    final CoroutineScope coroutineScope17 = coroutineScope16;
                    long j9 = scrimColor;
                    Shape shape6 = shape5;
                    long j10 = j7;
                    long j11 = j8;
                    float f7 = f4;
                    Function2<Composer, Integer, Unit> function4 = function2;
                    final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5 = function3;
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnchoredDraggable$default);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer2);
                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1160constructorimpl2 = Updater.m1160constructorimpl(composer2);
                    Updater.m1161setimpl(composerM1160constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1161setimpl(composerM1160constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                    if (composerM1160constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1160constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1160constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m1161setimpl(composerM1160constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
                    function4.invoke(composer2, 0);
                    composer2.endNode();
                    boolean zIsOpen = drawerState6.isOpen();
                    boolean zChanged2 = composer2.changed(z7) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope17);
                    Object objRememberedValue3 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m769invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m769invoke() {
                                if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                    BuildersKt.launch$default(coroutineScope17, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(drawerState6, null), 3, (Object) null);
                                }
                            }

                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: Drawer.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ DrawerState $drawerState;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(DrawerState drawerState, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$drawerState = drawerState;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$drawerState, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.label;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        DrawerState drawerState = this.$drawerState;
                                        this.label = 1;
                                        if (drawerState.close(this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (i != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function0 = (Function0) objRememberedValue3;
                    boolean zChanged3 = composer2.changed(f5) | composer2.changed(drawerState6);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final float f8 = 0.0f;
                        objRememberedValue4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                            public final Float m770invoke() {
                                return Float.valueOf(DrawerKt.calculateFraction(f5, f8, drawerState6.requireOffset$material_release()));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    DrawerKt.m766ScrimBx497Mc(zIsOpen, function0, (Function0) objRememberedValue4, j9, composer2, 0);
                    final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m828getNavigationMenuUdPEhr4(), composer2, 6);
                    Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                    Modifier modifierM365sizeInqDBjuR0 = SizeKt.m365sizeInqDBjuR0(companion, density2.mo254toDpu2uoSUM(Constraints.m2736getMinWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2735getMinHeightimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2734getMaxWidthimpl(constraints)), density2.mo254toDpu2uoSUM(Constraints.m2733getMaxHeightimpl(constraints)));
                    boolean zChanged4 = composer2.changed(drawerState6);
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return IntOffset.m2781boximpl(m771invokeBjo55l4((Density) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m771invokeBjo55l4(Density density3) {
                                return IntOffsetKt.IntOffset(MathKt.roundToInt(drawerState6.requireOffset$material_release()), 0);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    Modifier modifierM349paddingqDBjuR0$default = PaddingKt.m349paddingqDBjuR0$default(OffsetKt.offset(modifierM365sizeInqDBjuR0, (Function1) objRememberedValue5), 0.0f, 0.0f, DrawerKt.EndDrawerPadding, 0.0f, 11, null);
                    boolean zChanged5 = composer2.changed(strM832getString4foXLRw) | composer2.changed(drawerState6) | composer2.changedInstance(coroutineScope17);
                    Object objRememberedValue6 = composer2.rememberedValue();
                    if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, strM832getString4foXLRw);
                                if (drawerState6.isOpen()) {
                                    final DrawerState drawerState7 = drawerState6;
                                    final CoroutineScope coroutineScope18 = coroutineScope17;
                                    SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                        public final Boolean m772invoke() {
                                            if (((Boolean) drawerState7.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt.launch$default(coroutineScope18, (CoroutineContext) null, (CoroutineStart) null, new C00311(drawerState7, null), 3, (Object) null);
                                            }
                                            return Boolean.TRUE;
                                        }

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: Drawer.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
                                        static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ DrawerState $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            C00311(DrawerState drawerState, Continuation<? super C00311> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = drawerState;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new C00311(this.$drawerState, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object obj) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int i = this.label;
                                                if (i == 0) {
                                                    ResultKt.throwOnFailure(obj);
                                                    DrawerState drawerState = this.$drawerState;
                                                    this.label = 1;
                                                    if (drawerState.close(this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                } else {
                                                    if (i != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    ResultKt.throwOnFailure(obj);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }, 1, null);
                                }
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    SurfaceKt.m833SurfaceFjzlyU(SemanticsModifierKt.semantics$default(modifierM349paddingqDBjuR0$default, false, (Function1) objRememberedValue6, 1, null), shape6, j10, j11, null, f7, ComposableLambdaKt.rememberComposableLambda(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i19) {
                            if (composer3.shouldExecute((i19 & 3) != 2, i19 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1941234439, i19, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:544)");
                                }
                                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                                if (composer3.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor3);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM1160constructorimpl3 = Updater.m1160constructorimpl(composer3);
                                Updater.m1161setimpl(composerM1160constructorimpl3, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM1160constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                    composerM1160constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
                                function6.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composer2, 54), composer2, 1572864, 16);
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            drawerState3 = drawerState4;
            z4 = z5;
            j6 = scrimColor;
            shape3 = shape5;
            j4 = j7;
            j5 = j8;
            f3 = f4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i17) {
                    DrawerKt.m765ModalDrawerGs3lGvM(function3, modifier3, drawerState3, z4, shape3, f3, j4, j5, j6, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Scrim-Bx497Mc, reason: not valid java name */
    public static final void m766ScrimBx497Mc(final boolean z, final Function0<Unit> function0, final Function0<Float> function1, final long j, Composer composer, final int i) {
        int i2;
        Modifier modifierSemantics;
        Composer composerStartRestartGroup = composer.startRestartGroup(1983403750);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? KeyResolver23.KEY_LENGTH : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1983403750, i2, -1, "androidx.compose.material.Scrim (Drawer.kt:755)");
            }
            final String strM832getString4foXLRw = Strings_androidKt.m832getString4foXLRw(Strings.INSTANCE.m824getCloseDrawerUdPEhr4(), composerStartRestartGroup, 6);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(487534424);
                Modifier.Companion companion = Modifier.INSTANCE;
                int i3 = i2 & 112;
                boolean z2 = i3 == 32;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new DrawerKt$Scrim$dismissDrawer$1$1(function0, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierThen = companion.then(new SuspendPointerInputElement(function0, null, null, new SuspendingPointerInputFilterKt$sam$androidx_compose_ui_input_pointer_PointerInputEventHandler$0((Function2) objRememberedValue), 6, null));
                boolean zChanged = (i3 == 32) | composerStartRestartGroup.changed(strM832getString4foXLRw);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$dismissDrawer$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, strM832getString4foXLRw);
                            final Function0<Unit> function2 = function0;
                            SemanticsPropertiesKt.onClick$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$Scrim$dismissDrawer$2$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Boolean m774invoke() {
                                    function2.invoke();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                modifierSemantics = SemanticsModifierKt.semantics(modifierThen, true, (Function1) objRememberedValue2);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(487858498);
                composerStartRestartGroup.endReplaceGroup();
                modifierSemantics = Modifier.INSTANCE;
            }
            Modifier modifierThen2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifierSemantics);
            boolean z3 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((DrawScope) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope) {
                        DrawScope.m1663drawRectnJ9OG0$default(drawScope, j, 0L, 0L, ((Number) function1.invoke()).floatValue(), null, null, 0, 118, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            CanvasKt.Canvas(modifierThen2, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    DrawerKt.m766ScrimBx497Mc(z, function0, function1, j, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    static {
        float f = 56;
        EndDrawerPadding = Dp.m2752constructorimpl(f);
        DrawerPositionalThreshold = Dp.m2752constructorimpl(f);
    }
}
