package com.go.disney.disneycruise.widget.composables;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.disney.wdpro.support.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProgressWheel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aA\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "barWidth", "Landroidx/compose/ui/graphics/Color;", "barColor", "rimColor", "rimWidth", "", "ProgressWheel-3URcg1E", "(Landroidx/compose/ui/Modifier;FJJFLandroidx/compose/runtime/Composer;II)V", "ProgressWheel", "", "rawProgress", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nProgressWheel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressWheel.kt\ncom/go/disney/disneycruise/widget/composables/ProgressWheelKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,147:1\n60#2:148\n1247#3,6:149\n85#4:155\n*S KotlinDebug\n*F\n+ 1 ProgressWheel.kt\ncom/go/disney/disneycruise/widget/composables/ProgressWheelKt\n*L\n95#1:148\n97#1:149,6\n62#1:155\n*E\n"})
public final class ProgressWheelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressWheel_3URcg1E$lambda$3(Modifier modifier, float f, long j, long j2, float f2, int i, int i2, Composer composer, int i3) {
        m1835ProgressWheel3URcg1E(modifier, f, j, j2, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01df  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x020a  */
    /* JADX WARN: Code duplicated, block: B:128:0x022f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0241  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:86:0x0153  */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:90:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173  */
    /* JADX WARN: Code duplicated, block: B:97:0x017b  */
    /* JADX WARN: Code duplicated, block: B:98:0x017e  */
    /* JADX INFO: renamed from: ProgressWheel-3URcg1E, reason: not valid java name */
    public static final void m1835ProgressWheel3URcg1E(Modifier modifier, float f, long j, long j2, float f2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        float fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
        long jColorResource;
        long jColorResource2;
        Modifier modifier3;
        float fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2;
        final float f3;
        State stateAnimateFloat;
        boolean z;
        float fProgressWheel_3URcg1E$lambda$0;
        float f4;
        float f5;
        final float f6;
        float f7;
        boolean z2;
        final float f8;
        boolean zChanged;
        Object objRememberedValue;
        final long j3;
        final long j4;
        final float f9;
        final float f10;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        int i5;
        Composer composerStartRestartGroup = composer.startRestartGroup(-161877289);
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
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = f;
                i3 |= composerStartRestartGroup.changed(fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                jColorResource = j;
                if ((i2 & 4) == 0 || !composerStartRestartGroup.changed(jColorResource)) {
                    i5 = 128;
                } else {
                    i5 = 256;
                }
                i3 |= i5;
            } else {
                jColorResource = j;
            }
            if ((i & 3072) == 0) {
                jColorResource2 = j2;
                if ((i2 & 8) == 0 || !composerStartRestartGroup.changed(jColorResource2)) {
                    i4 = 1024;
                } else {
                    i4 = 2048;
                }
                i3 |= i4;
            } else {
                jColorResource2 = j2;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                    }
                    if ((i2 & 4) != 0) {
                        jColorResource = ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0);
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        jColorResource2 = ColorResources_androidKt.colorResource(R.color.loader_gray_bar, composerStartRestartGroup, 0);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                    } else {
                        fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                    }
                    f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    modifier3 = modifier2;
                    f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-161877289, i3, -1, "com.go.disney.disneycruise.widget.composables.ProgressWheel (ProgressWheel.kt:53)");
                }
                stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("ProgressWheelTransition", composerStartRestartGroup, 6, 0), 0.0f, 720.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2000, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "ProgressWheelArc", composerStartRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
                if (ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat) <= 360.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    fProgressWheel_3URcg1E$lambda$0 = ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
                } else {
                    fProgressWheel_3URcg1E$lambda$0 = 720.0f - ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
                }
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
                }
                if (z) {
                    f5 = fProgressWheel_3URcg1E$lambda$0;
                } else {
                    f5 = 0.0f;
                }
                f6 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
                if (z) {
                    f7 = fProgressWheel_3URcg1E$lambda$0 - 16.0f;
                } else {
                    f7 = f6 - 16.0f;
                }
                Modifier modifierRotate = RotateKt.rotate(PaddingKt.padding-3ABfNKs(SizeKt.size-3ABfNKs(modifier3, Dimens.INSTANCE.m1828getPROGRESS_WHEEL_CANVAS_SIZED9Ej5fM()), Dp.constructor-impl(f3 / 2)), -90.0f);
                composerStartRestartGroup.startReplaceGroup(343463676);
                Modifier modifier4 = modifier3;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f8 = fProgressWheel_3URcg1E$lambda$0;
                zChanged = ((((i3 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changed(jColorResource2)) || (i3 & 3072) == 2048) | z2 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jColorResource)) || (i3 & 384) == 256) | composerStartRestartGroup.changed(f4) | composerStartRestartGroup.changed(fProgressWheel_3URcg1E$lambda$0) | composerStartRestartGroup.changed(f5) | composerStartRestartGroup.changed(f6) | composerStartRestartGroup.changed(f7);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final float f11 = f7;
                    final float f12 = f4;
                    final float f13 = f5;
                    j3 = jColorResource;
                    j4 = jColorResource2;
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$2$lambda$1(f3, j3, f12, f8, j4, f13, f6, f11, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    j3 = jColorResource;
                    j4 = jColorResource2;
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierRotate, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2;
                f10 = f3;
                jColorResource = j3;
                j5 = j4;
                modifier2 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f9 = f2;
                f10 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
                j5 = jColorResource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier2;
                final long j6 = jColorResource;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$3(modifier5, f10, j6, j5, f9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = f;
        if ((i & 384) == 0) {
            jColorResource = j;
            if ((i2 & 4) == 0) {
                i5 = 128;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        } else {
            jColorResource = j;
        }
        if ((i & 3072) == 0) {
            jColorResource2 = j2;
            if ((i2 & 8) == 0) {
                i4 = 1024;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        } else {
            jColorResource2 = j2;
        }
        if ((i3 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                }
                if ((i2 & 4) != 0) {
                    jColorResource = ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    jColorResource2 = ColorResources_androidKt.colorResource(R.color.loader_gray_bar, composerStartRestartGroup, 0);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                } else {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                }
                f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                }
                if ((i2 & 4) != 0) {
                    jColorResource = ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    jColorResource2 = ColorResources_androidKt.colorResource(R.color.loader_gray_bar, composerStartRestartGroup, 0);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                } else {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                }
                f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-161877289, i3, -1, "com.go.disney.disneycruise.widget.composables.ProgressWheel (ProgressWheel.kt:53)");
            }
            stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("ProgressWheelTransition", composerStartRestartGroup, 6, 0), 0.0f, 720.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2000, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "ProgressWheelArc", composerStartRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            if (ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat) <= 360.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fProgressWheel_3URcg1E$lambda$0 = ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
            } else {
                fProgressWheel_3URcg1E$lambda$0 = 720.0f - ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
            }
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
            }
            if (z) {
                f5 = fProgressWheel_3URcg1E$lambda$0;
            } else {
                f5 = 0.0f;
            }
            f6 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
            if (z) {
                f7 = fProgressWheel_3URcg1E$lambda$0 - 16.0f;
            } else {
                f7 = f6 - 16.0f;
            }
            Modifier modifierRotate2 = RotateKt.rotate(PaddingKt.padding-3ABfNKs(SizeKt.size-3ABfNKs(modifier3, Dimens.INSTANCE.m1828getPROGRESS_WHEEL_CANVAS_SIZED9Ej5fM()), Dp.constructor-impl(f3 / 2)), -90.0f);
            composerStartRestartGroup.startReplaceGroup(343463676);
            Modifier modifier6 = modifier3;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            f8 = fProgressWheel_3URcg1E$lambda$0;
            zChanged = ((((i3 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changed(jColorResource2)) || (i3 & 3072) == 2048) | z2 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jColorResource)) || (i3 & 384) == 256) | composerStartRestartGroup.changed(f4) | composerStartRestartGroup.changed(fProgressWheel_3URcg1E$lambda$0) | composerStartRestartGroup.changed(f5) | composerStartRestartGroup.changed(f6) | composerStartRestartGroup.changed(f7);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                final float f14 = f7;
                final float f15 = f4;
                final float f16 = f5;
                j3 = jColorResource;
                j4 = jColorResource2;
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$2$lambda$1(f3, j3, f15, f8, j4, f16, f6, f14, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final float f17 = f7;
                final float f18 = f4;
                final float f19 = f5;
                j3 = jColorResource;
                j4 = jColorResource2;
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$2$lambda$1(f3, j3, f18, f8, j4, f19, f6, f17, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierRotate2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f9 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2;
            f10 = f3;
            jColorResource = j3;
            j5 = j4;
            modifier2 = modifier6;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                }
                if ((i2 & 4) != 0) {
                    jColorResource = ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    jColorResource2 = ColorResources_androidKt.colorResource(R.color.loader_gray_bar, composerStartRestartGroup, 0);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                } else {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                }
                f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                }
                if ((i2 & 4) != 0) {
                    jColorResource = ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    jColorResource2 = ColorResources_androidKt.colorResource(R.color.loader_gray_bar, composerStartRestartGroup, 0);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = Dimens.INSTANCE.m1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM();
                } else {
                    fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2 = f2;
                }
                f3 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-161877289, i3, -1, "com.go.disney.disneycruise.widget.composables.ProgressWheel (ProgressWheel.kt:53)");
            }
            stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("ProgressWheelTransition", composerStartRestartGroup, 6, 0), 0.0f, 720.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2000, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "ProgressWheelArc", composerStartRestartGroup, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            if (ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat) <= 360.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fProgressWheel_3URcg1E$lambda$0 = ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
            } else {
                fProgressWheel_3URcg1E$lambda$0 = 720.0f - ProgressWheel_3URcg1E$lambda$0(stateAnimateFloat);
            }
            if (z) {
                f4 = 0.0f;
            } else {
                f4 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
            }
            if (z) {
                f5 = fProgressWheel_3URcg1E$lambda$0;
            } else {
                f5 = 0.0f;
            }
            f6 = 360.0f - fProgressWheel_3URcg1E$lambda$0;
            if (z) {
                f7 = fProgressWheel_3URcg1E$lambda$0 - 16.0f;
            } else {
                f7 = f6 - 16.0f;
            }
            Modifier modifierRotate3 = RotateKt.rotate(PaddingKt.padding-3ABfNKs(SizeKt.size-3ABfNKs(modifier3, Dimens.INSTANCE.m1828getPROGRESS_WHEEL_CANVAS_SIZED9Ej5fM()), Dp.constructor-impl(f3 / 2)), -90.0f);
            composerStartRestartGroup.startReplaceGroup(343463676);
            Modifier modifier7 = modifier3;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            f8 = fProgressWheel_3URcg1E$lambda$0;
            zChanged = ((((i3 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changed(jColorResource2)) || (i3 & 3072) == 2048) | z2 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jColorResource)) || (i3 & 384) == 256) | composerStartRestartGroup.changed(f4) | composerStartRestartGroup.changed(fProgressWheel_3URcg1E$lambda$0) | composerStartRestartGroup.changed(f5) | composerStartRestartGroup.changed(f6) | composerStartRestartGroup.changed(f7);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                final float f110 = f7;
                final float f111 = f4;
                final float f112 = f5;
                j3 = jColorResource;
                j4 = jColorResource2;
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$2$lambda$1(f3, j3, f111, f8, j4, f112, f6, f110, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final float f113 = f7;
                final float f114 = f4;
                final float f115 = f5;
                j3 = jColorResource;
                j4 = jColorResource2;
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$2$lambda$1(f3, j3, f114, f8, j4, f115, f6, f113, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierRotate3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f9 = fM1830getPROGRESS_WHEEL_STROKE_WIDTHD9Ej5fM2;
            f10 = f3;
            jColorResource = j3;
            j5 = j4;
            modifier2 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier8 = modifier2;
            final long j7 = jColorResource;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ProgressWheelKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ProgressWheelKt.ProgressWheel_3URcg1E$lambda$3(modifier8, f10, j7, j5, f9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float ProgressWheel_3URcg1E$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressWheel_3URcg1E$lambda$2$lambda$1(float f, long j, float f2, float f3, long j2, float f4, float f5, float f6, DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "$this$Canvas");
        Stroke stroke = new Stroke(drawScope.toPx-0680j_4(f), 0.0f, StrokeCap.Companion.getButt-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null);
        DrawScope.drawArc-yD3GUKo$default(drawScope, j, f2, f3, false, 0L, drawScope.getSize-NH-jbRc(), 0.0f, stroke, (ColorFilter) null, 0, 848, (Object) null);
        DrawScope.drawArc-yD3GUKo$default(drawScope, j2, f4, f5, false, 0L, drawScope.getSize-NH-jbRc(), 0.0f, stroke, (ColorFilter) null, 0, 848, (Object) null);
        DrawScope.drawArc-yD3GUKo$default(drawScope, Color.Companion.getWhite-0d7_KjU(), f6, 16.0f, false, 0L, drawScope.getSize-NH-jbRc(), 0.0f, stroke, (ColorFilter) null, 0, 848, (Object) null);
        return Unit.INSTANCE;
    }
}
