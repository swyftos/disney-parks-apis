package androidx.compose.material3;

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
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008c\u0001\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/material3/ButtonColors;", "colors", "Landroidx/compose/material3/ButtonElevation;", "elevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "content", "Button", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1108:1\n1223#2,6:1109\n148#3:1115\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonKt\n*L\n121#1:1109,6\n124#1:1115\n*E\n"})
public final class ButtonKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0121  */
    /* JADX WARN: Code duplicated, block: B:107:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x012a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0136  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x015d  */
    /* JADX WARN: Code duplicated, block: B:131:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x0193  */
    /* JADX WARN: Code duplicated, block: B:135:0x0197  */
    /* JADX WARN: Code duplicated, block: B:136:0x019a  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01be  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:158:0x020d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0219  */
    /* JADX WARN: Code duplicated, block: B:164:0x0227  */
    /* JADX WARN: Code duplicated, block: B:166:0x0233  */
    /* JADX WARN: Code duplicated, block: B:168:0x023d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0252  */
    /* JADX WARN: Code duplicated, block: B:172:0x0254  */
    /* JADX WARN: Code duplicated, block: B:175:0x0267  */
    /* JADX WARN: Code duplicated, block: B:177:0x0274  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0101  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v1, types: [androidx.compose.foundation.interaction.MutableInteractionSource] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.foundation.interaction.InteractionSource] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v15, types: [androidx.compose.material3.ButtonElevation] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.compose.material3.ButtonElevation] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [androidx.compose.foundation.interaction.MutableInteractionSource] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void Button(final Function0<Unit> function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Function0<Unit> function1;
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Shape shape2;
        ButtonColors buttonColors2;
        ButtonElevation buttonElevation2;
        int i6;
        BorderStroke borderStroke2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Modifier modifier3;
        boolean z3;
        Shape shape3;
        ButtonColors buttonColors3;
        int i14;
        BorderStroke borderStroke3;
        int i15;
        ButtonElevation buttonElevationM867buttonElevationR_JCAzs;
        final PaddingValues contentPadding;
        Object obj;
        int i16;
        Shape shape4;
        int i17;
        Modifier modifier4;
        BorderStroke borderStroke4;
        boolean z4;
        ?? r9;
        ?? r5;
        State<Dp> stateShadowElevation$material3_release;
        float fM2752constructorimpl;
        final ButtonColors buttonColors4;
        final boolean z5;
        final Shape shape5;
        final BorderStroke borderStroke5;
        final PaddingValues paddingValues2;
        final Modifier modifier5;
        final ?? r6;
        final ?? r10;
        Object objRememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ButtonElevation buttonElevation3;
        int i18;
        ButtonElevation buttonElevation4;
        ButtonElevation buttonElevation5;
        Composer composerStartRestartGroup = composer.startRestartGroup(650121315);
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
        int i19 = i2 & 2;
        if (i19 == 0) {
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
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        shape2 = shape;
                        int i20 = composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                        i3 |= i20;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i20;
                } else {
                    shape2 = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        buttonColors2 = buttonColors;
                        int i21 = composerStartRestartGroup.changed(buttonColors2) ? 16384 : 8192;
                        i3 |= i21;
                    } else {
                        buttonColors2 = buttonColors;
                    }
                    i3 |= i21;
                } else {
                    buttonColors2 = buttonColors;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        buttonElevation5 = buttonElevation;
                        if (composerStartRestartGroup.changed(buttonElevation5)) {
                            buttonElevation3 = buttonElevation5;
                            i18 = 131072;
                            buttonElevation4 = buttonElevation5;
                        }
                        i3 |= i18;
                        buttonElevation2 = buttonElevation4;
                    } else {
                        buttonElevation3 = buttonElevation;
                    }
                    buttonElevation3 = buttonElevation5;
                    i18 = 65536;
                    buttonElevation4 = buttonElevation3;
                    i3 |= i18;
                    buttonElevation2 = buttonElevation4;
                } else {
                    buttonElevation2 = buttonElevation;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    if ((1572864 & i) == 0) {
                        borderStroke2 = borderStroke;
                        if (composerStartRestartGroup.changed(borderStroke2)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                        i3 |= 12582912;
                        i9 = i19;
                    } else {
                        i9 = i19;
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i3 |= i10;
                        }
                    }
                    i11 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i11 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i12 = 67108864;
                            } else {
                                i12 = 33554432;
                            }
                            i3 |= i12;
                        }
                        if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            i3 |= 805306368;
                        } else if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i3 |= i13;
                        }
                        if ((306783379 & i3) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i9 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i4 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 8) != 0) {
                                    i3 &= -7169;
                                    shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                } else {
                                    shape3 = shape2;
                                }
                                if ((i2 & 16) != 0) {
                                    i3 &= -57345;
                                    buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                                } else {
                                    buttonColors3 = buttonColors2;
                                }
                                i14 = i3;
                                if ((i2 & 32) != 0) {
                                    borderStroke3 = null;
                                    buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                    i15 = i14 & (-458753);
                                } else {
                                    borderStroke3 = null;
                                    i15 = i14;
                                }
                                if (i6 != 0) {
                                    buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                    borderStroke2 = borderStroke3;
                                }
                                if (i8 != 0) {
                                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                                } else {
                                    contentPadding = paddingValues;
                                }
                                if (i11 != 0) {
                                    obj = borderStroke3;
                                } else {
                                    obj = mutableInteractionSource;
                                }
                                i16 = i15;
                                buttonColors2 = buttonColors3;
                                shape4 = shape3;
                                i17 = 650121315;
                                modifier4 = modifier3;
                                borderStroke4 = borderStroke2;
                                z4 = z3;
                                r9 = buttonElevationM867buttonElevationR_JCAzs;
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
                                i16 = i3;
                                shape4 = shape2;
                                borderStroke4 = borderStroke2;
                                modifier4 = modifier;
                                contentPadding = paddingValues;
                                obj = mutableInteractionSource;
                                z4 = z2;
                                i17 = 650121315;
                                r9 = buttonElevation2;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                            }
                            composerStartRestartGroup.startReplaceGroup(-239156623);
                            if (obj == null) {
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                r5 = (MutableInteractionSource) objRememberedValue;
                            } else {
                                r5 = obj;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            long jM865containerColorvNxB06k$material3_release = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                            Modifier modifier6 = modifier4;
                            final long jM866contentColorvNxB06k$material3_release = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                            composerStartRestartGroup.startReplaceGroup(-239150048);
                            if (r9 == 0) {
                                stateShadowElevation$material3_release = null;
                            } else {
                                stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            if (stateShadowElevation$material3_release != null) {
                                fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                            } else {
                                fM2752constructorimpl = Dp.m2752constructorimpl(0);
                            }
                            Object obj2 = obj;
                            SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier6, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                    invoke((SemanticsPropertyReceiver) obj3);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                                }
                            }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release, jM866contentColorvNxB06k$material3_release, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                                    invoke((Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i22) {
                                    if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                        }
                                        long j = jM866contentColorvNxB06k$material3_release;
                                        TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                        final PaddingValues paddingValues3 = contentPadding;
                                        final Function3<RowScope, Composer, Integer, Unit> function4 = function3;
                                        ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                                                invoke((Composer) obj3, ((Number) obj4).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i23) {
                                                if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                    }
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                    if (composer3.getApplier() == null) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    composer3.startReusableNode();
                                                    if (composer3.getInserting()) {
                                                        composer3.createNode(constructor);
                                                    } else {
                                                        composer3.useNode();
                                                    }
                                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                    }
                                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                    function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                    composer3.endNode();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer3.skipToGroupEnd();
                                            }
                                        }, composer2, 54), composer2, 384);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            buttonColors4 = buttonColors2;
                            z5 = z4;
                            shape5 = shape4;
                            borderStroke5 = borderStroke4;
                            paddingValues2 = contentPadding;
                            modifier5 = modifier6;
                            r6 = r9;
                            r10 = obj2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier5 = modifier2;
                            z5 = z2;
                            shape5 = shape2;
                            buttonColors4 = buttonColors2;
                            r6 = buttonElevation2;
                            borderStroke5 = borderStroke2;
                            paddingValues2 = paddingValues;
                            r10 = mutableInteractionSource;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                                    invoke((Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                                    ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((306783379 & i3) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release2 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier7 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release2 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj3 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier7, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                invoke((SemanticsPropertyReceiver) obj4);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release2, jM866contentColorvNxB06k$material3_release2, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                                invoke((Composer) obj4, ((Number) obj5).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release2;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                                            invoke((Composer) obj4, ((Number) obj5).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier7;
                        r6 = r9;
                        r10 = obj3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release3 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier8 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release3 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj4 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier8, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                invoke((SemanticsPropertyReceiver) obj5);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release3, jM866contentColorvNxB06k$material3_release3, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) {
                                invoke((Composer) obj5, ((Number) obj6).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release3;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) {
                                            invoke((Composer) obj5, ((Number) obj6).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier8;
                        r6 = r9;
                        r10 = obj4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6) throws NoWhenBranchMatchedException {
                                invoke((Composer) obj5, ((Number) obj6).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                                ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 1572864;
                borderStroke2 = borderStroke;
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                    i9 = i19;
                } else {
                    i9 = i19;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & KeyResolver23.KEY_LENGTH;
                if (i11 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i3 |= i12;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((306783379 & i3) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release4 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier9 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release4 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj5 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier9, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                                invoke((SemanticsPropertyReceiver) obj6);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release4, jM866contentColorvNxB06k$material3_release4, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                                invoke((Composer) obj6, ((Number) obj7).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release4;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                                            invoke((Composer) obj6, ((Number) obj7).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier9;
                        r6 = r9;
                        r10 = obj5;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release5 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier10 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release5 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj6 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier10, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                                invoke((SemanticsPropertyReceiver) obj7);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release5, jM866contentColorvNxB06k$material3_release5, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8) {
                                invoke((Composer) obj7, ((Number) obj8).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release5;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8) {
                                            invoke((Composer) obj7, ((Number) obj8).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier10;
                        r6 = r9;
                        r10 = obj6;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8) throws NoWhenBranchMatchedException {
                                invoke((Composer) obj7, ((Number) obj8).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                                ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release6 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier11 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release6 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj7 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier11, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj8) {
                            invoke((SemanticsPropertyReceiver) obj8);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release6, jM866contentColorvNxB06k$material3_release6, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                            invoke((Composer) obj8, ((Number) obj9).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release6;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                                        invoke((Composer) obj8, ((Number) obj9).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier11;
                    r6 = r9;
                    r10 = obj7;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release7 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier12 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release7 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj8 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier12, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj9) {
                            invoke((SemanticsPropertyReceiver) obj9);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release7, jM866contentColorvNxB06k$material3_release7, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj9, Object obj10) {
                            invoke((Composer) obj9, ((Number) obj10).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release7;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj9, Object obj10) {
                                        invoke((Composer) obj9, ((Number) obj10).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier12;
                    r6 = r9;
                    r10 = obj8;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj9, Object obj10) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj9, ((Number) obj10).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i20;
                } else {
                    shape2 = shape;
                }
                i3 |= i20;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    buttonColors2 = buttonColors;
                    if (composerStartRestartGroup.changed(buttonColors2)) {
                    }
                    i3 |= i21;
                } else {
                    buttonColors2 = buttonColors;
                }
                i3 |= i21;
            } else {
                buttonColors2 = buttonColors;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    buttonElevation5 = buttonElevation;
                    if (composerStartRestartGroup.changed(buttonElevation5)) {
                        buttonElevation3 = buttonElevation5;
                        i18 = 131072;
                        buttonElevation4 = buttonElevation5;
                    }
                    i3 |= i18;
                    buttonElevation2 = buttonElevation4;
                } else {
                    buttonElevation3 = buttonElevation;
                }
                buttonElevation3 = buttonElevation5;
                i18 = 65536;
                buttonElevation4 = buttonElevation3;
                i3 |= i18;
                buttonElevation2 = buttonElevation4;
            } else {
                buttonElevation2 = buttonElevation;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerStartRestartGroup.changed(borderStroke2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                    i9 = i19;
                } else {
                    i9 = i19;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & KeyResolver23.KEY_LENGTH;
                if (i11 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i3 |= i12;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((306783379 & i3) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release8 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier13 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release8 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj9 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier13, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj10) {
                                invoke((SemanticsPropertyReceiver) obj10);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release8, jM866contentColorvNxB06k$material3_release8, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj10, Object obj11) {
                                invoke((Composer) obj10, ((Number) obj11).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release8;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj10, Object obj11) {
                                            invoke((Composer) obj10, ((Number) obj11).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier13;
                        r6 = r9;
                        r10 = obj9;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release9 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier14 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release9 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj10 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier14, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj11) {
                                invoke((SemanticsPropertyReceiver) obj11);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release9, jM866contentColorvNxB06k$material3_release9, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj11, Object obj12) {
                                invoke((Composer) obj11, ((Number) obj12).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release9;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj11, Object obj12) {
                                            invoke((Composer) obj11, ((Number) obj12).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier14;
                        r6 = r9;
                        r10 = obj10;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object obj11, Object obj12) throws NoWhenBranchMatchedException {
                                invoke((Composer) obj11, ((Number) obj12).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                                ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release10 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier15 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release10 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj11 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier15, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj12) {
                            invoke((SemanticsPropertyReceiver) obj12);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release10, jM866contentColorvNxB06k$material3_release10, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                            invoke((Composer) obj12, ((Number) obj13).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release10;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                                        invoke((Composer) obj12, ((Number) obj13).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier15;
                    r6 = r9;
                    r10 = obj11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release11 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier16 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release11 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj12 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier16, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj13) {
                            invoke((SemanticsPropertyReceiver) obj13);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release11, jM866contentColorvNxB06k$material3_release11, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj13, Object obj14) {
                            invoke((Composer) obj13, ((Number) obj14).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release11;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj13, Object obj14) {
                                        invoke((Composer) obj13, ((Number) obj14).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier16;
                    r6 = r9;
                    r10 = obj12;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj13, Object obj14) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj13, ((Number) obj14).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 1572864;
            borderStroke2 = borderStroke;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
                i9 = i19;
            } else {
                i9 = i19;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & KeyResolver23.KEY_LENGTH;
            if (i11 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release12 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier17 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release12 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj13 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier17, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj14) {
                            invoke((SemanticsPropertyReceiver) obj14);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release12, jM866contentColorvNxB06k$material3_release12, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj14, Object obj15) {
                            invoke((Composer) obj14, ((Number) obj15).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release12;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj14, Object obj15) {
                                        invoke((Composer) obj14, ((Number) obj15).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier17;
                    r6 = r9;
                    r10 = obj13;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release13 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier18 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release13 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj14 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier18, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj15) {
                            invoke((SemanticsPropertyReceiver) obj15);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release13, jM866contentColorvNxB06k$material3_release13, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj15, Object obj16) {
                            invoke((Composer) obj15, ((Number) obj16).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release13;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj15, Object obj16) {
                                        invoke((Composer) obj15, ((Number) obj16).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier18;
                    r6 = r9;
                    r10 = obj14;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj15, Object obj16) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj15, ((Number) obj16).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((306783379 & i3) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release14 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier19 = modifier4;
                final long jM866contentColorvNxB06k$material3_release14 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj15 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier19, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj16) {
                        invoke((SemanticsPropertyReceiver) obj16);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release14, jM866contentColorvNxB06k$material3_release14, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj16, Object obj17) {
                        invoke((Composer) obj16, ((Number) obj17).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release14;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj16, Object obj17) {
                                    invoke((Composer) obj16, ((Number) obj17).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier19;
                r6 = r9;
                r10 = obj15;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release15 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier110 = modifier4;
                final long jM866contentColorvNxB06k$material3_release15 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj16 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier110, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj17) {
                        invoke((SemanticsPropertyReceiver) obj17);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release15, jM866contentColorvNxB06k$material3_release15, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) {
                        invoke((Composer) obj17, ((Number) obj18).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release15;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) {
                                    invoke((Composer) obj17, ((Number) obj18).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier110;
                r6 = r9;
                r10 = obj16;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) throws NoWhenBranchMatchedException {
                        invoke((Composer) obj17, ((Number) obj18).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                        ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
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
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i20;
                } else {
                    shape2 = shape;
                }
                i3 |= i20;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    buttonColors2 = buttonColors;
                    if (composerStartRestartGroup.changed(buttonColors2)) {
                    }
                    i3 |= i21;
                } else {
                    buttonColors2 = buttonColors;
                }
                i3 |= i21;
            } else {
                buttonColors2 = buttonColors;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    buttonElevation5 = buttonElevation;
                    if (composerStartRestartGroup.changed(buttonElevation5)) {
                        buttonElevation3 = buttonElevation5;
                        i18 = 131072;
                        buttonElevation4 = buttonElevation5;
                    }
                    i3 |= i18;
                    buttonElevation2 = buttonElevation4;
                } else {
                    buttonElevation3 = buttonElevation;
                }
                buttonElevation3 = buttonElevation5;
                i18 = 65536;
                buttonElevation4 = buttonElevation3;
                i3 |= i18;
                buttonElevation2 = buttonElevation4;
            } else {
                buttonElevation2 = buttonElevation;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerStartRestartGroup.changed(borderStroke2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                    i9 = i19;
                } else {
                    i9 = i19;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i3 |= i10;
                    }
                }
                i11 = i2 & KeyResolver23.KEY_LENGTH;
                if (i11 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i3 |= i12;
                    }
                    if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        i3 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((306783379 & i3) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release16 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier111 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release16 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj17 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier111, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj18) {
                                invoke((SemanticsPropertyReceiver) obj18);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release16, jM866contentColorvNxB06k$material3_release16, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj18, Object obj19) {
                                invoke((Composer) obj18, ((Number) obj19).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release16;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj18, Object obj19) {
                                            invoke((Composer) obj18, ((Number) obj19).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier111;
                        r6 = r9;
                        r10 = obj17;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        } else {
                            if (i9 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            } else {
                                shape3 = shape2;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                            } else {
                                buttonColors3 = buttonColors2;
                            }
                            i14 = i3;
                            if ((i2 & 32) != 0) {
                                borderStroke3 = null;
                                buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                                i15 = i14 & (-458753);
                            } else {
                                borderStroke3 = null;
                                i15 = i14;
                            }
                            if (i6 != 0) {
                                buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                                borderStroke2 = borderStroke3;
                            }
                            if (i8 != 0) {
                                contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                            } else {
                                contentPadding = paddingValues;
                            }
                            if (i11 != 0) {
                                obj = borderStroke3;
                            } else {
                                obj = mutableInteractionSource;
                            }
                            i16 = i15;
                            buttonColors2 = buttonColors3;
                            shape4 = shape3;
                            i17 = 650121315;
                            modifier4 = modifier3;
                            borderStroke4 = borderStroke2;
                            z4 = z3;
                            r9 = buttonElevationM867buttonElevationR_JCAzs;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                        }
                        composerStartRestartGroup.startReplaceGroup(-239156623);
                        if (obj == null) {
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            r5 = (MutableInteractionSource) objRememberedValue;
                        } else {
                            r5 = obj;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        long jM865containerColorvNxB06k$material3_release17 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                        Modifier modifier112 = modifier4;
                        final long jM866contentColorvNxB06k$material3_release17 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                        composerStartRestartGroup.startReplaceGroup(-239150048);
                        if (r9 == 0) {
                            stateShadowElevation$material3_release = null;
                        } else {
                            stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (stateShadowElevation$material3_release != null) {
                            fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                        } else {
                            fM2752constructorimpl = Dp.m2752constructorimpl(0);
                        }
                        Object obj18 = obj;
                        SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier112, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj19) {
                                invoke((SemanticsPropertyReceiver) obj19);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                            }
                        }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release17, jM866contentColorvNxB06k$material3_release17, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj19, Object obj110) {
                                invoke((Composer) obj19, ((Number) obj110).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i22) {
                                if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                    }
                                    long j = jM866contentColorvNxB06k$material3_release17;
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                    final PaddingValues paddingValues3 = contentPadding;
                                    final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                    ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj19, Object obj110) {
                                            invoke((Composer) obj19, ((Number) obj110).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i23) {
                                            if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                                }
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                                Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                                if (composer3.getApplier() == null) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer3.startReusableNode();
                                                if (composer3.getInserting()) {
                                                    composer3.createNode(constructor);
                                                } else {
                                                    composer3.useNode();
                                                }
                                                Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                                function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                                composer3.endNode();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composer2, 54), composer2, 384);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        buttonColors4 = buttonColors2;
                        z5 = z4;
                        shape5 = shape4;
                        borderStroke5 = borderStroke4;
                        paddingValues2 = contentPadding;
                        modifier5 = modifier112;
                        r6 = r9;
                        r10 = obj18;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object obj19, Object obj110) throws NoWhenBranchMatchedException {
                                invoke((Composer) obj19, ((Number) obj110).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                                ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release18 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier113 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release18 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj19 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier113, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj110) {
                            invoke((SemanticsPropertyReceiver) obj110);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release18, jM866contentColorvNxB06k$material3_release18, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj110, Object obj111) {
                            invoke((Composer) obj110, ((Number) obj111).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release18;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj110, Object obj111) {
                                        invoke((Composer) obj110, ((Number) obj111).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier113;
                    r6 = r9;
                    r10 = obj19;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release19 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier114 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release19 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj110 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier114, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj111) {
                            invoke((SemanticsPropertyReceiver) obj111);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release19, jM866contentColorvNxB06k$material3_release19, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj111, Object obj112) {
                            invoke((Composer) obj111, ((Number) obj112).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release19;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj111, Object obj112) {
                                        invoke((Composer) obj111, ((Number) obj112).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier114;
                    r6 = r9;
                    r10 = obj110;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj111, Object obj112) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj111, ((Number) obj112).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 1572864;
            borderStroke2 = borderStroke;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
                i9 = i19;
            } else {
                i9 = i19;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & KeyResolver23.KEY_LENGTH;
            if (i11 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release110 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier115 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release110 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj111 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier115, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj112) {
                            invoke((SemanticsPropertyReceiver) obj112);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release110, jM866contentColorvNxB06k$material3_release110, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj112, Object obj113) {
                            invoke((Composer) obj112, ((Number) obj113).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release110;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj112, Object obj113) {
                                        invoke((Composer) obj112, ((Number) obj113).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier115;
                    r6 = r9;
                    r10 = obj111;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release111 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier116 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release111 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj112 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier116, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj113) {
                            invoke((SemanticsPropertyReceiver) obj113);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release111, jM866contentColorvNxB06k$material3_release111, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj113, Object obj114) {
                            invoke((Composer) obj113, ((Number) obj114).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release111;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj113, Object obj114) {
                                        invoke((Composer) obj113, ((Number) obj114).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier116;
                    r6 = r9;
                    r10 = obj112;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj113, Object obj114) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj113, ((Number) obj114).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((306783379 & i3) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release112 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier117 = modifier4;
                final long jM866contentColorvNxB06k$material3_release112 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj113 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier117, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj114) {
                        invoke((SemanticsPropertyReceiver) obj114);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release112, jM866contentColorvNxB06k$material3_release112, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj114, Object obj115) {
                        invoke((Composer) obj114, ((Number) obj115).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release112;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj114, Object obj115) {
                                    invoke((Composer) obj114, ((Number) obj115).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier117;
                r6 = r9;
                r10 = obj113;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release113 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier118 = modifier4;
                final long jM866contentColorvNxB06k$material3_release113 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj114 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier118, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj115) {
                        invoke((SemanticsPropertyReceiver) obj115);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release113, jM866contentColorvNxB06k$material3_release113, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj115, Object obj116) {
                        invoke((Composer) obj115, ((Number) obj116).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release113;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj115, Object obj116) {
                                    invoke((Composer) obj115, ((Number) obj116).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier118;
                r6 = r9;
                r10 = obj114;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj115, Object obj116) throws NoWhenBranchMatchedException {
                        invoke((Composer) obj115, ((Number) obj116).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                        ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i20;
            } else {
                shape2 = shape;
            }
            i3 |= i20;
        } else {
            shape2 = shape;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                buttonColors2 = buttonColors;
                if (composerStartRestartGroup.changed(buttonColors2)) {
                }
                i3 |= i21;
            } else {
                buttonColors2 = buttonColors;
            }
            i3 |= i21;
        } else {
            buttonColors2 = buttonColors;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                buttonElevation5 = buttonElevation;
                if (composerStartRestartGroup.changed(buttonElevation5)) {
                    buttonElevation3 = buttonElevation5;
                    i18 = 131072;
                    buttonElevation4 = buttonElevation5;
                }
                i3 |= i18;
                buttonElevation2 = buttonElevation4;
            } else {
                buttonElevation3 = buttonElevation;
            }
            buttonElevation3 = buttonElevation5;
            i18 = 65536;
            buttonElevation4 = buttonElevation3;
            i3 |= i18;
            buttonElevation2 = buttonElevation4;
        } else {
            buttonElevation2 = buttonElevation;
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            if ((1572864 & i) == 0) {
                borderStroke2 = borderStroke;
                if (composerStartRestartGroup.changed(borderStroke2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
                i9 = i19;
            } else {
                i9 = i19;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
            }
            i11 = i2 & KeyResolver23.KEY_LENGTH;
            if (i11 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i3 |= i12;
                }
                if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    i3 |= 805306368;
                } else if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((306783379 & i3) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release114 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier119 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release114 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj115 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier119, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj116) {
                            invoke((SemanticsPropertyReceiver) obj116);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release114, jM866contentColorvNxB06k$material3_release114, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj116, Object obj117) {
                            invoke((Composer) obj116, ((Number) obj117).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release114;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj116, Object obj117) {
                                        invoke((Composer) obj116, ((Number) obj117).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier119;
                    r6 = r9;
                    r10 = obj115;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                        } else {
                            buttonColors3 = buttonColors2;
                        }
                        i14 = i3;
                        if ((i2 & 32) != 0) {
                            borderStroke3 = null;
                            buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                            i15 = i14 & (-458753);
                        } else {
                            borderStroke3 = null;
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                            borderStroke2 = borderStroke3;
                        }
                        if (i8 != 0) {
                            contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                        } else {
                            contentPadding = paddingValues;
                        }
                        if (i11 != 0) {
                            obj = borderStroke3;
                        } else {
                            obj = mutableInteractionSource;
                        }
                        i16 = i15;
                        buttonColors2 = buttonColors3;
                        shape4 = shape3;
                        i17 = 650121315;
                        modifier4 = modifier3;
                        borderStroke4 = borderStroke2;
                        z4 = z3;
                        r9 = buttonElevationM867buttonElevationR_JCAzs;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                    }
                    composerStartRestartGroup.startReplaceGroup(-239156623);
                    if (obj == null) {
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        r5 = (MutableInteractionSource) objRememberedValue;
                    } else {
                        r5 = obj;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    long jM865containerColorvNxB06k$material3_release115 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                    Modifier modifier1110 = modifier4;
                    final long jM866contentColorvNxB06k$material3_release115 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                    composerStartRestartGroup.startReplaceGroup(-239150048);
                    if (r9 == 0) {
                        stateShadowElevation$material3_release = null;
                    } else {
                        stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (stateShadowElevation$material3_release != null) {
                        fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                    } else {
                        fM2752constructorimpl = Dp.m2752constructorimpl(0);
                    }
                    Object obj116 = obj;
                    SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1110, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj117) {
                            invoke((SemanticsPropertyReceiver) obj117);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                        }
                    }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release115, jM866contentColorvNxB06k$material3_release115, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj117, Object obj118) {
                            invoke((Composer) obj117, ((Number) obj118).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                                }
                                long j = jM866contentColorvNxB06k$material3_release115;
                                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                                final PaddingValues paddingValues3 = contentPadding;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                                ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj117, Object obj118) {
                                        invoke((Composer) obj117, ((Number) obj118).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                            }
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                            Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                            if (composer3.getApplier() == null) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer3.startReusableNode();
                                            if (composer3.getInserting()) {
                                                composer3.createNode(constructor);
                                            } else {
                                                composer3.useNode();
                                            }
                                            Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                            function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composer2, 54), composer2, 384);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    buttonColors4 = buttonColors2;
                    z5 = z4;
                    shape5 = shape4;
                    borderStroke5 = borderStroke4;
                    paddingValues2 = contentPadding;
                    modifier5 = modifier1110;
                    r6 = r9;
                    r10 = obj116;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj117, Object obj118) throws NoWhenBranchMatchedException {
                            invoke((Composer) obj117, ((Number) obj118).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                            ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((306783379 & i3) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release116 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier1111 = modifier4;
                final long jM866contentColorvNxB06k$material3_release116 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj117 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1111, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj118) {
                        invoke((SemanticsPropertyReceiver) obj118);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release116, jM866contentColorvNxB06k$material3_release116, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj118, Object obj119) {
                        invoke((Composer) obj118, ((Number) obj119).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release116;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj118, Object obj119) {
                                    invoke((Composer) obj118, ((Number) obj119).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier1111;
                r6 = r9;
                r10 = obj117;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release117 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier1112 = modifier4;
                final long jM866contentColorvNxB06k$material3_release117 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj118 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1112, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj119) {
                        invoke((SemanticsPropertyReceiver) obj119);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release117, jM866contentColorvNxB06k$material3_release117, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj119, Object obj1110) {
                        invoke((Composer) obj119, ((Number) obj1110).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release117;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj119, Object obj1110) {
                                    invoke((Composer) obj119, ((Number) obj1110).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier1112;
                r6 = r9;
                r10 = obj118;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj119, Object obj1110) throws NoWhenBranchMatchedException {
                        invoke((Composer) obj119, ((Number) obj1110).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                        ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 1572864;
        borderStroke2 = borderStroke;
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
            i9 = i19;
        } else {
            i9 = i19;
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
        }
        i11 = i2 & KeyResolver23.KEY_LENGTH;
        if (i11 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i3 |= i12;
            }
            if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
                i3 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((306783379 & i3) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release118 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier1113 = modifier4;
                final long jM866contentColorvNxB06k$material3_release118 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj119 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1113, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj1110) {
                        invoke((SemanticsPropertyReceiver) obj1110);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release118, jM866contentColorvNxB06k$material3_release118, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj1110, Object obj1111) {
                        invoke((Composer) obj1110, ((Number) obj1111).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release118;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj1110, Object obj1111) {
                                    invoke((Composer) obj1110, ((Number) obj1111).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier1113;
                r6 = r9;
                r10 = obj119;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                    } else {
                        buttonColors3 = buttonColors2;
                    }
                    i14 = i3;
                    if ((i2 & 32) != 0) {
                        borderStroke3 = null;
                        buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                        i15 = i14 & (-458753);
                    } else {
                        borderStroke3 = null;
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                        borderStroke2 = borderStroke3;
                    }
                    if (i8 != 0) {
                        contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                    } else {
                        contentPadding = paddingValues;
                    }
                    if (i11 != 0) {
                        obj = borderStroke3;
                    } else {
                        obj = mutableInteractionSource;
                    }
                    i16 = i15;
                    buttonColors2 = buttonColors3;
                    shape4 = shape3;
                    i17 = 650121315;
                    modifier4 = modifier3;
                    borderStroke4 = borderStroke2;
                    z4 = z3;
                    r9 = buttonElevationM867buttonElevationR_JCAzs;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
                }
                composerStartRestartGroup.startReplaceGroup(-239156623);
                if (obj == null) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    r5 = (MutableInteractionSource) objRememberedValue;
                } else {
                    r5 = obj;
                }
                composerStartRestartGroup.endReplaceGroup();
                long jM865containerColorvNxB06k$material3_release119 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
                Modifier modifier1114 = modifier4;
                final long jM866contentColorvNxB06k$material3_release119 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
                composerStartRestartGroup.startReplaceGroup(-239150048);
                if (r9 == 0) {
                    stateShadowElevation$material3_release = null;
                } else {
                    stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateShadowElevation$material3_release != null) {
                    fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
                } else {
                    fM2752constructorimpl = Dp.m2752constructorimpl(0);
                }
                Object obj1110 = obj;
                SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1114, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj1111) {
                        invoke((SemanticsPropertyReceiver) obj1111);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                    }
                }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release119, jM866contentColorvNxB06k$material3_release119, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj1111, Object obj1112) {
                        invoke((Composer) obj1111, ((Number) obj1112).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i22) {
                        if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                            }
                            long j = jM866contentColorvNxB06k$material3_release119;
                            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                            final PaddingValues paddingValues3 = contentPadding;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                            ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj1111, Object obj1112) {
                                    invoke((Composer) obj1111, ((Number) obj1112).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i23) {
                                    if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                        Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                        function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composer2, 54), composer2, 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                buttonColors4 = buttonColors2;
                z5 = z4;
                shape5 = shape4;
                borderStroke5 = borderStroke4;
                paddingValues2 = contentPadding;
                modifier5 = modifier1114;
                r6 = r9;
                r10 = obj1110;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj1111, Object obj1112) throws NoWhenBranchMatchedException {
                        invoke((Composer) obj1111, ((Number) obj1112).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                        ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i2 & AESEncryption23.CIPHER_CHUNK) != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i3 |= i13;
        }
        if ((306783379 & i3) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                } else {
                    buttonColors3 = buttonColors2;
                }
                i14 = i3;
                if ((i2 & 32) != 0) {
                    borderStroke3 = null;
                    buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    i15 = i14 & (-458753);
                } else {
                    borderStroke3 = null;
                    i15 = i14;
                }
                if (i6 != 0) {
                    buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                    borderStroke2 = borderStroke3;
                }
                if (i8 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                if (i11 != 0) {
                    obj = borderStroke3;
                } else {
                    obj = mutableInteractionSource;
                }
                i16 = i15;
                buttonColors2 = buttonColors3;
                shape4 = shape3;
                i17 = 650121315;
                modifier4 = modifier3;
                borderStroke4 = borderStroke2;
                z4 = z3;
                r9 = buttonElevationM867buttonElevationR_JCAzs;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                } else {
                    buttonColors3 = buttonColors2;
                }
                i14 = i3;
                if ((i2 & 32) != 0) {
                    borderStroke3 = null;
                    buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    i15 = i14 & (-458753);
                } else {
                    borderStroke3 = null;
                    i15 = i14;
                }
                if (i6 != 0) {
                    buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                    borderStroke2 = borderStroke3;
                }
                if (i8 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                if (i11 != 0) {
                    obj = borderStroke3;
                } else {
                    obj = mutableInteractionSource;
                }
                i16 = i15;
                buttonColors2 = buttonColors3;
                shape4 = shape3;
                i17 = 650121315;
                modifier4 = modifier3;
                borderStroke4 = borderStroke2;
                z4 = z3;
                r9 = buttonElevationM867buttonElevationR_JCAzs;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
            }
            composerStartRestartGroup.startReplaceGroup(-239156623);
            if (obj == null) {
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                r5 = (MutableInteractionSource) objRememberedValue;
            } else {
                r5 = obj;
            }
            composerStartRestartGroup.endReplaceGroup();
            long jM865containerColorvNxB06k$material3_release1110 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
            Modifier modifier1115 = modifier4;
            final long jM866contentColorvNxB06k$material3_release1110 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
            composerStartRestartGroup.startReplaceGroup(-239150048);
            if (r9 == 0) {
                stateShadowElevation$material3_release = null;
            } else {
                stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
            }
            composerStartRestartGroup.endReplaceGroup();
            if (stateShadowElevation$material3_release != null) {
                fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
            } else {
                fM2752constructorimpl = Dp.m2752constructorimpl(0);
            }
            Object obj1111 = obj;
            SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1115, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj1112) {
                    invoke((SemanticsPropertyReceiver) obj1112);
                    return Unit.INSTANCE;
                }

                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                }
            }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release1110, jM866contentColorvNxB06k$material3_release1110, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj1112, Object obj1113) {
                    invoke((Composer) obj1112, ((Number) obj1113).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i22) {
                    if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                        }
                        long j = jM866contentColorvNxB06k$material3_release1110;
                        TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                        final PaddingValues paddingValues3 = contentPadding;
                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                        ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj1112, Object obj1113) {
                                invoke((Composer) obj1112, ((Number) obj1113).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i23) {
                                if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                    }
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                    function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 384);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            buttonColors4 = buttonColors2;
            z5 = z4;
            shape5 = shape4;
            borderStroke5 = borderStroke4;
            paddingValues2 = contentPadding;
            modifier5 = modifier1115;
            r6 = r9;
            r10 = obj1111;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                } else {
                    buttonColors3 = buttonColors2;
                }
                i14 = i3;
                if ((i2 & 32) != 0) {
                    borderStroke3 = null;
                    buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    i15 = i14 & (-458753);
                } else {
                    borderStroke3 = null;
                    i15 = i14;
                }
                if (i6 != 0) {
                    buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                    borderStroke2 = borderStroke3;
                }
                if (i8 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                if (i11 != 0) {
                    obj = borderStroke3;
                } else {
                    obj = mutableInteractionSource;
                }
                i16 = i15;
                buttonColors2 = buttonColors3;
                shape4 = shape3;
                i17 = 650121315;
                modifier4 = modifier3;
                borderStroke4 = borderStroke2;
                z4 = z3;
                r9 = buttonElevationM867buttonElevationR_JCAzs;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    buttonColors3 = ButtonDefaults.INSTANCE.buttonColors(composerStartRestartGroup, 6);
                } else {
                    buttonColors3 = buttonColors2;
                }
                i14 = i3;
                if ((i2 & 32) != 0) {
                    borderStroke3 = null;
                    buttonElevationM867buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m867buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 196608, 31);
                    i15 = i14 & (-458753);
                } else {
                    borderStroke3 = null;
                    i15 = i14;
                }
                if (i6 != 0) {
                    buttonElevationM867buttonElevationR_JCAzs = buttonElevation2;
                    borderStroke2 = borderStroke3;
                }
                if (i8 != 0) {
                    contentPadding = ButtonDefaults.INSTANCE.getContentPadding();
                } else {
                    contentPadding = paddingValues;
                }
                if (i11 != 0) {
                    obj = borderStroke3;
                } else {
                    obj = mutableInteractionSource;
                }
                i16 = i15;
                buttonColors2 = buttonColors3;
                shape4 = shape3;
                i17 = 650121315;
                modifier4 = modifier3;
                borderStroke4 = borderStroke2;
                z4 = z3;
                r9 = buttonElevationM867buttonElevationR_JCAzs;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(i17, i16, -1, "androidx.compose.material3.Button (Button.kt:118)");
            }
            composerStartRestartGroup.startReplaceGroup(-239156623);
            if (obj == null) {
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                r5 = (MutableInteractionSource) objRememberedValue;
            } else {
                r5 = obj;
            }
            composerStartRestartGroup.endReplaceGroup();
            long jM865containerColorvNxB06k$material3_release1111 = buttonColors2.m865containerColorvNxB06k$material3_release(z4);
            Modifier modifier1116 = modifier4;
            final long jM866contentColorvNxB06k$material3_release1111 = buttonColors2.m866contentColorvNxB06k$material3_release(z4);
            composerStartRestartGroup.startReplaceGroup(-239150048);
            if (r9 == 0) {
                stateShadowElevation$material3_release = null;
            } else {
                stateShadowElevation$material3_release = r9.shadowElevation$material3_release(z4, r5, composerStartRestartGroup, ((i16 >> 9) & 896) | ((i16 >> 6) & 14));
            }
            composerStartRestartGroup.endReplaceGroup();
            if (stateShadowElevation$material3_release != null) {
                fM2752constructorimpl = stateShadowElevation$material3_release.getValue().getValue();
            } else {
                fM2752constructorimpl = Dp.m2752constructorimpl(0);
            }
            Object obj1112 = obj;
            SurfaceKt.m956Surfaceo_FOJdg(function1, SemanticsModifierKt.semantics$default(modifier1116, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj1113) {
                    invoke((SemanticsPropertyReceiver) obj1113);
                    return Unit.INSTANCE;
                }

                public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m2244setRolekuIjeqM(semanticsPropertyReceiver, Role.INSTANCE.m2228getButtono7Vup1c());
                }
            }, 1, null), z4, shape4, jM865containerColorvNxB06k$material3_release1111, jM866contentColorvNxB06k$material3_release1111, 0.0f, fM2752constructorimpl, borderStroke4, r5, ComposableLambdaKt.rememberComposableLambda(956488494, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj1113, Object obj1114) {
                    invoke((Composer) obj1113, ((Number) obj1114).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i22) {
                    if ((i22 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(956488494, i22, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:135)");
                        }
                        long j = jM866contentColorvNxB06k$material3_release1111;
                        TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                        final PaddingValues paddingValues3 = contentPadding;
                        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
                        ProvideContentColorTextStyleKt.m967ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1327513942, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj1113, Object obj1114) {
                                invoke((Composer) obj1113, ((Number) obj1114).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i23) {
                                if ((i23 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1327513942, i23, -1, "androidx.compose.material3.Button.<anonymous>.<anonymous> (Button.kt:139)");
                                    }
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m357defaultMinSizeVpY3zN4(companion, buttonDefaults.m869getMinWidthD9Ej5fM(), buttonDefaults.m868getMinHeightD9Ej5fM()), paddingValues3);
                                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Function3<RowScope, Composer, Integer, Unit> function5 = function4;
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer3, 54);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierPadding);
                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                    if (composer3.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM1160constructorimpl = Updater.m1160constructorimpl(composer3);
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                                    function5.invoke(RowScopeInstance.INSTANCE, composer3, 6);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 384);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i16 & 8078) | (234881024 & (i16 << 6)), 6, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            buttonColors4 = buttonColors2;
            z5 = z4;
            shape5 = shape4;
            borderStroke5 = borderStroke4;
            paddingValues2 = contentPadding;
            modifier5 = modifier1116;
            r6 = r9;
            r10 = obj1112;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt.Button.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj1113, Object obj1114) throws NoWhenBranchMatchedException {
                    invoke((Composer) obj1113, ((Number) obj1114).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(Composer composer2, int i22) throws NoWhenBranchMatchedException {
                    ButtonKt.Button(function0, modifier5, z5, shape5, buttonColors4, r6, borderStroke5, paddingValues2, r10, function3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
