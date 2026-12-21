package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0098\u0001\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001an\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material3/FabPosition;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/WindowInsets;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Scaffold-TvnljyQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Scaffold", "fabPosition", "snackbar", "fab", "ScaffoldLayout-FMILGgc", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ScaffoldLayout", "Landroidx/compose/ui/unit/Dp;", "FabSpacing", "F", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,355:1\n1223#2,6:356\n1223#2,6:362\n1223#2,6:368\n148#3:374\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n*L\n96#1:356,6\n99#1:362,6\n140#1:368,6\n346#1:374\n*E\n"})
public final class ScaffoldKt {
    private static final float FabSpacing = Dp.m2752constructorimpl(16);

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x011b  */
    /* JADX WARN: Code duplicated, block: B:104:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0138  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0192  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:160:0x0207  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:164:0x021f  */
    /* JADX WARN: Code duplicated, block: B:167:0x022a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x023d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0245  */
    /* JADX WARN: Code duplicated, block: B:180:0x0259  */
    /* JADX WARN: Code duplicated, block: B:182:0x025f  */
    /* JADX WARN: Code duplicated, block: B:188:0x026d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0275  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    /* JADX INFO: renamed from: Scaffold-TvnljyQ, reason: not valid java name */
    public static final void m950ScaffoldTvnljyQ(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, int i, long j, long j2, WindowInsets windowInsets, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function6, Composer composer, final int i2, final int i3) {
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function8;
        int i6;
        int i7;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i8;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function10;
        int i10;
        int i11;
        int i12;
        int i13;
        Modifier modifier2;
        Function2<? super Composer, ? super Integer, Unit> function2M918getLambda1$material3_release;
        Function2<? super Composer, ? super Integer, Unit> function2M919getLambda2$material3_release;
        Function2<? super Composer, ? super Integer, Unit> function2M920getLambda3$material3_release;
        Function2<? super Composer, ? super Integer, Unit> function2M921getLambda4$material3_release;
        int iM929getEndERTFSPs;
        long background;
        long jM912contentColorForek8zF_U;
        final WindowInsets contentWindowInsets;
        long j3;
        boolean z;
        Object objRememberedValue;
        final MutableWindowInsets mutableWindowInsets;
        boolean zChanged;
        Object objRememberedValue2;
        Composer composer2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final int i14;
        final long j4;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i15;
        int i16;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1219521777);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i18 = i3 & 2;
        if (i18 == 0) {
            if ((i2 & 48) == 0) {
                function7 = function2;
                i4 |= composerStartRestartGroup.changedInstance(function7) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function8 = function3;
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i6 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        function9 = function4;
                        if (composerStartRestartGroup.changedInstance(function9)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & 24576) == 0) {
                            function10 = function5;
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 32;
                        if (i11 != 0) {
                            i4 |= 196608;
                        } else if ((i2 & 196608) == 0) {
                            if (composerStartRestartGroup.changed(i)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i4 |= i12;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(j)) {
                                i16 = 524288;
                            } else {
                                i16 = 1048576;
                            }
                            i4 |= i16;
                        }
                        if ((i2 & 12582912) != 0) {
                            if ((i3 & 128) == 0 || !composerStartRestartGroup.changed(j2)) {
                                i15 = 4194304;
                            } else {
                                i15 = 8388608;
                            }
                            i4 |= i15;
                        }
                        if ((i2 & 100663296) != 0) {
                            i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                        }
                        if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if ((i2 & 805306368) == 0) {
                                if (composerStartRestartGroup.changedInstance(function6)) {
                                    i13 = 536870912;
                                } else {
                                    i13 = 268435456;
                                }
                                i4 |= i13;
                            }
                            if ((i4 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i17 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if (i18 != 0) {
                                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                    } else {
                                        function2M918getLambda1$material3_release = function7;
                                    }
                                    if (i5 != 0) {
                                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                    } else {
                                        function2M919getLambda2$material3_release = function8;
                                    }
                                    if (i7 != 0) {
                                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                    } else {
                                        function2M920getLambda3$material3_release = function9;
                                    }
                                    if (i9 != 0) {
                                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                    } else {
                                        function2M921getLambda4$material3_release = function10;
                                    }
                                    if (i11 != 0) {
                                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                    } else {
                                        iM929getEndERTFSPs = i;
                                    }
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                    } else {
                                        background = j;
                                    }
                                    if ((i3 & 128) != 0) {
                                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                        i4 &= -29360129;
                                    } else {
                                        jM912contentColorForek8zF_U = j2;
                                    }
                                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                        i4 &= -234881025;
                                    } else {
                                        contentWindowInsets = windowInsets;
                                    }
                                    j3 = jM912contentColorForek8zF_U;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                    }
                                    if ((i3 & 128) != 0) {
                                        i4 &= -29360129;
                                    }
                                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                        i4 &= -234881025;
                                    }
                                    modifier2 = modifier;
                                    iM929getEndERTFSPs = i;
                                    background = j;
                                    contentWindowInsets = windowInsets;
                                    function2M918getLambda1$material3_release = function7;
                                    function2M919getLambda2$material3_release = function8;
                                    function2M920getLambda3$material3_release = function9;
                                    function2M921getLambda4$material3_release = function10;
                                    j3 = j2;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                                }
                                int i19 = (234881024 & i4) ^ r19;
                                z = (i19 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & r19) == 67108864;
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                                long j6 = background;
                                zChanged = ((i19 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((WindowInsets) obj);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(WindowInsets windowInsets2) {
                                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2M918getLambda1$material3_release;
                                final Function2<? super Composer, ? super Integer, Unit> function16 = function2M919getLambda2$material3_release;
                                final Function2<? super Composer, ? super Integer, Unit> function17 = function2M920getLambda3$material3_release;
                                final Function2<? super Composer, ? super Integer, Unit> function18 = function2M921getLambda4$material3_release;
                                final int i20 = iM929getEndERTFSPs;
                                int i21 = i4 >> 12;
                                composer2 = composerStartRestartGroup;
                                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j6, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i22) {
                                        if ((i22 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1979205334, i22, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                            }
                                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i20, function15, function6, function17, function18, mutableWindowInsets, function16, composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54), composer2, (i21 & 896) | 12582912 | (i21 & 7168), 114);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = modifier2;
                                function11 = function2M918getLambda1$material3_release;
                                function12 = function2M919getLambda2$material3_release;
                                function13 = function2M920getLambda3$material3_release;
                                function14 = function2M921getLambda4$material3_release;
                                i14 = iM929getEndERTFSPs;
                                j4 = j6;
                                j5 = j3;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                contentWindowInsets = windowInsets;
                                composer2 = composerStartRestartGroup;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function10;
                                modifier3 = modifier;
                                i14 = i;
                                j4 = j;
                                j5 = j2;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i22) {
                                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        if ((i4 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i110 = (234881024 & i4) ^ r19;
                            if (i110 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j7 = background;
                            zChanged = ((i110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function19 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function110 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function112 = function2M921getLambda4$material3_release;
                            final int i22 = iM929getEndERTFSPs;
                            int i23 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j7, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i24) {
                                    if ((i24 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i24, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i22, function19, function6, function111, function112, mutableWindowInsets, function110, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i23 & 896) | 12582912 | (i23 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j7;
                            j5 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i111 = (234881024 & i4) ^ r19;
                            if (i111 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j8 = background;
                            zChanged = ((i111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function113 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function114 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function115 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function116 = function2M921getLambda4$material3_release;
                            final int i24 = iM929getEndERTFSPs;
                            int i25 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j8, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i26) {
                                    if ((i26 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i26, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i24, function113, function6, function115, function116, mutableWindowInsets, function114, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i25 & 896) | 12582912 | (i25 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j8;
                            j5 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i26) {
                                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i4 |= 24576;
                    function10 = function5;
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 64) == 0) {
                            i16 = 524288;
                        } else {
                            i16 = 524288;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 12582912) != 0) {
                        if ((i3 & 128) == 0) {
                            i15 = 4194304;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i112 = (234881024 & i4) ^ r19;
                            if (i112 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j9 = background;
                            zChanged = ((i112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function117 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function118 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function119 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function1110 = function2M921getLambda4$material3_release;
                            final int i26 = iM929getEndERTFSPs;
                            int i27 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j9, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i28) {
                                    if ((i28 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i28, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i26, function117, function6, function119, function1110, mutableWindowInsets, function118, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i27 & 896) | 12582912 | (i27 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j9;
                            j5 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i113 = (234881024 & i4) ^ r19;
                            if (i113 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j10 = background;
                            zChanged = ((i113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function1111 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function1112 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function1113 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function1114 = function2M921getLambda4$material3_release;
                            final int i28 = iM929getEndERTFSPs;
                            int i29 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j10, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i210) {
                                    if ((i210 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i210, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i28, function1111, function6, function1113, function1114, mutableWindowInsets, function1112, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i29 & 896) | 12582912 | (i29 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j10;
                            j5 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i210) {
                                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i114 = (234881024 & i4) ^ r19;
                        if (i114 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11 = background;
                        zChanged = ((i114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1115 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1116 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1117 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1118 = function2M921getLambda4$material3_release;
                        final int i210 = iM929getEndERTFSPs;
                        int i211 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i212) {
                                if ((i212 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i212, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i210, function1115, function6, function1117, function1118, mutableWindowInsets, function1116, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211 & 896) | 12582912 | (i211 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i115 = (234881024 & i4) ^ r19;
                        if (i115 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j12 = background;
                        zChanged = ((i115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1119 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11110 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11112 = function2M921getLambda4$material3_release;
                        final int i212 = iM929getEndERTFSPs;
                        int i213 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j12, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i214) {
                                if ((i214 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i214, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i212, function1119, function6, function11111, function11112, mutableWindowInsets, function11110, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i213 & 896) | 12582912 | (i213 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j12;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i214) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 3072;
                function9 = function4;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        function10 = function5;
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 64) == 0) {
                            i16 = 524288;
                        } else {
                            i16 = 524288;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 12582912) != 0) {
                        if ((i3 & 128) == 0) {
                            i15 = 4194304;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i116 = (234881024 & i4) ^ r19;
                            if (i116 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j13 = background;
                            zChanged = ((i116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function11113 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11114 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11115 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11116 = function2M921getLambda4$material3_release;
                            final int i214 = iM929getEndERTFSPs;
                            int i215 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j13, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i216) {
                                    if ((i216 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i216, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i214, function11113, function6, function11115, function11116, mutableWindowInsets, function11114, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i215 & 896) | 12582912 | (i215 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j13;
                            j5 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i117 = (234881024 & i4) ^ r19;
                            if (i117 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j14 = background;
                            zChanged = ((i117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function11117 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11118 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11119 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111110 = function2M921getLambda4$material3_release;
                            final int i216 = iM929getEndERTFSPs;
                            int i217 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j14, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i218) {
                                    if ((i218 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i218, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i216, function11117, function6, function11119, function111110, mutableWindowInsets, function11118, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i217 & 896) | 12582912 | (i217 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j14;
                            j5 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i218) {
                                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i118 = (234881024 & i4) ^ r19;
                        if (i118 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j15 = background;
                        zChanged = ((i118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111112 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111113 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111114 = function2M921getLambda4$material3_release;
                        final int i218 = iM929getEndERTFSPs;
                        int i219 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j15, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2110) {
                                if ((i2110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i218, function111111, function6, function111113, function111114, mutableWindowInsets, function111112, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i219 & 896) | 12582912 | (i219 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j15;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i119 = (234881024 & i4) ^ r19;
                        if (i119 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j16 = background;
                        zChanged = ((i119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111115 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111116 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111117 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111118 = function2M921getLambda4$material3_release;
                        final int i2110 = iM929getEndERTFSPs;
                        int i2111 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j16, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2112) {
                                if ((i2112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2110, function111115, function6, function111117, function111118, mutableWindowInsets, function111116, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i2111 & 896) | 12582912 | (i2111 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j16;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2112) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 24576;
                function10 = function5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1110 = (234881024 & i4) ^ r19;
                        if (i1110 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j17 = background;
                        zChanged = ((i1110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111119 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111110 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111112 = function2M921getLambda4$material3_release;
                        final int i2112 = iM929getEndERTFSPs;
                        int i2113 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j17, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2114) {
                                if ((i2114 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2112, function111119, function6, function1111111, function1111112, mutableWindowInsets, function1111110, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i2113 & 896) | 12582912 | (i2113 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j17;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1111 = (234881024 & i4) ^ r19;
                        if (i1111 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j18 = background;
                        zChanged = ((i1111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111113 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111114 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111115 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111116 = function2M921getLambda4$material3_release;
                        final int i2114 = iM929getEndERTFSPs;
                        int i2115 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j18, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2116) {
                                if ((i2116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2114, function1111113, function6, function1111115, function1111116, mutableWindowInsets, function1111114, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i2115 & 896) | 12582912 | (i2115 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j18;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2116) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1112 = (234881024 & i4) ^ r19;
                    if (i1112 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j19 = background;
                    zChanged = ((i1112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111117 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111118 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111119 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111110 = function2M921getLambda4$material3_release;
                    final int i2116 = iM929getEndERTFSPs;
                    int i2117 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j19, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2118) {
                            if ((i2118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2116, function1111117, function6, function1111119, function11111110, mutableWindowInsets, function1111118, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2117 & 896) | 12582912 | (i2117 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j19;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1113 = (234881024 & i4) ^ r19;
                    if (i1113 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j110 = background;
                    zChanged = ((i1113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111112 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111113 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111114 = function2M921getLambda4$material3_release;
                    final int i2118 = iM929getEndERTFSPs;
                    int i2119 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j110, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21110) {
                            if ((i21110 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i21110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2118, function11111111, function6, function11111113, function11111114, mutableWindowInsets, function11111112, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2119 & 896) | 12582912 | (i2119 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j110;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21110) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 384;
            function8 = function3;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    function9 = function4;
                    if (composerStartRestartGroup.changedInstance(function9)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        function10 = function5;
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 64) == 0) {
                            i16 = 524288;
                        } else {
                            i16 = 524288;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 12582912) != 0) {
                        if ((i3 & 128) == 0) {
                            i15 = 4194304;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i1114 = (234881024 & i4) ^ r19;
                            if (i1114 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j111 = background;
                            zChanged = ((i1114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function11111115 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11111116 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11111117 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function11111118 = function2M921getLambda4$material3_release;
                            final int i21110 = iM929getEndERTFSPs;
                            int i21111 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21112) {
                                    if ((i21112 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i21112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21110, function11111115, function6, function11111117, function11111118, mutableWindowInsets, function11111116, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i21111 & 896) | 12582912 | (i21111 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j111;
                            j5 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i1115 = (234881024 & i4) ^ r19;
                            if (i1115 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j112 = background;
                            zChanged = ((i1115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function11111119 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111110 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111112 = function2M921getLambda4$material3_release;
                            final int i21112 = iM929getEndERTFSPs;
                            int i21113 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j112, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21114) {
                                    if ((i21114 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i21114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21112, function11111119, function6, function111111111, function111111112, mutableWindowInsets, function111111110, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i21113 & 896) | 12582912 | (i21113 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j112;
                            j5 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21114) {
                                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1116 = (234881024 & i4) ^ r19;
                        if (i1116 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j113 = background;
                        zChanged = ((i1116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111113 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111114 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111115 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111116 = function2M921getLambda4$material3_release;
                        final int i21114 = iM929getEndERTFSPs;
                        int i21115 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j113, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21116) {
                                if ((i21116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i21116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21114, function111111113, function6, function111111115, function111111116, mutableWindowInsets, function111111114, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21115 & 896) | 12582912 | (i21115 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j113;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1117 = (234881024 & i4) ^ r19;
                        if (i1117 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j114 = background;
                        zChanged = ((i1117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111117 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111118 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111119 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111110 = function2M921getLambda4$material3_release;
                        final int i21116 = iM929getEndERTFSPs;
                        int i21117 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j114, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21118) {
                                if ((i21118 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i21118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21116, function111111117, function6, function111111119, function1111111110, mutableWindowInsets, function111111118, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21117 & 896) | 12582912 | (i21117 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j114;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21118) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 24576;
                function10 = function5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1118 = (234881024 & i4) ^ r19;
                        if (i1118 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j115 = background;
                        zChanged = ((i1118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111112 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111113 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111114 = function2M921getLambda4$material3_release;
                        final int i21118 = iM929getEndERTFSPs;
                        int i21119 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j115, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211110) {
                                if ((i211110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21118, function1111111111, function6, function1111111113, function1111111114, mutableWindowInsets, function1111111112, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21119 & 896) | 12582912 | (i21119 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j115;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1119 = (234881024 & i4) ^ r19;
                        if (i1119 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j116 = background;
                        zChanged = ((i1119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111111115 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111116 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111117 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111118 = function2M921getLambda4$material3_release;
                        final int i211110 = iM929getEndERTFSPs;
                        int i211111 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j116, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211112) {
                                if ((i211112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211110, function1111111115, function6, function1111111117, function1111111118, mutableWindowInsets, function1111111116, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211111 & 896) | 12582912 | (i211111 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j116;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211112) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11110 = (234881024 & i4) ^ r19;
                    if (i11110 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j117 = background;
                    zChanged = ((i11110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111119 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111110 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111112 = function2M921getLambda4$material3_release;
                    final int i211112 = iM929getEndERTFSPs;
                    int i211113 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j117, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211114) {
                            if ((i211114 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211112, function1111111119, function6, function11111111111, function11111111112, mutableWindowInsets, function11111111110, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211113 & 896) | 12582912 | (i211113 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j117;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11111 = (234881024 & i4) ^ r19;
                    if (i11111 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j118 = background;
                    zChanged = ((i11111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111113 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111114 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111115 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111116 = function2M921getLambda4$material3_release;
                    final int i211114 = iM929getEndERTFSPs;
                    int i211115 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j118, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211116) {
                            if ((i211116 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211114, function11111111113, function6, function11111111115, function11111111116, mutableWindowInsets, function11111111114, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211115 & 896) | 12582912 | (i211115 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j118;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211116) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 3072;
            function9 = function4;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    function10 = function5;
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i11112 = (234881024 & i4) ^ r19;
                        if (i11112 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j119 = background;
                        zChanged = ((i11112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function11111111117 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111118 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111119 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111110 = function2M921getLambda4$material3_release;
                        final int i211116 = iM929getEndERTFSPs;
                        int i211117 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j119, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211118) {
                                if ((i211118 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211116, function11111111117, function6, function11111111119, function111111111110, mutableWindowInsets, function11111111118, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211117 & 896) | 12582912 | (i211117 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j119;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i11113 = (234881024 & i4) ^ r19;
                        if (i11113 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j1110 = background;
                        zChanged = ((i11113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111112 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111113 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111114 = function2M921getLambda4$material3_release;
                        final int i211118 = iM929getEndERTFSPs;
                        int i211119 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1110, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111110) {
                                if ((i2111110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211118, function111111111111, function6, function111111111113, function111111111114, mutableWindowInsets, function111111111112, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211119 & 896) | 12582912 | (i211119 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j1110;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111110) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11114 = (234881024 & i4) ^ r19;
                    if (i11114 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1111 = background;
                    zChanged = ((i11114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function111111111115 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111116 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111117 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111118 = function2M921getLambda4$material3_release;
                    final int i2111110 = iM929getEndERTFSPs;
                    int i2111111 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111112) {
                            if ((i2111112 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111110, function111111111115, function6, function111111111117, function111111111118, mutableWindowInsets, function111111111116, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111 & 896) | 12582912 | (i2111111 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1111;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11115 = (234881024 & i4) ^ r19;
                    if (i11115 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1112 = background;
                    zChanged = ((i11115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function111111111119 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111110 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111112 = function2M921getLambda4$material3_release;
                    final int i2111112 = iM929getEndERTFSPs;
                    int i2111113 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1112, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111114) {
                            if ((i2111114 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111112, function111111111119, function6, function1111111111111, function1111111111112, mutableWindowInsets, function1111111111110, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111113 & 896) | 12582912 | (i2111113 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1112;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111114) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            function10 = function5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) != 0) {
                if ((i3 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11116 = (234881024 & i4) ^ r19;
                    if (i11116 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1113 = background;
                    zChanged = ((i11116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111113 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111114 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111115 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111116 = function2M921getLambda4$material3_release;
                    final int i2111114 = iM929getEndERTFSPs;
                    int i2111115 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1113, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111116) {
                            if ((i2111116 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111114, function1111111111113, function6, function1111111111115, function1111111111116, mutableWindowInsets, function1111111111114, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111115 & 896) | 12582912 | (i2111115 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1113;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11117 = (234881024 & i4) ^ r19;
                    if (i11117 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1114 = background;
                    zChanged = ((i11117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111117 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111118 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111119 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111110 = function2M921getLambda4$material3_release;
                    final int i2111116 = iM929getEndERTFSPs;
                    int i2111117 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1114, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111118) {
                            if ((i2111118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111116, function1111111111117, function6, function1111111111119, function11111111111110, mutableWindowInsets, function1111111111118, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111117 & 896) | 12582912 | (i2111117 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1114;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111118) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11118 = (234881024 & i4) ^ r19;
                if (i11118 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1115 = background;
                zChanged = ((i11118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111112 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111113 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111114 = function2M921getLambda4$material3_release;
                final int i2111118 = iM929getEndERTFSPs;
                int i2111119 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1115, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111110) {
                        if ((i21111110 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111118, function11111111111111, function6, function11111111111113, function11111111111114, mutableWindowInsets, function11111111111112, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i2111119 & 896) | 12582912 | (i2111119 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1115;
                j5 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11119 = (234881024 & i4) ^ r19;
                if (i11119 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1116 = background;
                zChanged = ((i11119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111115 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111116 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111117 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111118 = function2M921getLambda4$material3_release;
                final int i21111110 = iM929getEndERTFSPs;
                int i21111111 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1116, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111112) {
                        if ((i21111112 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111110, function11111111111115, function6, function11111111111117, function11111111111118, mutableWindowInsets, function11111111111116, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i21111111 & 896) | 12582912 | (i21111111 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1116;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111112) {
                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        function7 = function2;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function8 = function3;
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i6 = KeyResolver23.KEY_LENGTH;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    function9 = function4;
                    if (composerStartRestartGroup.changedInstance(function9)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        function10 = function5;
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(i)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 64) == 0) {
                            i16 = 524288;
                        } else {
                            i16 = 524288;
                        }
                        i4 |= i16;
                    }
                    if ((i2 & 12582912) != 0) {
                        if ((i3 & 128) == 0) {
                            i15 = 4194304;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    if ((i2 & 100663296) != 0) {
                        i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                    }
                    if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i4 |= i13;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i111110 = (234881024 & i4) ^ r19;
                            if (i111110 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j1117 = background;
                            zChanged = ((i111110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function11111111111119 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111110 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111111 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111112 = function2M921getLambda4$material3_release;
                            final int i21111112 = iM929getEndERTFSPs;
                            int i21111113 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1117, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21111114) {
                                    if ((i21111114 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i21111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111112, function11111111111119, function6, function111111111111111, function111111111111112, mutableWindowInsets, function111111111111110, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i21111113 & 896) | 12582912 | (i21111113 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j1117;
                            j5 = j3;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            } else {
                                if (i17 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i18 != 0) {
                                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                                } else {
                                    function2M918getLambda1$material3_release = function7;
                                }
                                if (i5 != 0) {
                                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                                } else {
                                    function2M919getLambda2$material3_release = function8;
                                }
                                if (i7 != 0) {
                                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                                } else {
                                    function2M920getLambda3$material3_release = function9;
                                }
                                if (i9 != 0) {
                                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                                } else {
                                    function2M921getLambda4$material3_release = function10;
                                }
                                if (i11 != 0) {
                                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                                } else {
                                    iM929getEndERTFSPs = i;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                                } else {
                                    background = j;
                                }
                                if ((i3 & 128) != 0) {
                                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                } else {
                                    jM912contentColorForek8zF_U = j2;
                                }
                                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                    i4 &= -234881025;
                                } else {
                                    contentWindowInsets = windowInsets;
                                }
                                j3 = jM912contentColorForek8zF_U;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                            }
                            int i111111 = (234881024 & i4) ^ r19;
                            if (i111111 <= 67108864) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                            long j1118 = background;
                            zChanged = ((i111111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((WindowInsets) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(WindowInsets windowInsets2) {
                                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111113 = function2M918getLambda1$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111114 = function2M919getLambda2$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111115 = function2M920getLambda3$material3_release;
                            final Function2<? super Composer, ? super Integer, Unit> function111111111111116 = function2M921getLambda4$material3_release;
                            final int i21111114 = iM929getEndERTFSPs;
                            int i21111115 = i4 >> 12;
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1118, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21111116) {
                                    if ((i21111116 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1979205334, i21111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                        }
                                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111114, function111111111111113, function6, function111111111111115, function111111111111116, mutableWindowInsets, function111111111111114, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composer2, (i21111115 & 896) | 12582912 | (i21111115 & 7168), 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function11 = function2M918getLambda1$material3_release;
                            function12 = function2M919getLambda2$material3_release;
                            function13 = function2M920getLambda3$material3_release;
                            function14 = function2M921getLambda4$material3_release;
                            i14 = iM929getEndERTFSPs;
                            j4 = j1118;
                            j5 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21111116) {
                                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111112 = (234881024 & i4) ^ r19;
                        if (i111112 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j1119 = background;
                        zChanged = ((i111112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111117 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111118 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111119 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111110 = function2M921getLambda4$material3_release;
                        final int i21111116 = iM929getEndERTFSPs;
                        int i21111117 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1119, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111118) {
                                if ((i21111118 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i21111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111116, function111111111111117, function6, function111111111111119, function1111111111111110, mutableWindowInsets, function111111111111118, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21111117 & 896) | 12582912 | (i21111117 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j1119;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111113 = (234881024 & i4) ^ r19;
                        if (i111113 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11110 = background;
                        zChanged = ((i111113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111111 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111112 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111113 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111114 = function2M921getLambda4$material3_release;
                        final int i21111118 = iM929getEndERTFSPs;
                        int i21111119 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11110, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211111110) {
                                if ((i211111110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111118, function1111111111111111, function6, function1111111111111113, function1111111111111114, mutableWindowInsets, function1111111111111112, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21111119 & 896) | 12582912 | (i21111119 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11110;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211111110) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 24576;
                function10 = function5;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111114 = (234881024 & i4) ^ r19;
                        if (i111114 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11111 = background;
                        zChanged = ((i111114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111115 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111116 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111117 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111118 = function2M921getLambda4$material3_release;
                        final int i211111110 = iM929getEndERTFSPs;
                        int i211111111 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11111, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211111112) {
                                if ((i211111112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111110, function1111111111111115, function6, function1111111111111117, function1111111111111118, mutableWindowInsets, function1111111111111116, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211111111 & 896) | 12582912 | (i211111111 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11111;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111115 = (234881024 & i4) ^ r19;
                        if (i111115 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11112 = background;
                        zChanged = ((i111115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111119 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111111111110 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111111111111 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function11111111111111112 = function2M921getLambda4$material3_release;
                        final int i211111112 = iM929getEndERTFSPs;
                        int i211111113 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11112, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211111114) {
                                if ((i211111114 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i211111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111112, function1111111111111119, function6, function11111111111111111, function11111111111111112, mutableWindowInsets, function11111111111111110, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211111113 & 896) | 12582912 | (i211111113 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11112;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i211111114) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i111116 = (234881024 & i4) ^ r19;
                    if (i111116 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j11113 = background;
                    zChanged = ((i111116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111113 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111114 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111115 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111116 = function2M921getLambda4$material3_release;
                    final int i211111114 = iM929getEndERTFSPs;
                    int i211111115 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11113, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111116) {
                            if ((i211111116 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111114, function11111111111111113, function6, function11111111111111115, function11111111111111116, mutableWindowInsets, function11111111111111114, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211111115 & 896) | 12582912 | (i211111115 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j11113;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i111117 = (234881024 & i4) ^ r19;
                    if (i111117 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j11114 = background;
                    zChanged = ((i111117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111117 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111118 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111119 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111110 = function2M921getLambda4$material3_release;
                    final int i211111116 = iM929getEndERTFSPs;
                    int i211111117 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11114, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111118) {
                            if ((i211111118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111116, function11111111111111117, function6, function11111111111111119, function111111111111111110, mutableWindowInsets, function11111111111111118, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211111117 & 896) | 12582912 | (i211111117 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j11114;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111118) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 3072;
            function9 = function4;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    function10 = function5;
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111118 = (234881024 & i4) ^ r19;
                        if (i111118 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11115 = background;
                        zChanged = ((i111118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111112 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111113 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111114 = function2M921getLambda4$material3_release;
                        final int i211111118 = iM929getEndERTFSPs;
                        int i211111119 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11115, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111111110) {
                                if ((i2111111110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2111111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111118, function111111111111111111, function6, function111111111111111113, function111111111111111114, mutableWindowInsets, function111111111111111112, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i211111119 & 896) | 12582912 | (i211111119 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11115;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i111119 = (234881024 & i4) ^ r19;
                        if (i111119 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j11116 = background;
                        zChanged = ((i111119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111115 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111116 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111117 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111118 = function2M921getLambda4$material3_release;
                        final int i2111111110 = iM929getEndERTFSPs;
                        int i2111111111 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11116, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111111112) {
                                if ((i2111111112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i2111111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111110, function111111111111111115, function6, function111111111111111117, function111111111111111118, mutableWindowInsets, function111111111111111116, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i2111111111 & 896) | 12582912 | (i2111111111 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j11116;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111111112) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111110 = (234881024 & i4) ^ r19;
                    if (i1111110 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j11117 = background;
                    zChanged = ((i1111110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111119 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111110 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111112 = function2M921getLambda4$material3_release;
                    final int i2111111112 = iM929getEndERTFSPs;
                    int i2111111113 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11117, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111114) {
                            if ((i2111111114 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111112, function111111111111111119, function6, function1111111111111111111, function1111111111111111112, mutableWindowInsets, function1111111111111111110, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111113 & 896) | 12582912 | (i2111111113 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j11117;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111111 = (234881024 & i4) ^ r19;
                    if (i1111111 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j11118 = background;
                    zChanged = ((i1111111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111113 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111114 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111115 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111116 = function2M921getLambda4$material3_release;
                    final int i2111111114 = iM929getEndERTFSPs;
                    int i2111111115 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11118, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111116) {
                            if ((i2111111116 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111114, function1111111111111111113, function6, function1111111111111111115, function1111111111111111116, mutableWindowInsets, function1111111111111111114, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111115 & 896) | 12582912 | (i2111111115 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j11118;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111116) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            function10 = function5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) != 0) {
                if ((i3 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111112 = (234881024 & i4) ^ r19;
                    if (i1111112 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j11119 = background;
                    zChanged = ((i1111112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111117 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111118 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111119 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111110 = function2M921getLambda4$material3_release;
                    final int i2111111116 = iM929getEndERTFSPs;
                    int i2111111117 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j11119, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111118) {
                            if ((i2111111118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111116, function1111111111111111117, function6, function1111111111111111119, function11111111111111111110, mutableWindowInsets, function1111111111111111118, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111117 & 896) | 12582912 | (i2111111117 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j11119;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111113 = (234881024 & i4) ^ r19;
                    if (i1111113 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j111110 = background;
                    zChanged = ((i1111113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111112 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111113 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111114 = function2M921getLambda4$material3_release;
                    final int i2111111118 = iM929getEndERTFSPs;
                    int i2111111119 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111110, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21111111110) {
                            if ((i21111111110 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i21111111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111118, function11111111111111111111, function6, function11111111111111111113, function11111111111111111114, mutableWindowInsets, function11111111111111111112, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111119 & 896) | 12582912 | (i2111111119 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j111110;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21111111110) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i1111114 = (234881024 & i4) ^ r19;
                if (i1111114 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j111111 = background;
                zChanged = ((i1111114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111115 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111116 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111117 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111118 = function2M921getLambda4$material3_release;
                final int i21111111110 = iM929getEndERTFSPs;
                int i21111111111 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111111, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111112) {
                        if ((i21111111112 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111110, function11111111111111111115, function6, function11111111111111111117, function11111111111111111118, mutableWindowInsets, function11111111111111111116, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i21111111111 & 896) | 12582912 | (i21111111111 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j111111;
                j5 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i1111115 = (234881024 & i4) ^ r19;
                if (i1111115 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j111112 = background;
                zChanged = ((i1111115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111119 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111110 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111112 = function2M921getLambda4$material3_release;
                final int i21111111112 = iM929getEndERTFSPs;
                int i21111111113 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111112, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111114) {
                        if ((i21111111114 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111112, function11111111111111111119, function6, function111111111111111111111, function111111111111111111112, mutableWindowInsets, function111111111111111111110, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i21111111113 & 896) | 12582912 | (i21111111113 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j111112;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111114) {
                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 384;
        function8 = function3;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                function9 = function4;
                if (composerStartRestartGroup.changedInstance(function9)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    function10 = function5;
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) != 0) {
                    if ((i3 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i2 & 100663296) != 0) {
                    i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
                }
                if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1111116 = (234881024 & i4) ^ r19;
                        if (i1111116 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j111113 = background;
                        zChanged = ((i1111116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111113 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111114 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111115 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111116 = function2M921getLambda4$material3_release;
                        final int i21111111114 = iM929getEndERTFSPs;
                        int i21111111115 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111113, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111111116) {
                                if ((i21111111116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i21111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111114, function111111111111111111113, function6, function111111111111111111115, function111111111111111111116, mutableWindowInsets, function111111111111111111114, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21111111115 & 896) | 12582912 | (i21111111115 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j111113;
                        j5 = j3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        } else {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                            } else {
                                function2M918getLambda1$material3_release = function7;
                            }
                            if (i5 != 0) {
                                function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                            } else {
                                function2M919getLambda2$material3_release = function8;
                            }
                            if (i7 != 0) {
                                function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                            } else {
                                function2M920getLambda3$material3_release = function9;
                            }
                            if (i9 != 0) {
                                function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                            } else {
                                function2M921getLambda4$material3_release = function10;
                            }
                            if (i11 != 0) {
                                iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                            } else {
                                iM929getEndERTFSPs = i;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                            } else {
                                background = j;
                            }
                            if ((i3 & 128) != 0) {
                                jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            } else {
                                jM912contentColorForek8zF_U = j2;
                            }
                            if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                                contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                                i4 &= -234881025;
                            } else {
                                contentWindowInsets = windowInsets;
                            }
                            j3 = jM912contentColorForek8zF_U;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                        }
                        int i1111117 = (234881024 & i4) ^ r19;
                        if (i1111117 <= 67108864) {
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        long j111114 = background;
                        zChanged = ((i1111117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((WindowInsets) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(WindowInsets windowInsets2) {
                                    mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111117 = function2M918getLambda1$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111118 = function2M919getLambda2$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function111111111111111111119 = function2M920getLambda3$material3_release;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111110 = function2M921getLambda4$material3_release;
                        final int i21111111116 = iM929getEndERTFSPs;
                        int i21111111117 = i4 >> 12;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111114, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111111118) {
                                if ((i21111111118 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1979205334, i21111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                    }
                                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111116, function111111111111111111117, function6, function111111111111111111119, function1111111111111111111110, mutableWindowInsets, function111111111111111111118, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composer2, (i21111111117 & 896) | 12582912 | (i21111111117 & 7168), 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function11 = function2M918getLambda1$material3_release;
                        function12 = function2M919getLambda2$material3_release;
                        function13 = function2M920getLambda3$material3_release;
                        function14 = function2M921getLambda4$material3_release;
                        i14 = iM929getEndERTFSPs;
                        j4 = j111114;
                        j5 = j3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111111118) {
                                ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111118 = (234881024 & i4) ^ r19;
                    if (i1111118 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j111115 = background;
                    zChanged = ((i1111118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111112 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111113 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111114 = function2M921getLambda4$material3_release;
                    final int i21111111118 = iM929getEndERTFSPs;
                    int i21111111119 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111115, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111110) {
                            if ((i211111111110 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111118, function1111111111111111111111, function6, function1111111111111111111113, function1111111111111111111114, mutableWindowInsets, function1111111111111111111112, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i21111111119 & 896) | 12582912 | (i21111111119 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j111115;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i1111119 = (234881024 & i4) ^ r19;
                    if (i1111119 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j111116 = background;
                    zChanged = ((i1111119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111115 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111116 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111117 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111118 = function2M921getLambda4$material3_release;
                    final int i211111111110 = iM929getEndERTFSPs;
                    int i211111111111 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111116, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111112) {
                            if ((i211111111112 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111111110, function1111111111111111111115, function6, function1111111111111111111117, function1111111111111111111118, mutableWindowInsets, function1111111111111111111116, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211111111111 & 896) | 12582912 | (i211111111111 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j111116;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111112) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            function10 = function5;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) != 0) {
                if ((i3 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11111110 = (234881024 & i4) ^ r19;
                    if (i11111110 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j111117 = background;
                    zChanged = ((i11111110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111119 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111110 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111112 = function2M921getLambda4$material3_release;
                    final int i211111111112 = iM929getEndERTFSPs;
                    int i211111111113 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111117, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111114) {
                            if ((i211111111114 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111111112, function1111111111111111111119, function6, function11111111111111111111111, function11111111111111111111112, mutableWindowInsets, function11111111111111111111110, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211111111113 & 896) | 12582912 | (i211111111113 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j111117;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11111111 = (234881024 & i4) ^ r19;
                    if (i11111111 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j111118 = background;
                    zChanged = ((i11111111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111113 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111114 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111115 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111116 = function2M921getLambda4$material3_release;
                    final int i211111111114 = iM929getEndERTFSPs;
                    int i211111111115 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111118, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111116) {
                            if ((i211111111116 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i211111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111111114, function11111111111111111111113, function6, function11111111111111111111115, function11111111111111111111116, mutableWindowInsets, function11111111111111111111114, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i211111111115 & 896) | 12582912 | (i211111111115 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j111118;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211111111116) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111112 = (234881024 & i4) ^ r19;
                if (i11111112 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j111119 = background;
                zChanged = ((i11111112 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111117 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111118 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111119 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111110 = function2M921getLambda4$material3_release;
                final int i211111111116 = iM929getEndERTFSPs;
                int i211111111117 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j111119, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i211111111118) {
                        if ((i211111111118 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i211111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111111116, function11111111111111111111117, function6, function11111111111111111111119, function111111111111111111111110, mutableWindowInsets, function11111111111111111111118, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i211111111117 & 896) | 12582912 | (i211111111117 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j111119;
                j5 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111113 = (234881024 & i4) ^ r19;
                if (i11111113 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1111110 = background;
                zChanged = ((i11111113 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111112 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111113 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111114 = function2M921getLambda4$material3_release;
                final int i211111111118 = iM929getEndERTFSPs;
                int i211111111119 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111110, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2111111111110) {
                        if ((i2111111111110 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i2111111111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i211111111118, function111111111111111111111111, function6, function111111111111111111111113, function111111111111111111111114, mutableWindowInsets, function111111111111111111111112, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i211111111119 & 896) | 12582912 | (i211111111119 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1111110;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2111111111110) {
                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        function9 = function4;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & 24576) == 0) {
                function10 = function5;
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) != 0) {
                if ((i3 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i2 & 100663296) != 0) {
                i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
            }
            if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11111114 = (234881024 & i4) ^ r19;
                    if (i11111114 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1111111 = background;
                    zChanged = ((i11111114 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111115 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111116 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111117 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111118 = function2M921getLambda4$material3_release;
                    final int i2111111111110 = iM929getEndERTFSPs;
                    int i2111111111111 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111111, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111111112) {
                            if ((i2111111111112 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111111111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111111110, function111111111111111111111115, function6, function111111111111111111111117, function111111111111111111111118, mutableWindowInsets, function111111111111111111111116, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111111111 & 896) | 12582912 | (i2111111111111 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1111111;
                    j5 = j3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                        } else {
                            function2M918getLambda1$material3_release = function7;
                        }
                        if (i5 != 0) {
                            function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                        } else {
                            function2M919getLambda2$material3_release = function8;
                        }
                        if (i7 != 0) {
                            function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                        } else {
                            function2M920getLambda3$material3_release = function9;
                        }
                        if (i9 != 0) {
                            function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                        } else {
                            function2M921getLambda4$material3_release = function10;
                        }
                        if (i11 != 0) {
                            iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                        } else {
                            iM929getEndERTFSPs = i;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                        } else {
                            background = j;
                        }
                        if ((i3 & 128) != 0) {
                            jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        } else {
                            jM912contentColorForek8zF_U = j2;
                        }
                        if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                            contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                            i4 &= -234881025;
                        } else {
                            contentWindowInsets = windowInsets;
                        }
                        j3 = jM912contentColorForek8zF_U;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                    }
                    int i11111115 = (234881024 & i4) ^ r19;
                    if (i11111115 <= 67108864) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                    long j1111112 = background;
                    zChanged = ((i11111115 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((WindowInsets) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(WindowInsets windowInsets2) {
                                mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111119 = function2M918getLambda1$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111110 = function2M919getLambda2$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111111 = function2M920getLambda3$material3_release;
                    final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111112 = function2M921getLambda4$material3_release;
                    final int i2111111111112 = iM929getEndERTFSPs;
                    int i2111111111113 = i4 >> 12;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111112, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111111114) {
                            if ((i2111111111114 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1979205334, i2111111111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                                }
                                ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111111112, function111111111111111111111119, function6, function1111111111111111111111111, function1111111111111111111111112, mutableWindowInsets, function1111111111111111111111110, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composer2, (i2111111111113 & 896) | 12582912 | (i2111111111113 & 7168), 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function11 = function2M918getLambda1$material3_release;
                    function12 = function2M919getLambda2$material3_release;
                    function13 = function2M920getLambda3$material3_release;
                    function14 = function2M921getLambda4$material3_release;
                    i14 = iM929getEndERTFSPs;
                    j4 = j1111112;
                    j5 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i2111111111114) {
                            ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111116 = (234881024 & i4) ^ r19;
                if (i11111116 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1111113 = background;
                zChanged = ((i11111116 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111113 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111114 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111115 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111116 = function2M921getLambda4$material3_release;
                final int i2111111111114 = iM929getEndERTFSPs;
                int i2111111111115 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111113, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2111111111116) {
                        if ((i2111111111116 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i2111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111111114, function1111111111111111111111113, function6, function1111111111111111111111115, function1111111111111111111111116, mutableWindowInsets, function1111111111111111111111114, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i2111111111115 & 896) | 12582912 | (i2111111111115 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1111113;
                j5 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111117 = (234881024 & i4) ^ r19;
                if (i11111117 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1111114 = background;
                zChanged = ((i11111117 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111117 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111118 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function1111111111111111111111119 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111110 = function2M921getLambda4$material3_release;
                final int i2111111111116 = iM929getEndERTFSPs;
                int i2111111111117 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111114, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2111111111118) {
                        if ((i2111111111118 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i2111111111118, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111111116, function1111111111111111111111117, function6, function1111111111111111111111119, function11111111111111111111111110, mutableWindowInsets, function1111111111111111111111118, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i2111111111117 & 896) | 12582912 | (i2111111111117 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1111114;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2111111111118) {
                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        function10 = function5;
        i11 = i3 & 32;
        if (i11 != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i4 |= i12;
        }
        if ((i2 & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i4 |= i16;
        }
        if ((i2 & 12582912) != 0) {
            if ((i3 & 128) == 0) {
                i15 = 4194304;
            } else {
                i15 = 4194304;
            }
            i4 |= i15;
        }
        if ((i2 & 100663296) != 0) {
            i4 |= ((i3 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(windowInsets)) ? 33554432 : 67108864;
        }
        if ((i3 & AESEncryption23.CIPHER_CHUNK) != 0) {
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111118 = (234881024 & i4) ^ r19;
                if (i11111118 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1111115 = background;
                zChanged = ((i11111118 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111111 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111112 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111113 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111114 = function2M921getLambda4$material3_release;
                final int i2111111111118 = iM929getEndERTFSPs;
                int i2111111111119 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111115, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111111110) {
                        if ((i21111111111110 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111111111110, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i2111111111118, function11111111111111111111111111, function6, function11111111111111111111111113, function11111111111111111111111114, mutableWindowInsets, function11111111111111111111111112, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i2111111111119 & 896) | 12582912 | (i2111111111119 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1111115;
                j5 = j3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                    } else {
                        function2M918getLambda1$material3_release = function7;
                    }
                    if (i5 != 0) {
                        function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                    } else {
                        function2M919getLambda2$material3_release = function8;
                    }
                    if (i7 != 0) {
                        function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                    } else {
                        function2M920getLambda3$material3_release = function9;
                    }
                    if (i9 != 0) {
                        function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                    } else {
                        function2M921getLambda4$material3_release = function10;
                    }
                    if (i11 != 0) {
                        iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                    } else {
                        iM929getEndERTFSPs = i;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                    } else {
                        background = j;
                    }
                    if ((i3 & 128) != 0) {
                        jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    } else {
                        jM912contentColorForek8zF_U = j2;
                    }
                    if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                        contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                        i4 &= -234881025;
                    } else {
                        contentWindowInsets = windowInsets;
                    }
                    j3 = jM912contentColorForek8zF_U;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                }
                int i11111119 = (234881024 & i4) ^ r19;
                if (i11111119 <= 67108864) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                long j1111116 = background;
                zChanged = ((i11111119 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((WindowInsets) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(WindowInsets windowInsets2) {
                            mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111115 = function2M918getLambda1$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111116 = function2M919getLambda2$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111117 = function2M920getLambda3$material3_release;
                final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111118 = function2M921getLambda4$material3_release;
                final int i21111111111110 = iM929getEndERTFSPs;
                int i21111111111111 = i4 >> 12;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111116, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111111112) {
                        if ((i21111111111112 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1979205334, i21111111111112, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                            }
                            ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111111110, function11111111111111111111111115, function6, function11111111111111111111111117, function11111111111111111111111118, mutableWindowInsets, function11111111111111111111111116, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composer2, (i21111111111111 & 896) | 12582912 | (i21111111111111 & 7168), 114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function11 = function2M918getLambda1$material3_release;
                function12 = function2M919getLambda2$material3_release;
                function13 = function2M920getLambda3$material3_release;
                function14 = function2M921getLambda4$material3_release;
                i14 = iM929getEndERTFSPs;
                j4 = j1111116;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21111111111112) {
                        ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                } else {
                    function2M918getLambda1$material3_release = function7;
                }
                if (i5 != 0) {
                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                } else {
                    function2M919getLambda2$material3_release = function8;
                }
                if (i7 != 0) {
                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                } else {
                    function2M920getLambda3$material3_release = function9;
                }
                if (i9 != 0) {
                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                } else {
                    function2M921getLambda4$material3_release = function10;
                }
                if (i11 != 0) {
                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                } else {
                    iM929getEndERTFSPs = i;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                } else {
                    background = j;
                }
                if ((i3 & 128) != 0) {
                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                } else {
                    jM912contentColorForek8zF_U = j2;
                }
                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                    i4 &= -234881025;
                } else {
                    contentWindowInsets = windowInsets;
                }
                j3 = jM912contentColorForek8zF_U;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                } else {
                    function2M918getLambda1$material3_release = function7;
                }
                if (i5 != 0) {
                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                } else {
                    function2M919getLambda2$material3_release = function8;
                }
                if (i7 != 0) {
                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                } else {
                    function2M920getLambda3$material3_release = function9;
                }
                if (i9 != 0) {
                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                } else {
                    function2M921getLambda4$material3_release = function10;
                }
                if (i11 != 0) {
                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                } else {
                    iM929getEndERTFSPs = i;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                } else {
                    background = j;
                }
                if ((i3 & 128) != 0) {
                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                } else {
                    jM912contentColorForek8zF_U = j2;
                }
                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                    i4 &= -234881025;
                } else {
                    contentWindowInsets = windowInsets;
                }
                j3 = jM912contentColorForek8zF_U;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
            }
            int i111111110 = (234881024 & i4) ^ r19;
            if (i111111110 <= 67108864) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
            long j1111117 = background;
            zChanged = ((i111111110 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((WindowInsets) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WindowInsets windowInsets2) {
                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((WindowInsets) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WindowInsets windowInsets2) {
                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final Function2<? super Composer, ? super Integer, Unit> function11111111111111111111111119 = function2M918getLambda1$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111110 = function2M919getLambda2$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111111 = function2M920getLambda3$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111112 = function2M921getLambda4$material3_release;
            final int i21111111111112 = iM929getEndERTFSPs;
            int i21111111111113 = i4 >> 12;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111117, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i21111111111114) {
                    if ((i21111111111114 & 3) != 2 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1979205334, i21111111111114, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111111112, function11111111111111111111111119, function6, function111111111111111111111111111, function111111111111111111111111112, mutableWindowInsets, function111111111111111111111111110, composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composer2, (i21111111111113 & 896) | 12582912 | (i21111111111113 & 7168), 114);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            function11 = function2M918getLambda1$material3_release;
            function12 = function2M919getLambda2$material3_release;
            function13 = function2M920getLambda3$material3_release;
            function14 = function2M921getLambda4$material3_release;
            i14 = iM929getEndERTFSPs;
            j4 = j1111117;
            j5 = j3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                } else {
                    function2M918getLambda1$material3_release = function7;
                }
                if (i5 != 0) {
                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                } else {
                    function2M919getLambda2$material3_release = function8;
                }
                if (i7 != 0) {
                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                } else {
                    function2M920getLambda3$material3_release = function9;
                }
                if (i9 != 0) {
                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                } else {
                    function2M921getLambda4$material3_release = function10;
                }
                if (i11 != 0) {
                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                } else {
                    iM929getEndERTFSPs = i;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                } else {
                    background = j;
                }
                if ((i3 & 128) != 0) {
                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                } else {
                    jM912contentColorForek8zF_U = j2;
                }
                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                    i4 &= -234881025;
                } else {
                    contentWindowInsets = windowInsets;
                }
                j3 = jM912contentColorForek8zF_U;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    function2M918getLambda1$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m918getLambda1$material3_release();
                } else {
                    function2M918getLambda1$material3_release = function7;
                }
                if (i5 != 0) {
                    function2M919getLambda2$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m919getLambda2$material3_release();
                } else {
                    function2M919getLambda2$material3_release = function8;
                }
                if (i7 != 0) {
                    function2M920getLambda3$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m920getLambda3$material3_release();
                } else {
                    function2M920getLambda3$material3_release = function9;
                }
                if (i9 != 0) {
                    function2M921getLambda4$material3_release = ComposableSingletons$ScaffoldKt.INSTANCE.m921getLambda4$material3_release();
                } else {
                    function2M921getLambda4$material3_release = function10;
                }
                if (i11 != 0) {
                    iM929getEndERTFSPs = FabPosition.INSTANCE.m929getEndERTFSPs();
                } else {
                    iM929getEndERTFSPs = i;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    background = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground();
                } else {
                    background = j;
                }
                if ((i3 & 128) != 0) {
                    jM912contentColorForek8zF_U = ColorSchemeKt.m912contentColorForek8zF_U(background, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                } else {
                    jM912contentColorForek8zF_U = j2;
                }
                if ((i3 & KeyResolver23.KEY_LENGTH) != 0) {
                    contentWindowInsets = ScaffoldDefaults.INSTANCE.getContentWindowInsets(composerStartRestartGroup, 6);
                    i4 &= -234881025;
                } else {
                    contentWindowInsets = windowInsets;
                }
                j3 = jM912contentColorForek8zF_U;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219521777, i4, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
            }
            int i111111111 = (234881024 & i4) ^ r19;
            if (i111111111 <= 67108864) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new MutableWindowInsets(contentWindowInsets);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
            long j1111118 = background;
            zChanged = ((i111111111 <= 67108864 && composerStartRestartGroup.changed(contentWindowInsets)) || (i4 & 100663296) == 67108864) | composerStartRestartGroup.changed(mutableWindowInsets);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((WindowInsets) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WindowInsets windowInsets2) {
                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((WindowInsets) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WindowInsets windowInsets2) {
                        mutableWindowInsets.setInsets(WindowInsetsKt.exclude(contentWindowInsets, windowInsets2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111113 = function2M918getLambda1$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111114 = function2M919getLambda2$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111115 = function2M920getLambda3$material3_release;
            final Function2<? super Composer, ? super Integer, Unit> function111111111111111111111111116 = function2M921getLambda4$material3_release;
            final int i21111111111114 = iM929getEndERTFSPs;
            int i21111111111115 = i4 >> 12;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m955SurfaceT9BRK9s(WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier2, (Function1) objRememberedValue2), null, j1111118, j3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1979205334, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i21111111111116) {
                    if ((i21111111111116 & 3) != 2 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1979205334, i21111111111116, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
                        }
                        ScaffoldKt.m951ScaffoldLayoutFMILGgc(i21111111111114, function111111111111111111111111113, function6, function111111111111111111111111115, function111111111111111111111111116, mutableWindowInsets, function111111111111111111111111114, composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composer2, (i21111111111115 & 896) | 12582912 | (i21111111111115 & 7168), 114);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            function11 = function2M918getLambda1$material3_release;
            function12 = function2M919getLambda2$material3_release;
            function13 = function2M920getLambda3$material3_release;
            function14 = function2M921getLambda4$material3_release;
            i14 = iM929getEndERTFSPs;
            j4 = j1111118;
            j5 = j3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i21111111111116) {
                    ScaffoldKt.m950ScaffoldTvnljyQ(modifier3, function11, function12, function13, function14, i14, j4, j5, contentWindowInsets, function6, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ScaffoldLayout-FMILGgc, reason: not valid java name */
    public static final void m951ScaffoldLayoutFMILGgc(final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final WindowInsets windowInsets, final Function2<? super Composer, ? super Integer, Unit> function6, Composer composer, final int i2) {
        int i3;
        Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function7;
        Function2<? super Composer, ? super Integer, Unit> function8;
        final WindowInsets windowInsets2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-975511942);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function7 = function3;
            i3 |= composerStartRestartGroup.changedInstance(function7) ? KeyResolver23.KEY_LENGTH : 128;
        } else {
            function7 = function3;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function8 = function5;
            i3 |= composerStartRestartGroup.changedInstance(function8) ? 16384 : 8192;
        } else {
            function8 = function5;
        }
        if ((196608 & i2) == 0) {
            windowInsets2 = windowInsets;
            i3 |= composerStartRestartGroup.changed(windowInsets2) ? 131072 : 65536;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function6) ? 1048576 : 524288;
        }
        if ((i3 & 599187) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-975511942, i3, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)");
            }
            boolean z = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | ((i3 & 896) == 256);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function9 = function7;
                final Function2<? super Composer, ? super Integer, Unit> function10 = function8;
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function11 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m953invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).getValue());
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final MeasureResult m953invoke0kLqBqw(final SubcomposeMeasureScope subcomposeMeasureScope, long j) {
                        Object obj;
                        Object obj2;
                        Object obj3;
                        FabPlacement fabPlacement;
                        Object obj4;
                        Integer numValueOf;
                        int iIntValue;
                        int height;
                        int bottom;
                        Object obj5;
                        Object obj6;
                        int iMo251roundToPx0680j_4;
                        int iMo251roundToPx0680j_5;
                        final int iM2734getMaxWidthimpl = Constraints.m2734getMaxWidthimpl(j);
                        final int iM2733getMaxHeightimpl = Constraints.m2733getMaxHeightimpl(j);
                        long jM2726copyZbe2FdA$default = Constraints.m2726copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, function2);
                        ArrayList arrayList = new ArrayList(listSubcompose.size());
                        int size = listSubcompose.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            arrayList.add(listSubcompose.get(i4).mo1926measureBRTryo0(jM2726copyZbe2FdA$default));
                        }
                        if (!arrayList.isEmpty()) {
                            obj = arrayList.get(0);
                            int height2 = ((Placeable) obj).getHeight();
                            int lastIndex = CollectionsKt.getLastIndex(arrayList);
                            if (1 <= lastIndex) {
                                int i5 = 1;
                                while (true) {
                                    Object obj7 = arrayList.get(i5);
                                    int height3 = ((Placeable) obj7).getHeight();
                                    if (height2 < height3) {
                                        obj = obj7;
                                        height2 = height3;
                                    }
                                    if (i5 == lastIndex) {
                                        break;
                                    }
                                    i5++;
                                }
                            }
                        } else {
                            obj = null;
                        }
                        Placeable placeable = (Placeable) obj;
                        int height4 = placeable != null ? placeable.getHeight() : 0;
                        List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function4);
                        WindowInsets windowInsets3 = windowInsets2;
                        final ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
                        int size2 = listSubcompose2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            arrayList2.add(listSubcompose2.get(i6).mo1926measureBRTryo0(ConstraintsKt.m2749offsetNN6EwU(jM2726copyZbe2FdA$default, (-windowInsets3.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets3.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets3.getBottom(subcomposeMeasureScope))));
                            i6++;
                            listSubcompose2 = listSubcompose2;
                        }
                        if (arrayList2.isEmpty()) {
                            obj2 = null;
                        } else {
                            obj2 = arrayList2.get(0);
                            int height5 = ((Placeable) obj2).getHeight();
                            int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                            if (1 <= lastIndex2) {
                                Object obj8 = obj2;
                                int i7 = height5;
                                int i8 = 1;
                                while (true) {
                                    Object obj9 = arrayList2.get(i8);
                                    int height6 = ((Placeable) obj9).getHeight();
                                    if (i7 < height6) {
                                        obj8 = obj9;
                                        i7 = height6;
                                    }
                                    if (i8 == lastIndex2) {
                                        break;
                                    }
                                    i8++;
                                }
                                obj2 = obj8;
                            }
                        }
                        Placeable placeable2 = (Placeable) obj2;
                        int height7 = placeable2 != null ? placeable2.getHeight() : 0;
                        if (arrayList2.isEmpty()) {
                            obj3 = null;
                        } else {
                            obj3 = arrayList2.get(0);
                            int width = ((Placeable) obj3).getWidth();
                            int lastIndex3 = CollectionsKt.getLastIndex(arrayList2);
                            if (1 <= lastIndex3) {
                                Object obj10 = obj3;
                                int i9 = width;
                                int i10 = 1;
                                while (true) {
                                    Object obj11 = arrayList2.get(i10);
                                    int width2 = ((Placeable) obj11).getWidth();
                                    if (i9 < width2) {
                                        obj10 = obj11;
                                        i9 = width2;
                                    }
                                    if (i10 == lastIndex3) {
                                        break;
                                    }
                                    i10++;
                                }
                                obj3 = obj10;
                            }
                        }
                        Placeable placeable3 = (Placeable) obj3;
                        int width3 = placeable3 != null ? placeable3.getWidth() : 0;
                        List<Measurable> listSubcompose3 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function10);
                        WindowInsets windowInsets4 = windowInsets2;
                        final int i11 = width3;
                        final ArrayList arrayList3 = new ArrayList(listSubcompose3.size());
                        int size3 = listSubcompose3.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            int i13 = height7;
                            ArrayList arrayList4 = arrayList;
                            List<Measurable> list = listSubcompose3;
                            int i14 = height4;
                            Placeable placeableMo1926measureBRTryo0 = listSubcompose3.get(i12).mo1926measureBRTryo0(ConstraintsKt.m2749offsetNN6EwU(jM2726copyZbe2FdA$default, (-windowInsets4.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets4.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets4.getBottom(subcomposeMeasureScope)));
                            if (placeableMo1926measureBRTryo0.getHeight() == 0 || placeableMo1926measureBRTryo0.getWidth() == 0) {
                                placeableMo1926measureBRTryo0 = null;
                            }
                            if (placeableMo1926measureBRTryo0 != null) {
                                arrayList3.add(placeableMo1926measureBRTryo0);
                            }
                            i12++;
                            arrayList = arrayList4;
                            height7 = i13;
                            listSubcompose3 = list;
                            height4 = i14;
                        }
                        int i15 = height7;
                        final ArrayList arrayList5 = arrayList;
                        final int i16 = height4;
                        if (arrayList3.isEmpty()) {
                            fabPlacement = null;
                        } else {
                            if (arrayList3.isEmpty()) {
                                obj5 = null;
                            } else {
                                obj5 = arrayList3.get(0);
                                int width4 = ((Placeable) obj5).getWidth();
                                int lastIndex4 = CollectionsKt.getLastIndex(arrayList3);
                                if (1 <= lastIndex4) {
                                    Object obj12 = obj5;
                                    int i17 = width4;
                                    int i18 = 1;
                                    while (true) {
                                        Object obj13 = arrayList3.get(i18);
                                        int width5 = ((Placeable) obj13).getWidth();
                                        if (i17 < width5) {
                                            obj12 = obj13;
                                            i17 = width5;
                                        }
                                        if (i18 == lastIndex4) {
                                            break;
                                        }
                                        i18++;
                                    }
                                    obj5 = obj12;
                                }
                            }
                            Intrinsics.checkNotNull(obj5);
                            int width6 = ((Placeable) obj5).getWidth();
                            if (arrayList3.isEmpty()) {
                                obj6 = null;
                            } else {
                                obj6 = arrayList3.get(0);
                                int height8 = ((Placeable) obj6).getHeight();
                                int lastIndex5 = CollectionsKt.getLastIndex(arrayList3);
                                if (1 <= lastIndex5) {
                                    int i19 = height8;
                                    Object obj14 = obj6;
                                    int i20 = 1;
                                    while (true) {
                                        Object obj15 = arrayList3.get(i20);
                                        int height9 = ((Placeable) obj15).getHeight();
                                        if (i19 < height9) {
                                            obj14 = obj15;
                                            i19 = height9;
                                        }
                                        if (i20 == lastIndex5) {
                                            break;
                                        }
                                        i20++;
                                    }
                                    obj6 = obj14;
                                }
                            }
                            Intrinsics.checkNotNull(obj6);
                            int height10 = ((Placeable) obj6).getHeight();
                            int i21 = i;
                            FabPosition.Companion companion = FabPosition.INSTANCE;
                            if (!FabPosition.m928equalsimpl0(i21, companion.m931getStartERTFSPs())) {
                                if (!(FabPosition.m928equalsimpl0(i21, companion.m929getEndERTFSPs()) ? true : FabPosition.m928equalsimpl0(i21, companion.m930getEndOverlayERTFSPs()))) {
                                    iMo251roundToPx0680j_4 = (iM2734getMaxWidthimpl - width6) / 2;
                                } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                    iMo251roundToPx0680j_5 = subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    iMo251roundToPx0680j_4 = (iM2734getMaxWidthimpl - iMo251roundToPx0680j_5) - width6;
                                } else {
                                    iMo251roundToPx0680j_4 = subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                }
                            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                iMo251roundToPx0680j_4 = subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                            } else {
                                iMo251roundToPx0680j_5 = subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                iMo251roundToPx0680j_4 = (iM2734getMaxWidthimpl - iMo251roundToPx0680j_5) - width6;
                            }
                            fabPlacement = new FabPlacement(iMo251roundToPx0680j_4, width6, height10);
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                        final Function2<Composer, Integer, Unit> function12 = function6;
                        List<Measurable> listSubcompose4 = subcomposeMeasureScope.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(-2146438447, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1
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
                                if ((i22 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2146438447, i22, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:209)");
                                }
                                function12.invoke(composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        final ArrayList arrayList6 = new ArrayList(listSubcompose4.size());
                        int size4 = listSubcompose4.size();
                        for (int i22 = 0; i22 < size4; i22++) {
                            arrayList6.add(listSubcompose4.get(i22).mo1926measureBRTryo0(jM2726copyZbe2FdA$default));
                        }
                        if (!arrayList6.isEmpty()) {
                            obj4 = arrayList6.get(0);
                            int height11 = ((Placeable) obj4).getHeight();
                            int lastIndex6 = CollectionsKt.getLastIndex(arrayList6);
                            if (1 <= lastIndex6) {
                                int i23 = 1;
                                while (true) {
                                    Object obj16 = arrayList6.get(i23);
                                    int height12 = ((Placeable) obj16).getHeight();
                                    if (height11 < height12) {
                                        height11 = height12;
                                        obj4 = obj16;
                                    }
                                    if (i23 == lastIndex6) {
                                        break;
                                    }
                                    i23++;
                                }
                            }
                        } else {
                            obj4 = null;
                        }
                        Placeable placeable4 = (Placeable) obj4;
                        final Integer numValueOf2 = placeable4 != null ? Integer.valueOf(placeable4.getHeight()) : null;
                        if (fabPlacement != null) {
                            int i24 = i;
                            WindowInsets windowInsets5 = windowInsets2;
                            if (numValueOf2 == null || FabPosition.m928equalsimpl0(i24, FabPosition.INSTANCE.m930getEndOverlayERTFSPs())) {
                                height = fabPlacement.getHeight() + subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                bottom = windowInsets5.getBottom(subcomposeMeasureScope);
                            } else {
                                height = numValueOf2.intValue() + fabPlacement.getHeight();
                                bottom = subcomposeMeasureScope.mo251roundToPx0680j_4(ScaffoldKt.FabSpacing);
                            }
                            numValueOf = Integer.valueOf(height + bottom);
                        } else {
                            numValueOf = null;
                        }
                        if (i15 != 0) {
                            iIntValue = i15 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets2.getBottom(subcomposeMeasureScope));
                        } else {
                            iIntValue = 0;
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                        final WindowInsets windowInsets6 = windowInsets2;
                        final Function3<PaddingValues, Composer, Integer, Unit> function13 = function9;
                        List<Measurable> listSubcompose5 = subcomposeMeasureScope.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(-1213360416, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj17, Object obj18) {
                                invoke((Composer) obj17, ((Number) obj18).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i25) {
                                float fMo254toDpu2uoSUM;
                                float bottom2;
                                Integer num;
                                if ((i25 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1213360416, i25, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:238)");
                                    }
                                    PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(windowInsets6, subcomposeMeasureScope);
                                    if (arrayList5.isEmpty()) {
                                        fMo254toDpu2uoSUM = paddingValuesAsPaddingValues.getTop();
                                    } else {
                                        fMo254toDpu2uoSUM = subcomposeMeasureScope.mo254toDpu2uoSUM(i16);
                                    }
                                    if (arrayList6.isEmpty() || (num = numValueOf2) == null) {
                                        bottom2 = paddingValuesAsPaddingValues.getBottom();
                                    } else {
                                        bottom2 = subcomposeMeasureScope.mo254toDpu2uoSUM(num.intValue());
                                    }
                                    function13.invoke(PaddingKt.m344PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), fMo254toDpu2uoSUM, PaddingKt.calculateEndPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), bottom2), composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }));
                        final ArrayList arrayList7 = new ArrayList(listSubcompose5.size());
                        int size5 = listSubcompose5.size();
                        for (int i25 = 0; i25 < size5; i25++) {
                            arrayList7.add(listSubcompose5.get(i25).mo1926measureBRTryo0(jM2726copyZbe2FdA$default));
                        }
                        final WindowInsets windowInsets7 = windowInsets2;
                        final Integer num = numValueOf2;
                        final Integer num2 = numValueOf;
                        final int i26 = iIntValue;
                        final FabPlacement fabPlacement2 = fabPlacement;
                        return MeasureScope.layout$default(subcomposeMeasureScope, iM2734getMaxWidthimpl, iM2733getMaxHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj17) {
                                invoke((Placeable.PlacementScope) obj17);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Placeable.PlacementScope placementScope) {
                                List<Placeable> list2 = arrayList7;
                                int size6 = list2.size();
                                for (int i27 = 0; i27 < size6; i27++) {
                                    Placeable.PlacementScope.place$default(placementScope, list2.get(i27), 0, 0, 0.0f, 4, null);
                                }
                                List<Placeable> list3 = arrayList5;
                                int size7 = list3.size();
                                for (int i28 = 0; i28 < size7; i28++) {
                                    Placeable.PlacementScope.place$default(placementScope, list3.get(i28), 0, 0, 0.0f, 4, null);
                                }
                                List<Placeable> list4 = arrayList2;
                                int i29 = iM2734getMaxWidthimpl;
                                int i30 = i11;
                                WindowInsets windowInsets8 = windowInsets7;
                                SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                int i31 = iM2733getMaxHeightimpl;
                                int i32 = i26;
                                int size8 = list4.size();
                                for (int i33 = 0; i33 < size8; i33++) {
                                    Placeable.PlacementScope.place$default(placementScope, list4.get(i33), ((i29 - i30) / 2) + windowInsets8.getLeft(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection()), i31 - i32, 0.0f, 4, null);
                                }
                                List<Placeable> list5 = arrayList6;
                                int i34 = iM2733getMaxHeightimpl;
                                Integer num3 = num;
                                int size9 = list5.size();
                                for (int i35 = 0; i35 < size9; i35++) {
                                    Placeable.PlacementScope.place$default(placementScope, list5.get(i35), 0, i34 - (num3 != null ? num3.intValue() : 0), 0.0f, 4, null);
                                }
                                FabPlacement fabPlacement3 = fabPlacement2;
                                if (fabPlacement3 != null) {
                                    List<Placeable> list6 = arrayList3;
                                    int i36 = iM2733getMaxHeightimpl;
                                    Integer num4 = num2;
                                    int size10 = list6.size();
                                    for (int i37 = 0; i37 < size10; i37++) {
                                        Placeable placeable5 = list6.get(i37);
                                        int left = fabPlacement3.getLeft();
                                        Intrinsics.checkNotNull(num4);
                                        Placeable.PlacementScope.place$default(placementScope, placeable5, left, i36 - num4.intValue(), 0.0f, 4, null);
                                    }
                                }
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function11);
                objRememberedValue = function11;
            }
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) objRememberedValue, composerStartRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    ScaffoldKt.m951ScaffoldLayoutFMILGgc(i, function2, function3, function4, function5, windowInsets, function6, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }
}
