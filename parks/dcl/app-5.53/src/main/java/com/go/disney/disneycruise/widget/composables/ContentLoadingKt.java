package com.go.disney.disneycruise.widget.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.composables.text.TextAvenir;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentLoading.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008d\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aK\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"", "loadingMessage", "headerTitle", "Landroidx/compose/ui/graphics/Color;", "textColor", "backgroundColor", "headerBackgroundColor", "headerTitleColor", "upNavigatorButtonColor", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog$Position;", "position", "Landroidx/compose/ui/unit/Dp;", "marginBottom", "", "showHeader", "Landroidx/compose/ui/text/TextStyle;", "titleAppearance", "Lkotlin/Function0;", "", "onNavigatorClick", "ContentLoading-W9aPv4k", "(Ljava/lang/String;Ljava/lang/String;JJJJJLcom/go/disney/disneycruise/widget/ContentLoadingDialog$Position;FZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "ContentLoading", "Landroidx/compose/foundation/layout/PaddingValues;", "paddingValues", "message", "Body-RvTK4D8", "(Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/String;JJLcom/go/disney/disneycruise/widget/ContentLoadingDialog$Position;FLandroidx/compose/runtime/Composer;II)V", "Body", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nContentLoading.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentLoading.kt\ncom/go/disney/disneycruise/widget/composables/ContentLoadingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,166:1\n113#2:167\n113#2:174\n113#2:247\n1247#3,6:168\n70#4:175\n68#4,8:176\n70#4:211\n68#4,8:212\n77#4:251\n77#4:255\n79#5,6:184\n86#5,3:199\n89#5,2:208\n79#5,6:220\n86#5,3:235\n89#5,2:244\n93#5:250\n93#5:254\n347#6,9:190\n356#6:210\n347#6,9:226\n356#6:246\n357#6,2:248\n357#6,2:252\n4206#7,6:202\n4206#7,6:238\n*S KotlinDebug\n*F\n+ 1 ContentLoading.kt\ncom/go/disney/disneycruise/widget/composables/ContentLoadingKt\n*L\n55#1:167\n117#1:174\n142#1:247\n58#1:168,6\n119#1:175\n119#1:176,8\n125#1:211\n125#1:212,8\n125#1:251\n119#1:255\n119#1:184,6\n119#1:199,3\n119#1:208,2\n125#1:220,6\n125#1:235,3\n125#1:244,2\n125#1:250\n119#1:254\n119#1:190,9\n119#1:210\n125#1:226,9\n125#1:246\n125#1:248,2\n119#1:252,2\n119#1:202,6\n125#1:238,6\n*E\n"})
public final class ContentLoadingKt {

    /* JADX INFO: compiled from: ContentLoading.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContentLoadingDialog.Position.values().length];
            try {
                iArr[ContentLoadingDialog.Position.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentLoadingDialog.Position.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Body_RvTK4D8$lambda$5(PaddingValues paddingValues, String str, long j, long j2, ContentLoadingDialog.Position position, float f, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        m1794BodyRvTK4D8(paddingValues, str, j, j2, position, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentLoading_W9aPv4k$lambda$2(String str, String str2, long j, long j2, long j3, long j4, long j5, ContentLoadingDialog.Position position, float f, boolean z, TextStyle textStyle, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        m1795ContentLoadingW9aPv4k(str, str2, j, j2, j3, j4, j5, position, f, z, textStyle, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:102:0x012b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0135  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:107:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0148  */
    /* JADX WARN: Code duplicated, block: B:111:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0153  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0160  */
    /* JADX WARN: Code duplicated, block: B:118:0x0165  */
    /* JADX WARN: Code duplicated, block: B:121:0x016f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x017a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0180  */
    /* JADX WARN: Code duplicated, block: B:128:0x0183  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:159:0x0201  */
    /* JADX WARN: Code duplicated, block: B:162:0x0208  */
    /* JADX WARN: Code duplicated, block: B:163:0x020e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0213  */
    /* JADX WARN: Code duplicated, block: B:168:0x0217  */
    /* JADX WARN: Code duplicated, block: B:169:0x021e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0224  */
    /* JADX WARN: Code duplicated, block: B:174:0x0238  */
    /* JADX WARN: Code duplicated, block: B:176:0x0246  */
    /* JADX WARN: Code duplicated, block: B:179:0x0250  */
    /* JADX WARN: Code duplicated, block: B:180:0x025b  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:187:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    /* JADX INFO: renamed from: ContentLoading-W9aPv4k, reason: not valid java name */
    public static final void m1795ContentLoadingW9aPv4k(String str, String str2, long j, long j2, long j3, long j4, long j5, ContentLoadingDialog.Position position, float f, boolean z, TextStyle textStyle, Function0<Unit> function0, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        long j6;
        int i6;
        int i7;
        int i8;
        int i9;
        long j7;
        int i10;
        int i11;
        long j8;
        int i12;
        int i13;
        int i14;
        long j9;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        String str4;
        long j10;
        long j11;
        long j12;
        ContentLoadingDialog.Position position2;
        float f2;
        TextStyle textStyle2;
        Function0<Unit> function1;
        Composer composer2;
        final String str5;
        final String str6;
        final long j13;
        final float f3;
        final ContentLoadingDialog.Position position3;
        final Function0<Unit> function2;
        final boolean z2;
        final long j14;
        final long j15;
        final TextStyle textStyle3;
        final long j16;
        final long j17;
        Object objRememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(853268416);
        int i29 = i3 & 1;
        if (i29 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i30 = i3 & 2;
        if (i30 == 0) {
            if ((i & 48) == 0) {
                str3 = str2;
                i4 |= composerStartRestartGroup.changed(str3) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i & 384) == 0) {
                    j6 = j;
                    if (composerStartRestartGroup.changed(j6)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    i4 |= 24576;
                    j7 = j3;
                } else {
                    j7 = j3;
                    if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changed(j7)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                    j8 = j4;
                } else {
                    j8 = j4;
                    if ((i & 196608) == 0) {
                        if (composerStartRestartGroup.changed(j8)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i14 = i4 | 1572864;
                    j9 = j5;
                } else {
                    i14 = i4;
                    j9 = j5;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(j9)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i14 |= i15;
                    }
                }
                i16 = i3 & 128;
                if (i16 != 0) {
                    i14 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(position)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i14 |= i17;
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i14 |= i19;
                    }
                    i20 = i3 & 512;
                    if (i20 != 0) {
                        i14 |= 805306368;
                    } else if ((i & 805306368) != 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i14 |= i21;
                    }
                    i22 = i14;
                    i23 = i3 & 1024;
                    if (i23 != 0) {
                        i24 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changed(textStyle)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i2 | i25;
                    } else {
                        i24 = i2;
                    }
                    i26 = i3 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i2 & 48) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    if ((i22 & 306783379) == 306783378 || (i28 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
                        if (i29 != 0) {
                            str4 = "";
                        } else {
                            str4 = str;
                        }
                        if (i30 != 0) {
                            str3 = "";
                        }
                        if (i5 != 0) {
                            j10 = Color.Companion.getWhite-0d7_KjU();
                        } else {
                            j10 = j6;
                        }
                        if (i7 != 0) {
                            j11 = Color.Companion.getWhite-0d7_KjU();
                        } else {
                            j11 = j2;
                        }
                        if (i9 != 0) {
                            j12 = Color.Companion.getGray-0d7_KjU();
                        } else {
                            j12 = j7;
                        }
                        if (i11 != 0) {
                            j8 = Color.Companion.getBlack-0d7_KjU();
                        }
                        if (i13 != 0) {
                            j9 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i16 != 0) {
                            position2 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position2 = position;
                        }
                        final ContentLoadingDialog.Position position4 = position2;
                        if (i18 != 0) {
                            f2 = Dp.constructor-impl(0);
                        } else {
                            f2 = f;
                        }
                        boolean z3 = i20 == 0 ? z : false;
                        if (i23 != 0) {
                            textStyle2 = TextStyle.Companion.getDefault();
                        } else {
                            textStyle2 = textStyle;
                        }
                        final float f4 = f2;
                        if (i26 != 0) {
                            composerStartRestartGroup.startReplaceGroup(-1301780333);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            function1 = (Function0) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            function1 = function0;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                        }
                        ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$2 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                        Function0<Unit> function3 = function1;
                        final String str7 = str4;
                        final long j18 = j10;
                        final long j19 = j11;
                        ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$2, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                                invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                                int i32;
                                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                                if ((i31 & 6) == 0) {
                                    i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                                } else {
                                    i32 = i31;
                                }
                                if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                    }
                                    ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str7, j18, j19, position4, f4, composer3, i32 & 14, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str5 = str4;
                        str6 = str3;
                        j13 = j10;
                        f3 = f4;
                        position3 = position4;
                        TextStyle textStyle4 = textStyle2;
                        function2 = function3;
                        long j20 = j11;
                        z2 = z3;
                        j14 = j9;
                        j15 = j12;
                        textStyle3 = textStyle4;
                        j16 = j8;
                        j17 = j20;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str5 = str;
                        position3 = position;
                        textStyle3 = textStyle;
                        function2 = function0;
                        composer2 = composerStartRestartGroup;
                        str6 = str3;
                        j13 = j6;
                        f3 = f;
                        z2 = z;
                        long j21 = j8;
                        j17 = j2;
                        j16 = j21;
                        j14 = j9;
                        j15 = j7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj, Object obj2) {
                                return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i14 |= 100663296;
                i20 = i3 & 512;
                if (i20 != 0) {
                    i14 |= 805306368;
                } else if ((i & 805306368) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i14 |= i21;
                }
                i22 = i14;
                i23 = i3 & 1024;
                if (i23 != 0) {
                    i24 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i2 | i25;
                } else {
                    i24 = i2;
                }
                i26 = i3 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                if ((i22 & 306783379) == 306783378) {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position5 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f5 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$3 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function4 = function1;
                    final String str8 = str4;
                    final long j110 = j10;
                    final long j111 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$3, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str8, j110, j111, position5, f5, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f5;
                    position3 = position5;
                    TextStyle textStyle5 = textStyle2;
                    function2 = function4;
                    long j22 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle5;
                    j16 = j8;
                    j17 = j22;
                } else {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position6 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f6 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$4 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function5 = function1;
                    final String str9 = str4;
                    final long j112 = j10;
                    final long j113 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$4, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str9, j112, j113, position6, f6, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f6;
                    position3 = position6;
                    TextStyle textStyle6 = textStyle2;
                    function2 = function5;
                    long j23 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle6;
                    j16 = j8;
                    j17 = j23;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 384;
            j6 = j;
            i7 = i3 & 8;
            if (i7 != 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                i4 |= 24576;
                j7 = j3;
            } else {
                j7 = j3;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(j7)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
                j8 = j4;
            } else {
                j8 = j4;
                if ((i & 196608) == 0) {
                    if (composerStartRestartGroup.changed(j8)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i14 = i4 | 1572864;
                j9 = j5;
            } else {
                i14 = i4;
                j9 = j5;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j9)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i14 |= i15;
                }
            }
            i16 = i3 & 128;
            if (i16 != 0) {
                i14 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(position)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i14 |= i17;
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i14 |= i19;
                }
                i20 = i3 & 512;
                if (i20 != 0) {
                    i14 |= 805306368;
                } else if ((i & 805306368) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i14 |= i21;
                }
                i22 = i14;
                i23 = i3 & 1024;
                if (i23 != 0) {
                    i24 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i2 | i25;
                } else {
                    i24 = i2;
                }
                i26 = i3 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                if ((i22 & 306783379) == 306783378) {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position7 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f7 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$5 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function6 = function1;
                    final String str10 = str4;
                    final long j114 = j10;
                    final long j115 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$5, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str10, j114, j115, position7, f7, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f7;
                    position3 = position7;
                    TextStyle textStyle7 = textStyle2;
                    function2 = function6;
                    long j24 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle7;
                    j16 = j8;
                    j17 = j24;
                } else {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position8 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f8 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$6 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function7 = function1;
                    final String str11 = str4;
                    final long j116 = j10;
                    final long j117 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$6, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str11, j116, j117, position8, f8, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f8;
                    position3 = position8;
                    TextStyle textStyle8 = textStyle2;
                    function2 = function7;
                    long j25 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle8;
                    j16 = j8;
                    j17 = j25;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 100663296;
            i20 = i3 & 512;
            if (i20 != 0) {
                i14 |= 805306368;
            } else if ((i & 805306368) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i14 |= i21;
            }
            i22 = i14;
            i23 = i3 & 1024;
            if (i23 != 0) {
                i24 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i2 | i25;
            } else {
                i24 = i2;
            }
            i26 = i3 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            if ((i22 & 306783379) == 306783378) {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position9 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f9 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$7 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function8 = function1;
                final String str12 = str4;
                final long j118 = j10;
                final long j119 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$7, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str12, j118, j119, position9, f9, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f9;
                position3 = position9;
                TextStyle textStyle9 = textStyle2;
                function2 = function8;
                long j26 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle9;
                j16 = j8;
                j17 = j26;
            } else {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position10 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f10 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$8 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function9 = function1;
                final String str13 = str4;
                final long j1110 = j10;
                final long j1111 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$8, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str13, j1110, j1111, position10, f10, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f10;
                position3 = position10;
                TextStyle textStyle10 = textStyle2;
                function2 = function9;
                long j27 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle10;
                j16 = j8;
                j17 = j27;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        str3 = str2;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i & 384) == 0) {
                j6 = j;
                if (composerStartRestartGroup.changed(j6)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                i4 |= 24576;
                j7 = j3;
            } else {
                j7 = j3;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(j7)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
                j8 = j4;
            } else {
                j8 = j4;
                if ((i & 196608) == 0) {
                    if (composerStartRestartGroup.changed(j8)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i14 = i4 | 1572864;
                j9 = j5;
            } else {
                i14 = i4;
                j9 = j5;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(j9)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i14 |= i15;
                }
            }
            i16 = i3 & 128;
            if (i16 != 0) {
                i14 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(position)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i14 |= i17;
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i14 |= i19;
                }
                i20 = i3 & 512;
                if (i20 != 0) {
                    i14 |= 805306368;
                } else if ((i & 805306368) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i14 |= i21;
                }
                i22 = i14;
                i23 = i3 & 1024;
                if (i23 != 0) {
                    i24 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i2 | i25;
                } else {
                    i24 = i2;
                }
                i26 = i3 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                if ((i22 & 306783379) == 306783378) {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position11 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f11 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$9 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function10 = function1;
                    final String str14 = str4;
                    final long j1112 = j10;
                    final long j1113 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$9, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str14, j1112, j1113, position11, f11, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f11;
                    position3 = position11;
                    TextStyle textStyle11 = textStyle2;
                    function2 = function10;
                    long j28 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle11;
                    j16 = j8;
                    j17 = j28;
                } else {
                    if (i29 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (i30 != 0) {
                        str3 = "";
                    }
                    if (i5 != 0) {
                        j10 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j10 = j6;
                    }
                    if (i7 != 0) {
                        j11 = Color.Companion.getWhite-0d7_KjU();
                    } else {
                        j11 = j2;
                    }
                    if (i9 != 0) {
                        j12 = Color.Companion.getGray-0d7_KjU();
                    } else {
                        j12 = j7;
                    }
                    if (i11 != 0) {
                        j8 = Color.Companion.getBlack-0d7_KjU();
                    }
                    if (i13 != 0) {
                        j9 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i16 != 0) {
                        position2 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position2 = position;
                    }
                    final ContentLoadingDialog.Position position12 = position2;
                    if (i18 != 0) {
                        f2 = Dp.constructor-impl(0);
                    } else {
                        f2 = f;
                    }
                    if (i20 == 0) {
                    }
                    if (i23 != 0) {
                        textStyle2 = TextStyle.Companion.getDefault();
                    } else {
                        textStyle2 = textStyle;
                    }
                    final float f12 = f2;
                    if (i26 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-1301780333);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        function1 = (Function0) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                    }
                    ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$10 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                    Function0<Unit> function11 = function1;
                    final String str15 = str4;
                    final long j1114 = j10;
                    final long j1115 = j11;
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$10, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                            invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                            int i32;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i31 & 6) == 0) {
                                i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                            } else {
                                i32 = i31;
                            }
                            if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                                }
                                ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str15, j1114, j1115, position12, f12, composer3, i32 & 14, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str4;
                    str6 = str3;
                    j13 = j10;
                    f3 = f12;
                    position3 = position12;
                    TextStyle textStyle12 = textStyle2;
                    function2 = function11;
                    long j29 = j11;
                    z2 = z3;
                    j14 = j9;
                    j15 = j12;
                    textStyle3 = textStyle12;
                    j16 = j8;
                    j17 = j29;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 100663296;
            i20 = i3 & 512;
            if (i20 != 0) {
                i14 |= 805306368;
            } else if ((i & 805306368) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i14 |= i21;
            }
            i22 = i14;
            i23 = i3 & 1024;
            if (i23 != 0) {
                i24 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i2 | i25;
            } else {
                i24 = i2;
            }
            i26 = i3 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            if ((i22 & 306783379) == 306783378) {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position13 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f13 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$11 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function12 = function1;
                final String str16 = str4;
                final long j1116 = j10;
                final long j1117 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$11, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str16, j1116, j1117, position13, f13, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f13;
                position3 = position13;
                TextStyle textStyle13 = textStyle2;
                function2 = function12;
                long j210 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle13;
                j16 = j8;
                j17 = j210;
            } else {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position14 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f14 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$12 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function13 = function1;
                final String str17 = str4;
                final long j1118 = j10;
                final long j1119 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$12, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str17, j1118, j1119, position14, f14, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f14;
                position3 = position14;
                TextStyle textStyle14 = textStyle2;
                function2 = function13;
                long j211 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle14;
                j16 = j8;
                j17 = j211;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        j6 = j;
        i7 = i3 & 8;
        if (i7 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changed(j2)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i4 |= i8;
        }
        i9 = i3 & 16;
        if (i9 != 0) {
            i4 |= 24576;
            j7 = j3;
        } else {
            j7 = j3;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(j7)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 32;
        if (i11 != 0) {
            i4 |= 196608;
            j8 = j4;
        } else {
            j8 = j4;
            if ((i & 196608) == 0) {
                if (composerStartRestartGroup.changed(j8)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
        }
        i13 = i3 & 64;
        if (i13 != 0) {
            i14 = i4 | 1572864;
            j9 = j5;
        } else {
            i14 = i4;
            j9 = j5;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(j9)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i14 |= i15;
            }
        }
        i16 = i3 & 128;
        if (i16 != 0) {
            i14 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(position)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i14 |= i17;
        }
        i18 = i3 & 256;
        if (i18 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i14 |= i19;
            }
            i20 = i3 & 512;
            if (i20 != 0) {
                i14 |= 805306368;
            } else if ((i & 805306368) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i14 |= i21;
            }
            i22 = i14;
            i23 = i3 & 1024;
            if (i23 != 0) {
                i24 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i2 | i25;
            } else {
                i24 = i2;
            }
            i26 = i3 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            if ((i22 & 306783379) == 306783378) {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position15 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f15 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$13 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function14 = function1;
                final String str18 = str4;
                final long j11110 = j10;
                final long j11111 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$13, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str18, j11110, j11111, position15, f15, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f15;
                position3 = position15;
                TextStyle textStyle15 = textStyle2;
                function2 = function14;
                long j212 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle15;
                j16 = j8;
                j17 = j212;
            } else {
                if (i29 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (i30 != 0) {
                    str3 = "";
                }
                if (i5 != 0) {
                    j10 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j10 = j6;
                }
                if (i7 != 0) {
                    j11 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j11 = j2;
                }
                if (i9 != 0) {
                    j12 = Color.Companion.getGray-0d7_KjU();
                } else {
                    j12 = j7;
                }
                if (i11 != 0) {
                    j8 = Color.Companion.getBlack-0d7_KjU();
                }
                if (i13 != 0) {
                    j9 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i16 != 0) {
                    position2 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position2 = position;
                }
                final ContentLoadingDialog.Position position16 = position2;
                if (i18 != 0) {
                    f2 = Dp.constructor-impl(0);
                } else {
                    f2 = f;
                }
                if (i20 == 0) {
                }
                if (i23 != 0) {
                    textStyle2 = TextStyle.Companion.getDefault();
                } else {
                    textStyle2 = textStyle;
                }
                final float f16 = f2;
                if (i26 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-1301780333);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
                }
                ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$14 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
                Function0<Unit> function15 = function1;
                final String str19 = str4;
                final long j11112 = j10;
                final long j11113 = j11;
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$14, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                        int i32;
                        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                        if ((i31 & 6) == 0) {
                            i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                        } else {
                            i32 = i31;
                        }
                        if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                            }
                            ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str19, j11112, j11113, position16, f16, composer3, i32 & 14, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str4;
                str6 = str3;
                j13 = j10;
                f3 = f16;
                position3 = position16;
                TextStyle textStyle16 = textStyle2;
                function2 = function15;
                long j213 = j11;
                z2 = z3;
                j14 = j9;
                j15 = j12;
                textStyle3 = textStyle16;
                j16 = j8;
                j17 = j213;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 100663296;
        i20 = i3 & 512;
        if (i20 != 0) {
            i14 |= 805306368;
        } else if ((i & 805306368) != 0) {
            if (composerStartRestartGroup.changed(z)) {
                i21 = 536870912;
            } else {
                i21 = 268435456;
            }
            i14 |= i21;
        }
        i22 = i14;
        i23 = i3 & 1024;
        if (i23 != 0) {
            i24 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changed(textStyle)) {
                i25 = 4;
            } else {
                i25 = 2;
            }
            i24 = i2 | i25;
        } else {
            i24 = i2;
        }
        i26 = i3 & 2048;
        if (i26 != 0) {
            i24 |= 48;
        } else if ((i2 & 48) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i27 = 32;
            } else {
                i27 = 16;
            }
            i24 |= i27;
        }
        i28 = i24;
        if ((i22 & 306783379) == 306783378) {
            if (i29 != 0) {
                str4 = "";
            } else {
                str4 = str;
            }
            if (i30 != 0) {
                str3 = "";
            }
            if (i5 != 0) {
                j10 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j10 = j6;
            }
            if (i7 != 0) {
                j11 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j11 = j2;
            }
            if (i9 != 0) {
                j12 = Color.Companion.getGray-0d7_KjU();
            } else {
                j12 = j7;
            }
            if (i11 != 0) {
                j8 = Color.Companion.getBlack-0d7_KjU();
            }
            if (i13 != 0) {
                j9 = Color.Companion.getBlue-0d7_KjU();
            }
            if (i16 != 0) {
                position2 = ContentLoadingDialog.Position.CENTER;
            } else {
                position2 = position;
            }
            final ContentLoadingDialog.Position position17 = position2;
            if (i18 != 0) {
                f2 = Dp.constructor-impl(0);
            } else {
                f2 = f;
            }
            if (i20 == 0) {
            }
            if (i23 != 0) {
                textStyle2 = TextStyle.Companion.getDefault();
            } else {
                textStyle2 = textStyle;
            }
            final float f17 = f2;
            if (i26 != 0) {
                composerStartRestartGroup.startReplaceGroup(-1301780333);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
            }
            ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$15 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
            Function0<Unit> function16 = function1;
            final String str110 = str4;
            final long j11114 = j10;
            final long j11115 = j11;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$15, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                    invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                    int i32;
                    Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                    if ((i31 & 6) == 0) {
                        i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                    } else {
                        i32 = i31;
                    }
                    if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                        }
                        ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str110, j11114, j11115, position17, f17, composer3, i32 & 14, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str4;
            str6 = str3;
            j13 = j10;
            f3 = f17;
            position3 = position17;
            TextStyle textStyle17 = textStyle2;
            function2 = function16;
            long j214 = j11;
            z2 = z3;
            j14 = j9;
            j15 = j12;
            textStyle3 = textStyle17;
            j16 = j8;
            j17 = j214;
        } else {
            if (i29 != 0) {
                str4 = "";
            } else {
                str4 = str;
            }
            if (i30 != 0) {
                str3 = "";
            }
            if (i5 != 0) {
                j10 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j10 = j6;
            }
            if (i7 != 0) {
                j11 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j11 = j2;
            }
            if (i9 != 0) {
                j12 = Color.Companion.getGray-0d7_KjU();
            } else {
                j12 = j7;
            }
            if (i11 != 0) {
                j8 = Color.Companion.getBlack-0d7_KjU();
            }
            if (i13 != 0) {
                j9 = Color.Companion.getBlue-0d7_KjU();
            }
            if (i16 != 0) {
                position2 = ContentLoadingDialog.Position.CENTER;
            } else {
                position2 = position;
            }
            final ContentLoadingDialog.Position position18 = position2;
            if (i18 != 0) {
                f2 = Dp.constructor-impl(0);
            } else {
                f2 = f;
            }
            if (i20 == 0) {
            }
            if (i23 != 0) {
                textStyle2 = TextStyle.Companion.getDefault();
            } else {
                textStyle2 = textStyle;
            }
            final float f18 = f2;
            if (i26 != 0) {
                composerStartRestartGroup.startReplaceGroup(-1301780333);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(853268416, i22, i28, "com.go.disney.disneycruise.widget.composables.ContentLoading (ContentLoading.kt:58)");
            }
            ContentLoadingKt$ContentLoading$2 contentLoadingKt$ContentLoading$16 = new ContentLoadingKt$ContentLoading$2(z3, j12, str3, j8, textStyle2, function1, j9);
            Function0<Unit> function17 = function1;
            final String str111 = str4;
            final long j11116 = j10;
            final long j11117 = j11;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1408185468, true, contentLoadingKt$ContentLoading$16, composerStartRestartGroup, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(935722961, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$ContentLoading$3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                    invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(PaddingValues paddingValues, Composer composer3, int i31) throws NoWhenBranchMatchedException {
                    int i32;
                    Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                    if ((i31 & 6) == 0) {
                        i32 = (composer3.changed(paddingValues) ? 4 : 2) | i31;
                    } else {
                        i32 = i31;
                    }
                    if ((i32 & 19) != 18 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(935722961, i32, -1, "com.go.disney.disneycruise.widget.composables.ContentLoading.<anonymous> (ContentLoading.kt:98)");
                        }
                        ContentLoadingKt.m1794BodyRvTK4D8(paddingValues, str111, j11116, j11117, position18, f18, composer3, i32 & 14, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 509);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str4;
            str6 = str3;
            j13 = j10;
            f3 = f18;
            position3 = position18;
            TextStyle textStyle18 = textStyle2;
            function2 = function17;
            long j215 = j11;
            z2 = z3;
            j14 = j9;
            j15 = j12;
            textStyle3 = textStyle18;
            j16 = j8;
            j17 = j215;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ContentLoadingKt.ContentLoading_W9aPv4k$lambda$2(str5, str6, j13, j17, j15, j16, j14, position3, f3, z2, textStyle3, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d0 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:116:0x0200  */
    /* JADX WARN: Code duplicated, block: B:117:0x0204  */
    /* JADX WARN: Code duplicated, block: B:120:0x0223  */
    /* JADX WARN: Code duplicated, block: B:122:0x0231  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:129:0x0303  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Code duplicated, block: B:90:0x014c  */
    /* JADX WARN: Code duplicated, block: B:93:0x016d  */
    /* JADX WARN: Code duplicated, block: B:95:0x017b  */
    /* JADX WARN: Code duplicated, block: B:98:0x019a  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    /* JADX INFO: renamed from: Body-RvTK4D8, reason: not valid java name */
    public static final void m1794BodyRvTK4D8(PaddingValues paddingValues, String str, long j, long j2, ContentLoadingDialog.Position position, float f, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        PaddingValues paddingValues2;
        int i3;
        String str2;
        int i4;
        long j3;
        int i5;
        int i6;
        ContentLoadingDialog.Position position2;
        int i7;
        int i8;
        float f2;
        int i9;
        PaddingValues paddingValues3;
        long j4;
        ContentLoadingDialog.Position position3;
        final float f3;
        Alignment.Companion companion;
        int currentCompositeKeyHash;
        Function0 constructor;
        Composer composer2;
        Function2 setCompositeKeyHash;
        float fM1831getZERO_SPACED9Ej5fM;
        int i10;
        Alignment center;
        int currentCompositeKeyHash2;
        Function0 constructor2;
        Composer composer3;
        Function2 setCompositeKeyHash2;
        Composer composer4;
        final PaddingValues paddingValues4;
        final ContentLoadingDialog.Position position4;
        final String str3;
        final long j5;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-102210200);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            paddingValues2 = paddingValues;
        } else if ((i & 6) == 0) {
            paddingValues2 = paddingValues;
            i3 = (composerStartRestartGroup.changed(paddingValues2) ? 4 : 2) | i;
        } else {
            paddingValues2 = paddingValues;
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    j3 = j2;
                    if (composerStartRestartGroup.changed(j3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        position2 = position;
                        if (composerStartRestartGroup.changed(position2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            f2 = f;
                            if (composerStartRestartGroup.changed(f2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 74771) == 74770 || !composerStartRestartGroup.getSkipping()) {
                            if (i11 != 0) {
                                paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                            } else {
                                paddingValues3 = paddingValues2;
                            }
                            if (i12 != 0) {
                                str2 = "";
                            }
                            if ((i2 & 4) != 0) {
                                j4 = Color.Companion.getBlack-0d7_KjU();
                            } else {
                                j4 = j;
                            }
                            if (i4 != 0) {
                                j3 = Color.Companion.getBlue-0d7_KjU();
                            }
                            if (i6 != 0) {
                                position3 = ContentLoadingDialog.Position.CENTER;
                            } else {
                                position3 = position2;
                            }
                            if (i8 != 0) {
                                f3 = Dp.constructor-impl(0);
                            } else {
                                f3 = f2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                            }
                            Modifier.Companion companion2 = Modifier.Companion;
                            long j7 = j3;
                            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, (Object) null), j7, (Shape) null, 2, (Object) null);
                            companion = Alignment.Companion;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                            constructor = companion3.getConstructor();
                            if (composerStartRestartGroup.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composer2 = Updater.constructor-impl(composerStartRestartGroup);
                            long j8 = j4;
                            Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.set-impl(composer2, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (!composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.set-impl(composer2, modifierMaterializeModifier, companion3.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            Modifier modifierPadding = PaddingKt.padding(companion2, paddingValues3);
                            if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                                fM1831getZERO_SPACED9Ej5fM = f3;
                            } else {
                                fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                            }
                            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(modifierPadding, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                            i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                            if (i10 == 1) {
                                center = companion.getCenter();
                            } else {
                                if (i10 == 2 && i10 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                center = companion.getBottomCenter();
                            }
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                            constructor2 = companion3.getConstructor();
                            if (composerStartRestartGroup.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composer3 = Updater.constructor-impl(composerStartRestartGroup);
                            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                            Updater.set-impl(composer3, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.set-impl(composer3, modifierMaterializeModifier2, companion3.getSetModifier());
                            Dimens dimens = Dimens.INSTANCE;
                            ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion2, dimens.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                            composer4 = composerStartRestartGroup;
                            composer4.endNode();
                            String str4 = str2;
                            TextKt.Text--4IGK_g(str4, PaddingKt.padding-qDBjuR0$default(companion2, 0.0f, 0.0f, 0.0f, dimens.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                            composer4.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            paddingValues4 = paddingValues3;
                            position4 = position3;
                            str3 = str4;
                            j5 = j7;
                            j6 = j8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            composer4 = composerStartRestartGroup;
                            paddingValues4 = paddingValues2;
                            str3 = str2;
                            j5 = j3;
                            position4 = position2;
                            f3 = f2;
                            j6 = j;
                        }
                        scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    f2 = f;
                    if ((i3 & 74771) == 74770) {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion4 = Modifier.Companion;
                        long j9 = j3;
                        Modifier modifier3 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion4, 0.0f, 1, (Object) null), j9, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.Companion;
                        constructor = companion5.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j10 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy3, companion5.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier3, companion5.getSetModifier());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding2 = PaddingKt.padding(companion4, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier4 = PaddingKt.padding-qDBjuR0$default(modifierPadding2, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor2 = companion5.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy4, companion5.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier4, companion5.getSetModifier());
                        Dimens dimens2 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion4, dimens2.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str5 = str2;
                        TextKt.Text--4IGK_g(str5, PaddingKt.padding-qDBjuR0$default(companion4, 0.0f, 0.0f, 0.0f, dimens2.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens2.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str5;
                        j5 = j9;
                        j6 = j10;
                    } else {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion6 = Modifier.Companion;
                        long j11 = j3;
                        Modifier modifier5 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion6, 0.0f, 1, (Object) null), j11, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                        ComposeUiNode.Companion companion7 = ComposeUiNode.Companion;
                        constructor = companion7.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j12 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy5, companion7.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap5, companion7.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion7.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier5, companion7.getSetModifier());
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding3 = PaddingKt.padding(companion6, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier6 = PaddingKt.padding-qDBjuR0$default(modifierPadding3, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
                        constructor2 = companion7.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy6, companion7.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap6, companion7.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion7.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier6, companion7.getSetModifier());
                        Dimens dimens3 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion6, dimens3.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str6 = str2;
                        TextKt.Text--4IGK_g(str6, PaddingKt.padding-qDBjuR0$default(companion6, 0.0f, 0.0f, 0.0f, dimens3.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens3.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str6;
                        j5 = j11;
                        j6 = j12;
                    }
                    scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj, Object obj2) {
                                return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                position2 = position;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74771) == 74770) {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion8 = Modifier.Companion;
                        long j13 = j3;
                        Modifier modifier7 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion8, 0.0f, 1, (Object) null), j13, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier7);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.Companion;
                        constructor = companion9.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j14 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy7, companion9.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap7, companion9.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion9.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier7, companion9.getSetModifier());
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding4 = PaddingKt.padding(companion8, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier8 = PaddingKt.padding-qDBjuR0$default(modifierPadding4, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
                        constructor2 = companion9.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy8, companion9.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap8, companion9.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion9.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier8, companion9.getSetModifier());
                        Dimens dimens4 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion8, dimens4.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str7 = str2;
                        TextKt.Text--4IGK_g(str7, PaddingKt.padding-qDBjuR0$default(companion8, 0.0f, 0.0f, 0.0f, dimens4.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens4.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str7;
                        j5 = j13;
                        j6 = j14;
                    } else {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion10 = Modifier.Companion;
                        long j15 = j3;
                        Modifier modifier9 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion10, 0.0f, 1, (Object) null), j15, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier9);
                        ComposeUiNode.Companion companion11 = ComposeUiNode.Companion;
                        constructor = companion11.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j16 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy9, companion11.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap9, companion11.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion11.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier9, companion11.getSetModifier());
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding5 = PaddingKt.padding(companion10, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier10 = PaddingKt.padding-qDBjuR0$default(modifierPadding5, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier10);
                        constructor2 = companion11.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy10, companion11.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap10, companion11.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion11.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier10, companion11.getSetModifier());
                        Dimens dimens5 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion10, dimens5.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str8 = str2;
                        TextKt.Text--4IGK_g(str8, PaddingKt.padding-qDBjuR0$default(companion10, 0.0f, 0.0f, 0.0f, dimens5.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens5.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str8;
                        j5 = j15;
                        j6 = j16;
                    }
                    scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj, Object obj2) {
                                return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                f2 = f;
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion12 = Modifier.Companion;
                    long j17 = j3;
                    Modifier modifier11 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion12, 0.0f, 1, (Object) null), j17, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.Companion;
                    constructor = companion13.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j18 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11, companion13.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap11, companion13.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion13.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier11, companion13.getSetModifier());
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding6 = PaddingKt.padding(companion12, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier12 = PaddingKt.padding-qDBjuR0$default(modifierPadding6, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier12);
                    constructor2 = companion13.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy12, companion13.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap12, companion13.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion13.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier12, companion13.getSetModifier());
                    Dimens dimens6 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion12, dimens6.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str9 = str2;
                    TextKt.Text--4IGK_g(str9, PaddingKt.padding-qDBjuR0$default(companion12, 0.0f, 0.0f, 0.0f, dimens6.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens6.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str9;
                    j5 = j17;
                    j6 = j18;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion14 = Modifier.Companion;
                    long j19 = j3;
                    Modifier modifier13 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion14, 0.0f, 1, (Object) null), j19, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier13);
                    ComposeUiNode.Companion companion15 = ComposeUiNode.Companion;
                    constructor = companion15.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j110 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy13, companion15.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap13, companion15.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion15.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier13, companion15.getSetModifier());
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding7 = PaddingKt.padding(companion14, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier14 = PaddingKt.padding-qDBjuR0$default(modifierPadding7, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier14);
                    constructor2 = companion15.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy14, companion15.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap14, companion15.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion15.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier14, companion15.getSetModifier());
                    Dimens dimens7 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion14, dimens7.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str10 = str2;
                    TextKt.Text--4IGK_g(str10, PaddingKt.padding-qDBjuR0$default(companion14, 0.0f, 0.0f, 0.0f, dimens7.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens7.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str10;
                    j5 = j19;
                    j6 = j110;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            j3 = j2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    position2 = position;
                    if (composerStartRestartGroup.changed(position2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74771) == 74770) {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion16 = Modifier.Companion;
                        long j111 = j3;
                        Modifier modifier15 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion16, 0.0f, 1, (Object) null), j111, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier15);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.Companion;
                        constructor = companion17.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j112 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy15, companion17.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap15, companion17.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion17.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier15, companion17.getSetModifier());
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding8 = PaddingKt.padding(companion16, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier16 = PaddingKt.padding-qDBjuR0$default(modifierPadding8, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier16);
                        constructor2 = companion17.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy16, companion17.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap16, companion17.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion17.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier16, companion17.getSetModifier());
                        Dimens dimens8 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion16, dimens8.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str11 = str2;
                        TextKt.Text--4IGK_g(str11, PaddingKt.padding-qDBjuR0$default(companion16, 0.0f, 0.0f, 0.0f, dimens8.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens8.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str11;
                        j5 = j111;
                        j6 = j112;
                    } else {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion18 = Modifier.Companion;
                        long j113 = j3;
                        Modifier modifier17 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion18, 0.0f, 1, (Object) null), j113, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier17);
                        ComposeUiNode.Companion companion19 = ComposeUiNode.Companion;
                        constructor = companion19.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j114 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy17, companion19.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap17, companion19.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion19.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier17, companion19.getSetModifier());
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding9 = PaddingKt.padding(companion18, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier18 = PaddingKt.padding-qDBjuR0$default(modifierPadding9, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier18);
                        constructor2 = companion19.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy18, companion19.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap18, companion19.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion19.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier18, companion19.getSetModifier());
                        Dimens dimens9 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion18, dimens9.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str12 = str2;
                        TextKt.Text--4IGK_g(str12, PaddingKt.padding-qDBjuR0$default(companion18, 0.0f, 0.0f, 0.0f, dimens9.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens9.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str12;
                        j5 = j113;
                        j6 = j114;
                    }
                    scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj, Object obj2) {
                                return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                f2 = f;
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion110 = Modifier.Companion;
                    long j115 = j3;
                    Modifier modifier19 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion110, 0.0f, 1, (Object) null), j115, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier19);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.Companion;
                    constructor = companion111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j116 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy19, companion111.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap19, companion111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion111.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier19, companion111.getSetModifier());
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding10 = PaddingKt.padding(companion110, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier110 = PaddingKt.padding-qDBjuR0$default(modifierPadding10, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier110);
                    constructor2 = companion111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy110, companion111.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap110, companion111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion111.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier110, companion111.getSetModifier());
                    Dimens dimens10 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion110, dimens10.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str13 = str2;
                    TextKt.Text--4IGK_g(str13, PaddingKt.padding-qDBjuR0$default(companion110, 0.0f, 0.0f, 0.0f, dimens10.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens10.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str13;
                    j5 = j115;
                    j6 = j116;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion112 = Modifier.Companion;
                    long j117 = j3;
                    Modifier modifier111 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion112, 0.0f, 1, (Object) null), j117, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111);
                    ComposeUiNode.Companion companion113 = ComposeUiNode.Companion;
                    constructor = companion113.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j118 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111, companion113.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap111, companion113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion113.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier111, companion113.getSetModifier());
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding11 = PaddingKt.padding(companion112, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier112 = PaddingKt.padding-qDBjuR0$default(modifierPadding11, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy112 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier112);
                    constructor2 = companion113.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy112, companion113.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap112, companion113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion113.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier112, companion113.getSetModifier());
                    Dimens dimens11 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion112, dimens11.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str14 = str2;
                    TextKt.Text--4IGK_g(str14, PaddingKt.padding-qDBjuR0$default(companion112, 0.0f, 0.0f, 0.0f, dimens11.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens11.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str14;
                    j5 = j117;
                    j6 = j118;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            position2 = position;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion114 = Modifier.Companion;
                    long j119 = j3;
                    Modifier modifier113 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion114, 0.0f, 1, (Object) null), j119, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy113 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier113);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.Companion;
                    constructor = companion115.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j1110 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy113, companion115.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap113, companion115.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion115.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier113, companion115.getSetModifier());
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding12 = PaddingKt.padding(companion114, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier114 = PaddingKt.padding-qDBjuR0$default(modifierPadding12, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy114 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier114);
                    constructor2 = companion115.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy114, companion115.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap114, companion115.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion115.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier114, companion115.getSetModifier());
                    Dimens dimens12 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion114, dimens12.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str15 = str2;
                    TextKt.Text--4IGK_g(str15, PaddingKt.padding-qDBjuR0$default(companion114, 0.0f, 0.0f, 0.0f, dimens12.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens12.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str15;
                    j5 = j119;
                    j6 = j1110;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion116 = Modifier.Companion;
                    long j1111 = j3;
                    Modifier modifier115 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion116, 0.0f, 1, (Object) null), j1111, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy115 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier115);
                    ComposeUiNode.Companion companion117 = ComposeUiNode.Companion;
                    constructor = companion117.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j1112 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy115, companion117.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap115, companion117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion117.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier115, companion117.getSetModifier());
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding13 = PaddingKt.padding(companion116, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier116 = PaddingKt.padding-qDBjuR0$default(modifierPadding13, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy116 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier116);
                    constructor2 = companion117.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy116, companion117.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap116, companion117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion117.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier116, companion117.getSetModifier());
                    Dimens dimens13 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion116, dimens13.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str16 = str2;
                    TextKt.Text--4IGK_g(str16, PaddingKt.padding-qDBjuR0$default(companion116, 0.0f, 0.0f, 0.0f, dimens13.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens13.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str16;
                    j5 = j1111;
                    j6 = j1112;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            f2 = f;
            if ((i3 & 74771) == 74770) {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion118 = Modifier.Companion;
                long j1113 = j3;
                Modifier modifier117 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion118, 0.0f, 1, (Object) null), j1113, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy117 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier117);
                ComposeUiNode.Companion companion119 = ComposeUiNode.Companion;
                constructor = companion119.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j1114 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy117, companion119.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap117, companion119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion119.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier117, companion119.getSetModifier());
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding14 = PaddingKt.padding(companion118, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier118 = PaddingKt.padding-qDBjuR0$default(modifierPadding14, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy118 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier118);
                constructor2 = companion119.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy118, companion119.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap118, companion119.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion119.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier118, companion119.getSetModifier());
                Dimens dimens14 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion118, dimens14.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str17 = str2;
                TextKt.Text--4IGK_g(str17, PaddingKt.padding-qDBjuR0$default(companion118, 0.0f, 0.0f, 0.0f, dimens14.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens14.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str17;
                j5 = j1113;
                j6 = j1114;
            } else {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion1110 = Modifier.Companion;
                long j1115 = j3;
                Modifier modifier119 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1110, 0.0f, 1, (Object) null), j1115, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy119 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier119);
                ComposeUiNode.Companion companion1111 = ComposeUiNode.Companion;
                constructor = companion1111.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j1116 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy119, companion1111.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap119, companion1111.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion1111.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier119, companion1111.getSetModifier());
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding15 = PaddingKt.padding(companion1110, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier1110 = PaddingKt.padding-qDBjuR0$default(modifierPadding15, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1110 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1110);
                constructor2 = companion1111.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1110, companion1111.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap1110, companion1111.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion1111.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier1110, companion1111.getSetModifier());
                Dimens dimens15 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1110, dimens15.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str18 = str2;
                TextKt.Text--4IGK_g(str18, PaddingKt.padding-qDBjuR0$default(companion1110, 0.0f, 0.0f, 0.0f, dimens15.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens15.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str18;
                j5 = j1115;
                j6 = j1116;
            }
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                j3 = j2;
                if (composerStartRestartGroup.changed(j3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    position2 = position;
                    if (composerStartRestartGroup.changed(position2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74771) == 74770) {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion1112 = Modifier.Companion;
                        long j1117 = j3;
                        Modifier modifier1111 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1112, 0.0f, 1, (Object) null), j1117, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1111);
                        ComposeUiNode.Companion companion1113 = ComposeUiNode.Companion;
                        constructor = companion1113.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j1118 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1111, companion1113.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap1111, companion1113.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion1113.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier1111, companion1113.getSetModifier());
                        BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding16 = PaddingKt.padding(companion1112, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier1112 = PaddingKt.padding-qDBjuR0$default(modifierPadding16, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1112 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1112);
                        constructor2 = companion1113.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1112, companion1113.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap1112, companion1113.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion1113.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier1112, companion1113.getSetModifier());
                        Dimens dimens16 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1112, dimens16.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str19 = str2;
                        TextKt.Text--4IGK_g(str19, PaddingKt.padding-qDBjuR0$default(companion1112, 0.0f, 0.0f, 0.0f, dimens16.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens16.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str19;
                        j5 = j1117;
                        j6 = j1118;
                    } else {
                        if (i11 != 0) {
                            paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                        } else {
                            paddingValues3 = paddingValues2;
                        }
                        if (i12 != 0) {
                            str2 = "";
                        }
                        if ((i2 & 4) != 0) {
                            j4 = Color.Companion.getBlack-0d7_KjU();
                        } else {
                            j4 = j;
                        }
                        if (i4 != 0) {
                            j3 = Color.Companion.getBlue-0d7_KjU();
                        }
                        if (i6 != 0) {
                            position3 = ContentLoadingDialog.Position.CENTER;
                        } else {
                            position3 = position2;
                        }
                        if (i8 != 0) {
                            f3 = Dp.constructor-impl(0);
                        } else {
                            f3 = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                        }
                        Modifier.Companion companion1114 = Modifier.Companion;
                        long j1119 = j3;
                        Modifier modifier1113 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1114, 0.0f, 1, (Object) null), j1119, (Shape) null, 2, (Object) null);
                        companion = Alignment.Companion;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1113 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1113);
                        ComposeUiNode.Companion companion1115 = ComposeUiNode.Companion;
                        constructor = companion1115.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        long j11110 = j4;
                        Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1113, companion1115.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap1113, companion1115.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion1115.getSetCompositeKeyHash();
                        if (!composer2.getInserting()) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer2, modifierMaterializeModifier1113, companion1115.getSetModifier());
                        BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                        Modifier modifierPadding17 = PaddingKt.padding(companion1114, paddingValues3);
                        if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                            fM1831getZERO_SPACED9Ej5fM = f3;
                        } else {
                            fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                        }
                        Modifier modifier1114 = PaddingKt.padding-qDBjuR0$default(modifierPadding17, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                        i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                        if (i10 == 1) {
                            center = companion.getCenter();
                        } else if (i10 == 2) {
                            center = companion.getBottomCenter();
                        } else {
                            center = companion.getBottomCenter();
                        }
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1114 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1114);
                        constructor2 = companion1115.getConstructor();
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer3 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1114, companion1115.getSetMeasurePolicy());
                        Updater.set-impl(composer3, currentCompositionLocalMap1114, companion1115.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion1115.getSetCompositeKeyHash();
                        if (!composer3.getInserting()) {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer3, modifierMaterializeModifier1114, companion1115.getSetModifier());
                        Dimens dimens17 = Dimens.INSTANCE;
                        ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1114, dimens17.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                        composer4 = composerStartRestartGroup;
                        composer4.endNode();
                        String str110 = str2;
                        TextKt.Text--4IGK_g(str110, PaddingKt.padding-qDBjuR0$default(companion1114, 0.0f, 0.0f, 0.0f, dimens17.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens17.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                        composer4.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        paddingValues4 = paddingValues3;
                        position4 = position3;
                        str3 = str110;
                        j5 = j1119;
                        j6 = j11110;
                    }
                    scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj, Object obj2) {
                                return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                f2 = f;
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion1116 = Modifier.Companion;
                    long j11111 = j3;
                    Modifier modifier1115 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1116, 0.0f, 1, (Object) null), j11111, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1115 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1115);
                    ComposeUiNode.Companion companion1117 = ComposeUiNode.Companion;
                    constructor = companion1117.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j11112 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1115, companion1117.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap1115, companion1117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion1117.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier1115, companion1117.getSetModifier());
                    BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding18 = PaddingKt.padding(companion1116, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier1116 = PaddingKt.padding-qDBjuR0$default(modifierPadding18, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1116 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1116);
                    constructor2 = companion1117.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1116, companion1117.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap1116, companion1117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion1117.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier1116, companion1117.getSetModifier());
                    Dimens dimens18 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1116, dimens18.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str111 = str2;
                    TextKt.Text--4IGK_g(str111, PaddingKt.padding-qDBjuR0$default(companion1116, 0.0f, 0.0f, 0.0f, dimens18.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens18.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str111;
                    j5 = j11111;
                    j6 = j11112;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion1118 = Modifier.Companion;
                    long j11113 = j3;
                    Modifier modifier1117 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1118, 0.0f, 1, (Object) null), j11113, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1117 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1117);
                    ComposeUiNode.Companion companion1119 = ComposeUiNode.Companion;
                    constructor = companion1119.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j11114 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1117, companion1119.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap1117, companion1119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion1119.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier1117, companion1119.getSetModifier());
                    BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding19 = PaddingKt.padding(companion1118, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier1118 = PaddingKt.padding-qDBjuR0$default(modifierPadding19, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1118 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1118);
                    constructor2 = companion1119.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1118, companion1119.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap1118, companion1119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion1119.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier1118, companion1119.getSetModifier());
                    Dimens dimens19 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1118, dimens19.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str112 = str2;
                    TextKt.Text--4IGK_g(str112, PaddingKt.padding-qDBjuR0$default(companion1118, 0.0f, 0.0f, 0.0f, dimens19.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens19.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str112;
                    j5 = j11113;
                    j6 = j11114;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            position2 = position;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion11110 = Modifier.Companion;
                    long j11115 = j3;
                    Modifier modifier1119 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion11110, 0.0f, 1, (Object) null), j11115, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1119 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1119);
                    ComposeUiNode.Companion companion11111 = ComposeUiNode.Companion;
                    constructor = companion11111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j11116 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1119, companion11111.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap1119, companion11111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion11111.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier1119, companion11111.getSetModifier());
                    BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding110 = PaddingKt.padding(companion11110, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier11110 = PaddingKt.padding-qDBjuR0$default(modifierPadding110, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11110 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11110);
                    constructor2 = companion11111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy11110, companion11111.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap11110, companion11111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion11111.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier11110, companion11111.getSetModifier());
                    Dimens dimens110 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion11110, dimens110.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str113 = str2;
                    TextKt.Text--4IGK_g(str113, PaddingKt.padding-qDBjuR0$default(companion11110, 0.0f, 0.0f, 0.0f, dimens110.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens110.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str113;
                    j5 = j11115;
                    j6 = j11116;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion11112 = Modifier.Companion;
                    long j11117 = j3;
                    Modifier modifier11111 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion11112, 0.0f, 1, (Object) null), j11117, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11111);
                    ComposeUiNode.Companion companion11113 = ComposeUiNode.Companion;
                    constructor = companion11113.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j11118 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11111, companion11113.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap11111, companion11113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion11113.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier11111, companion11113.getSetModifier());
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding111 = PaddingKt.padding(companion11112, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier11112 = PaddingKt.padding-qDBjuR0$default(modifierPadding111, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11112 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11112);
                    constructor2 = companion11113.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy11112, companion11113.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap11112, companion11113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion11113.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier11112, companion11113.getSetModifier());
                    Dimens dimens111 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion11112, dimens111.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str114 = str2;
                    TextKt.Text--4IGK_g(str114, PaddingKt.padding-qDBjuR0$default(companion11112, 0.0f, 0.0f, 0.0f, dimens111.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens111.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str114;
                    j5 = j11117;
                    j6 = j11118;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            f2 = f;
            if ((i3 & 74771) == 74770) {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion11114 = Modifier.Companion;
                long j11119 = j3;
                Modifier modifier11113 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion11114, 0.0f, 1, (Object) null), j11119, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11113 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11113);
                ComposeUiNode.Companion companion11115 = ComposeUiNode.Companion;
                constructor = companion11115.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j111110 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11113, companion11115.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap11113, companion11115.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion11115.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier11113, companion11115.getSetModifier());
                BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding112 = PaddingKt.padding(companion11114, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier11114 = PaddingKt.padding-qDBjuR0$default(modifierPadding112, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11114 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11114);
                constructor2 = companion11115.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy11114, companion11115.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap11114, companion11115.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion11115.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier11114, companion11115.getSetModifier());
                Dimens dimens112 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion11114, dimens112.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str115 = str2;
                TextKt.Text--4IGK_g(str115, PaddingKt.padding-qDBjuR0$default(companion11114, 0.0f, 0.0f, 0.0f, dimens112.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens112.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str115;
                j5 = j11119;
                j6 = j111110;
            } else {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion11116 = Modifier.Companion;
                long j111111 = j3;
                Modifier modifier11115 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion11116, 0.0f, 1, (Object) null), j111111, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11115 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11115);
                ComposeUiNode.Companion companion11117 = ComposeUiNode.Companion;
                constructor = companion11117.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j111112 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11115, companion11117.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap11115, companion11117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion11117.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier11115, companion11117.getSetModifier());
                BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding113 = PaddingKt.padding(companion11116, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier11116 = PaddingKt.padding-qDBjuR0$default(modifierPadding113, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11116 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11116);
                constructor2 = companion11117.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy11116, companion11117.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap11116, companion11117.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion11117.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier11116, companion11117.getSetModifier());
                Dimens dimens113 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion11116, dimens113.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str116 = str2;
                TextKt.Text--4IGK_g(str116, PaddingKt.padding-qDBjuR0$default(companion11116, 0.0f, 0.0f, 0.0f, dimens113.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens113.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str116;
                j5 = j111111;
                j6 = j111112;
            }
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        j3 = j2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                position2 = position;
                if (composerStartRestartGroup.changed(position2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74771) == 74770) {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion11118 = Modifier.Companion;
                    long j111113 = j3;
                    Modifier modifier11117 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion11118, 0.0f, 1, (Object) null), j111113, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11117 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11117);
                    ComposeUiNode.Companion companion11119 = ComposeUiNode.Companion;
                    constructor = companion11119.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j111114 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11117, companion11119.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap11117, companion11119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion11119.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier11117, companion11119.getSetModifier());
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding114 = PaddingKt.padding(companion11118, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier11118 = PaddingKt.padding-qDBjuR0$default(modifierPadding114, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11118 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11118);
                    constructor2 = companion11119.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy11118, companion11119.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap11118, companion11119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion11119.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier11118, companion11119.getSetModifier());
                    Dimens dimens114 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion11118, dimens114.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str117 = str2;
                    TextKt.Text--4IGK_g(str117, PaddingKt.padding-qDBjuR0$default(companion11118, 0.0f, 0.0f, 0.0f, dimens114.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens114.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str117;
                    j5 = j111113;
                    j6 = j111114;
                } else {
                    if (i11 != 0) {
                        paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if (i12 != 0) {
                        str2 = "";
                    }
                    if ((i2 & 4) != 0) {
                        j4 = Color.Companion.getBlack-0d7_KjU();
                    } else {
                        j4 = j;
                    }
                    if (i4 != 0) {
                        j3 = Color.Companion.getBlue-0d7_KjU();
                    }
                    if (i6 != 0) {
                        position3 = ContentLoadingDialog.Position.CENTER;
                    } else {
                        position3 = position2;
                    }
                    if (i8 != 0) {
                        f3 = Dp.constructor-impl(0);
                    } else {
                        f3 = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                    }
                    Modifier.Companion companion111110 = Modifier.Companion;
                    long j111115 = j3;
                    Modifier modifier11119 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion111110, 0.0f, 1, (Object) null), j111115, (Shape) null, 2, (Object) null);
                    companion = Alignment.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11119 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier11119);
                    ComposeUiNode.Companion companion111111 = ComposeUiNode.Companion;
                    constructor = companion111111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    long j111116 = j4;
                    Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy11119, companion111111.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap11119, companion111111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion111111.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer2, modifierMaterializeModifier11119, companion111111.getSetModifier());
                    BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                    Modifier modifierPadding115 = PaddingKt.padding(companion111110, paddingValues3);
                    if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                        fM1831getZERO_SPACED9Ej5fM = f3;
                    } else {
                        fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                    }
                    Modifier modifier111110 = PaddingKt.padding-qDBjuR0$default(modifierPadding115, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                    i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                    if (i10 == 1) {
                        center = companion.getCenter();
                    } else if (i10 == 2) {
                        center = companion.getBottomCenter();
                    } else {
                        center = companion.getBottomCenter();
                    }
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111110 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111110);
                    constructor2 = companion111111.getConstructor();
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer3 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy111110, companion111111.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap111110, companion111111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion111111.getSetCompositeKeyHash();
                    if (!composer3.getInserting()) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier111110, companion111111.getSetModifier());
                    Dimens dimens115 = Dimens.INSTANCE;
                    ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion111110, dimens115.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                    composer4 = composerStartRestartGroup;
                    composer4.endNode();
                    String str118 = str2;
                    TextKt.Text--4IGK_g(str118, PaddingKt.padding-qDBjuR0$default(companion111110, 0.0f, 0.0f, 0.0f, dimens115.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens115.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                    composer4.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    paddingValues4 = paddingValues3;
                    position4 = position3;
                    str3 = str118;
                    j5 = j111115;
                    j6 = j111116;
                }
                scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            f2 = f;
            if ((i3 & 74771) == 74770) {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion111112 = Modifier.Companion;
                long j111117 = j3;
                Modifier modifier111111 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion111112, 0.0f, 1, (Object) null), j111117, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111111);
                ComposeUiNode.Companion companion111113 = ComposeUiNode.Companion;
                constructor = companion111113.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j111118 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111111, companion111113.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap111111, companion111113.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion111113.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier111111, companion111113.getSetModifier());
                BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding116 = PaddingKt.padding(companion111112, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier111112 = PaddingKt.padding-qDBjuR0$default(modifierPadding116, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111112 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111112);
                constructor2 = companion111113.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy111112, companion111113.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap111112, companion111113.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion111113.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier111112, companion111113.getSetModifier());
                Dimens dimens116 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion111112, dimens116.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str119 = str2;
                TextKt.Text--4IGK_g(str119, PaddingKt.padding-qDBjuR0$default(companion111112, 0.0f, 0.0f, 0.0f, dimens116.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens116.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str119;
                j5 = j111117;
                j6 = j111118;
            } else {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion111114 = Modifier.Companion;
                long j111119 = j3;
                Modifier modifier111113 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion111114, 0.0f, 1, (Object) null), j111119, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111113 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111113);
                ComposeUiNode.Companion companion111115 = ComposeUiNode.Companion;
                constructor = companion111115.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j1111110 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111113, companion111115.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap111113, companion111115.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion111115.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier111113, companion111115.getSetModifier());
                BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding117 = PaddingKt.padding(companion111114, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier111114 = PaddingKt.padding-qDBjuR0$default(modifierPadding117, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111114 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111114);
                constructor2 = companion111115.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy111114, companion111115.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap111114, companion111115.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion111115.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier111114, companion111115.getSetModifier());
                Dimens dimens117 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion111114, dimens117.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str1110 = str2;
                TextKt.Text--4IGK_g(str1110, PaddingKt.padding-qDBjuR0$default(companion111114, 0.0f, 0.0f, 0.0f, dimens117.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens117.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str1110;
                j5 = j111119;
                j6 = j1111110;
            }
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        position2 = position;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((i3 & 74771) == 74770) {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion111116 = Modifier.Companion;
                long j1111111 = j3;
                Modifier modifier111115 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion111116, 0.0f, 1, (Object) null), j1111111, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111115 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111115);
                ComposeUiNode.Companion companion111117 = ComposeUiNode.Companion;
                constructor = companion111117.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j1111112 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111115, companion111117.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap111115, companion111117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion111117.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier111115, companion111117.getSetModifier());
                BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding118 = PaddingKt.padding(companion111116, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier111116 = PaddingKt.padding-qDBjuR0$default(modifierPadding118, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111116 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111116);
                constructor2 = companion111117.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy111116, companion111117.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap111116, companion111117.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion111117.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier111116, companion111117.getSetModifier());
                Dimens dimens118 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion111116, dimens118.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str1111 = str2;
                TextKt.Text--4IGK_g(str1111, PaddingKt.padding-qDBjuR0$default(companion111116, 0.0f, 0.0f, 0.0f, dimens118.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens118.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str1111;
                j5 = j1111111;
                j6 = j1111112;
            } else {
                if (i11 != 0) {
                    paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
                } else {
                    paddingValues3 = paddingValues2;
                }
                if (i12 != 0) {
                    str2 = "";
                }
                if ((i2 & 4) != 0) {
                    j4 = Color.Companion.getBlack-0d7_KjU();
                } else {
                    j4 = j;
                }
                if (i4 != 0) {
                    j3 = Color.Companion.getBlue-0d7_KjU();
                }
                if (i6 != 0) {
                    position3 = ContentLoadingDialog.Position.CENTER;
                } else {
                    position3 = position2;
                }
                if (i8 != 0) {
                    f3 = Dp.constructor-impl(0);
                } else {
                    f3 = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
                }
                Modifier.Companion companion111118 = Modifier.Companion;
                long j1111113 = j3;
                Modifier modifier111117 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion111118, 0.0f, 1, (Object) null), j1111113, (Shape) null, 2, (Object) null);
                companion = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111117 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111117);
                ComposeUiNode.Companion companion111119 = ComposeUiNode.Companion;
                constructor = companion111119.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                long j1111114 = j4;
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111117, companion111119.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap111117, companion111119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion111119.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier111117, companion111119.getSetModifier());
                BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                Modifier modifierPadding119 = PaddingKt.padding(companion111118, paddingValues3);
                if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                    fM1831getZERO_SPACED9Ej5fM = f3;
                } else {
                    fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
                }
                Modifier modifier111118 = PaddingKt.padding-qDBjuR0$default(modifierPadding119, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
                i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
                if (i10 == 1) {
                    center = companion.getCenter();
                } else if (i10 == 2) {
                    center = companion.getBottomCenter();
                } else {
                    center = companion.getBottomCenter();
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111118 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111118);
                constructor2 = companion111119.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer3 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy111118, companion111119.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap111118, companion111119.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion111119.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier111118, companion111119.getSetModifier());
                Dimens dimens119 = Dimens.INSTANCE;
                ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion111118, dimens119.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
                composer4 = composerStartRestartGroup;
                composer4.endNode();
                String str1112 = str2;
                TextKt.Text--4IGK_g(str1112, PaddingKt.padding-qDBjuR0$default(companion111118, 0.0f, 0.0f, 0.0f, dimens119.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens119.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
                composer4.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues4 = paddingValues3;
                position4 = position3;
                str3 = str1112;
                j5 = j1111113;
                j6 = j1111114;
            }
            scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        f2 = f;
        if ((i3 & 74771) == 74770) {
            if (i11 != 0) {
                paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
            } else {
                paddingValues3 = paddingValues2;
            }
            if (i12 != 0) {
                str2 = "";
            }
            if ((i2 & 4) != 0) {
                j4 = Color.Companion.getBlack-0d7_KjU();
            } else {
                j4 = j;
            }
            if (i4 != 0) {
                j3 = Color.Companion.getBlue-0d7_KjU();
            }
            if (i6 != 0) {
                position3 = ContentLoadingDialog.Position.CENTER;
            } else {
                position3 = position2;
            }
            if (i8 != 0) {
                f3 = Dp.constructor-impl(0);
            } else {
                f3 = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
            }
            Modifier.Companion companion1111110 = Modifier.Companion;
            long j1111115 = j3;
            Modifier modifier111119 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1111110, 0.0f, 1, (Object) null), j1111115, (Shape) null, 2, (Object) null);
            companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111119 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier111119);
            ComposeUiNode.Companion companion1111111 = ComposeUiNode.Companion;
            constructor = companion1111111.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composer2 = Updater.constructor-impl(composerStartRestartGroup);
            long j1111116 = j4;
            Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy111119, companion1111111.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap111119, companion1111111.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion1111111.getSetCompositeKeyHash();
            if (!composer2.getInserting()) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier111119, companion1111111.getSetModifier());
            BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
            Modifier modifierPadding1110 = PaddingKt.padding(companion1111110, paddingValues3);
            if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                fM1831getZERO_SPACED9Ej5fM = f3;
            } else {
                fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
            }
            Modifier modifier1111110 = PaddingKt.padding-qDBjuR0$default(modifierPadding1110, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
            i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
            if (i10 == 1) {
                center = companion.getCenter();
            } else if (i10 == 2) {
                center = companion.getBottomCenter();
            } else {
                center = companion.getBottomCenter();
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111110 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1111110);
            constructor2 = companion1111111.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1111110, companion1111111.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap1111110, companion1111111.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = companion1111111.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier1111110, companion1111111.getSetModifier());
            Dimens dimens1110 = Dimens.INSTANCE;
            ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1111110, dimens1110.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
            composer4 = composerStartRestartGroup;
            composer4.endNode();
            String str1113 = str2;
            TextKt.Text--4IGK_g(str1113, PaddingKt.padding-qDBjuR0$default(companion1111110, 0.0f, 0.0f, 0.0f, dimens1110.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens1110.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
            composer4.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            paddingValues4 = paddingValues3;
            position4 = position3;
            str3 = str1113;
            j5 = j1111115;
            j6 = j1111116;
        } else {
            if (i11 != 0) {
                paddingValues3 = PaddingKt.PaddingValues-0680j_4(Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM());
            } else {
                paddingValues3 = paddingValues2;
            }
            if (i12 != 0) {
                str2 = "";
            }
            if ((i2 & 4) != 0) {
                j4 = Color.Companion.getBlack-0d7_KjU();
            } else {
                j4 = j;
            }
            if (i4 != 0) {
                j3 = Color.Companion.getBlue-0d7_KjU();
            }
            if (i6 != 0) {
                position3 = ContentLoadingDialog.Position.CENTER;
            } else {
                position3 = position2;
            }
            if (i8 != 0) {
                f3 = Dp.constructor-impl(0);
            } else {
                f3 = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102210200, i3, -1, "com.go.disney.disneycruise.widget.composables.Body (ContentLoading.kt:117)");
            }
            Modifier.Companion companion1111112 = Modifier.Companion;
            long j1111117 = j3;
            Modifier modifier1111111 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(companion1111112, 0.0f, 1, (Object) null), j1111117, (Shape) null, 2, (Object) null);
            companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1111111);
            ComposeUiNode.Companion companion1111113 = ComposeUiNode.Companion;
            constructor = companion1111113.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composer2 = Updater.constructor-impl(composerStartRestartGroup);
            long j1111118 = j4;
            Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy1111111, companion1111113.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap1111111, companion1111113.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion1111113.getSetCompositeKeyHash();
            if (!composer2.getInserting()) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier1111111, companion1111113.getSetModifier());
            BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
            Modifier modifierPadding1111 = PaddingKt.padding(companion1111112, paddingValues3);
            if (position3 == ContentLoadingDialog.Position.BOTTOM_CUSTOM_MARGIN) {
                fM1831getZERO_SPACED9Ej5fM = f3;
            } else {
                fM1831getZERO_SPACED9Ej5fM = Dimens.INSTANCE.m1831getZERO_SPACED9Ej5fM();
            }
            Modifier modifier1111112 = PaddingKt.padding-qDBjuR0$default(modifierPadding1111, 0.0f, 0.0f, 0.0f, fM1831getZERO_SPACED9Ej5fM, 7, (Object) null);
            i10 = WhenMappings.$EnumSwitchMapping$0[position3.ordinal()];
            if (i10 == 1) {
                center = companion.getCenter();
            } else if (i10 == 2) {
                center = companion.getBottomCenter();
            } else {
                center = companion.getBottomCenter();
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111112 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier1111112);
            constructor2 = companion1111113.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy1111112, companion1111113.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap1111112, companion1111113.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = companion1111113.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier1111112, companion1111113.getSetModifier());
            Dimens dimens1111 = Dimens.INSTANCE;
            ProgressWheelKt.m1835ProgressWheel3URcg1E(SizeKt.size-3ABfNKs(companion1111112, dimens1111.m1829getPROGRESS_WHEEL_SIZED9Ej5fM()), Dp.constructor-impl(2), ColorResources_androidKt.colorResource(R$color.lux_lite_blue, composerStartRestartGroup, 0), Color.copy-wmQWz5c$default(Color.Companion.getLightGray-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, composerStartRestartGroup, 3126, 16);
            composer4 = composerStartRestartGroup;
            composer4.endNode();
            String str1114 = str2;
            TextKt.Text--4IGK_g(str1114, PaddingKt.padding-qDBjuR0$default(companion1111112, 0.0f, 0.0f, 0.0f, dimens1111.m1826getLOADING_MESSAGE_BOTTOM_PADDINGD9Ej5fM(), 7, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, dimens1111.m1827getLOADING_MESSAGE_LINE_HEIGHTXSAIIZE(), 0, false, 0, 0, (Function1) null, TextAvenir.INSTANCE.getC().getII().getN(), composer4, ((i3 >> 3) & 14) | 48, 6, 64508);
            composer4.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            paddingValues4 = paddingValues3;
            position4 = position3;
            str3 = str1114;
            j5 = j1111117;
            j6 = j1111118;
        }
        scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.ContentLoadingKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ContentLoadingKt.Body_RvTK4D8$lambda$5(paddingValues4, str3, j6, j5, position4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
