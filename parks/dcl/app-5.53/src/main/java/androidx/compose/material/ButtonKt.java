package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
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
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008c\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008c\u0001\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u0018¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/material/ButtonElevation;", "elevation", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/material/ButtonColors;", "colors", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "content", "Button", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/ButtonElevation;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material/ButtonColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "OutlinedButton", "TextButton", "Landroidx/compose/ui/graphics/Color;", "contentColor", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,616:1\n1247#2,6:617\n149#3:623\n85#4:624\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonKt\n*L\n109#1:617,6\n119#1:623\n110#1:624\n*E\n"})
public final class ButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long Button$lambda$1(State<Color> state) {
        return state.getValue().getValue();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x0127  */
    /* JADX WARN: Code duplicated, block: B:113:0x0137  */
    /* JADX WARN: Code duplicated, block: B:114:0x0139  */
    /* JADX WARN: Code duplicated, block: B:117:0x0142  */
    /* JADX WARN: Code duplicated, block: B:119:0x0153  */
    /* JADX WARN: Code duplicated, block: B:133:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0184  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x018d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0191  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:144:0x019a  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:160:0x0209  */
    /* JADX WARN: Code duplicated, block: B:163:0x0215  */
    /* JADX WARN: Code duplicated, block: B:165:0x0220  */
    /* JADX WARN: Code duplicated, block: B:167:0x0232  */
    /* JADX WARN: Code duplicated, block: B:169:0x023f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0290  */
    /* JADX WARN: Code duplicated, block: B:174:0x029a  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:183:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:186:0x0314  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x010c  */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    public static final void Button(final Function0<Unit> function0, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        ButtonElevation buttonElevationM712elevationR_JCAzs;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ?? r14;
        boolean z3;
        Composer composer2;
        final Shape shape2;
        final BorderStroke borderStroke2;
        final Modifier modifier3;
        final boolean z4;
        final MutableInteractionSource mutableInteractionSource3;
        final ButtonElevation buttonElevation2;
        final ButtonColors buttonColors2;
        final PaddingValues paddingValues2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        boolean z5;
        MutableInteractionSource mutableInteractionSource4;
        int i14;
        Shape small;
        BorderStroke borderStroke3;
        Composer composer3;
        boolean z6;
        ButtonColors buttonColorsM711buttonColorsro_MJ88;
        final PaddingValues contentPadding;
        Shape shape3;
        BorderStroke borderStroke4;
        boolean z7;
        int i15;
        ?? r6;
        MutableInteractionSource mutableInteractionSource5;
        int i16;
        State<Dp> stateElevation;
        float fM2752constructorimpl;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2116133464);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i17 = i2 & 2;
        if (i17 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if ((i2 & 16) == 0) {
                            buttonElevationM712elevationR_JCAzs = buttonElevation;
                            int i18 = composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs) ? 16384 : 8192;
                            i3 |= i18;
                        } else {
                            buttonElevationM712elevationR_JCAzs = buttonElevation;
                        }
                        i3 |= i18;
                    } else {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                    }
                    if ((196608 & i) != 0) {
                        i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(borderStroke)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i11 = 67108864;
                            } else {
                                i11 = 33554432;
                            }
                            i3 |= i11;
                        }
                        if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            i3 |= 805306368;
                        } else if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i12 = 536870912;
                            } else {
                                i12 = 268435456;
                            }
                            i3 |= i12;
                        }
                        i13 = i3;
                        r14 = 1;
                        if ((306783379 & i13) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i17 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i4 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z2;
                                }
                                if (i6 != 0) {
                                    mutableInteractionSource4 = null;
                                } else {
                                    mutableInteractionSource4 = mutableInteractionSource2;
                                }
                                if ((i2 & 16) != 0) {
                                    i14 = i13 & (-57345);
                                    buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                } else {
                                    i14 = i13;
                                }
                                if ((i2 & 32) != 0) {
                                    small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                    i14 &= -458753;
                                } else {
                                    small = shape;
                                }
                                if (i8 != 0) {
                                    borderStroke3 = null;
                                } else {
                                    borderStroke3 = borderStroke;
                                }
                                if ((i2 & 128) != 0) {
                                    z6 = false;
                                    buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                    composer3 = composerStartRestartGroup;
                                    i14 &= -29360129;
                                } else {
                                    composer3 = composerStartRestartGroup;
                                    z6 = false;
                                    buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                                }
                                if (i10 != 0) {
                                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                                } else {
                                    contentPadding = paddingValues;
                                }
                                shape3 = small;
                                borderStroke4 = borderStroke3;
                                z7 = z5;
                                modifier2 = modifier4;
                                i15 = i14;
                                r6 = z6;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                i15 = (i2 & 16) != 0 ? i13 & (-57345) : i13;
                                if ((i2 & 32) != 0) {
                                    i15 &= -458753;
                                }
                                if ((i2 & 128) != 0) {
                                    i15 &= -29360129;
                                }
                                shape3 = shape;
                                borderStroke4 = borderStroke;
                                z7 = z2;
                                mutableInteractionSource4 = mutableInteractionSource2;
                                r14 = 1;
                                r6 = 0;
                                contentPadding = paddingValues;
                                composer3 = composerStartRestartGroup;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            composer3.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                            }
                            if (mutableInteractionSource4 == null) {
                                composer3.startReplaceGroup(1050689923);
                                objRememberedValue = composer3.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(-243202092);
                                composer3.endReplaceGroup();
                                mutableInteractionSource5 = mutableInteractionSource4;
                            }
                            i16 = i15 >> 6;
                            int i19 = (i16 & 14) | ((i15 >> 18) & 112);
                            final State<Color> stateContentColor = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i19);
                            stateElevation = null;
                            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((SemanticsPropertyReceiver) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                                }
                            }, r14, null);
                            long value = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i19).getValue().getValue();
                            long jM1453copywmQWz5c$default = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                            if (buttonElevationM712elevationR_JCAzs == null) {
                                composer3.startReplaceGroup(1051096580);
                            } else {
                                composer3.startReplaceGroup(-243188323);
                                stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                            }
                            composer3.endReplaceGroup();
                            if (stateElevation != null) {
                                fM2752constructorimpl = stateElevation.getValue().getValue();
                            } else {
                                fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                            }
                            Composer composer4 = composer3;
                            SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default, z7, shape3, value, jM1453copywmQWz5c$default, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i20) {
                                    if (composer5.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                        }
                                        ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor))));
                                        final PaddingValues paddingValues3 = contentPadding;
                                        final Function3<RowScope, Composer, Integer, Unit> function4 = function3;
                                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer6, int i21) {
                                                if (!composer6.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                                    composer6.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                                }
                                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composer6, 6).getButton();
                                                final PaddingValues paddingValues4 = paddingValues3;
                                                final Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer7, int i22) {
                                                        if (composer7.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                            }
                                                            Modifier.Companion companion = Modifier.INSTANCE;
                                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                            Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer7, 54);
                                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer7, 0);
                                                            CompositionLocalMap currentCompositionLocalMap = composer7.getCurrentCompositionLocalMap();
                                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer7, modifierPadding);
                                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                            if (composer7.getApplier() == null) {
                                                                ComposablesKt.invalidApplier();
                                                            }
                                                            composer7.startReusableNode();
                                                            if (composer7.getInserting()) {
                                                                composer7.createNode(constructor);
                                                            } else {
                                                                composer7.useNode();
                                                            }
                                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer7);
                                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                            }
                                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                            function6.invoke(RowScopeInstance.INSTANCE, composer7, 6);
                                                            composer7.endNode();
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        composer7.skipToGroupEnd();
                                                    }
                                                }, composer6, 54), composer6, 48);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer5, 54), composer5, ProvidedValue.$stable | 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer5.skipToGroupEnd();
                                }
                            }, composer3, 54), composer4, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                            composer2 = composer4;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ButtonElevation buttonElevation3 = buttonElevationM712elevationR_JCAzs;
                            paddingValues2 = contentPadding;
                            buttonElevation2 = buttonElevation3;
                            modifier3 = modifier2;
                            buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                            z4 = z7;
                            shape2 = shape3;
                            borderStroke2 = borderStroke4;
                            mutableInteractionSource3 = mutableInteractionSource4;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            shape2 = shape;
                            borderStroke2 = borderStroke;
                            modifier3 = modifier2;
                            z4 = z2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                            buttonColors2 = buttonColors;
                            paddingValues2 = paddingValues;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer5, int i20) {
                                    ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer5, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i3 |= i12;
                    }
                    i13 = i3;
                    r14 = 1;
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        } else {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                        }
                        if (mutableInteractionSource4 == null) {
                            composer3.startReplaceGroup(1050689923);
                            objRememberedValue = composer3.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-243202092);
                            composer3.endReplaceGroup();
                            mutableInteractionSource5 = mutableInteractionSource4;
                        }
                        i16 = i15 >> 6;
                        int i110 = (i16 & 14) | ((i15 >> 18) & 112);
                        final State<Color> stateContentColor2 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i110);
                        stateElevation = null;
                        Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, r14, null);
                        long value2 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i110).getValue().getValue();
                        long jM1453copywmQWz5c$default2 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor2), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (buttonElevationM712elevationR_JCAzs == null) {
                            composer3.startReplaceGroup(1051096580);
                        } else {
                            composer3.startReplaceGroup(-243188323);
                            stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                        }
                        composer3.endReplaceGroup();
                        if (stateElevation != null) {
                            fM2752constructorimpl = stateElevation.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                        }
                        Composer composer5 = composer3;
                        SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default2, z7, shape3, value2, jM1453copywmQWz5c$default2, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer6, int i20) {
                                if (composer6.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                    }
                                    ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor2))));
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer7, int i21) {
                                            if (!composer7.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                                composer7.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                            }
                                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer7, 6).getButton();
                                            final PaddingValues paddingValues4 = paddingValues3;
                                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer8, int i22) {
                                                    if (composer8.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                        }
                                                        Modifier.Companion companion = Modifier.INSTANCE;
                                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer8, 54);
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer8, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer8.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer8, modifierPadding);
                                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                        if (composer8.getApplier() == null) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer8.startReusableNode();
                                                        if (composer8.getInserting()) {
                                                            composer8.createNode(constructor);
                                                        } else {
                                                            composer8.useNode();
                                                        }
                                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer8);
                                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                        function6.invoke(RowScopeInstance.INSTANCE, composer8, 6);
                                                        composer8.endNode();
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    composer8.skipToGroupEnd();
                                                }
                                            }, composer7, 54), composer7, 48);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer6, 54), composer6, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer6.skipToGroupEnd();
                            }
                        }, composer3, 54), composer5, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                        composer2 = composer5;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ButtonElevation buttonElevation4 = buttonElevationM712elevationR_JCAzs;
                        paddingValues2 = contentPadding;
                        buttonElevation2 = buttonElevation4;
                        modifier3 = modifier2;
                        buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                        z4 = z7;
                        shape2 = shape3;
                        borderStroke2 = borderStroke4;
                        mutableInteractionSource3 = mutableInteractionSource4;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        shape2 = shape;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z4 = z2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                        buttonColors2 = buttonColors;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer6, int i20) {
                                ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer6, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                        if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                        }
                        i3 |= i18;
                    } else {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                if ((196608 & i) != 0) {
                    i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(borderStroke)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & KeyResolver23.KEY_LENGTH;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i3 |= i12;
                    }
                    i13 = i3;
                    r14 = 1;
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        } else {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                        }
                        if (mutableInteractionSource4 == null) {
                            composer3.startReplaceGroup(1050689923);
                            objRememberedValue = composer3.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-243202092);
                            composer3.endReplaceGroup();
                            mutableInteractionSource5 = mutableInteractionSource4;
                        }
                        i16 = i15 >> 6;
                        int i111 = (i16 & 14) | ((i15 >> 18) & 112);
                        final State<Color> stateContentColor3 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i111);
                        stateElevation = null;
                        Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, r14, null);
                        long value3 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i111).getValue().getValue();
                        long jM1453copywmQWz5c$default3 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor3), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (buttonElevationM712elevationR_JCAzs == null) {
                            composer3.startReplaceGroup(1051096580);
                        } else {
                            composer3.startReplaceGroup(-243188323);
                            stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                        }
                        composer3.endReplaceGroup();
                        if (stateElevation != null) {
                            fM2752constructorimpl = stateElevation.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                        }
                        Composer composer6 = composer3;
                        SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default3, z7, shape3, value3, jM1453copywmQWz5c$default3, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer7, int i20) {
                                if (composer7.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                    }
                                    ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor3))));
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer8, int i21) {
                                            if (!composer8.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                                composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                            }
                                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer8, 6).getButton();
                                            final PaddingValues paddingValues4 = paddingValues3;
                                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer9, int i22) {
                                                    if (composer9.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                        }
                                                        Modifier.Companion companion = Modifier.INSTANCE;
                                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer9, 54);
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer9, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer9.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer9, modifierPadding);
                                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                        if (composer9.getApplier() == null) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer9.startReusableNode();
                                                        if (composer9.getInserting()) {
                                                            composer9.createNode(constructor);
                                                        } else {
                                                            composer9.useNode();
                                                        }
                                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer9);
                                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                        function6.invoke(RowScopeInstance.INSTANCE, composer9, 6);
                                                        composer9.endNode();
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    composer9.skipToGroupEnd();
                                                }
                                            }, composer8, 54), composer8, 48);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer7, 54), composer7, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer7.skipToGroupEnd();
                            }
                        }, composer3, 54), composer6, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                        composer2 = composer6;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ButtonElevation buttonElevation5 = buttonElevationM712elevationR_JCAzs;
                        paddingValues2 = contentPadding;
                        buttonElevation2 = buttonElevation5;
                        modifier3 = modifier2;
                        buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                        z4 = z7;
                        shape2 = shape3;
                        borderStroke2 = borderStroke4;
                        mutableInteractionSource3 = mutableInteractionSource4;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        shape2 = shape;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z4 = z2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                        buttonColors2 = buttonColors;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer7, int i20) {
                                ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer7, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i112 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor4 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i112);
                    stateElevation = null;
                    Modifier modifierSemantics$default4 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value4 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i112).getValue().getValue();
                    long jM1453copywmQWz5c$default4 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor4), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer7 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default4, z7, shape3, value4, jM1453copywmQWz5c$default4, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer8, int i20) {
                            if (composer8.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor4))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer9, int i21) {
                                        if (!composer9.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer9.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer9, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer10, int i22) {
                                                if (composer10.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer10, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer10, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer10.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer10, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer10.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer10.startReusableNode();
                                                    if (composer10.getInserting()) {
                                                        composer10.createNode(constructor);
                                                    } else {
                                                        composer10.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer10);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer10, 6);
                                                    composer10.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer10.skipToGroupEnd();
                                            }
                                        }, composer9, 54), composer9, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer8, 54), composer8, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer8.skipToGroupEnd();
                        }
                    }, composer3, 54), composer7, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer7;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation6 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation6;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer8, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer8, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                        if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                        }
                        i3 |= i18;
                    } else {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                if ((196608 & i) != 0) {
                    i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(borderStroke)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & KeyResolver23.KEY_LENGTH;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i3 |= i12;
                    }
                    i13 = i3;
                    r14 = 1;
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        } else {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                        }
                        if (mutableInteractionSource4 == null) {
                            composer3.startReplaceGroup(1050689923);
                            objRememberedValue = composer3.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-243202092);
                            composer3.endReplaceGroup();
                            mutableInteractionSource5 = mutableInteractionSource4;
                        }
                        i16 = i15 >> 6;
                        int i113 = (i16 & 14) | ((i15 >> 18) & 112);
                        final State<Color> stateContentColor5 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i113);
                        stateElevation = null;
                        Modifier modifierSemantics$default5 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, r14, null);
                        long value5 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i113).getValue().getValue();
                        long jM1453copywmQWz5c$default5 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor5), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (buttonElevationM712elevationR_JCAzs == null) {
                            composer3.startReplaceGroup(1051096580);
                        } else {
                            composer3.startReplaceGroup(-243188323);
                            stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                        }
                        composer3.endReplaceGroup();
                        if (stateElevation != null) {
                            fM2752constructorimpl = stateElevation.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                        }
                        Composer composer8 = composer3;
                        SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default5, z7, shape3, value5, jM1453copywmQWz5c$default5, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer9, int i20) {
                                if (composer9.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                    }
                                    ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor5))));
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer10, int i21) {
                                            if (!composer10.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                                composer10.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                            }
                                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer10, 6).getButton();
                                            final PaddingValues paddingValues4 = paddingValues3;
                                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer11, int i22) {
                                                    if (composer11.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                        }
                                                        Modifier.Companion companion = Modifier.INSTANCE;
                                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer11, 54);
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer11, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer11.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer11, modifierPadding);
                                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                        if (composer11.getApplier() == null) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer11.startReusableNode();
                                                        if (composer11.getInserting()) {
                                                            composer11.createNode(constructor);
                                                        } else {
                                                            composer11.useNode();
                                                        }
                                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer11);
                                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                        function6.invoke(RowScopeInstance.INSTANCE, composer11, 6);
                                                        composer11.endNode();
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    composer11.skipToGroupEnd();
                                                }
                                            }, composer10, 54), composer10, 48);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer9, 54), composer9, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer9.skipToGroupEnd();
                            }
                        }, composer3, 54), composer8, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                        composer2 = composer8;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ButtonElevation buttonElevation7 = buttonElevationM712elevationR_JCAzs;
                        paddingValues2 = contentPadding;
                        buttonElevation2 = buttonElevation7;
                        modifier3 = modifier2;
                        buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                        z4 = z7;
                        shape2 = shape3;
                        borderStroke2 = borderStroke4;
                        mutableInteractionSource3 = mutableInteractionSource4;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        shape2 = shape;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z4 = z2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                        buttonColors2 = buttonColors;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer9, int i20) {
                                ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer9, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i114 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor6 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i114);
                    stateElevation = null;
                    Modifier modifierSemantics$default6 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value6 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i114).getValue().getValue();
                    long jM1453copywmQWz5c$default6 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor6), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer9 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default6, z7, shape3, value6, jM1453copywmQWz5c$default6, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer10, int i20) {
                            if (composer10.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor6))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer11, int i21) {
                                        if (!composer11.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer11.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer11, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer12, int i22) {
                                                if (composer12.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer12, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer12, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer12.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer12, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer12.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer12.startReusableNode();
                                                    if (composer12.getInserting()) {
                                                        composer12.createNode(constructor);
                                                    } else {
                                                        composer12.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer12);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer12, 6);
                                                    composer12.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer12.skipToGroupEnd();
                                            }
                                        }, composer11, 54), composer11, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer10, 54), composer10, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer10.skipToGroupEnd();
                        }
                    }, composer3, 54), composer9, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer9;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation8 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation8;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer10, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer10, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                    if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                i3 |= i18;
            } else {
                buttonElevationM712elevationR_JCAzs = buttonElevation;
            }
            if ((196608 & i) != 0) {
                i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(borderStroke)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & KeyResolver23.KEY_LENGTH;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i115 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor7 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i115);
                    stateElevation = null;
                    Modifier modifierSemantics$default7 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value7 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i115).getValue().getValue();
                    long jM1453copywmQWz5c$default7 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor7), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer10 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default7, z7, shape3, value7, jM1453copywmQWz5c$default7, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer11, int i20) {
                            if (composer11.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor7))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer12, int i21) {
                                        if (!composer12.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer12.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer12, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer13, int i22) {
                                                if (composer13.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer13, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer13, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer13.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer13, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer13.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer13.startReusableNode();
                                                    if (composer13.getInserting()) {
                                                        composer13.createNode(constructor);
                                                    } else {
                                                        composer13.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer13);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer13, 6);
                                                    composer13.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer13.skipToGroupEnd();
                                            }
                                        }, composer12, 54), composer12, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer11, 54), composer11, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer11.skipToGroupEnd();
                        }
                    }, composer3, 54), composer10, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer10;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation9 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation9;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer11, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer11, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i3 |= i12;
            }
            i13 = i3;
            r14 = 1;
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                }
                if (mutableInteractionSource4 == null) {
                    composer3.startReplaceGroup(1050689923);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-243202092);
                    composer3.endReplaceGroup();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                i16 = i15 >> 6;
                int i116 = (i16 & 14) | ((i15 >> 18) & 112);
                final State<Color> stateContentColor8 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i116);
                stateElevation = null;
                Modifier modifierSemantics$default8 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, r14, null);
                long value8 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i116).getValue().getValue();
                long jM1453copywmQWz5c$default8 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor8), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (buttonElevationM712elevationR_JCAzs == null) {
                    composer3.startReplaceGroup(1051096580);
                } else {
                    composer3.startReplaceGroup(-243188323);
                    stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                }
                composer3.endReplaceGroup();
                if (stateElevation != null) {
                    fM2752constructorimpl = stateElevation.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                }
                Composer composer11 = composer3;
                SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default8, z7, shape3, value8, jM1453copywmQWz5c$default8, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer12, int i20) {
                        if (composer12.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                            }
                            ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor8))));
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer13, int i21) {
                                    if (!composer13.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                        composer13.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                    }
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer13, 6).getButton();
                                    final PaddingValues paddingValues4 = paddingValues3;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer14, int i22) {
                                            if (composer14.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer14, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer14, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer14.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer14, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer14.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer14.startReusableNode();
                                                if (composer14.getInserting()) {
                                                    composer14.createNode(constructor);
                                                } else {
                                                    composer14.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer14);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function6.invoke(RowScopeInstance.INSTANCE, composer14, 6);
                                                composer14.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer14.skipToGroupEnd();
                                        }
                                    }, composer13, 54), composer13, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer12, 54), composer12, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer12.skipToGroupEnd();
                    }
                }, composer3, 54), composer11, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                composer2 = composer11;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ButtonElevation buttonElevation10 = buttonElevationM712elevationR_JCAzs;
                paddingValues2 = contentPadding;
                buttonElevation2 = buttonElevation10;
                modifier3 = modifier2;
                buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                z4 = z7;
                shape2 = shape3;
                borderStroke2 = borderStroke4;
                mutableInteractionSource3 = mutableInteractionSource4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z4 = z2;
                mutableInteractionSource3 = mutableInteractionSource2;
                buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                buttonColors2 = buttonColors;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer12, int i20) {
                        ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer12, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = KeyResolver23.KEY_LENGTH;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                        if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                        }
                        i3 |= i18;
                    } else {
                        buttonElevationM712elevationR_JCAzs = buttonElevation;
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                if ((196608 & i) != 0) {
                    i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(borderStroke)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & KeyResolver23.KEY_LENGTH;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i3 |= i12;
                    }
                    i13 = i3;
                    r14 = 1;
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        } else {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 16) != 0) {
                                i14 = i13 & (-57345);
                                buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            } else {
                                i14 = i13;
                            }
                            if ((i2 & 32) != 0) {
                                small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                                i14 &= -458753;
                            } else {
                                small = shape;
                            }
                            if (i8 != 0) {
                                borderStroke3 = null;
                            } else {
                                borderStroke3 = borderStroke;
                            }
                            if ((i2 & 128) != 0) {
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                                composer3 = composerStartRestartGroup;
                                i14 &= -29360129;
                            } else {
                                composer3 = composerStartRestartGroup;
                                z6 = false;
                                buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                            }
                            if (i10 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            shape3 = small;
                            borderStroke4 = borderStroke3;
                            z7 = z5;
                            modifier2 = modifier4;
                            i15 = i14;
                            r6 = z6;
                        }
                        composer3.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                        }
                        if (mutableInteractionSource4 == null) {
                            composer3.startReplaceGroup(1050689923);
                            objRememberedValue = composer3.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composer3.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-243202092);
                            composer3.endReplaceGroup();
                            mutableInteractionSource5 = mutableInteractionSource4;
                        }
                        i16 = i15 >> 6;
                        int i117 = (i16 & 14) | ((i15 >> 18) & 112);
                        final State<Color> stateContentColor9 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i117);
                        stateElevation = null;
                        Modifier modifierSemantics$default9 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, r14, null);
                        long value9 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i117).getValue().getValue();
                        long jM1453copywmQWz5c$default9 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor9), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                        if (buttonElevationM712elevationR_JCAzs == null) {
                            composer3.startReplaceGroup(1051096580);
                        } else {
                            composer3.startReplaceGroup(-243188323);
                            stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                        }
                        composer3.endReplaceGroup();
                        if (stateElevation != null) {
                            fM2752constructorimpl = stateElevation.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                        }
                        Composer composer12 = composer3;
                        SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default9, z7, shape3, value9, jM1453copywmQWz5c$default9, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer13, int i20) {
                                if (composer13.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                    }
                                    ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor9))));
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer14, int i21) {
                                            if (!composer14.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                                composer14.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                            }
                                            TextStyle button = MaterialTheme.INSTANCE.getTypography(composer14, 6).getButton();
                                            final PaddingValues paddingValues4 = paddingValues3;
                                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                            TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer15, int i22) {
                                                    if (composer15.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                        }
                                                        Modifier.Companion companion = Modifier.INSTANCE;
                                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer15, 54);
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer15, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer15.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer15, modifierPadding);
                                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                        if (composer15.getApplier() == null) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer15.startReusableNode();
                                                        if (composer15.getInserting()) {
                                                            composer15.createNode(constructor);
                                                        } else {
                                                            composer15.useNode();
                                                        }
                                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer15);
                                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                        function6.invoke(RowScopeInstance.INSTANCE, composer15, 6);
                                                        composer15.endNode();
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    composer15.skipToGroupEnd();
                                                }
                                            }, composer14, 54), composer14, 48);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer13, 54), composer13, ProvidedValue.$stable | 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer13.skipToGroupEnd();
                            }
                        }, composer3, 54), composer12, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                        composer2 = composer12;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ButtonElevation buttonElevation11 = buttonElevationM712elevationR_JCAzs;
                        paddingValues2 = contentPadding;
                        buttonElevation2 = buttonElevation11;
                        modifier3 = modifier2;
                        buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                        z4 = z7;
                        shape2 = shape3;
                        borderStroke2 = borderStroke4;
                        mutableInteractionSource3 = mutableInteractionSource4;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        shape2 = shape;
                        borderStroke2 = borderStroke;
                        modifier3 = modifier2;
                        z4 = z2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                        buttonColors2 = buttonColors;
                        paddingValues2 = paddingValues;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer13, int i20) {
                                ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer13, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i118 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor10 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i118);
                    stateElevation = null;
                    Modifier modifierSemantics$default10 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value10 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i118).getValue().getValue();
                    long jM1453copywmQWz5c$default10 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor10), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer13 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default10, z7, shape3, value10, jM1453copywmQWz5c$default10, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer14, int i20) {
                            if (composer14.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor10))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer15, int i21) {
                                        if (!composer15.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer15.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer15, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer16, int i22) {
                                                if (composer16.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer16, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer16, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer16.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer16, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer16.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer16.startReusableNode();
                                                    if (composer16.getInserting()) {
                                                        composer16.createNode(constructor);
                                                    } else {
                                                        composer16.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer16);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer16, 6);
                                                    composer16.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer16.skipToGroupEnd();
                                            }
                                        }, composer15, 54), composer15, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer14, 54), composer14, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer14.skipToGroupEnd();
                        }
                    }, composer3, 54), composer13, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer13;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation12 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation12;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer14, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer14, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                    if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                i3 |= i18;
            } else {
                buttonElevationM712elevationR_JCAzs = buttonElevation;
            }
            if ((196608 & i) != 0) {
                i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(borderStroke)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & KeyResolver23.KEY_LENGTH;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i119 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor11 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i119);
                    stateElevation = null;
                    Modifier modifierSemantics$default11 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value11 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i119).getValue().getValue();
                    long jM1453copywmQWz5c$default11 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor11), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer14 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default11, z7, shape3, value11, jM1453copywmQWz5c$default11, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer15, int i20) {
                            if (composer15.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor11))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer16, int i21) {
                                        if (!composer16.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer16.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer16, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer17, int i22) {
                                                if (composer17.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer17, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer17, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer17.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer17, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer17.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer17.startReusableNode();
                                                    if (composer17.getInserting()) {
                                                        composer17.createNode(constructor);
                                                    } else {
                                                        composer17.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer17);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer17, 6);
                                                    composer17.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer17.skipToGroupEnd();
                                            }
                                        }, composer16, 54), composer16, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer15, 54), composer15, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer15.skipToGroupEnd();
                        }
                    }, composer3, 54), composer14, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer14;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation13 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation13;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer15, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer15, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i3 |= i12;
            }
            i13 = i3;
            r14 = 1;
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                }
                if (mutableInteractionSource4 == null) {
                    composer3.startReplaceGroup(1050689923);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-243202092);
                    composer3.endReplaceGroup();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                i16 = i15 >> 6;
                int i1110 = (i16 & 14) | ((i15 >> 18) & 112);
                final State<Color> stateContentColor12 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i1110);
                stateElevation = null;
                Modifier modifierSemantics$default12 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, r14, null);
                long value12 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i1110).getValue().getValue();
                long jM1453copywmQWz5c$default12 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor12), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (buttonElevationM712elevationR_JCAzs == null) {
                    composer3.startReplaceGroup(1051096580);
                } else {
                    composer3.startReplaceGroup(-243188323);
                    stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                }
                composer3.endReplaceGroup();
                if (stateElevation != null) {
                    fM2752constructorimpl = stateElevation.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                }
                Composer composer15 = composer3;
                SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default12, z7, shape3, value12, jM1453copywmQWz5c$default12, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer16, int i20) {
                        if (composer16.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                            }
                            ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor12))));
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer17, int i21) {
                                    if (!composer17.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                        composer17.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                    }
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer17, 6).getButton();
                                    final PaddingValues paddingValues4 = paddingValues3;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer18, int i22) {
                                            if (composer18.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer18, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer18, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer18.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer18, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer18.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer18.startReusableNode();
                                                if (composer18.getInserting()) {
                                                    composer18.createNode(constructor);
                                                } else {
                                                    composer18.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer18);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function6.invoke(RowScopeInstance.INSTANCE, composer18, 6);
                                                composer18.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer18.skipToGroupEnd();
                                        }
                                    }, composer17, 54), composer17, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer16, 54), composer16, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer16.skipToGroupEnd();
                    }
                }, composer3, 54), composer15, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                composer2 = composer15;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ButtonElevation buttonElevation14 = buttonElevationM712elevationR_JCAzs;
                paddingValues2 = contentPadding;
                buttonElevation2 = buttonElevation14;
                modifier3 = modifier2;
                buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                z4 = z7;
                shape2 = shape3;
                borderStroke2 = borderStroke4;
                mutableInteractionSource3 = mutableInteractionSource4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z4 = z2;
                mutableInteractionSource3 = mutableInteractionSource2;
                buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                buttonColors2 = buttonColors;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer16, int i20) {
                        ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer16, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                    if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                    }
                    i3 |= i18;
                } else {
                    buttonElevationM712elevationR_JCAzs = buttonElevation;
                }
                i3 |= i18;
            } else {
                buttonElevationM712elevationR_JCAzs = buttonElevation;
            }
            if ((196608 & i) != 0) {
                i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(borderStroke)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & KeyResolver23.KEY_LENGTH;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i3 |= i12;
                }
                i13 = i3;
                r14 = 1;
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    } else {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 16) != 0) {
                            i14 = i13 & (-57345);
                            buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        } else {
                            i14 = i13;
                        }
                        if ((i2 & 32) != 0) {
                            small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                            i14 &= -458753;
                        } else {
                            small = shape;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if ((i2 & 128) != 0) {
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                            composer3 = composerStartRestartGroup;
                            i14 &= -29360129;
                        } else {
                            composer3 = composerStartRestartGroup;
                            z6 = false;
                            buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                        }
                        if (i10 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        shape3 = small;
                        borderStroke4 = borderStroke3;
                        z7 = z5;
                        modifier2 = modifier4;
                        i15 = i14;
                        r6 = z6;
                    }
                    composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composer3.startReplaceGroup(1050689923);
                        objRememberedValue = composer3.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-243202092);
                        composer3.endReplaceGroup();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    i16 = i15 >> 6;
                    int i1111 = (i16 & 14) | ((i15 >> 18) & 112);
                    final State<Color> stateContentColor13 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i1111);
                    stateElevation = null;
                    Modifier modifierSemantics$default13 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((SemanticsPropertyReceiver) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, r14, null);
                    long value13 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i1111).getValue().getValue();
                    long jM1453copywmQWz5c$default13 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor13), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                    if (buttonElevationM712elevationR_JCAzs == null) {
                        composer3.startReplaceGroup(1051096580);
                    } else {
                        composer3.startReplaceGroup(-243188323);
                        stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                    }
                    composer3.endReplaceGroup();
                    if (stateElevation != null) {
                        fM2752constructorimpl = stateElevation.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                    }
                    Composer composer16 = composer3;
                    SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default13, z7, shape3, value13, jM1453copywmQWz5c$default13, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer17, int i20) {
                            if (composer17.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                                }
                                ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor13))));
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer18, int i21) {
                                        if (!composer18.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                            composer18.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                        }
                                        TextStyle button = MaterialTheme.INSTANCE.getTypography(composer18, 6).getButton();
                                        final PaddingValues paddingValues4 = paddingValues3;
                                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                        TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer19, int i22) {
                                                if (composer19.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer19, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer19, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer19.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer19, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer19.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer19.startReusableNode();
                                                    if (composer19.getInserting()) {
                                                        composer19.createNode(constructor);
                                                    } else {
                                                        composer19.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer19);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function6.invoke(RowScopeInstance.INSTANCE, composer19, 6);
                                                    composer19.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer19.skipToGroupEnd();
                                            }
                                        }, composer18, 54), composer18, 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer17, 54), composer17, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer17.skipToGroupEnd();
                        }
                    }, composer3, 54), composer16, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                    composer2 = composer16;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ButtonElevation buttonElevation15 = buttonElevationM712elevationR_JCAzs;
                    paddingValues2 = contentPadding;
                    buttonElevation2 = buttonElevation15;
                    modifier3 = modifier2;
                    buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                    z4 = z7;
                    shape2 = shape3;
                    borderStroke2 = borderStroke4;
                    mutableInteractionSource3 = mutableInteractionSource4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    borderStroke2 = borderStroke;
                    modifier3 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                    buttonColors2 = buttonColors;
                    paddingValues2 = paddingValues;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer17, int i20) {
                            ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer17, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i3 |= i12;
            }
            i13 = i3;
            r14 = 1;
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                }
                if (mutableInteractionSource4 == null) {
                    composer3.startReplaceGroup(1050689923);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-243202092);
                    composer3.endReplaceGroup();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                i16 = i15 >> 6;
                int i1112 = (i16 & 14) | ((i15 >> 18) & 112);
                final State<Color> stateContentColor14 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i1112);
                stateElevation = null;
                Modifier modifierSemantics$default14 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, r14, null);
                long value14 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i1112).getValue().getValue();
                long jM1453copywmQWz5c$default14 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor14), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (buttonElevationM712elevationR_JCAzs == null) {
                    composer3.startReplaceGroup(1051096580);
                } else {
                    composer3.startReplaceGroup(-243188323);
                    stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                }
                composer3.endReplaceGroup();
                if (stateElevation != null) {
                    fM2752constructorimpl = stateElevation.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                }
                Composer composer17 = composer3;
                SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default14, z7, shape3, value14, jM1453copywmQWz5c$default14, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer18, int i20) {
                        if (composer18.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                            }
                            ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor14))));
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer19, int i21) {
                                    if (!composer19.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                        composer19.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                    }
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer19, 6).getButton();
                                    final PaddingValues paddingValues4 = paddingValues3;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer110, int i22) {
                                            if (composer110.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer110, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer110, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer110.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer110, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer110.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer110.startReusableNode();
                                                if (composer110.getInserting()) {
                                                    composer110.createNode(constructor);
                                                } else {
                                                    composer110.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer110);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function6.invoke(RowScopeInstance.INSTANCE, composer110, 6);
                                                composer110.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer110.skipToGroupEnd();
                                        }
                                    }, composer19, 54), composer19, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer18, 54), composer18, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer18.skipToGroupEnd();
                    }
                }, composer3, 54), composer17, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                composer2 = composer17;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ButtonElevation buttonElevation16 = buttonElevationM712elevationR_JCAzs;
                paddingValues2 = contentPadding;
                buttonElevation2 = buttonElevation16;
                modifier3 = modifier2;
                buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                z4 = z7;
                shape2 = shape3;
                borderStroke2 = borderStroke4;
                mutableInteractionSource3 = mutableInteractionSource4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z4 = z2;
                mutableInteractionSource3 = mutableInteractionSource2;
                buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                buttonColors2 = buttonColors;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer18, int i20) {
                        ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer18, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                buttonElevationM712elevationR_JCAzs = buttonElevation;
                if (composerStartRestartGroup.changed(buttonElevationM712elevationR_JCAzs)) {
                }
                i3 |= i18;
            } else {
                buttonElevationM712elevationR_JCAzs = buttonElevation;
            }
            i3 |= i18;
        } else {
            buttonElevationM712elevationR_JCAzs = buttonElevation;
        }
        if ((196608 & i) != 0) {
            i3 |= ((i2 & 32) == 0 || !composerStartRestartGroup.changed(shape)) ? 65536 : 131072;
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(borderStroke)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        if ((i & 12582912) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(buttonColors)) ? 4194304 : 8388608;
        }
        i10 = i2 & KeyResolver23.KEY_LENGTH;
        if (i10 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i3 |= i12;
            }
            i13 = i3;
            r14 = 1;
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                } else {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 16) != 0) {
                        i14 = i13 & (-57345);
                        buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    } else {
                        i14 = i13;
                    }
                    if ((i2 & 32) != 0) {
                        small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                        i14 &= -458753;
                    } else {
                        small = shape;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if ((i2 & 128) != 0) {
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                        composer3 = composerStartRestartGroup;
                        i14 &= -29360129;
                    } else {
                        composer3 = composerStartRestartGroup;
                        z6 = false;
                        buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                    }
                    if (i10 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    shape3 = small;
                    borderStroke4 = borderStroke3;
                    z7 = z5;
                    modifier2 = modifier4;
                    i15 = i14;
                    r6 = z6;
                }
                composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
                }
                if (mutableInteractionSource4 == null) {
                    composer3.startReplaceGroup(1050689923);
                    objRememberedValue = composer3.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-243202092);
                    composer3.endReplaceGroup();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                i16 = i15 >> 6;
                int i1113 = (i16 & 14) | ((i15 >> 18) & 112);
                final State<Color> stateContentColor15 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i1113);
                stateElevation = null;
                Modifier modifierSemantics$default15 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SemanticsPropertyReceiver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, r14, null);
                long value15 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i1113).getValue().getValue();
                long jM1453copywmQWz5c$default15 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor15), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
                if (buttonElevationM712elevationR_JCAzs == null) {
                    composer3.startReplaceGroup(1051096580);
                } else {
                    composer3.startReplaceGroup(-243188323);
                    stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
                }
                composer3.endReplaceGroup();
                if (stateElevation != null) {
                    fM2752constructorimpl = stateElevation.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
                }
                Composer composer18 = composer3;
                SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default15, z7, shape3, value15, jM1453copywmQWz5c$default15, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer19, int i20) {
                        if (composer19.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                            }
                            ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor15))));
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer110, int i21) {
                                    if (!composer110.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                        composer110.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                    }
                                    TextStyle button = MaterialTheme.INSTANCE.getTypography(composer110, 6).getButton();
                                    final PaddingValues paddingValues4 = paddingValues3;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                    TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer111, int i22) {
                                            if (composer111.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer111, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer111, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer111.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer111, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer111.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer111.startReusableNode();
                                                if (composer111.getInserting()) {
                                                    composer111.createNode(constructor);
                                                } else {
                                                    composer111.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer111);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function6.invoke(RowScopeInstance.INSTANCE, composer111, 6);
                                                composer111.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer111.skipToGroupEnd();
                                        }
                                    }, composer110, 54), composer110, 48);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer19, 54), composer19, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer19.skipToGroupEnd();
                    }
                }, composer3, 54), composer18, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
                composer2 = composer18;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ButtonElevation buttonElevation17 = buttonElevationM712elevationR_JCAzs;
                paddingValues2 = contentPadding;
                buttonElevation2 = buttonElevation17;
                modifier3 = modifier2;
                buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
                z4 = z7;
                shape2 = shape3;
                borderStroke2 = borderStroke4;
                mutableInteractionSource3 = mutableInteractionSource4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                borderStroke2 = borderStroke;
                modifier3 = modifier2;
                z4 = z2;
                mutableInteractionSource3 = mutableInteractionSource2;
                buttonElevation2 = buttonElevationM712elevationR_JCAzs;
                buttonColors2 = buttonColors;
                paddingValues2 = paddingValues;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer19, int i20) {
                        ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer19, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i3 |= i12;
        }
        i13 = i3;
        r14 = 1;
        if ((306783379 & i13) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i13 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    mutableInteractionSource4 = null;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                if ((i2 & 16) != 0) {
                    i14 = i13 & (-57345);
                    buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                } else {
                    i14 = i13;
                }
                if ((i2 & 32) != 0) {
                    small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                    i14 &= -458753;
                } else {
                    small = shape;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if ((i2 & 128) != 0) {
                    z6 = false;
                    buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                    composer3 = composerStartRestartGroup;
                    i14 &= -29360129;
                } else {
                    composer3 = composerStartRestartGroup;
                    z6 = false;
                    buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                }
                if (i10 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                shape3 = small;
                borderStroke4 = borderStroke3;
                z7 = z5;
                modifier2 = modifier4;
                i15 = i14;
                r6 = z6;
            } else {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    mutableInteractionSource4 = null;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                if ((i2 & 16) != 0) {
                    i14 = i13 & (-57345);
                    buttonElevationM712elevationR_JCAzs = ButtonDefaults.INSTANCE.m712elevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                } else {
                    i14 = i13;
                }
                if ((i2 & 32) != 0) {
                    small = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getSmall();
                    i14 &= -458753;
                } else {
                    small = shape;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if ((i2 & 128) != 0) {
                    z6 = false;
                    buttonColorsM711buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m711buttonColorsro_MJ88(0L, 0L, 0L, 0L, composerStartRestartGroup, 24576, 15);
                    composer3 = composerStartRestartGroup;
                    i14 &= -29360129;
                } else {
                    composer3 = composerStartRestartGroup;
                    z6 = false;
                    buttonColorsM711buttonColorsro_MJ88 = buttonColors;
                }
                if (i10 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                shape3 = small;
                borderStroke4 = borderStroke3;
                z7 = z5;
                modifier2 = modifier4;
                i15 = i14;
                r6 = z6;
            }
            composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2116133464, i15, -1, "androidx.compose.material.Button (Button.kt:106)");
            }
            if (mutableInteractionSource4 == null) {
                composer3.startReplaceGroup(1050689923);
                objRememberedValue = composer3.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer3.updateRememberedValue(objRememberedValue);
                }
                mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue;
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-243202092);
                composer3.endReplaceGroup();
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            i16 = i15 >> 6;
            int i1114 = (i16 & 14) | ((i15 >> 18) & 112);
            final State<Color> stateContentColor16 = buttonColorsM711buttonColorsro_MJ88.contentColor(z7, composer3, i1114);
            stateElevation = null;
            Modifier modifierSemantics$default16 = SemanticsModifierKt.semantics$default(modifier2, r6, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SemanticsPropertyReceiver) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                }
            }, r14, null);
            long value16 = buttonColorsM711buttonColorsro_MJ88.backgroundColor(z7, composer3, i1114).getValue().getValue();
            long jM1453copywmQWz5c$default16 = Color.m1453copywmQWz5c$default(Button$lambda$1(stateContentColor16), 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            if (buttonElevationM712elevationR_JCAzs == null) {
                composer3.startReplaceGroup(1051096580);
            } else {
                composer3.startReplaceGroup(-243188323);
                stateElevation = buttonElevationM712elevationR_JCAzs.elevation(z7, mutableInteractionSource5, composer3, i16 & 910);
            }
            composer3.endReplaceGroup();
            if (stateElevation != null) {
                fM2752constructorimpl = stateElevation.getValue().getValue();
            } else {
                fM2752constructorimpl = Dp.m2752constructorimpl((float) r6);
            }
            Composer composer19 = composer3;
            SurfaceKt.m834SurfaceLPr_se0(function0, modifierSemantics$default16, z7, shape3, value16, jM1453copywmQWz5c$default16, borderStroke4, fM2752constructorimpl, mutableInteractionSource5, ComposableLambdaKt.rememberComposableLambda(7524271, r14, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer110, int i20) {
                    if (composer110.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(7524271, i20, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:121)");
                        }
                        ProvidedValue<Float> providedValueProvides = ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.m1456getAlphaimpl(ButtonKt.Button$lambda$1(stateContentColor16))));
                        final PaddingValues paddingValues3 = contentPadding;
                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1699085201, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer111, int i21) {
                                if (!composer111.shouldExecute((i21 & 3) != 2, i21 & 1)) {
                                    composer111.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1699085201, i21, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:122)");
                                }
                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composer111, 6).getButton();
                                final PaddingValues paddingValues4 = paddingValues3;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function4;
                                TextKt.ProvideTextStyle(button, ComposableLambdaKt.rememberComposableLambda(-630330208, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.2.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer112, int i22) {
                                        if (composer112.shouldExecute((i22 & 3) != 2, i22 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-630330208, i22, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:123)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m714getMinWidthD9Ej5fM(), buttonDefaults.m713getMinHeightD9Ej5fM()), paddingValues4);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function6 = function5;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer112, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer112, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer112.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer112, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer112.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer112.startReusableNode();
                                            if (composer112.getInserting()) {
                                                composer112.createNode(constructor);
                                            } else {
                                                composer112.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer112);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function6.invoke(RowScopeInstance.INSTANCE, composer112, 6);
                                            composer112.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer112.skipToGroupEnd();
                                    }
                                }, composer111, 54), composer111, 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer110, 54), composer110, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer110.skipToGroupEnd();
                }
            }, composer3, 54), composer19, (i16 & 7168) | (i15 & 14) | 805306368 | (i15 & 896) | (i15 & 3670016), 0);
            composer2 = composer19;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ButtonElevation buttonElevation18 = buttonElevationM712elevationR_JCAzs;
            paddingValues2 = contentPadding;
            buttonElevation2 = buttonElevation18;
            modifier3 = modifier2;
            buttonColors2 = buttonColorsM711buttonColorsro_MJ88;
            z4 = z7;
            shape2 = shape3;
            borderStroke2 = borderStroke4;
            mutableInteractionSource3 = mutableInteractionSource4;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            shape2 = shape;
            borderStroke2 = borderStroke;
            modifier3 = modifier2;
            z4 = z2;
            mutableInteractionSource3 = mutableInteractionSource2;
            buttonElevation2 = buttonElevationM712elevationR_JCAzs;
            buttonColors2 = buttonColors;
            paddingValues2 = paddingValues;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ButtonKt.Button.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer110, int i20) {
                    ButtonKt.Button(function0, modifier3, z4, mutableInteractionSource3, buttonElevation2, shape2, borderStroke2, buttonColors2, paddingValues2, function3, composer110, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    public static final void OutlinedButton(Function0<Unit> function0, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i, int i2) {
        Modifier modifier2 = (i2 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z2 = (i2 & 4) != 0 ? true : z;
        MutableInteractionSource mutableInteractionSource2 = (i2 & 8) != 0 ? null : mutableInteractionSource;
        ButtonElevation buttonElevation2 = (i2 & 16) != 0 ? null : buttonElevation;
        Shape small = (i2 & 32) != 0 ? MaterialTheme.INSTANCE.getShapes(composer, 6).getSmall() : shape;
        BorderStroke outlinedBorder = (i2 & 64) != 0 ? ButtonDefaults.INSTANCE.getOutlinedBorder(composer, 6) : borderStroke;
        ButtonColors buttonColorsM715outlinedButtonColorsRGew2ao = (i2 & 128) != 0 ? ButtonDefaults.INSTANCE.m715outlinedButtonColorsRGew2ao(0L, 0L, 0L, composer, 3072, 7) : buttonColors;
        PaddingValues contentPadding = (i2 & KeyResolver23.KEY_LENGTH) != 0 ? ButtonDefaults.INSTANCE.getContentPadding() : paddingValues;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1776134358, i, -1, "androidx.compose.material.OutlinedButton (Button.kt:183)");
        }
        Button(function0, modifier2, z2, mutableInteractionSource2, buttonElevation2, small, outlinedBorder, buttonColorsM715outlinedButtonColorsRGew2ao, contentPadding, function3, composer, i & 2147483646, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final void TextButton(Function0<Unit> function0, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i, int i2) {
        Modifier modifier2 = (i2 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z2 = (i2 & 4) != 0 ? true : z;
        MutableInteractionSource mutableInteractionSource2 = (i2 & 8) != 0 ? null : mutableInteractionSource;
        ButtonElevation buttonElevation2 = (i2 & 16) != 0 ? null : buttonElevation;
        Shape small = (i2 & 32) != 0 ? MaterialTheme.INSTANCE.getShapes(composer, 6).getSmall() : shape;
        BorderStroke borderStroke2 = (i2 & 64) == 0 ? borderStroke : null;
        ButtonColors buttonColorsM716textButtonColorsRGew2ao = (i2 & 128) != 0 ? ButtonDefaults.INSTANCE.m716textButtonColorsRGew2ao(0L, 0L, 0L, composer, 3072, 7) : buttonColors;
        PaddingValues textButtonContentPadding = (i2 & KeyResolver23.KEY_LENGTH) != 0 ? ButtonDefaults.INSTANCE.getTextButtonContentPadding() : paddingValues;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(288797557, i, -1, "androidx.compose.material.TextButton (Button.kt:241)");
        }
        Button(function0, modifier2, z2, mutableInteractionSource2, buttonElevation2, small, borderStroke2, buttonColorsM716textButtonColorsRGew2ao, textButtonContentPadding, function3, composer, i & 2147483646, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
